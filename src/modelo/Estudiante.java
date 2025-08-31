/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.table.DefaultTableModel;
/**
 *
 * @author crisf
 */
public class Estudiante extends Persona {
  Conexion cn;  
  private String carnet;
  private int id_estudiantes;

    public Estudiante() {}

    public Estudiante(String carnet, int id_estudiantes, String nit, String nombres, String apellidos, String direccion, int telefono, String fecha_nacimiento, boolean genero) {
        super(nit, nombres, apellidos, direccion, telefono, fecha_nacimiento, genero);
        this.carnet = carnet;
        this.id_estudiantes = id_estudiantes;
    }

    

    public String getCarnet() {
        return carnet;
    }

    public void setCarnet(String carnet) {
        this.carnet = carnet;
    }
    
    public int getId_estudiantes() {
        return id_estudiantes;
    }

    public void setId_estudiantes(int id_estudiante) {
        this.id_estudiantes = id_estudiante;
    }
    
  @Override
       public DefaultTableModel leer(){
        DefaultTableModel tabla = new DefaultTableModel();
        try{
        cn = new Conexion();
        cn.abrir_conexion();
        String query="SELECT e.id_estudiantes as id,e.nit, e.nombres, e.apellidos, e.direccion,e.telefono,e.fecha_nacimiento,e.genero,e.carnet FROM estudiantes e";
       ResultSet consulta= cn.conexionBD.createStatement().executeQuery(query);
       String encabezado []={"Id","NIT","Nombres","Apellidos","Direccion","Telefono","Nacimiento","Genero","Carnet"};
       tabla.setColumnIdentifiers(encabezado);
       String datos [] = new String[9];
       while (consulta.next()){
       datos[0]=consulta.getString("id");
       datos[1]=consulta.getString("nit");
       datos[2]=consulta.getString("nombres");
       datos[3]=consulta.getString("apellidos");
       datos[4]=consulta.getString("direccion");
       datos[5]=consulta.getString("telefono");
       datos[6]=consulta.getString("fecha_nacimiento");
       datos[7]=consulta.getString("genero");
       datos[8]=consulta.getString("carnet");
       tabla.addRow(datos);
       }
       
        cn.cerrar_conexion();
        }catch(SQLException ex){
        System.out.println("Error"+ex.getMessage());
        }
        return tabla;
      }
      ////////////////////////////////////////////////////////////////////////////////
    
     ////////////////////////CREAR////////////////////////////////////////////////
        
        @Override
             public void crear(){
        try{
            PreparedStatement parametro;
            cn = new Conexion();
            cn.abrir_conexion();
            String query = "INSERT INTO estudiantes(nit,nombres,apellidos,direccion,telefono,fecha_nacimiento,genero,carnet)VALUES (?,?,?,?,?,?,?,?)";
            parametro=(PreparedStatement) cn.conexionBD.prepareStatement(query);
            parametro.setString(1, getNit());
            parametro.setString(2, getNombres());
            parametro.setString(3, getApellidos());
            parametro.setString(4, getDireccion());
            parametro.setInt(5, getTelefono());
            parametro.setString(6, getFecha_nacimiento());
            parametro.setBoolean(7, getGenero());
            parametro.setString(8, getCarnet());
            int executar = parametro.executeUpdate();
            System.out.println("se ingreso"+    Integer.toString(executar)+"Registro");
            cn.cerrar_conexion();
        }catch(SQLException ex){
            System.out.println("Error"+ex.getMessage());
        }
        }
        
      ////////////////////////////////////////////////////////////////////////////////////////////
    
     ////////////////////////////ACTUALIZAR/////////////////////////////////////////////////////////  
    @Override
       public void actualizar(){
    try{
        PreparedStatement parametro;
        cn = new Conexion();
        cn.abrir_conexion();
        String query = "update estudiantes set nit=?,nombres=?,apellidos=?,direccion=?,telefono=?,fecha_nacimiento=?,genero=?,carnet=? where id_estudiantes = ?;";
        parametro=(PreparedStatement) cn.conexionBD.prepareStatement(query);
            parametro.setString(1, getNit());
            parametro.setString(2, getNombres());
            parametro.setString(3, getApellidos());
            parametro.setString(4, getDireccion());
            parametro.setInt(5, getTelefono());
            parametro.setString(6, getFecha_nacimiento());
            parametro.setBoolean(7, getGenero());
            parametro.setString(8, getCarnet());
            parametro.setInt(9, getId_estudiantes());
        int executar = parametro.executeUpdate();
        System.out.println("se actualizo"+Integer.toString(executar)+"Registro");
        cn.cerrar_conexion();
    }catch(SQLException ex){
        System.out.println("Error"+ex.getMessage());
    }
    }

    
       ///////////////////////////////////////////////////////////////////////////////
    
    //////////////////////////////////BORRAR//////////////////////////////////////////         
    @Override
    public void borrar(){
    try{
        PreparedStatement parametro;
        cn = new Conexion();
        cn.abrir_conexion();
        String query = "delete from estudiantes where id_estudiantes = ?;";
        parametro=(PreparedStatement) cn.conexionBD.prepareStatement(query);
        parametro.setInt(1, getId_estudiantes());
        int executar = parametro.executeUpdate();
        System.out.println("se elimino" + Integer.toString(executar)+"Registro");
        cn.cerrar_conexion();
    }catch(SQLException ex){
        System.out.println("Error"+ex.getMessage());
    }
    }   
   ////////////////////////////////////////////////////////////////////////////////////////////////////////////       
    
    
}

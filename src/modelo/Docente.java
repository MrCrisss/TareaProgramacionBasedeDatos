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
public class Docente extends Persona {
    Conexion cn;
    private String codigo;
    private float salario;
    private int id_docente,id_profesion;
     
     public Docente(){}

    public Docente(String codigo, float salario, int id_docente, int id_profesion, String nit, String nombres, String apellidos, String direccion, int telefono, String fecha_nacimiento, boolean genero) {
        super(nit, nombres, apellidos, direccion, telefono, fecha_nacimiento, genero);
        this.codigo = codigo;
        this.salario = salario;
        this.id_docente = id_docente;
        this.id_profesion = id_profesion;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public float getSalario() {
        return salario;
    }

    public void setSalario(float salario) {
        this.salario = salario;
    }

    public int getId_docente() {
        return id_docente;
    }

    public void setId_docente(int id_docente) {
        this.id_docente = id_docente;
    }

    public int getId_profesion() {
        return id_profesion;
    }

    public void setId_profesion(int id_profesion) {
        this.id_profesion = id_profesion;
    }
////////////////////////////////LEER/////////////////////////////////////////////////////////////
    @Override
      public DefaultTableModel leer(){
        DefaultTableModel tabla = new DefaultTableModel();
        try{
        cn = new Conexion();
        cn.abrir_conexion();
        String query="SELECT e.id_docente as id,e.nit, e.nombres, e.apellidos, e.direccion,e.telefono,e.fecha_nacimiento,e.genero,e.codigo,e.salario,concat(p.id_profesion,') ',p.profesion) as profesion FROM docentes as e inner join profesiones as p on e.id_profesion=p.id_profesion;";
       ResultSet consulta= cn.conexionBD.createStatement().executeQuery(query);
       String encabezado []={"Id","NIT","NOMBRES","APELLIDOS","DIRECCION","TELEFONO","NACIMIENTO","GENERO","CODIGO","SALARIO","PROFESION"};
       tabla.setColumnIdentifiers(encabezado);
       String datos [] = new String[11];
       while (consulta.next()){
       datos[0]=consulta.getString("id");
       datos[1]=consulta.getString("nit");
       datos[2]=consulta.getString("nombres");
       datos[3]=consulta.getString("apellidos");
       datos[4]=consulta.getString("direccion");
       datos[5]=consulta.getString("telefono");
       datos[6]=consulta.getString("fecha_nacimiento");
       datos[7]=consulta.getString("genero");
       datos[8]=consulta.getString("codigo");
       datos[9]=consulta.getString("salario");
       datos[10]=consulta.getString("profesion");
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
            String query = "INSERT INTO docentes(nit,nombres,apellidos,direccion,telefono,fecha_nacimiento,genero,codigo,salario,id_profesion)VALUES (?,?,?,?,?,?,?,?,?,?)";
            parametro=(PreparedStatement) cn.conexionBD.prepareStatement(query);
            parametro.setString(1, getNit());
            parametro.setString(2, getNombres());
            parametro.setString(3, getApellidos());
            parametro.setString(4, getDireccion());
            parametro.setInt(5, getTelefono());
            parametro.setString(6, getFecha_nacimiento());
            parametro.setBoolean(7, getGenero());
            parametro.setString(8, getCodigo());
            parametro.setFloat(9, getSalario());
            parametro.setInt(10, getId_profesion());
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
        String query = "update docentes set nit=?,nombres=?,apellidos=?,direccion=?,telefono=?,fecha_nacimiento=?,genero=?,codigo=?,salario=?,id_profesion=? where id_docente = ?;";
        parametro=(PreparedStatement) cn.conexionBD.prepareStatement(query);
            parametro.setString(1, getNit());
            parametro.setString(2, getNombres());
            parametro.setString(3, getApellidos());
            parametro.setString(4, getDireccion());
            parametro.setInt(5, getTelefono());
            parametro.setString(6, getFecha_nacimiento());
            parametro.setBoolean(7, getGenero());
            parametro.setString(8, getCodigo());
            parametro.setFloat(9, getSalario());
            parametro.setInt(10, getId_profesion());
            parametro.setInt(11, getId_docente());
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
        String query = "delete from docentes where id_docente = ?;";
        parametro=(PreparedStatement) cn.conexionBD.prepareStatement(query);
        parametro.setInt(1, getId_docente());
        int executar = parametro.executeUpdate();
        System.out.println("se elimino" + Integer.toString(executar)+"Registro");
        cn.cerrar_conexion();
    }catch(SQLException ex){
        System.out.println("Error"+ex.getMessage());
    }
    }   
   ////////////////////////////////////////////////////////////////////////////////////////////////////////////                   
    }
     
     
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    


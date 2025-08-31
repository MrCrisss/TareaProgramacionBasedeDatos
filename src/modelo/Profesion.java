/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.DefaultComboBoxModel;

/**
 *
 * @author crisf
 */
public class Profesion {
    Conexion cn;
    private int id;
    private String profesion;
    
    public Profesion(){}

    public Profesion(int id, String profesion) {
        this.id = id;
        this.profesion = profesion;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getProfesion() {
        return profesion;
    }

    public void setProfesion(String profesion) {
        this.profesion = profesion;
    }
    
    public DefaultComboBoxModel leer(){
        /*DefaultComboBoxModel combo = new DefaultComboBoxModel();
    combo.addElement("0)Elija profesion");
    
    cn = new Conexion();
    try {
        // abrir conexión y usar try-with-resources para cerrarla automáticamente
        cn.abrir_conexion();
        String query = "SELECT id_profesion AS id, profesion FROM profesiones;";
        
        try (var st = cn.conexionBD.createStatement();
             ResultSet consulta = st.executeQuery(query)) {
            
            while (consulta.next()) {
                combo.addElement(consulta.getInt("id") + ") " + consulta.getString("profesion"));
            }
        }
        
        cn.cerrar_conexion();
    } catch (SQLException ex) {
        System.out.println("Error en leer profesiones: " + ex.getMessage());
    }
    return combo;*/
        
    DefaultComboBoxModel combo = new DefaultComboBoxModel();
    try{
    cn = new Conexion();
    cn.abrir_conexion();
    String query = "select id_profesion as id, profesion from profesiones;";
     ResultSet consulta= cn.conexionBD.createStatement().executeQuery(query);
     combo.addElement("0)Elija profesion");
     while (consulta.next()){
         combo.addElement(consulta.getString("id")+" "+consulta.getString("profesion"));
     }
    }catch(SQLException ex){
        System.out.println("error"+ex.getMessage());
    }
    return combo;
    
    }
    
}

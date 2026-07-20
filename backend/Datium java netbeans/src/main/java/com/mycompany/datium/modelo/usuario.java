
package com.mycompany.datium.modelo;

public class usuario {
    
    private int idUsuario;
    private String usuario;
    private String contraseña;
    private String rol;
    
    
    public usuario(){}
     
    public usuario(int idUsuario, String usuario, String contraseña, String rol){
        this.idUsuario = idUsuario;
        this.usuario = usuario;
        this.contraseña = contraseña;
        this.rol = rol;
        
    }
    
    public int getidUsuario(){return idUsuario;}
    public void setidUsuario(int idUsuario){this.idUsuario = idUsuario;}
    public String getusuario(){return usuario;}
    public void setusuario(String usuario){this.usuario = usuario;}
    public String getcontraseña(){return contraseña;}
    public void setcontraseña(String contraseña){this.contraseña = contraseña;}
    public String getrol(){return rol;}
    public void setrol(String rol){this.rol = rol;}

    public String getcontrasena() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

}

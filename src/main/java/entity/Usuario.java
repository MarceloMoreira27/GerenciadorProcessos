
package entity;

import enuns.CargoEnum;

public class Usuario {
  
    private String email;
    private String senha;
    private CargoEnum cargoEnum;

    public Usuario() {
    }

    public boolean acessoTotal(){
        return cargoEnum == CargoEnum.TECNICO;
    }

    //Geter e Seter

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getSenha() {
        return senha;
    }

    public void setSenha(String senha) {
        this.senha = senha;
    }

    public CargoEnum getCargoEnum() {
        return cargoEnum;
    }

    public void setCargoEnum(CargoEnum cargoEnum) {
        this.cargoEnum = cargoEnum;
    }
   
    
    
}

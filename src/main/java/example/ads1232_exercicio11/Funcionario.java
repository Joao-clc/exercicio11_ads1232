/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package example.ads1232_exercicio11;

/**
 *
 * @author camar
 */
public class Funcionario {
    private String nome;
    private double salario;
    private int nfilhos;
    
    public Funcionario (String nome, double salario, int nfilhos){
        this.nome = nome;
        this.salario = salario;
        this.nfilhos = nfilhos;
    }
    
    public Double getsalario(){
        return salario;
    }
    
    public double aplicarAumento(double percentual){
        return salario + (salario * percentual / 100);
    }
    
    public double calcularINSS(){
        if(salario <= 2545){
            return salario * 0.6;
        }
        else{
            return salario * 0.10;
        }
    }
    
    public double calcularIRPF(){
        double imposto;
        if(salario <= 1903.98){
            imposto = 0;
        }
        else if(salario <= 2826.65){
            imposto = salario * 0.075;
        }
        else if(salario <= 3751.05){
            imposto = salario * 0.15;
        }
        else if(salario <= 4664.68){
            imposto = salario * 0.225;
        }
        else{
            imposto = salario * 0.275;
        }
        
        imposto -= nfilhos * 545;
        return imposto;
    }
}

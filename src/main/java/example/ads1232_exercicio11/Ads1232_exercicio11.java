/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package example.ads1232_exercicio11;

/**
 *
 * @author camar
 */
public class Ads1232_exercicio11 {

    public static void main(String[] args) {
        Funcionario f1 = new Funcionario("Roberto", 12000.0, 5);

        System.out.println("Salario original: " + f1.getsalario());
        System.out.println("Salario com aumento: " + f1.aplicarAumento(5));
        System.out.println("INSS: " + f1.calcularINSS());
        System.out.println("IRPF: " + f1.calcularIRPF());
    }
}

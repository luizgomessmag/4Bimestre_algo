
//Luiz Henrique Gomes

package arreio;

import java.util.Scanner;


public class Arreio {
    
    public static void main(String[] args) {
        //String [] nomes = {"Luffy", "Zoro", "Nami", "Sanji"};
        String [] nomes = new String [4];
        double [] recompensas = new double[4];
        
        preencheVetor(nomes);
        mostraVetor(nomes);
        
        System.out.println(pesquisaVetor("Sanji", nomes));
/*        
        recompensas[0] = 3000000000.0; // Luffy
        recompensas[1] = 1111000000.0; // Zoro
        recompensas[2] = 366000000.0; // Nami
        recompensas[3] = 1032000000.0; // Sanji
        mostraVetorString(nomes);
*/        
        // Sobrecarga de métodos: mostraVetor(recompensas);
        
        //System.out.println(nomes[0]);
        //System.out.println(recompensas[0]);
 
    }
    public static void preencheVetor(String[] vetor){
        Scanner teclado = new Scanner(System.in);
        for(int i = 0; i < vetor.length; i++){
            System.out.println("Digite o "+(i+1)+"º valor: ");
            vetor[i] = teclado.nextLine();
            
        }
    }
      
/*    public static void mostraVetorString(String[] vetor){
        for(int i = 0; i < vetor.length; i++){
            System.out.println(vetor[i]);
        }
    }
*/
    public static void mostraVetor(String[] vetor){
        for(int i = 0; i < vetor.length; i++){
            System.out.println("["+i+"]"+vetor[i]);
        }
    }
    
    
//Desafio (pesquisa)
    
    public static int pesquisaVetor(String pesquisa, String[] vetor){
       for(int i = 0; i < vetor.length; i++){ 
            if(vetor[i].equals(pesquisa)){
                return i;
            }
        }
        return -1;
    }
    
// Sobrecarga de métodos:
    
/*    public static void mostraVetorString(double[] vetor){
        for(int i = 0; i < vetor.length; i++){
            System.out.println(vetor[i]);
        }
    }
*/
}
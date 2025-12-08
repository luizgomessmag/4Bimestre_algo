package arraylist;

import java.util.ArrayList;

public class Arraylist {


    public static void main(String[] args) {
        ArrayList<String> listaPessoas = new ArrayList<String>();
        listaPessoas.add("Luiz");
        listaPessoas.add("Smag");
        listaPessoas.add("Senhor");
        
        System.out.println(listaPessoas);
        
        String[] pessoasVetor = {"Miguel", "Carlos", "Benício"};
        for(int i = 0; i < pessoasVetor.length; i++){
            listaPessoas.add(pessoasVetor[i]);
        }
        
        System.out.println(listaPessoas);
        
        for(String pessoas : listaPessoas){
            System.out.println(pessoas+" ");
        }
        System.out.println();
        System.out.println(listaPessoas.get(3));
        listaPessoas.remove(3);
        System.out.println(listaPessoas);
        System.out.println();
        System.out.println(listaPessoas.get(3));
        System.out.println();
        System.out.println(listaPessoas.contains("Benício"));
        listaPessoas.set(1, "Luiz Smag");
        System.out.println(listaPessoas);
        System.out.println();
        System.out.println(listaPessoas.indexOf("Luiz Smag"));
        System.out.println();
        listaPessoas.clear();
        System.out.println(listaPessoas);
    }
    
}

package com.example.projectBibliotecaa;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        LivroDigital ld = new LivroDigital("1984", "George Orwell", 1949, 15.5);
        LivroImpresso li = new LivroImpresso("Dom Casmurro", "Machado de Assis", 1899, "capa fina");

        ld.setNome("1984");
        ld.setAutor("George Orwell");
        ld.setAno(1949);
        ld.setTamanho(15.5);

        li.setNome("Dom Casmurro");
        li.setAutor("Machado de Assis");
        li.setAno(1899);
        li.setTipoCapa("Capa fina");

        List<String> dispDig = new ArrayList<>();
        dispDig.add("1984");
        
        List<String> dispImp = new ArrayList<>();
        dispImp.add("Dom Casmurro");

        Scanner sc = new Scanner(System.in);

        System.out.println("Filtre pelo autor que deseja procurar: ");
        String nome = sc.nextLine();
        
        sc.close();
        
        Map<String, List<String>> acervo = new HashMap<>();
        acervo.put("Machado de Assis", List.of(
            "Dom Casmurro",
            "Memórias Póstumas de Brás Cubas",
            "Quincas Borba"
            ));
        acervo.put("J. R. R. Tolkien", List.of(
            "O Hobbit",
            "A Sociedade do Anel",
            "O Silmarillion"
            ));
        acervo.put("George Orwell", List.of(
            "1984",
            "A Revolução dos Bichos",
            "A Flor da Inglaterra"
            ));

            System.out.println(acervo.get(nome));

            System.out.println("Observações: ");
            System.out.println(li.mensagemUser());
            System.out.println(ld.mensagemUser());
            
    }
        
}

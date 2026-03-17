/*
EXERCÍCIO 3 (Exclusivo Linux): No universo do Sistema operacional Linux existem diversas distribuições.
Os comandos Java System.getProperty(“os.name”) e System.getProperty(“os.version”) trazem dados
sobre o Kernel Linux, mas não sobre a distribuição.
Criar em Eclipse, um novo Java Project com uma classe chamada DistroController.java no package
controller e uma classe Main.java no package view.

A classe DistroController.java deve ter 2 métodos.
1) O primeiro, chamado os, que identifica e retorna o nome do Sistema Operacional (Fazê-lo privado)
2) O segundo, chamado exibeDistro, que verifica o SO e, se for Linux, selecione o comando para exibir as
propriedades da distribuição. Deve-se exibir o nome e a versão da distribuição. Caso o SO não seja Linux,
exibir uma mensagem comunicando.
A classe Main.java deve ter um chamado para a exibição das informações
 */

package Controller;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;

public class DistroController {

    // ex1 retorna o SO
    private String os() {
        return System.getProperty("os.name");
    }

    // ex2 
    public void exibeDistro() {
        if (!os().contains("Linux")) {
            System.out.println("Este método é exclusivo para Linux.");
            return;
        }

        String comando = "cat /etc/os-release";

        try {
            Process p = Runtime.getRuntime().exec(comando);
            InputStream fluxo = p.getInputStream();
            InputStreamReader leitor = new InputStreamReader(fluxo);
            BufferedReader buffer = new BufferedReader(leitor);

            String linha = buffer.readLine();
            while (linha != null) {
                // filtra apenas NAME e VERSION
                if (linha.startsWith("NAME=") || linha.startsWith("VERSION=")) {
                    System.out.println(linha.replace("\"", "")); // remove aspas
                }
                linha = buffer.readLine();
            }

            buffer.close();
            leitor.close();
            fluxo.close();

        } catch (Exception e) {
            System.err.println(e.getMessage());
        }
    }
}
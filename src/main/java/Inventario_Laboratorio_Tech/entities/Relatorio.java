package Inventario_Laboratorio_Tech.entities;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class Relatorio {
    private String patch = "src/main/java/Inventario_Laboratorio_Tech/entrada_inventario.txt";
    private String patchSaidaValidos = "src/main/java/Inventario_Laboratorio_Tech/relatorio_valido.txt";
    private String patchSaidaErros = "src/main/java/Inventario_Laboratorio_Tech/log_errors.txt";
    List<Equipamento> listaValidos = new ArrayList<>();
    List<String> listaErros = new ArrayList<>();

    public void lerEquipamentos() {


        try (BufferedReader br = new BufferedReader(new FileReader(patch))) {
            String line;
            while ((line = br.readLine()) != null) {
                System.out.println(line);
                try {
                    String[] lineSplit = line.split(",");
                    char tipo = lineSplit[0].charAt(0);

                    if (tipo == 'E') {
                        int id = Integer.parseInt(lineSplit[1]);
                        String marca = lineSplit[2];

                        Equipamento eq = new Equipamento(id, marca);
                        listaValidos.add(eq);
                    } else if (tipo == 'C') {
                        int id = Integer.parseInt(lineSplit[1]);
                        String marca = lineSplit[2];

                        String processador = lineSplit[3];
                        int memoria = Integer.parseInt(lineSplit[4].replace("GB", "").trim());

                        Computador meuComputador = new Computador(id, marca, processador, memoria);
                        listaValidos.add(meuComputador);
                    } else {
                        throw new IllegalArgumentException("Tipo invalido:" + tipo);
                    }
                } catch (Exception e) {
                    listaErros.add(line);
                }

            }
        } catch (IOException e) {
            System.out.println("Essa pasta pode não existir");
        }
    }

    public void gravarRelatorio() {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(patchSaidaValidos, true))) {
            for (Equipamento eq : listaValidos) {
                bw.write(eq.toString());
                bw.newLine();
            }
            System.out.println("Arquivo gerado!");
        } catch (IOException e) {
            System.out.println("Erro ao gerar relatorios validos: " + e.getMessage());
        }
        try (BufferedWriter bwErros = new BufferedWriter(new FileWriter(patchSaidaErros, true))) {
            for (String linhaDoErro : listaErros) {
                bwErros.write(linhaDoErro);
                bwErros.newLine();
            }
            System.out.println("Arquivo de log_erros gerado");
        } catch (IOException e) {
            System.out.println("Erro ao gerar log de erros" + e.getMessage());
        }
    }
}
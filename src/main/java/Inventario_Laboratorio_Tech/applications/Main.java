package Inventario_Laboratorio_Tech.applications;

import Inventario_Laboratorio_Tech.entities.Relatorio;

public class Main {
    static void main(String[] args) {
        System.out.println("===== INVENTARIO LABORATORIO TECH =====");
        Relatorio re = new Relatorio();
        re.lerEquipamentos();

        System.out.println("===== Gerar arquivos de saida =====");
        re.gravarRelatorio();
    }
}

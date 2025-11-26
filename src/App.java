import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import entities.Employee;

/**
 * Aplicação principal para demonstrar o uso da interface {@link Comparable}.
 * <p>
 * Este programa lê uma lista de funcionários de um arquivo CSV, os armazena em
 * uma lista,
 * ordena a lista usando {@link Collections#sort(List)} e, em seguida, imprime
 * os
 * funcionários ordenados no console.
 */
public class App {
    /**
     * Ponto de entrada da aplicação.
     * 
     * @param args Argumentos de linha de comando (não utilizados).
     */
    public static void main(String[] args) {

        List<Employee> list = new ArrayList<>();
        String path = "src/arquivos/lista.txt";

        try (BufferedReader br = new BufferedReader(new FileReader(path))) {

            String employeeCsv = br.readLine();
            while (employeeCsv != null) {
                String[] fields = employeeCsv.split(",");
                list.add(new Employee(fields[0], Double.parseDouble(fields[1])));
                employeeCsv = br.readLine();
            }
            Collections.sort(list);
            for (Employee emp : list) {
                System.out.println(emp.getName() + ", " + emp.getSalary());
            }

        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }

    }
}

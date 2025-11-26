package entities;

/**
 * Representa um funcionário com nome e salário.
 * Esta classe implementa a interface {@link Comparable} para permitir a
 * ordenação
 * de objetos Employee com base em um critério (neste caso, o salário).
 */
public class Employee implements Comparable<Employee> {

    private String name;
    private Double salary;

    /**
     * Constrói um novo objeto Employee.
     *
     * @param name   O nome do funcionário.
     * @param salary O salário do funcionário.
     */
    public Employee(String name, Double salary) {
        this.name = name;
        this.salary = salary;
    }

    /**
     * Obtém o nome do funcionário.
     *
     * @return O nome do funcionário.
     */
    public String getName() {
        return name;
    }

    /**
     * Define o nome do funcionário.
     *
     * @param name O novo nome do funcionário.
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Obtém o salário do funcionário.
     *
     * @return O salário do funcionário.
     */
    public Double getSalary() {
        return salary;
    }

    /**
     * Define o salário do funcionário.
     *
     * @param salary O novo salário do funcionário.
     */
    public void setSalary(Double salary) {
        this.salary = salary;
    }

    /**
     * Compara este funcionário com outro para ordenação com base no salário em
     * ordem crescente.
     * <p>
     * Retorna um inteiro negativo, zero ou um inteiro positivo se o salário deste
     * funcionário
     * for menor, igual ou maior que o salário do outro funcionário.
     *
     * @param other O funcionário a ser comparado.
     * @return um valor negativo se o salário for menor, zero se for igual, ou um
     *         valor positivo se for maior.
     */
    @Override
    public int compareTo(Employee other) {
        return salary.compareTo(other.getSalary());
    }

}

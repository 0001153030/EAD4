package POO;

public class Main {
    public static void main(String[] args) {
        Student student1 = new Student("Maria", 20, "Sistemas de Informação");

        System.out.println(">>> Matriculando aluno...");
        student1.enroll();

        System.out.println("\n>>> Verificando maioridade...");
        student1.checkAdulthood();

        System.out.println("\n>>> Cadastrando notas...");
        student1.registerScores(8.5, 7.0);

        student1.displayInfo();

        System.out.println(">>> Calculando média...");
        double average = student1.calculateAverage();
        System.out.printf("Média do aluno: %.2f\n", average);

        System.out.println("\n>>> Verificando aprovação...");
        student1.checkApproval();

        System.out.println("\n>>> Cancelando matrícula...");
        student1.cancelEnrollment();

        student1.displayInfo();

        System.out.println(">>> Tentando cancelar novamente...");
        student1.cancelEnrollment();

        System.out.println("\n\n========== TESTANDO OUTRO ALUNO ==========\n");
        Student student2 = new Student("João", 16, "Técnico em Informática");
        student2.enroll();
        student2.checkAdulthood();
        student2.checkApproval();
        student2.displayInfo();
    }
}
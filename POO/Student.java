package POO;

public class Student {
    private String name;
    private String course;
    private int age;
    private boolean isMember;
    private double score1;
    private double score2;

    public Student(String name, int age, String course) {
        this.name = name;
        this.age = age;
        this.course = course;
        this.isMember = false;
        this.score1 = 0.0;
        this.score2 = 0.0;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getCourse() {
        return course;
    }

    public void setCourse(String course) {
        this.course = course;
    }

    public boolean getIsMember() {
        return isMember;
    }

    public void setIsMember(boolean isMember) {
        this.isMember = isMember;
    }

    public double getScore11() {
        return score1;
    }

    public void setScore1(double score1) {
        this.score1 = score1;
    }

    public double getNota2() {
        return score2;
    }

    public void setScore2(double score2) {
        this.score2 = score2;
    }

    public void enroll() {
        if (!isMember) {
            isMember = true;
            System.out.println("Aluno matriculado com sucesso!");
        } else {
            System.out.println("Aluno já está matriculado.");
        }
    }

    public void cancelEnrollment() {
        if (isMember) {
            isMember = false;
            System.out.println("Matrícula cancelada.");
        } else {
            System.out.println("Aluno já está com matrícula inativa.");
        }
    }

    public void checkAdulthood() {
        if (age >= 18) {
            System.out.println("Aluno é maior de idade e pode participar de cursos noturnos.");
        } else {
            System.out.println("Aluno é menor de idade.");
        }
    }

    public void registerScores(double s1, double s2) {
        this.score1 = s1;
        this.score2 = s2;
        System.out.println("Notas cadastradas com sucesso!");
    }

    public double calculateAverage() {
        if (score1 == 0.0 && score2 == 0.0) {
            System.out.println("Notas ainda não cadastradas.");
            return 0.0;
        }
        return (score1 + score2) / 2;
    }

    public void checkApproval() {
        if (score1 == 0.0 && score2 == 0.0) {
            System.out.println("Notas não cadastradas.");
        } else {
            double average = calculateAverage();
            if (average >= 7.0) {
                System.out.println("Aprovado");
            } else {
                System.out.println("Reprovado");
            }
        }
    }

    public void displayInfo() {
        System.out.println("\n===== INFORMAÇÕES DO ALUNO =====");
        System.out.println("Nome: " + name);
        System.out.println("Idade: " + age + " anos");
        System.out.println("Curso: " + course);
        System.out.println("Status da matrícula: " + (isMember ? "Ativo" : "Inativo"));

        if (score1 != 0.0 || score2 != 0.0) {
            System.out.println("Nota 1: " + score1);
            System.out.println("Nota 2: " + score2);
            System.out.printf("Média: %.2f\n", calculateAverage());
        } else {
            System.out.println("Notas: Ainda não cadastradas");
        }
        System.out.println("================================\n");
    }
}
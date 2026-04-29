import static java.lang.IO.*;

void main() {
    float soma_notas = 0;

    int num_alunos = 1;
    while(num_alunos <= 4 ) {
        IO.print("Digite o nome do " + num_alunos + "° aluno:");
        String nome = readln();

        soma_notas = 0;
        int notas = 1;
        while (notas <= 4) {
            float media = 0;
            IO.println("Digite a " + notas + "° nota: ");
            float nota_bimestral = Float.parseFloat(readln());
            soma_notas = soma_notas + nota_bimestral;
            notas = notas + 1;
        }
        float media = soma_notas / 4;
        num_alunos = num_alunos + 1;


        if(media >= 7) {
            IO.println("Média = " + media + ", Situação = Aprovado\n");
        } else if(media < 5){
            IO.println("Média = " + media + ", Situação = Reprovado\n");
        }else {
            IO.println("Média = " + media + ", Situação = Reprovado\n");
        }

    }
    
}
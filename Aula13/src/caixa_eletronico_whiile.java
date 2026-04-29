import static java.lang.IO.*;

void main() {

    String senha = "1234";
    String msg = ""; //string nula

    int tentativas = 1; // valor inicial do loop
    while(tentativas <= 3 ) { //valor final do loop

        IO.print("Digite uma senha: ");
        String senha_fornecida = readln();

        if (senha_fornecida.equals(senha)){
            msg = "liberado";
            break;
        } else {
            msg = "negado";
        }

        tentativas = tentativas + 1; // passo - incremento
    }
    IO.println("Acesso: " + msg);
    IO.print("Fim do programa!");

    
}
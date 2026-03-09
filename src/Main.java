//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
User user = User.getInstance(18,"mario ");
        user.stampa();
        cambioParametri("marco",20);
        user.stampa();

    }
    public static void cambioParametri(String nome,int eta){
        User user = User.getInstance();
        user.setNome(nome);
        user.setEta(eta);
    }
}
public class User {
    private String nome;
   private  int eta;
   private static User instance;


    public User(int eta, String nome) {
        this.eta = eta;
        this.nome = nome;
    }

    public static User getInstance(int eta , String nome){
        if(instance == null ){
           instance = new User(eta,nome);
        }
        return  instance;
    }
    public static User getInstance(){

        return  instance;
    }


    public String getNome() {
        return nome;
    }

    public int getEta() {
        return eta;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setEta(int eta) {
        this.eta = eta;
    }
    public void stampa(){
        System.out.println(nome);
        System.out.println(eta);
    }

    @Override
    public String toString() {
        return "User{" +
                "nome='" + nome + '\'' +
                ", eta=" + eta +
                '}';
    }
}

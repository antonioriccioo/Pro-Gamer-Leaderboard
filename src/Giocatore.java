public class Giocatore implements Comparable<Giocatore> {
    private String nickname;
    private int puntiEsperienza;
    private int partiteVinte;
    private int livello;

    public Giocatore(String nickname, int puntiEsperienza, int partiteVinte, int livello) {
        this.nickname = nickname;
        this.puntiEsperienza = puntiEsperienza;
        this.partiteVinte = partiteVinte;
        this.livello = livello;
    }

    public String getNickname() {
        return nickname;
    }

    public int getPuntiEsperienza() {
        return puntiEsperienza;
    }

    public int getPartiteVinte() {
        return partiteVinte;
    }

    public int getLivello() {
        return livello;
    }

    @Override
    public int compareTo(Giocatore o) {
        return this.nickname.compareTo(o.nickname);
    }
}

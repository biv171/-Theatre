public class Opera extends MusicalShow {
    public Integer choirSize;

    public Opera (String title, Integer duration, Director director, Person musicAuthor, String librettoText, Integer choirSize) {
        super(title, duration, director, musicAuthor, librettoText);
        this.choirSize = choirSize;
    }
}

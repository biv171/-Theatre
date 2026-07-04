public class MusicalShow extends Show {
    public Person musicAuthor;
    public String librettoText;

    public MusicalShow (String title, Integer duration, Director director, Person musicAuthor, String librettoText) {
        super(title, duration, director);
        this.musicAuthor = musicAuthor;
        this.librettoText = librettoText;
    }

    public void writeLibretoText() {
        System.out.println(librettoText);
    }
}

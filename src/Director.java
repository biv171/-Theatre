public class Director extends Person {

    private Integer numberOfShows;

    public Director (String surname, String name, Integer height, Integer numberOfShows) {
        super(surname, name, height);
        this.numberOfShows = numberOfShows;
    }

    public  void writeFioDirector () {
        //переопределить Tostring
        System.out.println(super.surname + " " + super.name);
    }

}

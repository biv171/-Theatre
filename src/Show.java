import java.util.ArrayList;

public class Show {
    public String title;
    public Integer duration;
    public Director director;
    ArrayList<Actor> listOfActors = new ArrayList<>();

    public Show(String title, Integer duration, Director director) {
        this.title = title;
        this.duration = duration;
        this.director = director;
    }

    public void writeListOfActors() {
        //Переопределить ToString для вывода
        for(Actor actor : listOfActors) {
           System.out.println(actor);
        }
    }

    public void addActor (Actor newActor) {
        //Актёры считаются одинаковыми, если у них совпадают имя, фамилия и рост. реализовать метод equals и hashcode
        for (Actor actor : listOfActors) {
            if (newActor.equals(actor)) {
                System.out.println("Такой актер есть!");
                return;
            }
        }
        listOfActors.add(newActor);
    }

    public void changeActor(Actor newActor, String surname) {
        //Проверка фамилии
        for(Actor actor : listOfActors) {
            if (actor.surname.equals(surname)) {
                //удаляем актера
                listOfActors.remove(actor);
                listOfActors.add(newActor);
                return;
            }
        }
        System.out.println("Актера под Фамилией: " + surname + " нет в этом спектакле!!!");
    }

}

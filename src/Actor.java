import java.util.Objects;

public class Actor extends Person {

    public Actor (String surname, String name, Integer height) {
        super(surname, name, height);
    }


    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Actor newActor = (Actor)obj;
        return Objects.equals(this.surname, newActor.surname) &&
               Objects.equals(name, newActor.name) &&
                (height == newActor.height);
    }

    @Override
    public int hashCode() {
        int hash = 17;
        if (surname != null) {
            // вычисляем хеш первого поля и добавляем к нему начальное значение
            hash = hash + surname.hashCode();
        }
        hash = hash * 31; // умножаем промежуточный результат на простое число

        if (name != null) {
            // вычисляем хеш второго поля и добавляем его к общему результату
            hash = hash + name.hashCode();
        }

        if (height != null) {
            // вычисляем хеш второго поля и добавляем его к общему результату
            hash = hash + height.hashCode();
        }

        return hash; // возвращаем итоговый хеш
    }

    @Override
    public String toString() {
        return "Актер: " + surname + " " + name + ", Рост: " + height;
    }

}

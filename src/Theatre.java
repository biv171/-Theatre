import java.util.Scanner;

public class Theatre {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // создаем 3х актеров
        Actor firstActor = new Actor("Ivanov", "Igor", 170);
        Actor secondActor = new Actor("Sergeev", "Ivan", 180);
        Actor thirdActor = new Actor("Petrov", "Ilya", 160);
        // Создаем 2х режиссеров:
        Director firstDirector = new Director("Краснов", "Кирилл", 175, 4);
        Director secondDirector = new Director("Данилов", "Дмитрий", 165, 3);
        // Создаем автора музыки:
        Person musicAuthor = new Person("Дилан", "Боб", 175);
        // Создаем хореографа:
        Person choreographer = new Person("Харьков", "Даниил", 175);

        // Создаем обычный спектакль:
        Show simpleShow = new Show("Спектакль Ночь во дворце", 140, firstDirector);
        // Создаем оперный спектакль
        Opera newOpera = new Opera("Лебединое озеро", 240, secondDirector,
                musicAuthor, "Опера: Место действия: гостиная в доме графини Томской." +
                "Действие первое.Лиза.", 17);
        // Создаем балет
        Ballet newBallet = new Ballet("Название оперы", 240, secondDirector,
                musicAuthor, "Балет: Место действия: ул. Тверская 99, Действие первое.Преступление." +
                "Кто убил?", choreographer);

        //Распределить актеров по спектаклям
        simpleShow.addActor(firstActor);
        simpleShow.addActor(thirdActor);
        newOpera.addActor(secondActor);
        newBallet.addActor(thirdActor);
        newBallet.addActor(secondActor);

        while (true) {
            System.out.println("\nЧто вы хотите сделать?");
            System.out.println("1 - Вывести список актеров");
            System.out.println("2 - Замена на актера Sergeev в обычном Спектакле");
            System.out.println("3 - Вывести либрето Оперы и Балета");
            System.out.println("0 — Выход");

            int command = scanner.nextInt();

            switch (command) {
                case 1:
                    //Выводим на экран список актёров
                    System.out.println("\nСписок актеров Обычного спектакля:");
                    simpleShow.writeListOfActors();
                    System.out.println("\nСписок актеров Оперы:");
                    newOpera.writeListOfActors();
                    System.out.println("\nСписок актеров Балета:");
                    newBallet.writeListOfActors();
                    break;
                case 2:
                    //Замена существующего актера
                    System.out.println("Введите фамилию для замены: ");
                    String lastname = scanner.next();
                    simpleShow.changeActor(secondActor, lastname);
                    simpleShow.writeListOfActors();
                    break;
                case 3:
                    //Вывод текста либрето:
                    System.out.println("\nВыводим текст либрето по Опере и Балету:");
                    newBallet.writeLibretoText();
                    newOpera.writeLibretoText();
                    break;
                default:
                    System.out.println("Извините, такой команды пока нет.");
                    break;
            }
        }
    }
}

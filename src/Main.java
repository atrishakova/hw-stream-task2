import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Main {
    public static void main(String[] args) {
        List<String> names = Arrays.asList("Jack", "Connor", "Harry", "George", "Samuel", "John");
        List<String> families = Arrays.asList("Evans", "Young", "Harris", "Wilson", "Davies", "Adamson", "Brown");

        Collection<Person> persons = new ArrayList<>();

        for (int i = 0; i < 10_000_000; i++) {
            persons.add(new Person(names.get(new Random().nextInt(names.size())), families.get(new Random().nextInt(families.size())), new Random().nextInt(100), Sex.values()[new Random().nextInt(Sex.values().length)], Education.values()[new Random().nextInt(Education.values().length)]));
        }

        Stream<Person> stream_1 = persons.stream();
        System.out.printf("1. Кол-во несовершеннолетних (т.е. людей младше 18 лет).: %d", stream_1.filter(x -> x.getAge() < 18).count());
        System.out.println();

        Stream<Person> stream_2 = persons.stream();
        List<String> familiesList = stream_2.filter(x -> x.getSex().equals(Sex.MAN))
                .filter(x -> {
                    int age = x.getAge();

                    return age >= 18 && age <= 27;
                })
                .map(Person::getFamily)
                .collect(Collectors.toList());
        System.out.println("2. Cписок фамилий призывников (т.е. мужчин от 18 и до 27 лет): " + familiesList);


        Stream<Person> stream_3 = persons.stream();
        List<Person> personsList = stream_3.filter(x -> x.getEducation().equals(Education.HIGHER))
                .filter(x -> {
                    int age = x.getAge();
                    Sex sex = x.getSex();

                    if (sex == Sex.WOMAN) {
                        return age >= 18 && age <= 60;
                    }

                    return age >= 18 && age <= 65;
                })
                .sorted(Comparator.comparing(Person::getFamily))
                .collect(Collectors.toList());
        System.out.println("3. Cписок фотсортированный по фамилии список потенциально работоспособных людей с высшим образованием в выборке (т.е. людей с высшим образованием от 18 до 60 лет для женщин и до 65 лет для мужчин): " + personsList);
    }
}

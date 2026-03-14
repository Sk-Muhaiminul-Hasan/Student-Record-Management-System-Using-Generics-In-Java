package org.example;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        DataStore<Student> studentDataStore = new DataStore<>();

        studentDataStore.add(new Student("230042113", "Muhaiminul", 3.9, "Male"));
        studentDataStore.add(new Student("230042163", "Aneta", 3.7, "Female"));
        studentDataStore.add(new Student("230042170", "Rahman", 3.5, "Male"));
        studentDataStore.add(new Student("230042171", "Alyasa", 2.9, "Female"));

        List<Student> studentList = studentDataStore.getAll();

        //Task 2
        Comparator <Student> gpaComparator = (s1, s2) -> Double.compare(s1.getGpa(), s2.getGpa());

        System.out.println("Sorting by GPA (Ascending):");
        studentList.sort(gpaComparator);
        studentList.forEach(System.out::println);

        //Task 3
        String targetName = "Alyasa";
        Student found = studentList.stream()
                .filter(s -> s.getName().equalsIgnoreCase(targetName))
                .findFirst()
                .orElse(null);

        System.out.print("\nSearch result for '" + targetName + "': ");
        if(found != null)
        System.out.println(found);
        else
        System.out.println("No such student found");

        //Task 4
        Map<String, List<Student>> genderMap = studentList.stream()
                .collect(Collectors.groupingBy(Student::getGender));

        System.out.println("\nGrouping by Gender:");
        genderMap.forEach((gender, list) -> {
            System.out.println(gender + " Students: " + list);
        });
    }
}


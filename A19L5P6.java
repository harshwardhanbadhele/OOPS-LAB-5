class A19L5P6 {
    public String average(int mark1, int mark2, int mark3) {
        double avg = (mark1 + mark2 + mark3) / 3.0;
        return (avg > 50) ? "Passed" : "Failed";
    }

    public String inputName(String name) {
        return name;
    }
}

public class MainStudent {
    public static void main(String[] args) {
        Student s = new Student();
        System.out.println(s.average(60, 70, 80));
        System.out.println(s.average(40, 50, 30));
        System.out.println(s.inputName("John"));
    }
}
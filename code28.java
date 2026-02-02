class Teacher {
    String name;

    void teach() {
        System.out.println("Teacher is teaching");
    }
}

class MathTeacher extends Teacher {
    void solveEquation() {
        System.out.println("Solving math equations");
    }
}

class ScienceTeacher extends Teacher {
    void conductExperiment() {
        System.out.println("Conducting science experiment");
    }
}
class code28
{

    public static void main(String[] args) {
        MathTeacher mt = new MathTeacher();
        mt.teach();
        mt.solveEquation();

        ScienceTeacher st = new ScienceTeacher();
        st.teach();
        st.conductExperiment();
    }
}

public class TeacherMember extends Member {

    public TeacherMember(String name) {
        super(name);
    }
    @Override
    public String getName() {
        return super.getName() + " (Teacher)";
    }
}

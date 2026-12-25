public class _19_ComparableEmployee implements Comparable<_19_ComparableEmployee>{
    int id;
    String name;
    int age;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public _19_ComparableEmployee(int id, String name, int age) {
        this.id = id;
        this.name = name;
        this.age = age;
    }

//if i want for descending then return -2 when e1>e2 and 1 when e1<e2
    @Override
    public int compareTo(_19_ComparableEmployee o) {
        _19_ComparableEmployee emp =(_19_ComparableEmployee) o;
        if(this.getId()> emp.getId()){
            return 1;
        }else if(this.getId()< emp.getId()){
            return -1;
        }
        return 0;
    }
}

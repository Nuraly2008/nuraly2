
package NuralyNew;
public class Person {
    private int id;
    private String fullname;

    public Person(int id, String fullname) {
        this.id = id;
        this.fullname = fullname;
    }

    public int getId() {
        return id;
    }

    public String getFullname() {
        return fullname;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setFullname(String fullname) {
        this.fullname = fullname;
    }


    @Override
    public String toString() {
        return " {id=" + id + ", name='" + fullname + "'}";
    }

    @Override
    public int hashCode() {
        return Integer.hashCode(id);
    }
}


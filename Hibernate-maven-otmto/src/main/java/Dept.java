import java.util.List;
import java.util.Objects;

public class Dept {

    private int deptno;
    private String deptname;
    private String loc;
    private List<Emp> empList;

    // Mandatory no-arg constructor for Hibernate
    public Dept() {
        super();
    }

    // Parameterized constructor
    public Dept(int deptno, String deptname, String loc, List<Emp> empList) {
        super();
        this.deptno = deptno;
        this.deptname = deptname;
        this.loc = loc;
        this.empList = empList;
    }

    // Getters and Setters
    public int getDeptno() {
        return deptno;
    }

    public void setDeptno(int deptno) {
        this.deptno = deptno;
    }

    public String getDeptname() {
        return deptname;
    }

    public void setDeptname(String deptname) {
        this.deptname = deptname;
    }

    public String getLoc() {
        return loc;
    }

    public void setLoc(String loc) {
        this.loc = loc;
    }

    public List<Emp> getEmpList() {
        return empList;
    }

    public void setEmpList(List<Emp> empList) {
        this.empList = empList;
    }

    // hashCode and equals (important for Hibernate collections)
    @Override
    public int hashCode() {
        return Objects.hash(deptno, deptname, loc);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        if (obj == null)
            return false;
        if (getClass() != obj.getClass())
            return false;
        Dept other = (Dept) obj;
        return deptno == other.deptno
                && Objects.equals(deptname, other.deptname)
                && Objects.equals(loc, other.loc);
    }

    // toString (avoid empList to prevent infinite loop)
    @Override
    public String toString() {
        return "Dept [deptno=" + deptno + ", deptname=" + deptname + ", loc=" + loc + "]";
    }
}

package week4;

class Student{
    int sid;
    String sname;

    public int getSid() {
        return sid;
    }

    public void setSid(int sid) {
        if (sid>0) {
            this.sid = sid;
        }
    }

    public String getSname() {
        return sname;
    }

    public void setSname(String sname) {
        this.sname = sname;
    }
}

public class encapsulation {
    public static void main(String[] args) {

        Student obj = new Student();
        obj.sname = "sameera";
        obj.sid = -1101;

    }
}

/*
encapsulation

Binding data &methods together in to single entity
(to protect data through methods)

keep variables private,
access variables through methods(which are public)
 */

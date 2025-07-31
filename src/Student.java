public class Student {
    private String name;
    private int id;
    private String program;
    private int batch;
    private String password;
    private double cgpa;

    Student(int id,String name,String program,String password,int batch,double cgpa,boolean v)
    {
        if(v) {
            if (id > 0) {
                this.id = id;
            } else {
                System.out.println("Invalid id");
            }

            if (name.length() >= 3) {
                boolean t = true;
                for (int i = 0; i < name.length(); i++) {
                    if (name.charAt(i) == '@' || name.charAt(i) == '!' || name.charAt(i) == '#' || name.charAt(i) == '$' || name.charAt(i) == '%' || name.charAt(i) == '^' || name.charAt(i) == '&' || name.charAt(i) == '*' || name.charAt(i) == '(' || name.charAt(i) == ')' || name.charAt(i) == '{' || name.charAt(i) == '}' || name.charAt(i) == '[' || name.charAt(i) == ']' || name.charAt(i) == '0' || name.charAt(i) == '1' || name.charAt(i) == '2' || name.charAt(i) == '3' || name.charAt(i) == '4' || name.charAt(i) == '5' || name.charAt(i) == '6' || name.charAt(i) == '7' || name.charAt(i) == '8' || name.charAt(i) == '9' || name.charAt(i) == '+' || name.charAt(i) == '_' || name.charAt(i) == '-' || name.charAt(i) == '/' || name.charAt(i) == '=') {
                        t = false;
                        break;
                    }
                }
                if (t) {
                    this.name = name;
                } else {
                    System.out.println("Invalid name");
                }
            } else {
                System.out.println("Invalid name");
            }

            this.program = program;

            if (password.length() >= 8) {
                this.password = password;
            } else {
                System.out.println("Password minimum 8 character or more");
            }

            if (batch > 0) {
                this.batch = batch;
            } else {
                System.out.println("Invalid batch");
            }

            if (cgpa > 0 && cgpa <= 4) {
                this.cgpa = cgpa;
            } else {
                System.out.println("Invalid Cgpa");
            }
        }
        else
        {
           this.id = id;
           this.name = name;
           this.batch = batch;
           this.password = password;
           this.program = program;
           this.cgpa = cgpa;

        }
    }

    int getId()
    {
        return id;
    }

    String toFIleString()
    {
        return id+","+name+","+program+","+password+","+batch+","+cgpa+"\n";
    }

    void displayInto()
    {
        System.out.println("=========Student Information==========");
        System.out.println("Id :" + id);
        System.out.println("Name :" + name);
        System.out.println("Program :" + program);
        System.out.println("Batch :" + batch);
        System.out.println("Cgpa :" + cgpa);
    }
}

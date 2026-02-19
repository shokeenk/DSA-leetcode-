package Arrays;

public class PlusReturn {

    String Name;
    int Age;

    PlusReturn(String Name, int Age) {
        this.Name = Name;
        this.Age = Age;
    }


    public static void main(String[] args) {

        boolean found = false;

        PlusReturn[] arr =
                {new PlusReturn("Kunal", 24),
                        new PlusReturn("Shivani", 25),
                        new PlusReturn("Tajish", 18),
                        new PlusReturn("Suman", 19),
                        new PlusReturn("Rajesh", 15)
                };

        for (PlusReturn p : arr) {
            if (p.Age >= 18) {
                System.out.println(p.Name);
                found = true;
            }

            if(!found) {
                System.out.println("No 18 Plus entry");
            }
        }

    }
}


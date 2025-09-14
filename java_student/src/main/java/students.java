public class students {

    String name;
   int id;
            float grade1;
                   float  grade2;
                  float grade3;


public float getaverage(){

    float sum=(grade1+grade2+grade3)/3;
  return sum;
    }

    public boolean ispassed() {

        if (getaverage() >= 50) {
            return true;
        } else {
            return false;

        }
    }

    public void dispaly_info() {

            System.out.println("Student name: " + name);
            System.out.println("id: " + id);
            System.out.println("grades: " + grade1 + grade2 + grade3);
            System.out.println("average: " + getaverage());


            if (ispassed()) {
                System.out.println("Result       : Passed");
            } else {
                System.out.println("Result       : Failed");

            }
        }











}

package mean_grade;

//Function overloading by changing number of parameters
public class ZU 
{
    void MEAN_GRADE(int OOP2,int OOSDM,int DBMS)
    { 
        int sum=OOP2+OOSDM+DBMS;
        double avg=sum/3;
        System.out.printf("Average of 3 units=%.2f\n",avg);
    }
    void MEAN_GRADE(int OOP2,int OOSDM)
    { 
        int sum=OOP2+OOSDM;
        double avg=sum/2;
        System.out.printf("Average of 2 units=%.2f\n",avg);
    }

    public static void main(String[] args) 
    {
    ZU student = new ZU();
    student.MEAN_GRADE(55,69,81);
    student.MEAN_GRADE(64,72);
    }
    
}
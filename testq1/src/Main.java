import java.io.PrintStream;

public class Main {
    public static void main(String[] args) {

        String[] months = {"JHB", "DBN", "CTN", "PE"};
        String[][] speedingFinesStatistics = {{"128km,135km,139km"}, {"155km,129km,175km"}, {"129km,130km,185km"}, {"195km,155km,221km"}};


        System.out.println("**************************************************************************");
        System.out.println("SPEEDING FINES REPORT");
        System.out.println("*****************************************************************************");

        System.out.printf("\t\t\t\t\t\t\t\t\t\n" + "         " +"  JAN           FEB        MAR");

        for(int i =0;i < months.length;i++) {
            System.out.printf("\t\t\n\n" + speedingFinesStatistics[i][0], speedingFinesStatistics[i][0], speedingFinesStatistics[i][0]);
        }
        for(int i =0;i<months.length;i++){
            for(int s=0;s<speedingFinesStatistics.length[months];s++);

        }

        System.out.println();
        System.out.println("********************************************************************");
        System.out.println("Speeding fines statistics");
        System.out.println("**************************************************************************");

        int sum=0;
        sum+=

    }
}
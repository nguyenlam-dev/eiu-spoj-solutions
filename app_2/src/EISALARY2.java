
import java.util.Scanner;

class EISALARY2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        short employeeQuantity = sc.nextShort();

        double[] personWages = new double[employeeQuantity];

        double salaryOffice = 0.0;
        double salaryOvertime = 0.0;
        double sumOfficeHour = 0.0;
        double sumHourOvertime = 0.0;

        for (int order = 0; order < employeeQuantity; order++) {
            double[] workingHours = new double[5];

            for (int enterHours = 0; enterHours < workingHours.length; enterHours++) {
                workingHours[enterHours] = sc.nextDouble();
            }

            double hourlyWages = sc.nextDouble();

            for (int importWages = 0; importWages < workingHours.length; importWages++) {
                if (workingHours[importWages] <= 8) {
                    personWages[order] += workingHours[importWages] * hourlyWages;
                } else {
                    personWages[order] += (8 + ((workingHours[importWages] - 8) * 1.5)) * hourlyWages;
                }
            }

            for (int day = 0; day < workingHours.length; day++) {
                if (workingHours[day] <= 8) {
                    sumOfficeHour += workingHours[day];
                    salaryOffice += workingHours[day] * hourlyWages;
                } else {
                    sumOfficeHour += 8;
                    salaryOffice += 8 * hourlyWages;
                    sumHourOvertime += workingHours[day] - 8;
                    salaryOvertime += ((workingHours[day] - 8) * 1.5) * hourlyWages;
                }
            }

        }

        for (int exportWages = 0; exportWages < personWages.length; exportWages++) {
            System.out.println(Math.round(personWages[exportWages] * 100.0) / 100.0);
        }

        double avgSalaryOffice = Math.round((salaryOffice / sumOfficeHour) * 100.0) / 100.0;
        double avgSalaryOvertime;

        System.out.println(avgSalaryOffice);

        if (sumHourOvertime == 0) {
            avgSalaryOvertime = 0.0;
        } else {
            avgSalaryOvertime = Math.round((salaryOvertime / sumHourOvertime) * 100.0) / 100.0;
        }

        System.out.println(avgSalaryOvertime);

        sc.close();
    }
}

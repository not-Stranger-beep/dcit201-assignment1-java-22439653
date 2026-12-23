public class PayrollTest {
    public static void main(String[] args) {
        Employee[] staff = new Employee[4];
        staff[0] = new Employee("Ama Mensah", "S001", 4000);
        staff[1] = new HourlyEmployee("Kofi Boateng", "H002", 20, 170);
        staff[2] = new CommissionEmployee("Esi Owusu", "C003", 2000, 10000, 0.05);
        staff[3] = new Intern("Yaw Asante", "I004");

        for (int i = 0; i < staff.length; i++) {
            System.out.println(staff[i]);
        }

        System.out.println("Total payroll: GHS " + String.format("%.2f", Payroll.totalPayroll(staff)));
        System.out.println("Bonus (10%): GHS " + String.format("%.2f", Payroll.calculateBonus(staff[0])));
        System.out.println("Bonus (15%): GHS " + String.format("%.2f", Payroll.calculateBonus(staff[0], 15)));

        for (int i = 0; i < staff.length; i++) {
            System.out.println(Payroll.describe(staff[i]));
        }
    }
}
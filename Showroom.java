import java.util.Scanner;

public class Showroom implements Utility {
    String showroom_name;
    String showroom_address;
    int total_employee;
    int total_cars_in_stock;
    String manager_name;

    @Override
    public void get_details(){
        System.out.println("Showroom Name: " + showroom_name);
        System.out.println("Showroom Address: " + showroom_address);
        System.out.println("Manager Name: " + manager_name);
        System.out.println("Total Employee: " + total_employee);
        System.out.println("Total Cars in Stock: " + total_cars_in_stock);
    }
    @Override
    public void set_details(){
        Scanner sc = new Scanner(System.in);
        System.out.println("======== *** Enter Showroom Details *** ======");
        System.out.println();
        System.out.print("SHOWROOM NAME: ");
        showroom_name = sc.nextLine();
        System.out.print("SHOWROOM ADDRESS: ");
        showroom_address = sc.nextLine();
        System.out.print("MANAGER NAME: ");
        manager_name = sc.nextLine();
        System.out.print("TOTAL NO OF EMPLOYEE: ");
        total_employee = sc.nextInt();
        System.out.print("TOTAL CARS IN STOCK: ");
        total_cars_in_stock = sc.nextInt();;
    }
}

import java.util.*;

class Parcel {
    String parcelId, status;

    Parcel(String parcelId) {
        this.parcelId = parcelId;
        status = "Dispatched";
    }

    void updateStatus(String status) {
        this.status = status;
    }

    void viewStatus() {
        System.out.println("+---------------------------+");
        System.out.println("Parcel ID : " + parcelId);
        System.out.println("Status : " + status);
        System.out.println("+---------------------------+");
    }
}

public class Courier {
    public static void main(String[] args) {
        Scanner a = new Scanner(System.in);

        System.out.println("==========================================");
        System.out.println("   COURIER DELIVERY TRACKING SYSTEM");
        System.out.println("   Developed in Java by Neeraj");
        System.out.println("==========================================");

        ArrayList<Parcel> parcels = new ArrayList<>();

        while (true) {

            System.out.println("\n---------- MAIN MENU ----------");
            System.out.println("1. Add New Parcel");
            System.out.println("2. Update Parcel Status");
            System.out.println("3. Track Parcel by ID");
            System.out.println("4. View All Parcels");
            System.out.println("5. Delete Parcel");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");

            int choice = a.nextInt();
            System.out.println();

            switch (choice) {

                case 1: {
                    System.out.print("Enter New Parcel ID: ");
                    String prcl = a.next();
                    Parcel p = new Parcel(prcl);
                    parcels.add(p);
                    System.out.println("Parcel [" + prcl + "] added successfully\n");
                    break;
                }

                case 2: {
                    System.out.print("Enter Parcel ID: ");
                    String prcl = a.next();
                    boolean found = false;

                    for (int i = 0; i < parcels.size(); i++) {
                        if (parcels.get(i).parcelId.equals(prcl)) {
                            found = true;

                            System.out.println("Select new status:");
                            System.out.println("1. Dispatched");
                            System.out.println("2. In Transit");
                            System.out.println("3. Out for Delivery");
                            System.out.println("4. Delivered");
                            System.out.print("Enter your choice: ");

                            int stts = a.nextInt();

                            String newStatus = "";
                            switch (stts) {
                                case 1: newStatus = "Dispatched"; break;
                                case 2: newStatus = "In Transit"; break;
                                case 3: newStatus = "Out for Delivery"; break;
                                case 4: newStatus = "Delivered"; break;
                                default: System.out.println("Invalid choice\n");
                            }

                            if (!newStatus.equals("")) {
                                parcels.get(i).updateStatus(newStatus);
                                System.out.println("Status updated to " + newStatus + "\n");
                            }
                            break;
                        }
                    }

                    if (!found) System.out.println("Parcel ID not found\n");
                    break;
                }

                case 3: {
                    System.out.print("Enter Parcel ID: ");
                    String prcl = a.next();
                    boolean found = false;

                    for (int i = 0; i < parcels.size(); i++) {
                        if (parcels.get(i).parcelId.equals(prcl)) {
                            found = true;
                            parcels.get(i).viewStatus();
                            System.out.println();
                            break;
                        }
                    }

                    if (!found) System.out.println("Parcel ID not found\n");
                    break;
                }

                case 4: {
                    if (parcels.size() == 0) {
                        System.out.println("No parcels available\n");
                    } else {
                        System.out.println("Total Parcels: " + parcels.size() + "\n");
                        for (int i = 0; i < parcels.size(); i++) {
                            parcels.get(i).viewStatus();
                            System.out.println();
                        }
                    }
                    break;
                }

                case 5: {
                    System.out.print("Enter Parcel ID to delete: ");
                    String prcl = a.next();
                    boolean removed = false;

                    for (int i = 0; i < parcels.size(); i++) {
                        if (parcels.get(i).parcelId.equals(prcl)) {
                            parcels.remove(i);
                            removed = true;
                            System.out.println("Parcel deleted successfully\n");
                            break;
                        }
                    }

                    if (!removed) System.out.println("Parcel ID not found\n");
                    break;
                }

                case 6: {
                    System.out.println("Thank you for using the system");
                    System.out.println("Exiting...");
                    return;
                }

                default: {
                    System.out.println("Invalid choice\n");
                }
            }
        }
    }
}
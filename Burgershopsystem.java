import java.util.*;
class Burgershopsystem{
	//-----------------Arrays--------------//
	public static String[] orderIDArray = {"B0000","B0001","B0002","B0003","B0004"};
	public static String[] customerIDArray = {"0705614020","0716489471","0712102140","0705614020","0717777777"};
	public static String[] customerNameArray = {"pathum","kamal","wimal","pathum","kamal"};
	public static int[] burgerQuantity = {3,2,6,5,3};
	public static int[] orderStatus = {1,2,1,1,0};
	public static double[] totalBill = {1500.0,1000.0,3000.0,2500.0,1500.0};

	//---------------Order Status------------//
	public static final int PREPARING = 0;
	public static final int DELIVERED = 1;
	public static final int CANCEL = 2;

	//--------Burger price-------//
	public static final double BURGERPRICE = 500.0;
	
	//-------[1] Place Order Section-------//
	public static void placeOrder(){
		Scanner input = new Scanner(System.in);
		
		System.out.println("-------------------------------------------------------------------------");
		System.out.printf("|%-30sPLACE ORDER%30s|\n","","");
		System.out.println("-------------------------------------------------------------------------\n\n");
		
		String orderID = genarateOrderId();
		System.out.println("ORDER ID - "+orderID);
		System.out.println("================\n\n");
	
		System.out.print("Enter Customer ID (Phone no.): ");
		String customerID = input.next();
		
		while(customerID.charAt(0) != '0' || customerID.length() != 10){
			System.out.print("Enter Customer ID (Phone no.): ");
			customerID = input.next();
		}
		String customerName = "";
		
		for(int i = 0; i < customerIDArray.length-1; i++){
			if(customerIDArray[i].equals(customerID)){
				customerName = customerNameArray[i];
				System.out.println("Customer Name : "+customerName);
				break;
			}else{
				System.out.print("Customer Name : ");
				customerName = input.next();
				break;
			}
		}
		System.out.print("Enter Burger Quantity - ");
		int quantity = input.nextInt();
		
		while(quantity == 0){
			System.out.println("\n\tInvalid Burger Quantity...Please Re-Enter...\n");
			System.out.print("Enter Burger Quantity - ");
			quantity = input.nextInt();
		}
		
		double totalValue = BURGERPRICE * quantity;
		System.out.println("Total value - "+totalValue);
		
		confirmingOrder(orderID,customerID,customerName,quantity, totalValue);
		askPlaceAnotherOrder();
	}
	//--------[2] Search Best Customer section---------//
	public static void searchBestCustomer(){
		int count = 0;
		double totalPrice = 0.0;
		for(int i = 0; i < customerIDArray.length; i++){
			if(orderStatus[i] == 1){
				count++;
			}
		}
		
		String[] stempCustomerID = new String[count];
		String[] stempCustomerName = new String[count];
		double[] stempTotalPrice = new double[count];
		
		for(int i = 0; i < customerIDArray.length; i++){
			if(orderStatus[i] == 1){
				stempCustomerID[i] = customerIDArray[i];
				stempCustomerName[i] = customerNameArray[i];
				stempTotalPrice[i] = totalBill[i];
			}
		}
		
		//------Duplicate Remove--------//
		String[] dupRemoveCustomerID = new String[0];
		String[] dupRemoveCustomerName = new String[0];
		
		for(int i = 0; i < stempCustomerID.length; i++){
			if(!searchDuplicate(dupRemoveCustomerID, stempCustomerID[i])){
				String[] tempDupRemoveCusID = new String[dupRemoveCustomerID.length + 1];
				String[] tempDupRemoveCusName = new String[dupRemoveCustomerName.length + 1];
				for(int j = 0; j < dupRemoveCustomerID.length; j++){
					tempDupRemoveCusID[j] = dupRemoveCustomerID[j];
					tempDupRemoveCusName[j] = dupRemoveCustomerName[j];
				}
				tempDupRemoveCusID[tempDupRemoveCusID.length - 1] =  stempCustomerID[i];
				tempDupRemoveCusName[tempDupRemoveCusName.length - 1] = stempCustomerName[i];
				
				dupRemoveCustomerID = tempDupRemoveCusID;
				dupRemoveCustomerName = tempDupRemoveCusName;
			}

		}
		//--------Total Calculate--------//
		double[] totalPriceOfBuying = new double[dupRemoveCustomerID.length];
		for(int i = 0; i < dupRemoveCustomerID.length; i++){
			double total = 0.0;
			for(int j = 0; j < stempCustomerID.length; j++){
				if(dupRemoveCustomerID[i].equalsIgnoreCase(stempCustomerID[j])){
					total +=  stempTotalPrice[j];
				}
			}
			totalPriceOfBuying[i] = total;
		}
		
		//------sort Array-----//
		for(int i = 0; i < dupRemoveCustomerID.length - 1; i++){
			for(int j = 1; j < dupRemoveCustomerID.length; j++){
				if(totalPriceOfBuying[i] < totalPriceOfBuying[j]){
					double t = totalPriceOfBuying[i];
					totalPriceOfBuying[i] = totalPriceOfBuying[j];
					totalPriceOfBuying[j] = t;
					
					String tcI = dupRemoveCustomerID[i];
					dupRemoveCustomerID[i] = dupRemoveCustomerID[j];
					dupRemoveCustomerID[j] = tcI;
					
					String tcN = dupRemoveCustomerName[i];
					dupRemoveCustomerName[i] = dupRemoveCustomerName[j];
					dupRemoveCustomerName[j] = tcN;
				}
			}
		}
		
		System.out.println("-------------------------------------------------------------------------");
		System.out.printf("|%-30sBEST Customers%27s|\n","","");
		System.out.println("-------------------------------------------------------------------------\n\n");
		
		String line = String.format("---------------------------------------");
		String heading = String.format("%8s%10s%15s","CustomerID","Name","Total");
		System.out.println(line);
		System.out.println(heading);
		System.out.println(line);
		
		for(int i = 0; i < dupRemoveCustomerID.length; i++){
			System.out.println(dupRemoveCustomerID[i]+"\t"+dupRemoveCustomerName[i]+"\t      "+totalPriceOfBuying[i]);
			System.out.println(line);
		}
		askGoBackTomainMenu();
	}
	
	//------------[3] Search Order section------------//
	public static void searchOrder(){
		Scanner input = new Scanner(System.in);
		
		System.out.println("-------------------------------------------------------------------------");
		System.out.printf("|%-27sSEARCH ORDER DETAILS%24s|\n","","");
		System.out.println("-------------------------------------------------------------------------\n\n");
		
		System.out.print("Enter order Id - ");
		String orderId = input.next().toUpperCase();
		System.out.println("\n");
		
		boolean isHave = false;
		for(int i = 0; i < orderIDArray.length; i++){
			if(orderId.equals(orderIDArray[i])){
				isHave = true;
			}
		}
		
		if(!isHave){
			validationOrderId();
		}else{
		
		String line = String.format("-----------------------------------------------------------------------------");
		String heading = String.format("|%8s%13s%8s%15s%14s%16s |","OrderId","CustomerID","Name","Quantity","OrderValue","OrderStatus");
		
		for(int i = 0; i < orderIDArray.length; i++){
			if(orderId.equals(orderIDArray[i])){
				String orderSt = "";
				switch(orderStatus[i]){
					case 0:
						orderSt = "Preparing";
						break;
					case 1:
						orderSt = "Delivered";
						break;
					case 2:
						orderSt = "Cancel";
						break;
				}
				System.out.println(line);
				System.out.println(heading);
				System.out.println(line);
				String orderD = String.format("|%6s%15s%9s%10d%16.2f%17s  |",orderIDArray[i],customerIDArray[i],customerNameArray[i],burgerQuantity[i],totalBill[i],orderSt);
				System.out.println(orderD);
				System.out.println(line);
				
				askSearchAnotherOrder();
			}
		}
		}
	}
	//----------[4] Search Customer Details Section--------//
	public static void searchCustomerDetails(){
		Scanner input = new Scanner(System.in);
		
		System.out.println("-------------------------------------------------------------------------");
		System.out.printf("|%-24sSEARCH CUSTOMER DETAILS%24s|\n","","");
		System.out.println("-------------------------------------------------------------------------\n\n");
		
		System.out.print("Enter customer Id - ");
		String customerId = input.next();
		System.out.println("\n");
		
		boolean isHave = false;
		for(int i = 0; i < customerIDArray.length; i++){
			if(customerId.equals(customerIDArray[i])){
				isHave = true;
				System.out.println("CustomerID - "+customerIDArray[i]);
				System.out.println("Name 	   - "+customerNameArray[i]+"\n");
				break;
			}
		}
		if(isHave){
			System.out.println("Customer Order Details");
			System.out.println("=========================\n");
			String line = String.format("-------------------------------------------");
			System.out.println(line);
			String heading = String.format("%5s%17s%15s","Order_ID","Order_Quantity","Total_Value");
			System.out.println(heading);
			System.out.println(line);
			for(int i = 0; i < customerIDArray.length; i++){
				if(customerIDArray[i].equals(customerId)){
					String cOD = String.format("%5s%17d%15.2f",orderIDArray[i],burgerQuantity[i],totalBill[i]);
					System.out.println(cOD);
				}
			}
			System.out.println(line);
		}else{
			System.out.println("\n\tThis customer ID is not added yet...");
		}
		askSearchAnotherCustomerDetails();
	}
	//--------------[5] Viwe Order List Section--------------//
	public static void viewOrderList(){
		Scanner input = new Scanner(System.in);
		
		System.out.println("-------------------------------------------------------------------------");
		System.out.printf("|%-30sVIEW ORDER LIST%26s|\n","","");
		System.out.println("-------------------------------------------------------------------------\n\n");
		
		System.out.println("[1] Delivered Order");
		System.out.println("[2] Preparing Order");
		System.out.println("[3] Cancel Order");
		System.out.println("[4] Exit\n");
		
		System.out.print("Enter an option to continue > ");
		int option = input.nextInt();
		
		switch(option){
			case 1:
				clearConsole();
				deliveredOrder();
				break;
			case 2:
				clearConsole();
				preparingOrder();
				break;
			case 3:
				clearConsole();
				cancelOrder();
				break;
			case 4:
				clearConsole();
				homePage();
				break;
		}
	}
	//---------[I] Delivered Order List--------//
	public static void deliveredOrder(){
		System.out.println("-------------------------------------------------------------------------");
		System.out.printf("|%-30sDELIVERED ORDER%26s|\n","","");
		System.out.println("-------------------------------------------------------------------------\n\n");
		
		String line = String.format("--------------------------------------------------------------");
		String heading = String.format("%8s%13s%8s%15s%14s","OrderId","CustomerID","Name","Quantity","OrderValue");
		System.out.println(line);
		System.out.println(heading);
		System.out.println(line);
		
		for(int i = 0; i < orderIDArray.length; i++){
			if(orderStatus[i] == 1){
				String orderD = String.format("%6s%15s%9s%10d%16.2f",orderIDArray[i],customerIDArray[i],customerNameArray[i],burgerQuantity[i],totalBill[i]);
				System.out.println(orderD);
				System.out.println(line);
			}
		}
		askViewAnotherOrderList();
	}
	//---------[II] Preparing Order List--------//
	public static void preparingOrder(){
		System.out.println("-------------------------------------------------------------------------");
		System.out.printf("|%-30sPREPARING ORDER%26s|\n","","");
		System.out.println("-------------------------------------------------------------------------\n\n");
		
		String line = String.format("--------------------------------------------------------------");
		String heading = String.format("%8s%13s%8s%15s%14s","OrderId","CustomerID","Name","Quantity","OrderValue");
		System.out.println(line);
		System.out.println(heading);
		System.out.println(line);
		
		for(int i = 0; i < orderIDArray.length; i++){
			if(orderStatus[i] == 0){
				String orderD = String.format("%6s%15s%9s%10d%16.2f",orderIDArray[i],customerIDArray[i],customerNameArray[i],burgerQuantity[i],totalBill[i]);
				System.out.println(orderD);
				System.out.println(line);
			}
		}
		askViewAnotherOrderList();
	}
	//---------[III] Cancel Order List--------//
	public static void cancelOrder(){
		System.out.println("-------------------------------------------------------------------------");
		System.out.printf("|%-30sCANCEL ORDER%29s|\n","","");
		System.out.println("-------------------------------------------------------------------------\n\n");
		
		String line = String.format("--------------------------------------------------------------");
		String heading = String.format("%8s%13s%8s%15s%14s","OrderId","CustomerID","Name","Quantity","OrderValue");
		System.out.println(line);
		System.out.println(heading);
		System.out.println(line);
		
		for(int i = 0; i < orderIDArray.length; i++){
			if(orderStatus[i] == 0){
				String orderD = String.format("%6s%15s%9s%10d%16.2f",orderIDArray[i],customerIDArray[i],customerNameArray[i],burgerQuantity[i],totalBill[i]);
				System.out.println(orderD);
				System.out.println(line);
			}
		}
		askViewAnotherOrderList();
	}
	//----------[6] Update Order Details Section----------//
	public static void updateOrderDetails(){
		Scanner input = new Scanner(System.in);
		
		System.out.println("-------------------------------------------------------------------------");
		System.out.printf("|%-26sUPDATE ORDER DETAILS%25s|\n","","");
		System.out.println("-------------------------------------------------------------------------\n\n");
		
		System.out.print("Enter order Id - ");
		String orderId = input.next().toUpperCase();
		System.out.println("\n");
		
		for(int i = 0; i < orderIDArray.length; i++){
			if(orderIDArray[i].equals(orderId)){
				if(orderStatus[i] == 1){
					System.out.println("This Order is already Delivered...You can not update this order...");
					break;
				}else if(orderStatus[i] == 2){
					System.out.println("This Order is already Cancelled...You can not update this order...");
					break;
				}else{
					System.out.println("orderID - "+orderIDArray[i]);
					System.out.println("customerID - "+customerIDArray[i]);
					System.out.println("Name - "+customerNameArray[i]);
					System.out.println("Quantity - "+burgerQuantity[i]);
					System.out.println("orderValue - "+totalBill[i]);
					String ordSts = "";
					switch(orderStatus[i]){
						case 1:
							ordSts = "Delivered";
							break;
						case 2:
							ordSts = "Cancelled";
							break;
						default:
							ordSts = "Preparing";
					}
					System.out.println("orderStatus - "+ordSts+"\n");
					
					System.out.println("What do you want to update?");
					System.out.println("\t(01) Quantity");
					System.out.println("\t(02) Status\n");
					
					System.out.print("Enter your option - ");
					int option = input.nextInt();
					
					switch(option){
						case 1:
							clearConsole();
							System.out.println("\nQuantity Update");
							System.out.println("=================\n");
		
							System.out.println("OrderID 	- "+orderIDArray[i]);
							System.out.println("CustomerID 	- "+customerIDArray[i]);
							System.out.println("Name 		- "+customerNameArray[i]+"\n");
							
							System.out.print("Enter your quantity update value - ");
							burgerQuantity[i] = input.nextInt();
							System.out.println("\n\tupdate order quantity success fully...\n");
							
							System.out.println("new order quantity - "+burgerQuantity[i]);
							totalBill[i] = burgerQuantity[i] * BURGERPRICE;
							System.out.println("new order value - "+totalBill[i]);
							break;
						case 2:
							clearConsole();
							System.out.println("\nStatus Update");
							System.out.println("=================\n");
		
							System.out.println("OrderID 	- "+orderIDArray[i]);
							System.out.println("CustomerID 	- "+customerIDArray[i]);
							System.out.println("Name 		- "+customerNameArray[i]+"\n");
							
							System.out.println("\t(0) Preparing");
							System.out.println("\t(1) Delivered");
							System.out.println("\t(2) Cancel\n");
							
							System.out.print("Enter new order status - ");
							orderStatus[i] = input.nextInt();
							System.out.println("\n\tupdate order status successfully...\n");
							
							ordSts = "";
							switch(orderStatus[i]){
								case 1:
									ordSts = "Delivered";
									break;
								case 2:
									ordSts = "Cancelled";
									break;
								default:
									ordSts = "Preparing";
							}
							System.out.println("new order status - "+ordSts);
							break;
					}
				}
				break;
			}
			
		}
		askUpdateAnotherOrderDetails();
	}
	//-------Home Page-------//
	public static void homePage(){
		Scanner input = new Scanner(System.in);
		
		System.out.println("-------------------------------------------------------------------------");
		System.out.printf("|%-30siHungry Burger%27s|\n","","");
		System.out.println("-------------------------------------------------------------------------\n\n");
		
		System.out.printf("[1] Place Order%-15s[2] Search Best Customer\n","");
		System.out.printf("[3] Search Order%-14s[4] Search Customer\n","");
		System.out.printf("[5] Viwe Orders%-15s[6] Update Order Details\n","");
		System.out.println("[7] Exit\n\n");
		
		System.out.print("Enter an option to continue > ");
		int option = input.nextInt();
		
		switch(option){
			case 1:
				clearConsole();
				placeOrder();
				break;
			case 2:
				clearConsole();
				searchBestCustomer();
				break;
			case 3:
				clearConsole();
				searchOrder();
				break;
			case 4:
				clearConsole();
				searchCustomerDetails();
				break;
			case 5:
				clearConsole();
				viewOrderList();
				break;
			case 6:
				clearConsole();
				updateOrderDetails();
				break;
			case 7:
				exit();
				break;
		}
	}
	public static void main(String args[]){
		homePage();
	}
	//-------------validations------------//
	
	//--------ClearConsole-----------//
	public static void clearConsole(){
		try{
			final String os = System.getProperty("os.name");
			if(os.contains("Windows")){
				new ProcessBuilder("cmd","/c","cls").inheritIO().start().waitFor();
			}else{
				System.out.print("\033[H\033[2J");
				System.out.flush();
			}
		}catch(final Exception e){
			e.printStackTrace();
			// Handle any exceptions.
		}
	}
	//----------Genarate OrderID----------//
	public static String genarateOrderId(){
		
		if(orderIDArray.length == 0){
			
			return "B0000";
		}else{
			String lastOrderID = orderIDArray[orderIDArray.length - 1];
			int num = Integer.parseInt(lastOrderID.substring(1));
			num++;
			return String.format("B%04d",num);
		}
	}
	
	//---------Ask Confirming order--------//
	public static void confirmingOrder(String orderID, String customerID, String customerName, int quantity, double total){
		Scanner input = new Scanner(System.in);
		L1:do{
		System.out.print("\tAre you confirming order (Y/N) - ");
		char option = input.next().charAt(0);
		
		if(option == 'Y' || option == 'y'){
			String[] tempOrderIDArray = new String[orderIDArray.length + 1];
			String[] tempCustomerIDArray = new String[customerIDArray.length + 1];
			String[] tempCustomerNameArray = new String[customerNameArray.length + 1];
			int[] tempBurgerQyt = new int[burgerQuantity.length + 1];
			int[] tempOrderStatus = new int[orderStatus.length + 1];
			double[] temptotalBill = new double[totalBill.length + 1];
			
			for(int i = 0; i <= orderIDArray.length - 1; i++){
				tempOrderIDArray[i] = orderIDArray[i];
				tempCustomerIDArray[i] = customerIDArray[i];
				tempCustomerNameArray[i] = customerNameArray[i];
				tempBurgerQyt[i] = burgerQuantity[i];
				tempOrderStatus[i] = orderStatus[i];
				temptotalBill[i] = totalBill[i];
			}
			orderIDArray = tempOrderIDArray;
			customerIDArray = tempCustomerIDArray;
			customerNameArray = tempCustomerNameArray;
			burgerQuantity = tempBurgerQyt;
			orderStatus = tempOrderStatus;
			totalBill = temptotalBill;
			
			orderIDArray[orderIDArray.length - 1] = orderID;
			customerIDArray[customerIDArray.length - 1] = customerID;
			customerNameArray[customerNameArray.length - 1] = customerName;
			burgerQuantity[burgerQuantity.length - 1] = quantity;
			orderStatus[orderStatus.length - 1] = 0;
			totalBill[totalBill.length - 1] = total;
			
			System.out.println("\n\tYour order is enter to the system successfully...\n");
			break;
		}else if(option == 'N' || option == 'n'){
			clearConsole();
			placeOrder();
		}else{
			System.out.println("\nInvalid Option...please re-enter...\n");
			continue L1;
		}
		}while(true);
	}
	
	//---------Ask place another order-----------//
	public static void askPlaceAnotherOrder(){
		Scanner input = new Scanner(System.in);
		
		System.out.println("\n\n");
		System.out.print("Do you want to place another order(Y/N): ");
		char option = input.next().charAt(0);
		
		if(option == 'Y' || option == 'y'){
			clearConsole();
			placeOrder();
		}else if(option == 'N' || option == 'n'){
			clearConsole();
			homePage();
		}else{
			System.out.println("invalid Option....please re-enter...\n");
			askPlaceAnotherOrder();
		}
	}
	
	//--------Ask go back to main menu-----//
	public static void askGoBackTomainMenu(){
		Scanner input = new Scanner(System.in);
		
		System.out.println("\n\n");
		System.out.print("Do you want to go back to main menu? (Y/N): ");
		char option = input.next().charAt(0);
		
		if(option == 'Y' || option == 'y'){
			clearConsole();
			homePage();
		}else if(option == 'N' || option == 'n'){
			clearConsole();
			return;
		}else{
			System.out.println("invalid Option....please re-enter...\n");
			askGoBackTomainMenu();
		}
	}
	
	//--------Duplicate search (search best customer)---------//
	public static boolean searchDuplicate(String[] dupCusID, String cusID){
		
		for(int i = 0; i < dupCusID.length; i++){
			if(dupCusID[i].equalsIgnoreCase(cusID)){
				return true;
			}
		}
				return false;
	}
	
	//--------Order ID Validation----------//
	public static void validationOrderId(){
		Scanner input = new Scanner(System.in);
		
		System.out.print("Invalid Order ID. Do you want to enter again? (Y/N): ");
		char option = input.next().charAt(0);
		
		if(option == 'Y' || option == 'y'){
			clearConsole();
			searchOrder();
		}else if(option == 'N' || option == 'n'){
			clearConsole();
			homePage();
		}else{
			System.out.println("invalid Option....please re-enter...\n");
			validationOrderId();
		}
		
	}
	//---------Ask search another order-----------//
	public static void askSearchAnotherOrder(){
		Scanner input = new Scanner(System.in);
		
		System.out.println("\n\n");
		System.out.print("Do you want to search another order(Y/N): ");
		char option = input.next().charAt(0);
		
		if(option == 'Y' || option == 'y'){
			clearConsole();
			searchOrder();
		}else if(option == 'N' || option == 'n'){
			clearConsole();
			homePage();
		}else{
			System.out.println("invalid Option....please re-enter...\n");
			askSearchAnotherOrder();
		}
	}
	//---------Ask search another customer details-----------//
	public static void askSearchAnotherCustomerDetails(){
		Scanner input = new Scanner(System.in);
		
		System.out.println("\n\n");
		System.out.print("Do you want to search another customer details (Y/N): ");
		char option = input.next().charAt(0);
		
		if(option == 'Y' || option == 'y'){
			clearConsole();
			searchCustomerDetails();
		}else if(option == 'N' || option == 'n'){
			clearConsole();
			homePage();
		}else{
			System.out.println("invalid Option....please re-enter...\n");
			askSearchAnotherCustomerDetails();
		}
	}
	//---------Ask view another order list-----------//
	public static void askViewAnotherOrderList(){
		Scanner input = new Scanner(System.in);
		
		System.out.println("\n\n");
		System.out.print("Do you want to view another order list (Y/N): ");
		char option = input.next().charAt(0);
		
		if(option == 'Y' || option == 'y'){
			clearConsole();
			viewOrderList();
		}else if(option == 'N' || option == 'n'){
			clearConsole();
			homePage();
		}else{
			System.out.println("invalid Option....please re-enter...\n");
			askViewAnotherOrderList();
		}
	}
	//---------Ask update another order details -----------//
	public static void askUpdateAnotherOrderDetails(){
		Scanner input = new Scanner(System.in);
		
		System.out.println("\n\n");
		System.out.print("Do you want to update another order details (Y/N): ");
		char option = input.next().charAt(0);
		
		if(option == 'Y' || option == 'y'){
			clearConsole();
			updateOrderDetails();
		}else if(option == 'N' || option == 'n'){
			clearConsole();
			homePage();
		}else{
			System.out.println("invalid Option....please re-enter...\n");
			askUpdateAnotherOrderDetails();
		}
	}
	//---------exit---------// 
	public static void exit(){ 
		clearConsole(); 
		System.out.println("\n\t\tYou left the program...\n"); 
		System.exit(0); 
	}
}


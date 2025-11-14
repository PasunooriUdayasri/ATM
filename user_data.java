package miniproject;


	import java.io.DataOutputStream;
	import java.io.FileOutputStream;


	public class user_data {

		public static void main(String[] args) {
			try (FileOutputStream fos = new FileOutputStream("userdata.txt");
		             DataOutputStream dos = new DataOutputStream(fos)) {

		            
		            String[] usernames = {"udayasri", "Prasanna", "Affu"};
		            long[] accountNums = {585625722L, 985625823L, 905625924L};
		            long[] cardNums = {4545L, 5545L, 6545L};
		            int[] atmPins = {1234, 5678, 9090};
		            long[] amounts = {12000L, 17000L, 10000L};

		            for (int i = 0; i < usernames.length; i++) {
		                dos.writeUTF(usernames[i]);
		                dos.writeLong(accountNums[i]);
		                dos.writeLong(cardNums[i]);
		                dos.writeInt(atmPins[i]);
		                dos.writeLong(amounts[i]);
		            }
		            System.out.println("User information successfully.");
	        } catch (Exception e) {
	            e.printStackTrace();
	        }
	    }
	}
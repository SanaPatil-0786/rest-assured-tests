package resources;

public class TestDataProvider {
	
	public static String submitOrderApiBody(int bookId, String custName) {   //calling this method in request body and passing value 
		return "{\r\n"
				+ "  \"bookId\": \"+bookId+\",\r\n"
				+ "  \"customerName\": \"\"+custName+\"\"\r\n"
				+ "}";
	}

}

/*
 * get book status api -response directly will take 
 * get list of books api - created serialization method will take response
 * get single book api - created serialization method will taken from 
 * post order api - created method during calling method will assign value and response directly will use.
 
 
 pending part 
 stepdefination crrect avoid duplication 
 write builder and calling mehtod in step defination file 
 */

package Exception_Handling;

public class Temperature {
	public static void main(String []args) {
		try {
			checkTemp(54);
		}
		catch(TemperatureOutOfRangeException e) {
			System.out.println(e.getMessage());
		}
		finally {
			System.out.println("be safe at home");
		}
	}
	
	static void checkTemp(int temp) throws TemperatureOutOfRangeException {
		if(temp  < -50 || temp > 100) {
			throw new TemperatureOutOfRangeException("very dangerous");
		}
		else {
			System.out.println("everything is fine");
		}
	}
}
class TemperatureOutOfRangeException extends Exception{
	TemperatureOutOfRangeException(String mssg){
		super(mssg);
	}
}
package practice;

public class Computer {
	private Cpu cpu;
	private Ram ram;
	
	Computer(){
		cpu = new Cpu();
		ram = new Ram();
		
		System.out.println("system started");
	}
	
	void start() {
		cpu.load();
		ram.load();
		System.out.println("computer started");
	}
	
	public static void main(String []args) {
		Computer cmp = new Computer();
		cmp.start();
	}
}

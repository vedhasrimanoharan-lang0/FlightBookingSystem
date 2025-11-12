package topic13_multitherading;

public class Code1_Thread extends Thread{
	public void run() {
		System.out.println("Run method called here");

	}

	public static void main(String[] args) {
		Code1_Thread t1 = new Code1_Thread();
		t1.start();

	}

}

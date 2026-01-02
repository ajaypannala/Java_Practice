package Pack1;

 class MyThread implements Runnable {
	 public void run() {
		 for(int i=0;i<5;i++) {
			 System.out.println(i);
		 }
	 }

	public static void main(String[] args) {
		Thread t=new Thread(new MyThread());
		t.start();
		for(int i=0;i<5;i++) {
			System.out.println(i);
		}
	
		// TODO Auto-generated method stub

	}

}

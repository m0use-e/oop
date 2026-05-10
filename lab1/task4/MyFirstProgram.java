class MySecondClass {
	private int a;
	private int b;
	
	public void SetA(int a) {
		this.a = a;
	}
	public void SetB(int b) {
		this.b = b;
	}

	public int GetA() {
		return a;
	}
	public int GetB() {
		return b;
	}

	public int Addition() {
		return a+b;
	}

	public MySecondClass (int a, int b) {
		this.a = a;
		this.b = b;
	}
	
}

class MyFirstClass {
	static void main(String[] s) {
		MySecondClass o = new MySecondClass(0, 0);
		int i;
		int j;
		for (i = 1; i <= 8; i++) {
			for (j = 1; j <= 8; j++) {
				o.SetA(i);
				o.SetB(j);
				System.out.print(o.Addition());
				System.out.print(" ");
			}
			System.out.println();
		}
	}
}
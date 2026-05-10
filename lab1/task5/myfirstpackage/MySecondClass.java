package myfirstpackage;
public class MySecondClass {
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

package kalkulator;

public class Calculator {
	private int state = 0;
	private int mem = 0;

	public int getState() {
		return state;
	}

	public void setState(int state) {
		this.state = state;
	}


	private int clampToInt(long value) {
		if (value > Integer.MAX_VALUE) {
			return Integer.MAX_VALUE;
		}
		if (value < Integer.MIN_VALUE) {
			return Integer.MIN_VALUE;
		}
		return (int) value;
	}



	public void add(int value) {
		long temp = (long) state + value;
		state = clampToInt(temp);
	}

	public void sub(int value) {
		long temp = (long) state - value;
		state = clampToInt(temp);
	}

	public void mult(int value) {
		long temp = (long) state * value;
		state = clampToInt(temp);
	}

	public void div(int value) {
		if (value == 0) {
			throw new ArithmeticException("Division by zero");
		}
		long temp = (long) state / value;
		state = clampToInt(temp);
	}

	public int getMem() {
		return mem;
	}

	public void saveMemory() {
		mem = state;
	}

	public void clearMemory() {
		mem = 0;
	}

	public void addMemory() {
		add(mem);
	}

	public void subMemory() {
		sub(mem);
	}

	public void multMemory() {
		mult(mem);
	}

	public void divMemory() {
		div(mem);
	}
}
package org.example.dnyan.workspace;

public class NewAppDemo implements Interface1, Interface2{

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		NewAppDemo d = new NewAppDemo();
		
		d.print();
	}

	@Override
	public void print() {
		// TODO Auto-generated method stub
		Interface2.super.print();
	}

}

package ast;

public class NumExp extends Exp implements ASTNode {
	String t1;
	
	public NumExp(String t1) {
		super();
		this.t1 = t1;
	}
	@Override
	public void print() {
		// TODO Auto-generated method stub
		System.out.println("NumExp ( "+t1+" )");
	}
	

}

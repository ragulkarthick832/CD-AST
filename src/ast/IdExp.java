package ast;

public class IdExp extends Exp implements ASTNode {
	String t1;
	public IdExp(String t1) {
		super();
		this.t1 = t1;
	}
	@Override
	public void print() {
		// TODO Auto-generated method stub
		System.out.println("IdExp ( "+t1+" )");
	}

}

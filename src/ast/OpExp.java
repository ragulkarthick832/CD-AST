package ast;

public class OpExp extends Exp implements ASTNode {
	ASTNode t1;
	ASTNode t2;
	public OpExp(ASTNode t1, ASTNode t2) {
		super();
		this.t1 = t1;
		this.t2 = t2;
	}
	@Override
	public void print() {
		System.out.println("OpExp( ");
		t1.print();
		System.out.println(",");
		t2.print();
		System.out.println(")");
	}

}

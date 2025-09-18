package ast;

public class EseqExp extends Exp implements ASTNode {
	ASTNode t1;
	ASTNode t2;
	public EseqExp(ASTNode t1, ASTNode t2) {
		super();
		this.t1 = t1;
		this.t2 = t2;
	}
	@Override
	public void print() {
		System.out.println("EseqExp( ");
		t1.print();
		System.out.println(",");
		t2.print();
		System.out.println(")");
	}

}

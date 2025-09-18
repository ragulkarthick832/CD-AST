package ast;

public class PairExpList extends ExpList implements ASTNode {
	ASTNode t1;
	ASTNode t2;
	public PairExpList(ASTNode t1, ASTNode t2) {
		super();
		this.t1 = t1;
		this.t2 = t2;
	}
	@Override
	public void print() {
		System.out.println("PairExpList( ");
		t1.print();
		System.out.println(",");
		t2.print();
		System.out.println(")");
	}

}

package ast;

public class AssignStm extends Stm implements ASTNode {
	String t1;
	ASTNode t2;

	public AssignStm(String t1, ASTNode t2) {
		super();
		this.t1 = t1;
		this.t2 = t2;
	}

	@Override
	public void print() {
		System.out.println("AssignStm( "+t1+" ,");
		t2.print();
		System.out.println(")");
	}

}

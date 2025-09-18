package ast;

public class PrintStm extends Stm implements ASTNode {
	ASTNode t2;
	public PrintStm(ASTNode t2) {
		super();
		this.t2 = t2;
	}
	@Override
	public void print() {
		// TODO Auto-generated method stub
		System.out.println("PrintStm( ");
		t2.print();
		System.out.println(")");

	}

}

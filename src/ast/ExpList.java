package ast;

public class ExpList implements ASTNode {

	@Override
	public void print() {
		if(this instanceof PairExpList) ((PairExpList) this).print();
		else ((LastExpList) this).print();
	}

}

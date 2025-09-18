package ast;

public class Exp implements ASTNode {

	@Override
	public void print() {
		// TODO Auto-generated method stub
		if(this instanceof IdExp) ((IdExp) this).print();
		else if(this instanceof NumExp) ((NumExp) this).print();
		else if(this instanceof OpExp) ((OpExp) this).print();
		else ((EseqExp) this).print();
	}

}

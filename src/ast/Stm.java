package ast;

public abstract class Stm implements ASTNode{
	public void print() {
		if(this instanceof CompoundStm) ((CompoundStm) this).print();
		else if(this instanceof AssignStm) ((AssignStm) this).print();
		else ((PrintStm) this).print();
	}
}

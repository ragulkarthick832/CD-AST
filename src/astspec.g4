grammar astspec;
@parser:: header{import ast.*;}

start : stm {$stm.node.print();};

stm returns [ASTNode node]
	: t1 = stm SEMI t2 = stm {$node = new CompoundStm($t1.node,$t2.node);}
	
	| t3 = ID ASSIGN t4 = exp {$node = new AssignStm($t3.text,$t4.node);}
	
	| PRINT LPAREN explist RPAREN {$node = new PrintStm($explist.node);}
	; 
	
exp returns [ASTNode node]
	: ID {$node = new IdExp($ID.text);}
	| NUM {$node = new NumExp($NUM.text);}
	| exp binop exp {$node = new OpExp($exp.node,$exp.node);}
	| LPAREN stm COMMA exp RPAREN {$node = new EseqExp($stm.node,$exp.node);}
	;

explist returns [ASTNode node]
	: exp COMMA explist {$node = new PairExpList($exp.node,$explist.node);}
	| exp {$node = new LastExpList($exp.node);}
	;
	
binop
	: PLUS
	| SUB
	| MULT
	| DIV;

LPAREN 	: '(';
RPAREN	: ')';	
PRINT	: 'print';
ASSIGN 	: ':=';
SEMI 	: ';';
COMMA	: ',';
ID	 	: [a-zA-Z_]+;
NUM		: [0-9]+;
PLUS 	: '+';
SUB  	: '-';
MULT 	: '*';
DIV	 	: '/';
WS 		: [ \n\r\t]+ -> skip;
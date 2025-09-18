import java.io.IOException;
import java.util.Arrays;

import javax.swing.JFrame;
import javax.swing.JPanel;

import org.antlr.v4.gui.TreeViewer;
import org.antlr.v4.runtime.*;
import org.antlr.v4.runtime.tree.ParseTree;


public class Main {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub
		CharStream input = new ANTLRFileStream(args[0]);
		astspecLexer lexer = new astspecLexer(input);
		Token token;
		while((token=lexer.nextToken()).getType()!=-1)
		{
			String tokenName = astspecLexer.ruleNames[token.getType() - 1];
            //System.out.println(token.getLine()+":"+token.getCharPositionInLine()+"   <" + tokenName + "," + token.getText() + ">");
		}
		lexer.reset();
		CommonTokenStream tokStream = new CommonTokenStream(lexer);
		astspecParser parser=new astspecParser(tokStream);
		ParseTree tree =parser.start();
		
		//show AST in console
	   // System.out.println("Parse tree as a String: \n"+ tree.toStringTree(parser));

	    //show AST in GUI
	    JFrame frame = new JFrame("Antlr AST");
	    JPanel panel = new JPanel();
	    TreeViewer viewer = new TreeViewer(Arrays.asList(parser.getRuleNames()),tree);
	    viewer.setScale(1.5); // Scale a little
	    panel.add(viewer);
	    frame.add(panel);
	    frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
	    frame.pack();
	    frame.setVisible(true);
	}

}
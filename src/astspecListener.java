// Generated from astspec.g4 by ANTLR 4.10.1
import ast.*;
import org.antlr.v4.runtime.tree.ParseTreeListener;

/**
 * This interface defines a complete listener for a parse tree produced by
 * {@link astspecParser}.
 */
public interface astspecListener extends ParseTreeListener {
	/**
	 * Enter a parse tree produced by {@link astspecParser#start}.
	 * @param ctx the parse tree
	 */
	void enterStart(astspecParser.StartContext ctx);
	/**
	 * Exit a parse tree produced by {@link astspecParser#start}.
	 * @param ctx the parse tree
	 */
	void exitStart(astspecParser.StartContext ctx);
	/**
	 * Enter a parse tree produced by {@link astspecParser#stm}.
	 * @param ctx the parse tree
	 */
	void enterStm(astspecParser.StmContext ctx);
	/**
	 * Exit a parse tree produced by {@link astspecParser#stm}.
	 * @param ctx the parse tree
	 */
	void exitStm(astspecParser.StmContext ctx);
	/**
	 * Enter a parse tree produced by {@link astspecParser#exp}.
	 * @param ctx the parse tree
	 */
	void enterExp(astspecParser.ExpContext ctx);
	/**
	 * Exit a parse tree produced by {@link astspecParser#exp}.
	 * @param ctx the parse tree
	 */
	void exitExp(astspecParser.ExpContext ctx);
	/**
	 * Enter a parse tree produced by {@link astspecParser#explist}.
	 * @param ctx the parse tree
	 */
	void enterExplist(astspecParser.ExplistContext ctx);
	/**
	 * Exit a parse tree produced by {@link astspecParser#explist}.
	 * @param ctx the parse tree
	 */
	void exitExplist(astspecParser.ExplistContext ctx);
	/**
	 * Enter a parse tree produced by {@link astspecParser#binop}.
	 * @param ctx the parse tree
	 */
	void enterBinop(astspecParser.BinopContext ctx);
	/**
	 * Exit a parse tree produced by {@link astspecParser#binop}.
	 * @param ctx the parse tree
	 */
	void exitBinop(astspecParser.BinopContext ctx);
}
// Generated from astspec.g4 by ANTLR 4.10.1
import ast.*;
import org.antlr.v4.runtime.atn.*;
import org.antlr.v4.runtime.dfa.DFA;
import org.antlr.v4.runtime.*;
import org.antlr.v4.runtime.misc.*;
import org.antlr.v4.runtime.tree.*;
import java.util.List;
import java.util.Iterator;
import java.util.ArrayList;

@SuppressWarnings({"all", "warnings", "unchecked", "unused", "cast"})
public class astspecParser extends Parser {
	static { RuntimeMetaData.checkVersion("4.10.1", RuntimeMetaData.VERSION); }

	protected static final DFA[] _decisionToDFA;
	protected static final PredictionContextCache _sharedContextCache =
		new PredictionContextCache();
	public static final int
		LPAREN=1, RPAREN=2, PRINT=3, ASSIGN=4, SEMI=5, COMMA=6, ID=7, NUM=8, PLUS=9, 
		SUB=10, MULT=11, DIV=12, WS=13;
	public static final int
		RULE_start = 0, RULE_stm = 1, RULE_exp = 2, RULE_explist = 3, RULE_binop = 4;
	private static String[] makeRuleNames() {
		return new String[] {
			"start", "stm", "exp", "explist", "binop"
		};
	}
	public static final String[] ruleNames = makeRuleNames();

	private static String[] makeLiteralNames() {
		return new String[] {
			null, "'('", "')'", "'print'", "':='", "';'", "','", null, null, "'+'", 
			"'-'", "'*'", "'/'"
		};
	}
	private static final String[] _LITERAL_NAMES = makeLiteralNames();
	private static String[] makeSymbolicNames() {
		return new String[] {
			null, "LPAREN", "RPAREN", "PRINT", "ASSIGN", "SEMI", "COMMA", "ID", "NUM", 
			"PLUS", "SUB", "MULT", "DIV", "WS"
		};
	}
	private static final String[] _SYMBOLIC_NAMES = makeSymbolicNames();
	public static final Vocabulary VOCABULARY = new VocabularyImpl(_LITERAL_NAMES, _SYMBOLIC_NAMES);

	/**
	 * @deprecated Use {@link #VOCABULARY} instead.
	 */
	@Deprecated
	public static final String[] tokenNames;
	static {
		tokenNames = new String[_SYMBOLIC_NAMES.length];
		for (int i = 0; i < tokenNames.length; i++) {
			tokenNames[i] = VOCABULARY.getLiteralName(i);
			if (tokenNames[i] == null) {
				tokenNames[i] = VOCABULARY.getSymbolicName(i);
			}

			if (tokenNames[i] == null) {
				tokenNames[i] = "<INVALID>";
			}
		}
	}

	@Override
	@Deprecated
	public String[] getTokenNames() {
		return tokenNames;
	}

	@Override

	public Vocabulary getVocabulary() {
		return VOCABULARY;
	}

	@Override
	public String getGrammarFileName() { return "astspec.g4"; }

	@Override
	public String[] getRuleNames() { return ruleNames; }

	@Override
	public String getSerializedATN() { return _serializedATN; }

	@Override
	public ATN getATN() { return _ATN; }

	public astspecParser(TokenStream input) {
		super(input);
		_interp = new ParserATNSimulator(this,_ATN,_decisionToDFA,_sharedContextCache);
	}

	public static class StartContext extends ParserRuleContext {
		public StmContext stm;
		public StmContext stm() {
			return getRuleContext(StmContext.class,0);
		}
		public StartContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_start; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof astspecListener ) ((astspecListener)listener).enterStart(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof astspecListener ) ((astspecListener)listener).exitStart(this);
		}
	}

	public final StartContext start() throws RecognitionException {
		StartContext _localctx = new StartContext(_ctx, getState());
		enterRule(_localctx, 0, RULE_start);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(10);
			((StartContext)_localctx).stm = stm(0);
			((StartContext)_localctx).stm.node.print();
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	public static class StmContext extends ParserRuleContext {
		public ASTNode node;
		public StmContext t1;
		public Token t3;
		public ExpContext t4;
		public ExplistContext explist;
		public StmContext t2;
		public TerminalNode ASSIGN() { return getToken(astspecParser.ASSIGN, 0); }
		public TerminalNode ID() { return getToken(astspecParser.ID, 0); }
		public ExpContext exp() {
			return getRuleContext(ExpContext.class,0);
		}
		public TerminalNode PRINT() { return getToken(astspecParser.PRINT, 0); }
		public TerminalNode LPAREN() { return getToken(astspecParser.LPAREN, 0); }
		public ExplistContext explist() {
			return getRuleContext(ExplistContext.class,0);
		}
		public TerminalNode RPAREN() { return getToken(astspecParser.RPAREN, 0); }
		public TerminalNode SEMI() { return getToken(astspecParser.SEMI, 0); }
		public List<StmContext> stm() {
			return getRuleContexts(StmContext.class);
		}
		public StmContext stm(int i) {
			return getRuleContext(StmContext.class,i);
		}
		public StmContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_stm; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof astspecListener ) ((astspecListener)listener).enterStm(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof astspecListener ) ((astspecListener)listener).exitStm(this);
		}
	}

	public final StmContext stm() throws RecognitionException {
		return stm(0);
	}

	private StmContext stm(int _p) throws RecognitionException {
		ParserRuleContext _parentctx = _ctx;
		int _parentState = getState();
		StmContext _localctx = new StmContext(_ctx, _parentState);
		StmContext _prevctx = _localctx;
		int _startState = 2;
		enterRecursionRule(_localctx, 2, RULE_stm, _p);
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			setState(25);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case ID:
				{
				setState(14);
				((StmContext)_localctx).t3 = match(ID);
				setState(15);
				match(ASSIGN);
				setState(16);
				((StmContext)_localctx).t4 = exp(0);
				((StmContext)_localctx).node =  new AssignStm((((StmContext)_localctx).t3!=null?((StmContext)_localctx).t3.getText():null),((StmContext)_localctx).t4.node);
				}
				break;
			case PRINT:
				{
				setState(19);
				match(PRINT);
				setState(20);
				match(LPAREN);
				setState(21);
				((StmContext)_localctx).explist = explist();
				setState(22);
				match(RPAREN);
				((StmContext)_localctx).node =  new PrintStm(((StmContext)_localctx).explist.node);
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
			_ctx.stop = _input.LT(-1);
			setState(34);
			_errHandler.sync(this);
			_alt = getInterpreter().adaptivePredict(_input,1,_ctx);
			while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
				if ( _alt==1 ) {
					if ( _parseListeners!=null ) triggerExitRuleEvent();
					_prevctx = _localctx;
					{
					{
					_localctx = new StmContext(_parentctx, _parentState);
					_localctx.t1 = _prevctx;
					_localctx.t1 = _prevctx;
					pushNewRecursionContext(_localctx, _startState, RULE_stm);
					setState(27);
					if (!(precpred(_ctx, 3))) throw new FailedPredicateException(this, "precpred(_ctx, 3)");
					setState(28);
					match(SEMI);
					setState(29);
					((StmContext)_localctx).t2 = stm(4);
					((StmContext)_localctx).node =  new CompoundStm(((StmContext)_localctx).t1.node,((StmContext)_localctx).t2.node);
					}
					} 
				}
				setState(36);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,1,_ctx);
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			unrollRecursionContexts(_parentctx);
		}
		return _localctx;
	}

	public static class ExpContext extends ParserRuleContext {
		public ASTNode node;
		public Token ID;
		public Token NUM;
		public StmContext stm;
		public ExpContext exp;
		public TerminalNode ID() { return getToken(astspecParser.ID, 0); }
		public TerminalNode NUM() { return getToken(astspecParser.NUM, 0); }
		public TerminalNode LPAREN() { return getToken(astspecParser.LPAREN, 0); }
		public StmContext stm() {
			return getRuleContext(StmContext.class,0);
		}
		public TerminalNode COMMA() { return getToken(astspecParser.COMMA, 0); }
		public List<ExpContext> exp() {
			return getRuleContexts(ExpContext.class);
		}
		public ExpContext exp(int i) {
			return getRuleContext(ExpContext.class,i);
		}
		public TerminalNode RPAREN() { return getToken(astspecParser.RPAREN, 0); }
		public BinopContext binop() {
			return getRuleContext(BinopContext.class,0);
		}
		public ExpContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_exp; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof astspecListener ) ((astspecListener)listener).enterExp(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof astspecListener ) ((astspecListener)listener).exitExp(this);
		}
	}

	public final ExpContext exp() throws RecognitionException {
		return exp(0);
	}

	private ExpContext exp(int _p) throws RecognitionException {
		ParserRuleContext _parentctx = _ctx;
		int _parentState = getState();
		ExpContext _localctx = new ExpContext(_ctx, _parentState);
		ExpContext _prevctx = _localctx;
		int _startState = 4;
		enterRecursionRule(_localctx, 4, RULE_exp, _p);
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			setState(49);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case ID:
				{
				setState(38);
				((ExpContext)_localctx).ID = match(ID);
				((ExpContext)_localctx).node =  new IdExp((((ExpContext)_localctx).ID!=null?((ExpContext)_localctx).ID.getText():null));
				}
				break;
			case NUM:
				{
				setState(40);
				((ExpContext)_localctx).NUM = match(NUM);
				((ExpContext)_localctx).node =  new NumExp((((ExpContext)_localctx).NUM!=null?((ExpContext)_localctx).NUM.getText():null));
				}
				break;
			case LPAREN:
				{
				setState(42);
				match(LPAREN);
				setState(43);
				((ExpContext)_localctx).stm = stm(0);
				setState(44);
				match(COMMA);
				setState(45);
				((ExpContext)_localctx).exp = exp(0);
				setState(46);
				match(RPAREN);
				((ExpContext)_localctx).node =  new EseqExp(((ExpContext)_localctx).stm.node,((ExpContext)_localctx).exp.node);
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
			_ctx.stop = _input.LT(-1);
			setState(58);
			_errHandler.sync(this);
			_alt = getInterpreter().adaptivePredict(_input,3,_ctx);
			while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
				if ( _alt==1 ) {
					if ( _parseListeners!=null ) triggerExitRuleEvent();
					_prevctx = _localctx;
					{
					{
					_localctx = new ExpContext(_parentctx, _parentState);
					pushNewRecursionContext(_localctx, _startState, RULE_exp);
					setState(51);
					if (!(precpred(_ctx, 2))) throw new FailedPredicateException(this, "precpred(_ctx, 2)");
					setState(52);
					binop();
					setState(53);
					((ExpContext)_localctx).exp = exp(3);
					((ExpContext)_localctx).node =  new OpExp(((ExpContext)_localctx).exp.node,((ExpContext)_localctx).exp.node);
					}
					} 
				}
				setState(60);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,3,_ctx);
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			unrollRecursionContexts(_parentctx);
		}
		return _localctx;
	}

	public static class ExplistContext extends ParserRuleContext {
		public ASTNode node;
		public ExpContext exp;
		public ExplistContext explist;
		public ExpContext exp() {
			return getRuleContext(ExpContext.class,0);
		}
		public TerminalNode COMMA() { return getToken(astspecParser.COMMA, 0); }
		public ExplistContext explist() {
			return getRuleContext(ExplistContext.class,0);
		}
		public ExplistContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_explist; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof astspecListener ) ((astspecListener)listener).enterExplist(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof astspecListener ) ((astspecListener)listener).exitExplist(this);
		}
	}

	public final ExplistContext explist() throws RecognitionException {
		ExplistContext _localctx = new ExplistContext(_ctx, getState());
		enterRule(_localctx, 6, RULE_explist);
		try {
			setState(69);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,4,_ctx) ) {
			case 1:
				enterOuterAlt(_localctx, 1);
				{
				setState(61);
				((ExplistContext)_localctx).exp = exp(0);
				setState(62);
				match(COMMA);
				setState(63);
				((ExplistContext)_localctx).explist = explist();
				((ExplistContext)_localctx).node =  new PairExpList(((ExplistContext)_localctx).exp.node,((ExplistContext)_localctx).explist.node);
				}
				break;
			case 2:
				enterOuterAlt(_localctx, 2);
				{
				setState(66);
				((ExplistContext)_localctx).exp = exp(0);
				((ExplistContext)_localctx).node =  new LastExpList(((ExplistContext)_localctx).exp.node);
				}
				break;
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	public static class BinopContext extends ParserRuleContext {
		public TerminalNode PLUS() { return getToken(astspecParser.PLUS, 0); }
		public TerminalNode SUB() { return getToken(astspecParser.SUB, 0); }
		public TerminalNode MULT() { return getToken(astspecParser.MULT, 0); }
		public TerminalNode DIV() { return getToken(astspecParser.DIV, 0); }
		public BinopContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_binop; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof astspecListener ) ((astspecListener)listener).enterBinop(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof astspecListener ) ((astspecListener)listener).exitBinop(this);
		}
	}

	public final BinopContext binop() throws RecognitionException {
		BinopContext _localctx = new BinopContext(_ctx, getState());
		enterRule(_localctx, 8, RULE_binop);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(71);
			_la = _input.LA(1);
			if ( !((((_la) & ~0x3f) == 0 && ((1L << _la) & ((1L << PLUS) | (1L << SUB) | (1L << MULT) | (1L << DIV))) != 0)) ) {
			_errHandler.recoverInline(this);
			}
			else {
				if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
				_errHandler.reportMatch(this);
				consume();
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	public boolean sempred(RuleContext _localctx, int ruleIndex, int predIndex) {
		switch (ruleIndex) {
		case 1:
			return stm_sempred((StmContext)_localctx, predIndex);
		case 2:
			return exp_sempred((ExpContext)_localctx, predIndex);
		}
		return true;
	}
	private boolean stm_sempred(StmContext _localctx, int predIndex) {
		switch (predIndex) {
		case 0:
			return precpred(_ctx, 3);
		}
		return true;
	}
	private boolean exp_sempred(ExpContext _localctx, int predIndex) {
		switch (predIndex) {
		case 1:
			return precpred(_ctx, 2);
		}
		return true;
	}

	public static final String _serializedATN =
		"\u0004\u0001\rJ\u0002\u0000\u0007\u0000\u0002\u0001\u0007\u0001\u0002"+
		"\u0002\u0007\u0002\u0002\u0003\u0007\u0003\u0002\u0004\u0007\u0004\u0001"+
		"\u0000\u0001\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0001"+
		"\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001"+
		"\u0001\u0001\u0001\u0001\u0001\u0003\u0001\u001a\b\u0001\u0001\u0001\u0001"+
		"\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0005\u0001!\b\u0001\n\u0001"+
		"\f\u0001$\t\u0001\u0001\u0002\u0001\u0002\u0001\u0002\u0001\u0002\u0001"+
		"\u0002\u0001\u0002\u0001\u0002\u0001\u0002\u0001\u0002\u0001\u0002\u0001"+
		"\u0002\u0001\u0002\u0003\u00022\b\u0002\u0001\u0002\u0001\u0002\u0001"+
		"\u0002\u0001\u0002\u0001\u0002\u0005\u00029\b\u0002\n\u0002\f\u0002<\t"+
		"\u0002\u0001\u0003\u0001\u0003\u0001\u0003\u0001\u0003\u0001\u0003\u0001"+
		"\u0003\u0001\u0003\u0001\u0003\u0003\u0003F\b\u0003\u0001\u0004\u0001"+
		"\u0004\u0001\u0004\u0000\u0002\u0002\u0004\u0005\u0000\u0002\u0004\u0006"+
		"\b\u0000\u0001\u0001\u0000\t\fJ\u0000\n\u0001\u0000\u0000\u0000\u0002"+
		"\u0019\u0001\u0000\u0000\u0000\u00041\u0001\u0000\u0000\u0000\u0006E\u0001"+
		"\u0000\u0000\u0000\bG\u0001\u0000\u0000\u0000\n\u000b\u0003\u0002\u0001"+
		"\u0000\u000b\f\u0006\u0000\uffff\uffff\u0000\f\u0001\u0001\u0000\u0000"+
		"\u0000\r\u000e\u0006\u0001\uffff\uffff\u0000\u000e\u000f\u0005\u0007\u0000"+
		"\u0000\u000f\u0010\u0005\u0004\u0000\u0000\u0010\u0011\u0003\u0004\u0002"+
		"\u0000\u0011\u0012\u0006\u0001\uffff\uffff\u0000\u0012\u001a\u0001\u0000"+
		"\u0000\u0000\u0013\u0014\u0005\u0003\u0000\u0000\u0014\u0015\u0005\u0001"+
		"\u0000\u0000\u0015\u0016\u0003\u0006\u0003\u0000\u0016\u0017\u0005\u0002"+
		"\u0000\u0000\u0017\u0018\u0006\u0001\uffff\uffff\u0000\u0018\u001a\u0001"+
		"\u0000\u0000\u0000\u0019\r\u0001\u0000\u0000\u0000\u0019\u0013\u0001\u0000"+
		"\u0000\u0000\u001a\"\u0001\u0000\u0000\u0000\u001b\u001c\n\u0003\u0000"+
		"\u0000\u001c\u001d\u0005\u0005\u0000\u0000\u001d\u001e\u0003\u0002\u0001"+
		"\u0004\u001e\u001f\u0006\u0001\uffff\uffff\u0000\u001f!\u0001\u0000\u0000"+
		"\u0000 \u001b\u0001\u0000\u0000\u0000!$\u0001\u0000\u0000\u0000\" \u0001"+
		"\u0000\u0000\u0000\"#\u0001\u0000\u0000\u0000#\u0003\u0001\u0000\u0000"+
		"\u0000$\"\u0001\u0000\u0000\u0000%&\u0006\u0002\uffff\uffff\u0000&\'\u0005"+
		"\u0007\u0000\u0000\'2\u0006\u0002\uffff\uffff\u0000()\u0005\b\u0000\u0000"+
		")2\u0006\u0002\uffff\uffff\u0000*+\u0005\u0001\u0000\u0000+,\u0003\u0002"+
		"\u0001\u0000,-\u0005\u0006\u0000\u0000-.\u0003\u0004\u0002\u0000./\u0005"+
		"\u0002\u0000\u0000/0\u0006\u0002\uffff\uffff\u000002\u0001\u0000\u0000"+
		"\u00001%\u0001\u0000\u0000\u00001(\u0001\u0000\u0000\u00001*\u0001\u0000"+
		"\u0000\u00002:\u0001\u0000\u0000\u000034\n\u0002\u0000\u000045\u0003\b"+
		"\u0004\u000056\u0003\u0004\u0002\u000367\u0006\u0002\uffff\uffff\u0000"+
		"79\u0001\u0000\u0000\u000083\u0001\u0000\u0000\u00009<\u0001\u0000\u0000"+
		"\u0000:8\u0001\u0000\u0000\u0000:;\u0001\u0000\u0000\u0000;\u0005\u0001"+
		"\u0000\u0000\u0000<:\u0001\u0000\u0000\u0000=>\u0003\u0004\u0002\u0000"+
		">?\u0005\u0006\u0000\u0000?@\u0003\u0006\u0003\u0000@A\u0006\u0003\uffff"+
		"\uffff\u0000AF\u0001\u0000\u0000\u0000BC\u0003\u0004\u0002\u0000CD\u0006"+
		"\u0003\uffff\uffff\u0000DF\u0001\u0000\u0000\u0000E=\u0001\u0000\u0000"+
		"\u0000EB\u0001\u0000\u0000\u0000F\u0007\u0001\u0000\u0000\u0000GH\u0007"+
		"\u0000\u0000\u0000H\t\u0001\u0000\u0000\u0000\u0005\u0019\"1:E";
	public static final ATN _ATN =
		new ATNDeserializer().deserialize(_serializedATN.toCharArray());
	static {
		_decisionToDFA = new DFA[_ATN.getNumberOfDecisions()];
		for (int i = 0; i < _ATN.getNumberOfDecisions(); i++) {
			_decisionToDFA[i] = new DFA(_ATN.getDecisionState(i), i);
		}
	}
}
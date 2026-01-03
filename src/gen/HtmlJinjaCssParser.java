// Generated from C:/Users/lenovo/IdeaProjects/FinalCompiler/src/grammar/HtmlJinjaCssParser.g4 by ANTLR 4.13.2
package gen;
import org.antlr.v4.runtime.atn.*;
import org.antlr.v4.runtime.dfa.DFA;
import org.antlr.v4.runtime.*;
import org.antlr.v4.runtime.misc.*;
import org.antlr.v4.runtime.tree.*;
import java.util.List;
import java.util.Iterator;
import java.util.ArrayList;

@SuppressWarnings({"all", "warnings", "unchecked", "unused", "cast", "CheckReturnValue", "this-escape"})
public class HtmlJinjaCssParser extends Parser {
	static { RuntimeMetaData.checkVersion("4.13.2", RuntimeMetaData.VERSION); }

	protected static final DFA[] _decisionToDFA;
	protected static final PredictionContextCache _sharedContextCache =
		new PredictionContextCache();
	public static final int
		STYLE_OPEN=1, JINJA_EXPR_OPEN=2, JINJA_STMT_OPEN=3, TAG_OPEN=4, HTML_TEXT=5, 
		WS=6, TAG_CLOSE=7, SELF_CLOSE=8, SLASH=9, IDENT=10, EQ=11, STRING=12, 
		TAG_WS=13, JINJA_EXPR_CLOSE=14, JINJA_STMT_CLOSE=15, FOR=16, IN=17, ENDFOR=18, 
		IF=19, ELSE=20, ENDIF=21, PIPE=22, DOT=23, EXPR_ID=24, JINJA_WS=25, STYLE_CLOSE=26, 
		CSS_WS=27, LBRACE=28, RBRACE=29, COLON=30, SEMI=31, CSS_IDENT=32, CSS_NUMBER=33, 
		CSS_UNIT=34;
	public static final int
		RULE_template = 0, RULE_node = 1, RULE_element = 2, RULE_openTag = 3, 
		RULE_closeTag = 4, RULE_selfClosingTag = 5, RULE_attribute = 6, RULE_jinjaExpr = 7, 
		RULE_expression = 8, RULE_jinjaStmt = 9, RULE_cssBlock = 10, RULE_cssRule = 11, 
		RULE_cssProp = 12, RULE_cssValue = 13;
	private static String[] makeRuleNames() {
		return new String[] {
			"template", "node", "element", "openTag", "closeTag", "selfClosingTag", 
			"attribute", "jinjaExpr", "expression", "jinjaStmt", "cssBlock", "cssRule", 
			"cssProp", "cssValue"
		};
	}
	public static final String[] ruleNames = makeRuleNames();

	private static String[] makeLiteralNames() {
		return new String[] {
			null, "'<style>'", "'{{'", "'{%'", "'<'", null, null, "'>'", "'/>'", 
			"'/'", null, "'='", null, null, "'}}'", "'%}'", "'for'", "'in'", "'endfor'", 
			"'if'", "'else'", "'endif'", "'|'", "'.'", null, null, "'</style>'", 
			null, "'{'", "'}'", "':'", "';'"
		};
	}
	private static final String[] _LITERAL_NAMES = makeLiteralNames();
	private static String[] makeSymbolicNames() {
		return new String[] {
			null, "STYLE_OPEN", "JINJA_EXPR_OPEN", "JINJA_STMT_OPEN", "TAG_OPEN", 
			"HTML_TEXT", "WS", "TAG_CLOSE", "SELF_CLOSE", "SLASH", "IDENT", "EQ", 
			"STRING", "TAG_WS", "JINJA_EXPR_CLOSE", "JINJA_STMT_CLOSE", "FOR", "IN", 
			"ENDFOR", "IF", "ELSE", "ENDIF", "PIPE", "DOT", "EXPR_ID", "JINJA_WS", 
			"STYLE_CLOSE", "CSS_WS", "LBRACE", "RBRACE", "COLON", "SEMI", "CSS_IDENT", 
			"CSS_NUMBER", "CSS_UNIT"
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
	public String getGrammarFileName() { return "HtmlJinjaCssParser.g4"; }

	@Override
	public String[] getRuleNames() { return ruleNames; }

	@Override
	public String getSerializedATN() { return _serializedATN; }

	@Override
	public ATN getATN() { return _ATN; }

	public HtmlJinjaCssParser(TokenStream input) {
		super(input);
		_interp = new ParserATNSimulator(this,_ATN,_decisionToDFA,_sharedContextCache);
	}

	@SuppressWarnings("CheckReturnValue")
	public static class TemplateContext extends ParserRuleContext {
		public TerminalNode EOF() { return getToken(HtmlJinjaCssParser.EOF, 0); }
		public List<NodeContext> node() {
			return getRuleContexts(NodeContext.class);
		}
		public NodeContext node(int i) {
			return getRuleContext(NodeContext.class,i);
		}
		public List<TerminalNode> HTML_TEXT() { return getTokens(HtmlJinjaCssParser.HTML_TEXT); }
		public TerminalNode HTML_TEXT(int i) {
			return getToken(HtmlJinjaCssParser.HTML_TEXT, i);
		}
		public TemplateContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_template; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof HtmlJinjaCssParserListener ) ((HtmlJinjaCssParserListener)listener).enterTemplate(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof HtmlJinjaCssParserListener ) ((HtmlJinjaCssParserListener)listener).exitTemplate(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof HtmlJinjaCssParserVisitor ) return ((HtmlJinjaCssParserVisitor<? extends T>)visitor).visitTemplate(this);
			else return visitor.visitChildren(this);
		}
	}

	public final TemplateContext template() throws RecognitionException {
		TemplateContext _localctx = new TemplateContext(_ctx, getState());
		enterRule(_localctx, 0, RULE_template);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(32);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while ((((_la) & ~0x3f) == 0 && ((1L << _la) & 62L) != 0)) {
				{
				setState(30);
				_errHandler.sync(this);
				switch ( getInterpreter().adaptivePredict(_input,0,_ctx) ) {
				case 1:
					{
					setState(28);
					node();
					}
					break;
				case 2:
					{
					setState(29);
					match(HTML_TEXT);
					}
					break;
				}
				}
				setState(34);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(35);
			match(EOF);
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

	@SuppressWarnings("CheckReturnValue")
	public static class NodeContext extends ParserRuleContext {
		public ElementContext element() {
			return getRuleContext(ElementContext.class,0);
		}
		public JinjaExprContext jinjaExpr() {
			return getRuleContext(JinjaExprContext.class,0);
		}
		public JinjaStmtContext jinjaStmt() {
			return getRuleContext(JinjaStmtContext.class,0);
		}
		public TerminalNode HTML_TEXT() { return getToken(HtmlJinjaCssParser.HTML_TEXT, 0); }
		public TerminalNode STYLE_OPEN() { return getToken(HtmlJinjaCssParser.STYLE_OPEN, 0); }
		public CssBlockContext cssBlock() {
			return getRuleContext(CssBlockContext.class,0);
		}
		public NodeContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_node; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof HtmlJinjaCssParserListener ) ((HtmlJinjaCssParserListener)listener).enterNode(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof HtmlJinjaCssParserListener ) ((HtmlJinjaCssParserListener)listener).exitNode(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof HtmlJinjaCssParserVisitor ) return ((HtmlJinjaCssParserVisitor<? extends T>)visitor).visitNode(this);
			else return visitor.visitChildren(this);
		}
	}

	public final NodeContext node() throws RecognitionException {
		NodeContext _localctx = new NodeContext(_ctx, getState());
		enterRule(_localctx, 2, RULE_node);
		try {
			setState(43);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case TAG_OPEN:
				enterOuterAlt(_localctx, 1);
				{
				setState(37);
				element();
				}
				break;
			case JINJA_EXPR_OPEN:
				enterOuterAlt(_localctx, 2);
				{
				setState(38);
				jinjaExpr();
				}
				break;
			case JINJA_STMT_OPEN:
				enterOuterAlt(_localctx, 3);
				{
				setState(39);
				jinjaStmt();
				}
				break;
			case HTML_TEXT:
				enterOuterAlt(_localctx, 4);
				{
				setState(40);
				match(HTML_TEXT);
				}
				break;
			case STYLE_OPEN:
				enterOuterAlt(_localctx, 5);
				{
				setState(41);
				match(STYLE_OPEN);
				setState(42);
				cssBlock();
				}
				break;
			default:
				throw new NoViableAltException(this);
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

	@SuppressWarnings("CheckReturnValue")
	public static class ElementContext extends ParserRuleContext {
		public OpenTagContext openTag() {
			return getRuleContext(OpenTagContext.class,0);
		}
		public CloseTagContext closeTag() {
			return getRuleContext(CloseTagContext.class,0);
		}
		public List<NodeContext> node() {
			return getRuleContexts(NodeContext.class);
		}
		public NodeContext node(int i) {
			return getRuleContext(NodeContext.class,i);
		}
		public SelfClosingTagContext selfClosingTag() {
			return getRuleContext(SelfClosingTagContext.class,0);
		}
		public ElementContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_element; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof HtmlJinjaCssParserListener ) ((HtmlJinjaCssParserListener)listener).enterElement(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof HtmlJinjaCssParserListener ) ((HtmlJinjaCssParserListener)listener).exitElement(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof HtmlJinjaCssParserVisitor ) return ((HtmlJinjaCssParserVisitor<? extends T>)visitor).visitElement(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ElementContext element() throws RecognitionException {
		ElementContext _localctx = new ElementContext(_ctx, getState());
		enterRule(_localctx, 4, RULE_element);
		try {
			int _alt;
			setState(55);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,4,_ctx) ) {
			case 1:
				enterOuterAlt(_localctx, 1);
				{
				setState(45);
				openTag();
				setState(49);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,3,_ctx);
				while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
					if ( _alt==1 ) {
						{
						{
						setState(46);
						node();
						}
						} 
					}
					setState(51);
					_errHandler.sync(this);
					_alt = getInterpreter().adaptivePredict(_input,3,_ctx);
				}
				setState(52);
				closeTag();
				}
				break;
			case 2:
				enterOuterAlt(_localctx, 2);
				{
				setState(54);
				selfClosingTag();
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

	@SuppressWarnings("CheckReturnValue")
	public static class OpenTagContext extends ParserRuleContext {
		public TerminalNode TAG_OPEN() { return getToken(HtmlJinjaCssParser.TAG_OPEN, 0); }
		public TerminalNode IDENT() { return getToken(HtmlJinjaCssParser.IDENT, 0); }
		public TerminalNode TAG_CLOSE() { return getToken(HtmlJinjaCssParser.TAG_CLOSE, 0); }
		public List<TerminalNode> TAG_WS() { return getTokens(HtmlJinjaCssParser.TAG_WS); }
		public TerminalNode TAG_WS(int i) {
			return getToken(HtmlJinjaCssParser.TAG_WS, i);
		}
		public List<AttributeContext> attribute() {
			return getRuleContexts(AttributeContext.class);
		}
		public AttributeContext attribute(int i) {
			return getRuleContext(AttributeContext.class,i);
		}
		public OpenTagContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_openTag; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof HtmlJinjaCssParserListener ) ((HtmlJinjaCssParserListener)listener).enterOpenTag(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof HtmlJinjaCssParserListener ) ((HtmlJinjaCssParserListener)listener).exitOpenTag(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof HtmlJinjaCssParserVisitor ) return ((HtmlJinjaCssParserVisitor<? extends T>)visitor).visitOpenTag(this);
			else return visitor.visitChildren(this);
		}
	}

	public final OpenTagContext openTag() throws RecognitionException {
		OpenTagContext _localctx = new OpenTagContext(_ctx, getState());
		enterRule(_localctx, 6, RULE_openTag);
		int _la;
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			setState(57);
			match(TAG_OPEN);
			setState(58);
			match(IDENT);
			setState(63);
			_errHandler.sync(this);
			_alt = getInterpreter().adaptivePredict(_input,5,_ctx);
			while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
				if ( _alt==1 ) {
					{
					{
					setState(59);
					match(TAG_WS);
					setState(60);
					attribute();
					}
					} 
				}
				setState(65);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,5,_ctx);
			}
			setState(67);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==TAG_WS) {
				{
				setState(66);
				match(TAG_WS);
				}
			}

			setState(69);
			match(TAG_CLOSE);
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

	@SuppressWarnings("CheckReturnValue")
	public static class CloseTagContext extends ParserRuleContext {
		public TerminalNode TAG_OPEN() { return getToken(HtmlJinjaCssParser.TAG_OPEN, 0); }
		public TerminalNode SLASH() { return getToken(HtmlJinjaCssParser.SLASH, 0); }
		public TerminalNode IDENT() { return getToken(HtmlJinjaCssParser.IDENT, 0); }
		public TerminalNode TAG_CLOSE() { return getToken(HtmlJinjaCssParser.TAG_CLOSE, 0); }
		public TerminalNode TAG_WS() { return getToken(HtmlJinjaCssParser.TAG_WS, 0); }
		public CloseTagContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_closeTag; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof HtmlJinjaCssParserListener ) ((HtmlJinjaCssParserListener)listener).enterCloseTag(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof HtmlJinjaCssParserListener ) ((HtmlJinjaCssParserListener)listener).exitCloseTag(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof HtmlJinjaCssParserVisitor ) return ((HtmlJinjaCssParserVisitor<? extends T>)visitor).visitCloseTag(this);
			else return visitor.visitChildren(this);
		}
	}

	public final CloseTagContext closeTag() throws RecognitionException {
		CloseTagContext _localctx = new CloseTagContext(_ctx, getState());
		enterRule(_localctx, 8, RULE_closeTag);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(71);
			match(TAG_OPEN);
			setState(72);
			match(SLASH);
			setState(73);
			match(IDENT);
			setState(75);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==TAG_WS) {
				{
				setState(74);
				match(TAG_WS);
				}
			}

			setState(77);
			match(TAG_CLOSE);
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

	@SuppressWarnings("CheckReturnValue")
	public static class SelfClosingTagContext extends ParserRuleContext {
		public TerminalNode TAG_OPEN() { return getToken(HtmlJinjaCssParser.TAG_OPEN, 0); }
		public TerminalNode IDENT() { return getToken(HtmlJinjaCssParser.IDENT, 0); }
		public TerminalNode SELF_CLOSE() { return getToken(HtmlJinjaCssParser.SELF_CLOSE, 0); }
		public List<TerminalNode> TAG_WS() { return getTokens(HtmlJinjaCssParser.TAG_WS); }
		public TerminalNode TAG_WS(int i) {
			return getToken(HtmlJinjaCssParser.TAG_WS, i);
		}
		public List<AttributeContext> attribute() {
			return getRuleContexts(AttributeContext.class);
		}
		public AttributeContext attribute(int i) {
			return getRuleContext(AttributeContext.class,i);
		}
		public SelfClosingTagContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_selfClosingTag; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof HtmlJinjaCssParserListener ) ((HtmlJinjaCssParserListener)listener).enterSelfClosingTag(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof HtmlJinjaCssParserListener ) ((HtmlJinjaCssParserListener)listener).exitSelfClosingTag(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof HtmlJinjaCssParserVisitor ) return ((HtmlJinjaCssParserVisitor<? extends T>)visitor).visitSelfClosingTag(this);
			else return visitor.visitChildren(this);
		}
	}

	public final SelfClosingTagContext selfClosingTag() throws RecognitionException {
		SelfClosingTagContext _localctx = new SelfClosingTagContext(_ctx, getState());
		enterRule(_localctx, 10, RULE_selfClosingTag);
		int _la;
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			setState(79);
			match(TAG_OPEN);
			setState(80);
			match(IDENT);
			setState(85);
			_errHandler.sync(this);
			_alt = getInterpreter().adaptivePredict(_input,8,_ctx);
			while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
				if ( _alt==1 ) {
					{
					{
					setState(81);
					match(TAG_WS);
					setState(82);
					attribute();
					}
					} 
				}
				setState(87);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,8,_ctx);
			}
			setState(89);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==TAG_WS) {
				{
				setState(88);
				match(TAG_WS);
				}
			}

			setState(91);
			match(SELF_CLOSE);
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

	@SuppressWarnings("CheckReturnValue")
	public static class AttributeContext extends ParserRuleContext {
		public TerminalNode IDENT() { return getToken(HtmlJinjaCssParser.IDENT, 0); }
		public TerminalNode EQ() { return getToken(HtmlJinjaCssParser.EQ, 0); }
		public TerminalNode STRING() { return getToken(HtmlJinjaCssParser.STRING, 0); }
		public AttributeContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_attribute; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof HtmlJinjaCssParserListener ) ((HtmlJinjaCssParserListener)listener).enterAttribute(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof HtmlJinjaCssParserListener ) ((HtmlJinjaCssParserListener)listener).exitAttribute(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof HtmlJinjaCssParserVisitor ) return ((HtmlJinjaCssParserVisitor<? extends T>)visitor).visitAttribute(this);
			else return visitor.visitChildren(this);
		}
	}

	public final AttributeContext attribute() throws RecognitionException {
		AttributeContext _localctx = new AttributeContext(_ctx, getState());
		enterRule(_localctx, 12, RULE_attribute);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(93);
			match(IDENT);
			setState(94);
			match(EQ);
			setState(95);
			match(STRING);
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

	@SuppressWarnings("CheckReturnValue")
	public static class JinjaExprContext extends ParserRuleContext {
		public TerminalNode JINJA_EXPR_OPEN() { return getToken(HtmlJinjaCssParser.JINJA_EXPR_OPEN, 0); }
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public TerminalNode JINJA_EXPR_CLOSE() { return getToken(HtmlJinjaCssParser.JINJA_EXPR_CLOSE, 0); }
		public JinjaExprContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_jinjaExpr; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof HtmlJinjaCssParserListener ) ((HtmlJinjaCssParserListener)listener).enterJinjaExpr(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof HtmlJinjaCssParserListener ) ((HtmlJinjaCssParserListener)listener).exitJinjaExpr(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof HtmlJinjaCssParserVisitor ) return ((HtmlJinjaCssParserVisitor<? extends T>)visitor).visitJinjaExpr(this);
			else return visitor.visitChildren(this);
		}
	}

	public final JinjaExprContext jinjaExpr() throws RecognitionException {
		JinjaExprContext _localctx = new JinjaExprContext(_ctx, getState());
		enterRule(_localctx, 14, RULE_jinjaExpr);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(97);
			match(JINJA_EXPR_OPEN);
			setState(98);
			expression();
			setState(99);
			match(JINJA_EXPR_CLOSE);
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

	@SuppressWarnings("CheckReturnValue")
	public static class ExpressionContext extends ParserRuleContext {
		public List<TerminalNode> EXPR_ID() { return getTokens(HtmlJinjaCssParser.EXPR_ID); }
		public TerminalNode EXPR_ID(int i) {
			return getToken(HtmlJinjaCssParser.EXPR_ID, i);
		}
		public List<TerminalNode> DOT() { return getTokens(HtmlJinjaCssParser.DOT); }
		public TerminalNode DOT(int i) {
			return getToken(HtmlJinjaCssParser.DOT, i);
		}
		public List<TerminalNode> PIPE() { return getTokens(HtmlJinjaCssParser.PIPE); }
		public TerminalNode PIPE(int i) {
			return getToken(HtmlJinjaCssParser.PIPE, i);
		}
		public ExpressionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_expression; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof HtmlJinjaCssParserListener ) ((HtmlJinjaCssParserListener)listener).enterExpression(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof HtmlJinjaCssParserListener ) ((HtmlJinjaCssParserListener)listener).exitExpression(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof HtmlJinjaCssParserVisitor ) return ((HtmlJinjaCssParserVisitor<? extends T>)visitor).visitExpression(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ExpressionContext expression() throws RecognitionException {
		ExpressionContext _localctx = new ExpressionContext(_ctx, getState());
		enterRule(_localctx, 16, RULE_expression);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(101);
			match(EXPR_ID);
			setState(106);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==DOT) {
				{
				{
				setState(102);
				match(DOT);
				setState(103);
				match(EXPR_ID);
				}
				}
				setState(108);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(113);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==PIPE) {
				{
				{
				setState(109);
				match(PIPE);
				setState(110);
				match(EXPR_ID);
				}
				}
				setState(115);
				_errHandler.sync(this);
				_la = _input.LA(1);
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

	@SuppressWarnings("CheckReturnValue")
	public static class JinjaStmtContext extends ParserRuleContext {
		public List<TerminalNode> JINJA_STMT_OPEN() { return getTokens(HtmlJinjaCssParser.JINJA_STMT_OPEN); }
		public TerminalNode JINJA_STMT_OPEN(int i) {
			return getToken(HtmlJinjaCssParser.JINJA_STMT_OPEN, i);
		}
		public TerminalNode FOR() { return getToken(HtmlJinjaCssParser.FOR, 0); }
		public List<TerminalNode> EXPR_ID() { return getTokens(HtmlJinjaCssParser.EXPR_ID); }
		public TerminalNode EXPR_ID(int i) {
			return getToken(HtmlJinjaCssParser.EXPR_ID, i);
		}
		public TerminalNode IN() { return getToken(HtmlJinjaCssParser.IN, 0); }
		public List<TerminalNode> JINJA_STMT_CLOSE() { return getTokens(HtmlJinjaCssParser.JINJA_STMT_CLOSE); }
		public TerminalNode JINJA_STMT_CLOSE(int i) {
			return getToken(HtmlJinjaCssParser.JINJA_STMT_CLOSE, i);
		}
		public TerminalNode ENDFOR() { return getToken(HtmlJinjaCssParser.ENDFOR, 0); }
		public List<NodeContext> node() {
			return getRuleContexts(NodeContext.class);
		}
		public NodeContext node(int i) {
			return getRuleContext(NodeContext.class,i);
		}
		public TerminalNode IF() { return getToken(HtmlJinjaCssParser.IF, 0); }
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public TerminalNode ENDIF() { return getToken(HtmlJinjaCssParser.ENDIF, 0); }
		public TerminalNode ELSE() { return getToken(HtmlJinjaCssParser.ELSE, 0); }
		public JinjaStmtContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_jinjaStmt; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof HtmlJinjaCssParserListener ) ((HtmlJinjaCssParserListener)listener).enterJinjaStmt(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof HtmlJinjaCssParserListener ) ((HtmlJinjaCssParserListener)listener).exitJinjaStmt(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof HtmlJinjaCssParserVisitor ) return ((HtmlJinjaCssParserVisitor<? extends T>)visitor).visitJinjaStmt(this);
			else return visitor.visitChildren(this);
		}
	}

	public final JinjaStmtContext jinjaStmt() throws RecognitionException {
		JinjaStmtContext _localctx = new JinjaStmtContext(_ctx, getState());
		enterRule(_localctx, 18, RULE_jinjaStmt);
		try {
			int _alt;
			setState(156);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,16,_ctx) ) {
			case 1:
				enterOuterAlt(_localctx, 1);
				{
				setState(116);
				match(JINJA_STMT_OPEN);
				setState(117);
				match(FOR);
				setState(118);
				match(EXPR_ID);
				setState(119);
				match(IN);
				setState(120);
				match(EXPR_ID);
				setState(121);
				match(JINJA_STMT_CLOSE);
				setState(125);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,12,_ctx);
				while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
					if ( _alt==1 ) {
						{
						{
						setState(122);
						node();
						}
						} 
					}
					setState(127);
					_errHandler.sync(this);
					_alt = getInterpreter().adaptivePredict(_input,12,_ctx);
				}
				setState(128);
				match(JINJA_STMT_OPEN);
				setState(129);
				match(ENDFOR);
				setState(130);
				match(JINJA_STMT_CLOSE);
				}
				break;
			case 2:
				enterOuterAlt(_localctx, 2);
				{
				setState(131);
				match(JINJA_STMT_OPEN);
				setState(132);
				match(IF);
				setState(133);
				expression();
				setState(134);
				match(JINJA_STMT_CLOSE);
				setState(138);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,13,_ctx);
				while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
					if ( _alt==1 ) {
						{
						{
						setState(135);
						node();
						}
						} 
					}
					setState(140);
					_errHandler.sync(this);
					_alt = getInterpreter().adaptivePredict(_input,13,_ctx);
				}
				setState(150);
				_errHandler.sync(this);
				switch ( getInterpreter().adaptivePredict(_input,15,_ctx) ) {
				case 1:
					{
					setState(141);
					match(JINJA_STMT_OPEN);
					setState(142);
					match(ELSE);
					setState(143);
					match(JINJA_STMT_CLOSE);
					setState(147);
					_errHandler.sync(this);
					_alt = getInterpreter().adaptivePredict(_input,14,_ctx);
					while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
						if ( _alt==1 ) {
							{
							{
							setState(144);
							node();
							}
							} 
						}
						setState(149);
						_errHandler.sync(this);
						_alt = getInterpreter().adaptivePredict(_input,14,_ctx);
					}
					}
					break;
				}
				setState(152);
				match(JINJA_STMT_OPEN);
				setState(153);
				match(ENDIF);
				setState(154);
				match(JINJA_STMT_CLOSE);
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

	@SuppressWarnings("CheckReturnValue")
	public static class CssBlockContext extends ParserRuleContext {
		public TerminalNode STYLE_CLOSE() { return getToken(HtmlJinjaCssParser.STYLE_CLOSE, 0); }
		public List<CssRuleContext> cssRule() {
			return getRuleContexts(CssRuleContext.class);
		}
		public CssRuleContext cssRule(int i) {
			return getRuleContext(CssRuleContext.class,i);
		}
		public CssBlockContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_cssBlock; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof HtmlJinjaCssParserListener ) ((HtmlJinjaCssParserListener)listener).enterCssBlock(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof HtmlJinjaCssParserListener ) ((HtmlJinjaCssParserListener)listener).exitCssBlock(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof HtmlJinjaCssParserVisitor ) return ((HtmlJinjaCssParserVisitor<? extends T>)visitor).visitCssBlock(this);
			else return visitor.visitChildren(this);
		}
	}

	public final CssBlockContext cssBlock() throws RecognitionException {
		CssBlockContext _localctx = new CssBlockContext(_ctx, getState());
		enterRule(_localctx, 20, RULE_cssBlock);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(161);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==CSS_IDENT) {
				{
				{
				setState(158);
				cssRule();
				}
				}
				setState(163);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(164);
			match(STYLE_CLOSE);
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

	@SuppressWarnings("CheckReturnValue")
	public static class CssRuleContext extends ParserRuleContext {
		public TerminalNode CSS_IDENT() { return getToken(HtmlJinjaCssParser.CSS_IDENT, 0); }
		public TerminalNode LBRACE() { return getToken(HtmlJinjaCssParser.LBRACE, 0); }
		public TerminalNode RBRACE() { return getToken(HtmlJinjaCssParser.RBRACE, 0); }
		public List<CssPropContext> cssProp() {
			return getRuleContexts(CssPropContext.class);
		}
		public CssPropContext cssProp(int i) {
			return getRuleContext(CssPropContext.class,i);
		}
		public CssRuleContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_cssRule; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof HtmlJinjaCssParserListener ) ((HtmlJinjaCssParserListener)listener).enterCssRule(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof HtmlJinjaCssParserListener ) ((HtmlJinjaCssParserListener)listener).exitCssRule(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof HtmlJinjaCssParserVisitor ) return ((HtmlJinjaCssParserVisitor<? extends T>)visitor).visitCssRule(this);
			else return visitor.visitChildren(this);
		}
	}

	public final CssRuleContext cssRule() throws RecognitionException {
		CssRuleContext _localctx = new CssRuleContext(_ctx, getState());
		enterRule(_localctx, 22, RULE_cssRule);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(166);
			match(CSS_IDENT);
			setState(167);
			match(LBRACE);
			setState(171);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==CSS_IDENT) {
				{
				{
				setState(168);
				cssProp();
				}
				}
				setState(173);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(174);
			match(RBRACE);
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

	@SuppressWarnings("CheckReturnValue")
	public static class CssPropContext extends ParserRuleContext {
		public TerminalNode CSS_IDENT() { return getToken(HtmlJinjaCssParser.CSS_IDENT, 0); }
		public TerminalNode COLON() { return getToken(HtmlJinjaCssParser.COLON, 0); }
		public CssValueContext cssValue() {
			return getRuleContext(CssValueContext.class,0);
		}
		public TerminalNode SEMI() { return getToken(HtmlJinjaCssParser.SEMI, 0); }
		public CssPropContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_cssProp; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof HtmlJinjaCssParserListener ) ((HtmlJinjaCssParserListener)listener).enterCssProp(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof HtmlJinjaCssParserListener ) ((HtmlJinjaCssParserListener)listener).exitCssProp(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof HtmlJinjaCssParserVisitor ) return ((HtmlJinjaCssParserVisitor<? extends T>)visitor).visitCssProp(this);
			else return visitor.visitChildren(this);
		}
	}

	public final CssPropContext cssProp() throws RecognitionException {
		CssPropContext _localctx = new CssPropContext(_ctx, getState());
		enterRule(_localctx, 24, RULE_cssProp);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(176);
			match(CSS_IDENT);
			setState(177);
			match(COLON);
			setState(178);
			cssValue();
			setState(180);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==SEMI) {
				{
				setState(179);
				match(SEMI);
				}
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

	@SuppressWarnings("CheckReturnValue")
	public static class CssValueContext extends ParserRuleContext {
		public List<TerminalNode> CSS_IDENT() { return getTokens(HtmlJinjaCssParser.CSS_IDENT); }
		public TerminalNode CSS_IDENT(int i) {
			return getToken(HtmlJinjaCssParser.CSS_IDENT, i);
		}
		public List<TerminalNode> CSS_NUMBER() { return getTokens(HtmlJinjaCssParser.CSS_NUMBER); }
		public TerminalNode CSS_NUMBER(int i) {
			return getToken(HtmlJinjaCssParser.CSS_NUMBER, i);
		}
		public List<TerminalNode> CSS_UNIT() { return getTokens(HtmlJinjaCssParser.CSS_UNIT); }
		public TerminalNode CSS_UNIT(int i) {
			return getToken(HtmlJinjaCssParser.CSS_UNIT, i);
		}
		public CssValueContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_cssValue; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof HtmlJinjaCssParserListener ) ((HtmlJinjaCssParserListener)listener).enterCssValue(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof HtmlJinjaCssParserListener ) ((HtmlJinjaCssParserListener)listener).exitCssValue(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof HtmlJinjaCssParserVisitor ) return ((HtmlJinjaCssParserVisitor<? extends T>)visitor).visitCssValue(this);
			else return visitor.visitChildren(this);
		}
	}

	public final CssValueContext cssValue() throws RecognitionException {
		CssValueContext _localctx = new CssValueContext(_ctx, getState());
		enterRule(_localctx, 26, RULE_cssValue);
		int _la;
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			setState(187); 
			_errHandler.sync(this);
			_alt = 1;
			do {
				switch (_alt) {
				case 1:
					{
					setState(187);
					_errHandler.sync(this);
					switch (_input.LA(1)) {
					case CSS_IDENT:
						{
						setState(182);
						match(CSS_IDENT);
						}
						break;
					case CSS_NUMBER:
						{
						setState(183);
						match(CSS_NUMBER);
						setState(185);
						_errHandler.sync(this);
						_la = _input.LA(1);
						if (_la==CSS_UNIT) {
							{
							setState(184);
							match(CSS_UNIT);
							}
						}

						}
						break;
					default:
						throw new NoViableAltException(this);
					}
					}
					break;
				default:
					throw new NoViableAltException(this);
				}
				setState(189); 
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,22,_ctx);
			} while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER );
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

	public static final String _serializedATN =
		"\u0004\u0001\"\u00c0\u0002\u0000\u0007\u0000\u0002\u0001\u0007\u0001\u0002"+
		"\u0002\u0007\u0002\u0002\u0003\u0007\u0003\u0002\u0004\u0007\u0004\u0002"+
		"\u0005\u0007\u0005\u0002\u0006\u0007\u0006\u0002\u0007\u0007\u0007\u0002"+
		"\b\u0007\b\u0002\t\u0007\t\u0002\n\u0007\n\u0002\u000b\u0007\u000b\u0002"+
		"\f\u0007\f\u0002\r\u0007\r\u0001\u0000\u0001\u0000\u0005\u0000\u001f\b"+
		"\u0000\n\u0000\f\u0000\"\t\u0000\u0001\u0000\u0001\u0000\u0001\u0001\u0001"+
		"\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0003\u0001,\b"+
		"\u0001\u0001\u0002\u0001\u0002\u0005\u00020\b\u0002\n\u0002\f\u00023\t"+
		"\u0002\u0001\u0002\u0001\u0002\u0001\u0002\u0003\u00028\b\u0002\u0001"+
		"\u0003\u0001\u0003\u0001\u0003\u0001\u0003\u0005\u0003>\b\u0003\n\u0003"+
		"\f\u0003A\t\u0003\u0001\u0003\u0003\u0003D\b\u0003\u0001\u0003\u0001\u0003"+
		"\u0001\u0004\u0001\u0004\u0001\u0004\u0001\u0004\u0003\u0004L\b\u0004"+
		"\u0001\u0004\u0001\u0004\u0001\u0005\u0001\u0005\u0001\u0005\u0001\u0005"+
		"\u0005\u0005T\b\u0005\n\u0005\f\u0005W\t\u0005\u0001\u0005\u0003\u0005"+
		"Z\b\u0005\u0001\u0005\u0001\u0005\u0001\u0006\u0001\u0006\u0001\u0006"+
		"\u0001\u0006\u0001\u0007\u0001\u0007\u0001\u0007\u0001\u0007\u0001\b\u0001"+
		"\b\u0001\b\u0005\bi\b\b\n\b\f\bl\t\b\u0001\b\u0001\b\u0005\bp\b\b\n\b"+
		"\f\bs\t\b\u0001\t\u0001\t\u0001\t\u0001\t\u0001\t\u0001\t\u0001\t\u0005"+
		"\t|\b\t\n\t\f\t\u007f\t\t\u0001\t\u0001\t\u0001\t\u0001\t\u0001\t\u0001"+
		"\t\u0001\t\u0001\t\u0005\t\u0089\b\t\n\t\f\t\u008c\t\t\u0001\t\u0001\t"+
		"\u0001\t\u0001\t\u0005\t\u0092\b\t\n\t\f\t\u0095\t\t\u0003\t\u0097\b\t"+
		"\u0001\t\u0001\t\u0001\t\u0001\t\u0003\t\u009d\b\t\u0001\n\u0005\n\u00a0"+
		"\b\n\n\n\f\n\u00a3\t\n\u0001\n\u0001\n\u0001\u000b\u0001\u000b\u0001\u000b"+
		"\u0005\u000b\u00aa\b\u000b\n\u000b\f\u000b\u00ad\t\u000b\u0001\u000b\u0001"+
		"\u000b\u0001\f\u0001\f\u0001\f\u0001\f\u0003\f\u00b5\b\f\u0001\r\u0001"+
		"\r\u0001\r\u0003\r\u00ba\b\r\u0004\r\u00bc\b\r\u000b\r\f\r\u00bd\u0001"+
		"\r\u0000\u0000\u000e\u0000\u0002\u0004\u0006\b\n\f\u000e\u0010\u0012\u0014"+
		"\u0016\u0018\u001a\u0000\u0000\u00cb\u0000 \u0001\u0000\u0000\u0000\u0002"+
		"+\u0001\u0000\u0000\u0000\u00047\u0001\u0000\u0000\u0000\u00069\u0001"+
		"\u0000\u0000\u0000\bG\u0001\u0000\u0000\u0000\nO\u0001\u0000\u0000\u0000"+
		"\f]\u0001\u0000\u0000\u0000\u000ea\u0001\u0000\u0000\u0000\u0010e\u0001"+
		"\u0000\u0000\u0000\u0012\u009c\u0001\u0000\u0000\u0000\u0014\u00a1\u0001"+
		"\u0000\u0000\u0000\u0016\u00a6\u0001\u0000\u0000\u0000\u0018\u00b0\u0001"+
		"\u0000\u0000\u0000\u001a\u00bb\u0001\u0000\u0000\u0000\u001c\u001f\u0003"+
		"\u0002\u0001\u0000\u001d\u001f\u0005\u0005\u0000\u0000\u001e\u001c\u0001"+
		"\u0000\u0000\u0000\u001e\u001d\u0001\u0000\u0000\u0000\u001f\"\u0001\u0000"+
		"\u0000\u0000 \u001e\u0001\u0000\u0000\u0000 !\u0001\u0000\u0000\u0000"+
		"!#\u0001\u0000\u0000\u0000\" \u0001\u0000\u0000\u0000#$\u0005\u0000\u0000"+
		"\u0001$\u0001\u0001\u0000\u0000\u0000%,\u0003\u0004\u0002\u0000&,\u0003"+
		"\u000e\u0007\u0000\',\u0003\u0012\t\u0000(,\u0005\u0005\u0000\u0000)*"+
		"\u0005\u0001\u0000\u0000*,\u0003\u0014\n\u0000+%\u0001\u0000\u0000\u0000"+
		"+&\u0001\u0000\u0000\u0000+\'\u0001\u0000\u0000\u0000+(\u0001\u0000\u0000"+
		"\u0000+)\u0001\u0000\u0000\u0000,\u0003\u0001\u0000\u0000\u0000-1\u0003"+
		"\u0006\u0003\u0000.0\u0003\u0002\u0001\u0000/.\u0001\u0000\u0000\u0000"+
		"03\u0001\u0000\u0000\u00001/\u0001\u0000\u0000\u000012\u0001\u0000\u0000"+
		"\u000024\u0001\u0000\u0000\u000031\u0001\u0000\u0000\u000045\u0003\b\u0004"+
		"\u000058\u0001\u0000\u0000\u000068\u0003\n\u0005\u00007-\u0001\u0000\u0000"+
		"\u000076\u0001\u0000\u0000\u00008\u0005\u0001\u0000\u0000\u00009:\u0005"+
		"\u0004\u0000\u0000:?\u0005\n\u0000\u0000;<\u0005\r\u0000\u0000<>\u0003"+
		"\f\u0006\u0000=;\u0001\u0000\u0000\u0000>A\u0001\u0000\u0000\u0000?=\u0001"+
		"\u0000\u0000\u0000?@\u0001\u0000\u0000\u0000@C\u0001\u0000\u0000\u0000"+
		"A?\u0001\u0000\u0000\u0000BD\u0005\r\u0000\u0000CB\u0001\u0000\u0000\u0000"+
		"CD\u0001\u0000\u0000\u0000DE\u0001\u0000\u0000\u0000EF\u0005\u0007\u0000"+
		"\u0000F\u0007\u0001\u0000\u0000\u0000GH\u0005\u0004\u0000\u0000HI\u0005"+
		"\t\u0000\u0000IK\u0005\n\u0000\u0000JL\u0005\r\u0000\u0000KJ\u0001\u0000"+
		"\u0000\u0000KL\u0001\u0000\u0000\u0000LM\u0001\u0000\u0000\u0000MN\u0005"+
		"\u0007\u0000\u0000N\t\u0001\u0000\u0000\u0000OP\u0005\u0004\u0000\u0000"+
		"PU\u0005\n\u0000\u0000QR\u0005\r\u0000\u0000RT\u0003\f\u0006\u0000SQ\u0001"+
		"\u0000\u0000\u0000TW\u0001\u0000\u0000\u0000US\u0001\u0000\u0000\u0000"+
		"UV\u0001\u0000\u0000\u0000VY\u0001\u0000\u0000\u0000WU\u0001\u0000\u0000"+
		"\u0000XZ\u0005\r\u0000\u0000YX\u0001\u0000\u0000\u0000YZ\u0001\u0000\u0000"+
		"\u0000Z[\u0001\u0000\u0000\u0000[\\\u0005\b\u0000\u0000\\\u000b\u0001"+
		"\u0000\u0000\u0000]^\u0005\n\u0000\u0000^_\u0005\u000b\u0000\u0000_`\u0005"+
		"\f\u0000\u0000`\r\u0001\u0000\u0000\u0000ab\u0005\u0002\u0000\u0000bc"+
		"\u0003\u0010\b\u0000cd\u0005\u000e\u0000\u0000d\u000f\u0001\u0000\u0000"+
		"\u0000ej\u0005\u0018\u0000\u0000fg\u0005\u0017\u0000\u0000gi\u0005\u0018"+
		"\u0000\u0000hf\u0001\u0000\u0000\u0000il\u0001\u0000\u0000\u0000jh\u0001"+
		"\u0000\u0000\u0000jk\u0001\u0000\u0000\u0000kq\u0001\u0000\u0000\u0000"+
		"lj\u0001\u0000\u0000\u0000mn\u0005\u0016\u0000\u0000np\u0005\u0018\u0000"+
		"\u0000om\u0001\u0000\u0000\u0000ps\u0001\u0000\u0000\u0000qo\u0001\u0000"+
		"\u0000\u0000qr\u0001\u0000\u0000\u0000r\u0011\u0001\u0000\u0000\u0000"+
		"sq\u0001\u0000\u0000\u0000tu\u0005\u0003\u0000\u0000uv\u0005\u0010\u0000"+
		"\u0000vw\u0005\u0018\u0000\u0000wx\u0005\u0011\u0000\u0000xy\u0005\u0018"+
		"\u0000\u0000y}\u0005\u000f\u0000\u0000z|\u0003\u0002\u0001\u0000{z\u0001"+
		"\u0000\u0000\u0000|\u007f\u0001\u0000\u0000\u0000}{\u0001\u0000\u0000"+
		"\u0000}~\u0001\u0000\u0000\u0000~\u0080\u0001\u0000\u0000\u0000\u007f"+
		"}\u0001\u0000\u0000\u0000\u0080\u0081\u0005\u0003\u0000\u0000\u0081\u0082"+
		"\u0005\u0012\u0000\u0000\u0082\u009d\u0005\u000f\u0000\u0000\u0083\u0084"+
		"\u0005\u0003\u0000\u0000\u0084\u0085\u0005\u0013\u0000\u0000\u0085\u0086"+
		"\u0003\u0010\b\u0000\u0086\u008a\u0005\u000f\u0000\u0000\u0087\u0089\u0003"+
		"\u0002\u0001\u0000\u0088\u0087\u0001\u0000\u0000\u0000\u0089\u008c\u0001"+
		"\u0000\u0000\u0000\u008a\u0088\u0001\u0000\u0000\u0000\u008a\u008b\u0001"+
		"\u0000\u0000\u0000\u008b\u0096\u0001\u0000\u0000\u0000\u008c\u008a\u0001"+
		"\u0000\u0000\u0000\u008d\u008e\u0005\u0003\u0000\u0000\u008e\u008f\u0005"+
		"\u0014\u0000\u0000\u008f\u0093\u0005\u000f\u0000\u0000\u0090\u0092\u0003"+
		"\u0002\u0001\u0000\u0091\u0090\u0001\u0000\u0000\u0000\u0092\u0095\u0001"+
		"\u0000\u0000\u0000\u0093\u0091\u0001\u0000\u0000\u0000\u0093\u0094\u0001"+
		"\u0000\u0000\u0000\u0094\u0097\u0001\u0000\u0000\u0000\u0095\u0093\u0001"+
		"\u0000\u0000\u0000\u0096\u008d\u0001\u0000\u0000\u0000\u0096\u0097\u0001"+
		"\u0000\u0000\u0000\u0097\u0098\u0001\u0000\u0000\u0000\u0098\u0099\u0005"+
		"\u0003\u0000\u0000\u0099\u009a\u0005\u0015\u0000\u0000\u009a\u009b\u0005"+
		"\u000f\u0000\u0000\u009b\u009d\u0001\u0000\u0000\u0000\u009ct\u0001\u0000"+
		"\u0000\u0000\u009c\u0083\u0001\u0000\u0000\u0000\u009d\u0013\u0001\u0000"+
		"\u0000\u0000\u009e\u00a0\u0003\u0016\u000b\u0000\u009f\u009e\u0001\u0000"+
		"\u0000\u0000\u00a0\u00a3\u0001\u0000\u0000\u0000\u00a1\u009f\u0001\u0000"+
		"\u0000\u0000\u00a1\u00a2\u0001\u0000\u0000\u0000\u00a2\u00a4\u0001\u0000"+
		"\u0000\u0000\u00a3\u00a1\u0001\u0000\u0000\u0000\u00a4\u00a5\u0005\u001a"+
		"\u0000\u0000\u00a5\u0015\u0001\u0000\u0000\u0000\u00a6\u00a7\u0005 \u0000"+
		"\u0000\u00a7\u00ab\u0005\u001c\u0000\u0000\u00a8\u00aa\u0003\u0018\f\u0000"+
		"\u00a9\u00a8\u0001\u0000\u0000\u0000\u00aa\u00ad\u0001\u0000\u0000\u0000"+
		"\u00ab\u00a9\u0001\u0000\u0000\u0000\u00ab\u00ac\u0001\u0000\u0000\u0000"+
		"\u00ac\u00ae\u0001\u0000\u0000\u0000\u00ad\u00ab\u0001\u0000\u0000\u0000"+
		"\u00ae\u00af\u0005\u001d\u0000\u0000\u00af\u0017\u0001\u0000\u0000\u0000"+
		"\u00b0\u00b1\u0005 \u0000\u0000\u00b1\u00b2\u0005\u001e\u0000\u0000\u00b2"+
		"\u00b4\u0003\u001a\r\u0000\u00b3\u00b5\u0005\u001f\u0000\u0000\u00b4\u00b3"+
		"\u0001\u0000\u0000\u0000\u00b4\u00b5\u0001\u0000\u0000\u0000\u00b5\u0019"+
		"\u0001\u0000\u0000\u0000\u00b6\u00bc\u0005 \u0000\u0000\u00b7\u00b9\u0005"+
		"!\u0000\u0000\u00b8\u00ba\u0005\"\u0000\u0000\u00b9\u00b8\u0001\u0000"+
		"\u0000\u0000\u00b9\u00ba\u0001\u0000\u0000\u0000\u00ba\u00bc\u0001\u0000"+
		"\u0000\u0000\u00bb\u00b6\u0001\u0000\u0000\u0000\u00bb\u00b7\u0001\u0000"+
		"\u0000\u0000\u00bc\u00bd\u0001\u0000\u0000\u0000\u00bd\u00bb\u0001\u0000"+
		"\u0000\u0000\u00bd\u00be\u0001\u0000\u0000\u0000\u00be\u001b\u0001\u0000"+
		"\u0000\u0000\u0017\u001e +17?CKUYjq}\u008a\u0093\u0096\u009c\u00a1\u00ab"+
		"\u00b4\u00b9\u00bb\u00bd";
	public static final ATN _ATN =
		new ATNDeserializer().deserialize(_serializedATN.toCharArray());
	static {
		_decisionToDFA = new DFA[_ATN.getNumberOfDecisions()];
		for (int i = 0; i < _ATN.getNumberOfDecisions(); i++) {
			_decisionToDFA[i] = new DFA(_ATN.getDecisionState(i), i);
		}
	}
}
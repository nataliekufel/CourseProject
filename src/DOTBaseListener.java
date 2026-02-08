// Generated from C:/Users/natal/IdeaProjects/CourseProject/src\DOT.g4 by ANTLR 4.9.2

import org.antlr.v4.runtime.ParserRuleContext;
import org.antlr.v4.runtime.tree.ErrorNode;
import org.antlr.v4.runtime.tree.TerminalNode;

/**
 * This class provides an empty implementation of {@link DOTListener},
 * which can be extended to create a listener which only needs to handle a subset
 * of the available methods.
 */
public class DOTBaseListener implements DOTListener {
	/**
	 * {@inheritDoc}
	 *
	 * <p>The default implementation does nothing.</p>
	 */
	@Override public void enterGraph(DOTParser.GraphContext ctx) {
		System.out.println("Start recognizing a digraph");
	}
	/**
	 * {@inheritDoc}
	 *
	 * <p>The default implementation does nothing.</p>
	 */
	@Override public void exitGraph(DOTParser.GraphContext ctx) {
		System.out.println("Finish recognizing a digraph");
	}
	/**
	 * {@inheritDoc}
	 *
	 * <p>The default implementation does nothing.</p>
	 */
	@Override public void enterStmt_list(DOTParser.Stmt_listContext ctx) {
		System.out.println("Start recognizing a statement list");
	}
	/**
	 * {@inheritDoc}
	 *
	 * <p>The default implementation does nothing.</p>
	 */
	@Override public void exitStmt_list(DOTParser.Stmt_listContext ctx) {
		System.out.println("Finish recognizing a statement list");
	}
	/**
	 * {@inheritDoc}
	 *
	 * <p>The default implementation does nothing.</p>
	 */
	@Override public void enterStmt(DOTParser.StmtContext ctx) {
		System.out.println("Start recognizing a statement");
	}
	/**
	 * {@inheritDoc}
	 *
	 * <p>The default implementation does nothing.</p>
	 */
	@Override public void exitStmt(DOTParser.StmtContext ctx) {
		System.out.println("Finish recognizing a statement");
	}
	/**
	 * {@inheritDoc}
	 *
	 * <p>The default implementation does nothing.</p>
	 */
	@Override public void enterAttr_stmt(DOTParser.Attr_stmtContext ctx) {
		System.out.println("Start recognizing an attribute statement");
	}
	/**
	 * {@inheritDoc}
	 *
	 * <p>The default implementation does nothing.</p>
	 */
	@Override public void exitAttr_stmt(DOTParser.Attr_stmtContext ctx) {
		System.out.println("Finish recognizing an attribute statement");
	}
	/**
	 * {@inheritDoc}
	 *
	 * <p>The default implementation does nothing.</p>
	 */
	@Override public void enterAttr_list(DOTParser.Attr_listContext ctx) {
		System.out.println("Start recognizing an attribute list");
	}
	/**
	 * {@inheritDoc}
	 *
	 * <p>The default implementation does nothing.</p>
	 */
	@Override public void exitAttr_list(DOTParser.Attr_listContext ctx) {
		System.out.println("Finish recognizing an attribute list");
	}
	/**
	 * {@inheritDoc}
	 *
	 * <p>The default implementation does nothing.</p>
	 */
	@Override public void enterA_list(DOTParser.A_listContext ctx) {
		System.out.println("enterA_list");
	}
	/**
	 * {@inheritDoc}
	 *
	 * <p>The default implementation does nothing.</p>
	 */
	@Override public void exitA_list(DOTParser.A_listContext ctx) {
		System.out.println("exitA_list");
	}
	/**
	 * {@inheritDoc}
	 *
	 * <p>The default implementation does nothing.</p>
	 */
	@Override public void enterEdge_stmt(DOTParser.Edge_stmtContext ctx) {
		System.out.println("Start recognizing an edge statement");
	}
	/**
	 * {@inheritDoc}
	 *
	 * <p>The default implementation does nothing.</p>
	 */
	@Override public void exitEdge_stmt(DOTParser.Edge_stmtContext ctx) {
		System.out.println("Finish recognizing an edge statement");
	}
	/**
	 * {@inheritDoc}
	 *
	 * <p>The default implementation does nothing.</p>
	 */
	@Override public void enterEdgeRHS(DOTParser.EdgeRHSContext ctx) {
		System.out.println("enterEdgeRHS");
	}
	/**
	 * {@inheritDoc}
	 *
	 * <p>The default implementation does nothing.</p>
	 */
	@Override public void exitEdgeRHS(DOTParser.EdgeRHSContext ctx) {
		System.out.println("exitEdgeRHS");
	}
	/**
	 * {@inheritDoc}
	 *
	 * <p>The default implementation does nothing.</p>
	 */
	@Override public void enterEdgeop(DOTParser.EdgeopContext ctx) {
		System.out.println("enterEdgeop");
	}
	/**
	 * {@inheritDoc}
	 *
	 * <p>The default implementation does nothing.</p>
	 */
	@Override public void exitEdgeop(DOTParser.EdgeopContext ctx) {
		System.out.println("exitEdgeop");
	}
	/**
	 * {@inheritDoc}
	 *
	 * <p>The default implementation does nothing.</p>
	 */
	@Override public void enterNode_stmt(DOTParser.Node_stmtContext ctx) {
		System.out.println("Start recognizing a node statement");
	}
	/**
	 * {@inheritDoc}
	 *
	 * <p>The default implementation does nothing.</p>
	 */
	@Override public void exitNode_stmt(DOTParser.Node_stmtContext ctx) {
		System.out.println("Finish recognizing a node statement");
	}
	/**
	 * {@inheritDoc}
	 *
	 * <p>The default implementation does nothing.</p>
	 */
	@Override public void enterNode_id(DOTParser.Node_idContext ctx) {
		System.out.println("Start recognizing a node ID");
	}
	/**
	 * {@inheritDoc}
	 *
	 * <p>The default implementation does nothing.</p>
	 */
	@Override public void exitNode_id(DOTParser.Node_idContext ctx) {
		System.out.println("Finish recognizing a node ID");
	}
	/**
	 * {@inheritDoc}
	 *
	 * <p>The default implementation does nothing.</p>
	 */
	@Override public void enterPort(DOTParser.PortContext ctx) {
		System.out.println("enterPort");
	}
	/**
	 * {@inheritDoc}
	 *
	 * <p>The default implementation does nothing.</p>
	 */
	@Override public void exitPort(DOTParser.PortContext ctx) {
		System.out.println("exitPort");
	}
	/**
	 * 	 * {@inheritDoc}
	 *
	 * <p>The default implementation does nothing.</p>
	 */
	@Override public void enterSubgraph(DOTParser.SubgraphContext ctx) {
		System.out.println("Start recognizing a subgraph");
	}
	/**
	 * {@inheritDoc}
	 *
	 * <p>The default implementation does nothing.</p>
	 */
	@Override public void exitSubgraph(DOTParser.SubgraphContext ctx) {
		System.out.println("Finish recognizing a subgraph");
	}
	/**
	 * {@inheritDoc}
	 *
	 * <p>The default implementation does nothing.</p>
	 */
	@Override public void enterId(DOTParser.IdContext ctx) {
		System.out.println("Start recognizing an ID");
	}
	/**
	 * {@inheritDoc}
	 *
	 * <p>The default implementation does nothing.</p>
	 */
	@Override public void exitId(DOTParser.IdContext ctx) {
		System.out.println("Finish recognizing an ID");
	}

	/**
	 * {@inheritDoc}
	 *
	 * <p>The default implementation does nothing.</p>
	 */
	@Override public void enterEveryRule(ParserRuleContext ctx) { }
	/**
	 * {@inheritDoc}
	 *
	 * <p>The default implementation does nothing.</p>
	 */
	@Override public void exitEveryRule(ParserRuleContext ctx) { }
	/**
	 * {@inheritDoc}
	 *
	 * <p>The default implementation does nothing.</p>
	 */
	@Override public void visitTerminal(TerminalNode node) { }
	/**
	 * {@inheritDoc}
	 *
	 * <p>The default implementation does nothing.</p>
	 */
	@Override public void visitErrorNode(ErrorNode node) { }
}
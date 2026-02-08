// Generated from C:/Users/natal/IdeaProjects/CourseProject/src\DOT.g4 by ANTLR 4.9.2

import org.antlr.v4.runtime.ParserRuleContext;
import org.antlr.v4.runtime.tree.ErrorNode;
import org.antlr.v4.runtime.tree.TerminalNode;

/**
 * This class provides an empty implementation of {@link DOTListener},
 * which can be extended to create a listener which only needs to handle a subset
 * of the available methods.
 */

public class DOTPrettyPrintListener implements DOTListener {
	public Boolean indent = false;
	/**
	 * {@inheritDoc}
	 *
	 * <p>The default implementation does nothing.</p>
	 */
	@Override public void enterGraph(DOTParser.GraphContext ctx) {
		//System.out.print("enterGraph");
	}
	/**
	 * {@inheritDoc}
	 *
	 * <p>The default implementation does nothing.</p>
	 */
	@Override public void exitGraph(DOTParser.GraphContext ctx) {
		//System.out.print("exitGraph");
	}
	/**
	 * {@inheritDoc}
	 *
	 * <p>The default implementation does nothing.</p>
	 */
	@Override public void enterStmt_list(DOTParser.Stmt_listContext ctx) {
		System.out.println();
	}
	/**
	 * {@inheritDoc}
	 *
	 * <p>The default implementation does nothing.</p>
	 */
	@Override public void exitStmt_list(DOTParser.Stmt_listContext ctx) {
		if(indent)
			System.out.print("  ");
		//System.out.print("exitStmt_list");
	}
	/**
	 * {@inheritDoc}
	 *
	 * <p>The default implementation does nothing.</p>
	 */
	@Override public void enterStmt(DOTParser.StmtContext ctx) {
		//if (indent)
		//	System.out.print(" ");
		System.out.print("  ");
	}
	/**
	 * {@inheritDoc}
	 *
	 * <p>The default implementation does nothing.</p>
	 */
	@Override public void exitStmt(DOTParser.StmtContext ctx) {
		//System.out.print("exitStmt");
	}
	/**
	 * {@inheritDoc}
	 *
	 * <p>The default implementation does nothing.</p>
	 */
	@Override public void enterAttr_stmt(DOTParser.Attr_stmtContext ctx) {
		System.out.print("enterAttr_stmt");
	}
	/**
	 * {@inheritDoc}
	 *
	 * <p>The default implementation does nothing.</p>
	 */
	@Override public void exitAttr_stmt(DOTParser.Attr_stmtContext ctx) {
		System.out.print("exitAttr_stmt");
	}
	/**
	 * {@inheritDoc}
	 *
	 * <p>The default implementation does nothing.</p>
	 */
	@Override public void enterAttr_list(DOTParser.Attr_listContext ctx) {
		System.out.print(" ");
	}
	/**
	 * {@inheritDoc}
	 *
	 * <p>The default implementation does nothing.</p>
	 */
	@Override public void exitAttr_list(DOTParser.Attr_listContext ctx) {
		//System.out.print("exitAttr_list");
	}
	/**
	 * {@inheritDoc}
	 *
	 * <p>The default implementation does nothing.</p>
	 */
	@Override public void enterA_list(DOTParser.A_listContext ctx) {
		//System.out.print("enterA_list");
	}
	/**
	 * {@inheritDoc}
	 *
	 * <p>The default implementation does nothing.</p>
	 */
	@Override public void exitA_list(DOTParser.A_listContext ctx) {
		//System.out.print("exitA_list");
	}
	/**
	 * {@inheritDoc}
	 *
	 * <p>The default implementation does nothing.</p>
	 */
	@Override public void enterEdge_stmt(DOTParser.Edge_stmtContext ctx) {
		//System.out.print("enterEdge_stmt");
		if(indent)
			System.out.print(" ");
	}
	/**
	 * {@inheritDoc}
	 *
	 * <p>The default implementation does nothing.</p>
	 */
	@Override public void exitEdge_stmt(DOTParser.Edge_stmtContext ctx) {
		//System.out.print("exitEdge_stmt");
	}
	/**
	 * {@inheritDoc}
	 *
	 * <p>The default implementation does nothing.</p>
	 */
	@Override public void enterEdgeRHS(DOTParser.EdgeRHSContext ctx) {

	}
	/**
	 * {@inheritDoc}
	 *
	 * <p>The default implementation does nothing.</p>
	 */
	@Override public void exitEdgeRHS(DOTParser.EdgeRHSContext ctx) {
		//System.out.print("exitEdgeRHS");
	}
	/**
	 * {@inheritDoc}
	 *
	 * <p>The default implementation does nothing.</p>
	 */
	@Override public void enterEdgeop(DOTParser.EdgeopContext ctx) {
		System.out.print(" ");
	}
	/**
	 * {@inheritDoc}
	 *
	 * <p>The default implementation does nothing.</p>
	 */
	@Override public void exitEdgeop(DOTParser.EdgeopContext ctx) {
		//System.out.print("exitEdgeop");
	}
	/**
	 * {@inheritDoc}
	 *
	 * <p>The default implementation does nothing.</p>
	 */
	@Override public void enterNode_stmt(DOTParser.Node_stmtContext ctx) {
		System.out.print("enterNode_stmt");
	}
	/**
	 * {@inheritDoc}
	 *
	 * <p>The default implementation does nothing.</p>
	 */
	@Override public void exitNode_stmt(DOTParser.Node_stmtContext ctx) {
		System.out.print("exitNode_stmt");
	}
	/**
	 * {@inheritDoc}
	 *
	 * <p>The default implementation does nothing.</p>
	 */
	@Override public void enterNode_id(DOTParser.Node_idContext ctx) {
		System.out.print(" ");
	}
	/**
	 * {@inheritDoc}
	 *
	 * <p>The default implementation does nothing.</p>
	 */
	@Override public void exitNode_id(DOTParser.Node_idContext ctx) {
		//System.out.print("exitNode_id");
	}
	/**
	 * {@inheritDoc}
	 *
	 * <p>The default implementation does nothing.</p>
	 */
	@Override public void enterPort(DOTParser.PortContext ctx) {
		System.out.print("enterPort");
	}
	/**
	 * {@inheritDoc}
	 *
	 * <p>The default implementation does nothing.</p>
	 */
	@Override public void exitPort(DOTParser.PortContext ctx) {
		//System.out.print("exitPort");
	}
	/**
	 * 	 * {@inheritDoc}
	 *
	 * <p>The default implementation does nothing.</p>
	 */
	@Override public void enterSubgraph(DOTParser.SubgraphContext ctx) {
		//System.out.print(" ");
		indent = true;
	}
	/**
	 * {@inheritDoc}
	 *
	 * <p>The default implementation does nothing.</p>
	 */
	@Override public void exitSubgraph(DOTParser.SubgraphContext ctx) {
		System.out.println();
		indent = false;
	}
	/**
	 * {@inheritDoc}
	 *
	 * <p>The default implementation does nothing.</p>
	 */
	@Override public void enterId(DOTParser.IdContext ctx) {
		if (ctx.toString().equals("[32]") || ctx.toString().equals("[116 55 39 36]")
				|| ctx.toString().equals("[72 62 87 49 39 122 55 39 36]"))
			System.out.print(" ");
		//System.out.print(ctx);
	}
	/**
	 * {@inheritDoc}
	 *
	 * <p>The default implementation does nothing.</p>
	 */
	@Override public void exitId(DOTParser.IdContext ctx) {
		if (ctx.toString().equals("[32]") || ctx.toString().equals("[116 55 39 36]")
				|| ctx.toString().equals("[70 62 87 49 39 122 55 39 36]"))
			System.out.print(" ");
		//System.out.print(ctx);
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
	@Override public void visitTerminal(TerminalNode node) {
		System.out.print(node);
		if (node.getSymbol().getType() == 3)
			System.out.println();
		else if (node.getSymbol().getType() == 7)
			System.out.print(" ");
	}
	/**
	 * {@inheritDoc}
	 *
	 * <p>The default implementation does nothing.</p>
	 */
	@Override public void visitErrorNode(ErrorNode node) { System.out.println(node);}

}
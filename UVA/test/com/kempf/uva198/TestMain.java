package com.kempf.uva198;

import junit.framework.TestCase;

import com.kempf.uva198.Main.CycleDetector;
import com.kempf.uva198.Main.Expression;
import com.kempf.uva198.Main.SymbolTable;

/**
 * @author anacharsis 
 * born on - Mar 25, 2015
 */

public class TestMain extends TestCase {

	public void testSimpleExpressionParser() {
		Main main = new Main();
		SymbolTable symbols = new SymbolTable();
		Expression expression = main.parseExpression( "44", symbols );
		assertEquals( 44, expression.getValue() );

		expression = main.parseExpression( "444", symbols );
		assertEquals( 444, expression.getValue() );

		expression = main.parseExpression( "46574", symbols );
		assertEquals( 46574, expression.getValue() );

		expression = main.parseExpression( "7", symbols );
		assertEquals( 7, expression.getValue() );

		expression = main.parseExpression( "-7", symbols );
		assertEquals( -7, expression.getValue() );

		expression = main.parseExpression( "-354", symbols );
		assertEquals( -354, expression.getValue() );

		expression = main.parseExpression( "(354)", symbols );
		assertEquals( 354, expression.getValue() );

		expression = main.parseExpression( "(-354)", symbols );
		assertEquals( -354, expression.getValue() );
	}

	public void testBinaryExpressionParser() {
		Main main = new Main();
		SymbolTable symbols = new SymbolTable();
		Expression expression = main.parseExpression( "4+44", symbols );
		assertTrue( expression.canEvaluate() );
		assertEquals( 48, expression.getValue() );

		expression = main.parseExpression( "(4+44)", symbols );
		assertEquals( 48, expression.getValue() );

		expression = main.parseExpression( "((4+44))", symbols );
		assertEquals( 48, expression.getValue() );

		expression = main.parseExpression( "4-44", symbols );
		assertEquals( -40, expression.getValue() );

		expression = main.parseExpression( "4--44", symbols );
		assertEquals( 48, expression.getValue() );

		expression = main.parseExpression( "4*4", symbols );
		assertEquals( 16, expression.getValue() );

		expression = main.parseExpression( "4*-4", symbols );
		assertEquals( -16, expression.getValue() );
	}

	public void testParenthesizedExpressionParser() {
		Main main = new Main();
		SymbolTable symbols = new SymbolTable();
		Expression expression = main.parseExpression( "(4-8)*(2--4)", symbols );
		assertEquals( -24, expression.getValue() );

		expression = main.parseExpression( "1-(4-8)*(2--4)", symbols );
		assertEquals( 25, expression.getValue() );
	}

	public void testVariableExpression() {
		Main main = new Main();
		SymbolTable symbols = new SymbolTable();
		Expression expression = main.parseExpression( "AB*12", symbols );
		assertFalse( expression.canEvaluate() );

		symbols.assign( "AB", main.parseExpression( "5", symbols ) );

		assertTrue( expression.canEvaluate() );
		assertEquals( 60, expression.getValue() );

		symbols.reset();
		assertFalse( expression.canEvaluate() );
	}

	public void testVariableExpressionLongNames() {
		Main main = new Main();
		SymbolTable symbols = new SymbolTable();
		Expression expression = main.parseExpression( "Ramshackle*A123456789101112131415", symbols );
		assertFalse( expression.canEvaluate() );

		symbols.assign( "Ramshackle", main.parseExpression( "-3", symbols ) );
		assertFalse( expression.canEvaluate() );
		symbols.assign( "A123456789101112131415", main.parseExpression( "17", symbols ) );
		assertTrue( expression.canEvaluate() );
		assertEquals( -51, expression.getValue() );
	}

	public void testDependencies() {
		Main main = new Main();
		SymbolTable symbols = new SymbolTable();
		symbols.assign( "Ramshackle", main.parseExpression( "-3", symbols ) );

		assertEquals( 0, symbols.getVariable( "Ramshackle" ).getExpression().getDependencies().size() );

		symbols.assign( "Ramshackle", main.parseExpression( "A+B*C", symbols ) );
		assertEquals( 3, symbols.getVariable( "Ramshackle" ).getExpression().getDependencies().size() );
	}

	public void testTransitiveClosure() {
		Main main = new Main();
		SymbolTable symbols = new SymbolTable();
		CycleDetector cycleCheck = new CycleDetector( symbols );
		symbols.assign( "Ramshackle", main.parseExpression( "-3", symbols ) );

		assertEquals( 0, cycleCheck.getTransitiveClosure( "Ramshackle" ).size() );

		symbols.assign( "Ramshackle", main.parseExpression( "A", symbols ) );
		assertEquals( 1, cycleCheck.getTransitiveClosure( "Ramshackle" ).size() );
		symbols.assign( "Ramshackle", main.parseExpression( "A+A+A", symbols ) );
		assertEquals( 1, cycleCheck.getTransitiveClosure( "Ramshackle" ).size() );

		symbols.assign( "Ramshackle", main.parseExpression( "A+B", symbols ) );
		assertEquals( 2, cycleCheck.getTransitiveClosure( "Ramshackle" ).size() );
		symbols.assign( "B", main.parseExpression( "1", symbols ) );
		assertEquals( 2, cycleCheck.getTransitiveClosure( "Ramshackle" ).size() );

		symbols.assign( "B", main.parseExpression( "C+D", symbols ) );
		assertEquals( 4, cycleCheck.getTransitiveClosure( "Ramshackle" ).size() );

		symbols.assign( "A", main.parseExpression( "ten+ram", symbols ) );
		assertEquals( 6, cycleCheck.getTransitiveClosure( "Ramshackle" ).size() );

		symbols.assign( "A", main.parseExpression( "2293", symbols ) );
		assertEquals( 4, cycleCheck.getTransitiveClosure( "Ramshackle" ).size() );
	}

	public void testCycles() {
		Main main = new Main();
		SymbolTable symbols = new SymbolTable();
		CycleDetector cycleCheck = new CycleDetector( symbols );
		symbols.assign( "Ramshackle", main.parseExpression( "-3", symbols ) );

		assertFalse( cycleCheck.hasCycle( "Ramshackle" ) );

		symbols.assign( "Ramshackle", main.parseExpression( "A+B", symbols ) );
		assertFalse( cycleCheck.hasCycle( "Ramshackle" ) );

		symbols.assign( "Ramshackle", main.parseExpression( "Ramshackle+B", symbols ) );
		assertTrue( cycleCheck.hasCycle( "Ramshackle" ) );
		
		symbols.assign( "W", main.parseExpression( "X+Y", symbols ) );
		symbols.assign( "X", main.parseExpression( "A+B", symbols ) );
		symbols.assign( "Y", main.parseExpression( "A+B", symbols ) );
		assertFalse( cycleCheck.hasCycle( "W" ) );
		
		symbols.assign( "Y", main.parseExpression( "W+C*E", symbols ) );
		assertTrue( cycleCheck.hasCycle( "W" ) );
		
		symbols.reset();
		symbols.assign( "A", main.parseExpression( "B", symbols ) );
		symbols.assign( "B", main.parseExpression( "C", symbols ) );
		symbols.assign( "C", main.parseExpression( "D", symbols ) );
		symbols.assign( "D", main.parseExpression( "F", symbols ) );
		assertFalse( cycleCheck.hasCycle( "A" ) );
		
		symbols.assign( "F", main.parseExpression( "A", symbols ) );
		assertTrue( cycleCheck.hasCycle( "A" ) );
		assertTrue( cycleCheck.hasCycle( "B" ) );
		assertTrue( cycleCheck.hasCycle( "F" ) );
		
		symbols.reset();
		symbols.assign( "a", main.parseExpression( "b-b", symbols ) );
		symbols.assign( "b", main.parseExpression( "a", symbols ) );
		assertTrue( cycleCheck.hasCycle( "a" ) );
	}
}

package com.kempf.uva198;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.StringTokenizer;

import com.kempf.uva198.ArithmeticEvaluation.BinaryExpression;
import com.kempf.uva198.ArithmeticEvaluation.BinaryOperator;

class Main {

	private static final String RESET = "RESET";
	private static final String PRINT = "PRINT";
	private static final String UNDEF = "UNDEF";

	void solve() throws IOException {
		String input;
		StringTokenizer tokenizer;

		SymbolTable symbols = new SymbolTable();
		while ( ( input = readNextNonEmptyLine() ) != null ) {
			input = input.trim();

			if ( input.equals( RESET ) ) {
				symbols.reset();
			} else if ( input.startsWith( PRINT ) ) {
				tokenizer = new StringTokenizer( input );
				tokenizer.nextToken();
				Variable variable = symbols.getVariable( tokenizer.nextToken() );

				if ( variable.canEvaluate() ) {
					System.out.println( variable.getValue() );
				} else {
					System.out.println( UNDEF );
				}
			} else {

			}
		}
	}

	protected static class SymbolTable {
		private Map<String, Variable> symbolToVariable = new HashMap<String, Variable>();

		public void assign( String name, Expression expression ) {
			getVariable( name ).setExpression( expression );
		}

		public boolean isEvaluated( String variableName ) {
			Variable variable = symbolToVariable.get( variableName );

			if ( variable != null ) {
				return variable.canEvaluate();
			}

			return false;
		}

		public void reset() {
			symbolToVariable.clear();
		}

		public Variable getVariable( String name ) {
			Variable variable = symbolToVariable.get( name );

			if ( variable == null ) {
				variable = new Variable();
				symbolToVariable.put( name, variable );
			}

			return variable;
		}

	}

	protected static interface Expression {

		public boolean canEvaluate();

		public int getValue();

		public List<String> getDependencies();

	}

	protected static class ConstantExpression implements Expression {
		private static final List<String> EMPTY = new ArrayList<String>();

		private int value;

		public ConstantExpression( int value ) {
			this.value = value;
		}

		@Override
		public boolean canEvaluate() {
			return true;
		}

		@Override
		public int getValue() {
			return value;
		}

		@Override
		public List<String> getDependencies() {
			return EMPTY;
		}

	}

	protected static class CompositeExpression implements Expression {
		private SymbolTable symbols;

		public CompositeExpression( SymbolTable symbols ) {
			this.symbols = symbols;
		}

		@Override
		public boolean canEvaluate() {
			// TODO Auto-generated method stub
			return false;
		}

		@Override
		public int getValue() {
			// TODO Auto-generated method stub
			return 0;
		}

		@Override
		public List<String> getDependencies() {
			// TODO Auto-generated method stub
			return null;
		}

	}

	protected static class Variable {
		private Expression expression;

		public void setExpression( Expression expression ) {
			this.expression = expression;
		}

		public boolean canEvaluate() {
			return expression.canEvaluate();
		}

		public int getValue() {
			return expression.getValue();
		}

	}

	protected static class AST {

	}

	protected static enum BinaryOperator {
		ADD( '+', 1 ) {
			public int eval( int leftValue, int rightValue ) {
				return leftValue + rightValue;
			}
		},
		SUB( '-', 1 ) {
			public int eval( int leftValue, int rightValue ) {
				return leftValue - rightValue;
			}
		},
		MUL( '*', 2 ) {
			public int eval( int leftValue, int rightValue ) {
				return leftValue * rightValue;
			}
		},
		DIV( '/', 2 ) {
			public int eval( int leftValue, int rightValue ) {
				return leftValue / rightValue;
			}
		};

		public final char symbol;
		public final int precedence;

		private BinaryOperator( char symbol, int precedence ) {
			this.symbol = symbol;
			this.precedence = precedence;
		}

		public abstract int eval( int leftValue, int rightValue );
	}

	protected static interface Evaluable {

		public int eval();

	}

	protected static class UnaryEvaluation implements Evaluable {

		@Override
		public int eval() {
			return 0;
		}

	}

	protected static class BinaryEvaluation implements Evaluable {
		public final Evaluable leftOperand;
		public final BinaryOperator operator;
		public final Evaluable rightOperand;

		public BinaryEvaluation( Evaluable leftOperand, BinaryOperator operator, Evaluable rightOperand ) {
			this.leftOperand = leftOperand;
			this.operator = operator;
			this.rightOperand = rightOperand;
		}

		public int eval() {
			return operator.eval( leftOperand.eval(), rightOperand.eval() );
		}

		public String toString() {
			return "(" + leftOperand + " " + operator.symbol + " " + rightOperand + ")";
		}
	}

	private String readNextNonEmptyLine() throws IOException {
		String input = Main.readln();

		while ( input.trim().isEmpty() ) {
			input = Main.readln();
		}

		return input;
	}

	private static BufferedReader br = new BufferedReader( new InputStreamReader( System.in ), 65536 );

	static String readln() throws IOException {
		return br.readLine();
	}

	public static void main( String args[] ) {
		Main solver = new Main();

		try {
			solver.solve();
		} catch ( Throwable t ) {
			t.printStackTrace();
		}
	}

}

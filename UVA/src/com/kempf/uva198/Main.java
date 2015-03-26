package com.kempf.uva198;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.Stack;
import java.util.StringTokenizer;

import com.kempf.uva198.ArithmeticEvaluation.Parentheses;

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

		public Set<String> getDependencies();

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

	protected static enum BinaryOperator {
		RIGHT( ')', 3 ) {
			public int eval( int leftValue, int rightValue ) {
				return 0;
			}
		},
		LEFT( '(', 3 ) {
			public int eval( int leftValue, int rightValue ) {
				return 0;
			}
		},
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
		};

		public final char symbol;
		public final int precedence;

		private BinaryOperator( char symbol, int precedence ) {
			this.symbol = symbol;
			this.precedence = precedence;
		}

		public abstract int eval( int leftValue, int rightValue );
	}

	protected static class VariableExpression implements Expression {
		private final SymbolTable symbols;
		private final String variableName;
		private final Set<String> dependencies = new HashSet<String>();

		public VariableExpression( SymbolTable symbols, String variableName ) {
			this.symbols = symbols;
			this.variableName = variableName;

			dependencies.add( variableName );
		}

		@Override
		public boolean canEvaluate() {
			return symbols.getVariable( variableName ).canEvaluate();
		}

		@Override
		public int getValue() {
			return symbols.getVariable( variableName ).getValue();
		}

		@Override
		public Set<String> getDependencies() {
			return dependencies;
		}

	}

	protected static class ConstantExpression implements Expression {
		private static final Set<String> NO_DEPENDENCIES = new HashSet<String>();
		private final int value;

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
		public Set<String> getDependencies() {
			return NO_DEPENDENCIES;
		}

	}

	protected static class BinaryExpression implements Expression {
		private final Expression leftOperand;
		private final BinaryOperator operator;
		private final Expression rightOperand;
		private final Set<String> dependencies = new HashSet<String>();

		public BinaryExpression( Expression leftOperand, BinaryOperator operator, Expression rightOperand ) {
			this.leftOperand = leftOperand;
			this.operator = operator;
			this.rightOperand = rightOperand;

			buildDependencyList();
		}

		public String toString() {
			return "(" + leftOperand + " " + operator.symbol + " " + rightOperand + ")";
		}

		@Override
		public boolean canEvaluate() {
			return leftOperand.canEvaluate() && rightOperand.canEvaluate();
		}

		@Override
		public int getValue() {
			return operator.eval( leftOperand.getValue(), rightOperand.getValue() );
		}

		@Override
		public Set<String> getDependencies() {
			return dependencies;
		}

		private void buildDependencyList() {
			dependencies.addAll( leftOperand.getDependencies() );
			dependencies.addAll( rightOperand.getDependencies() );
		}
	}

	private void createNewOperand( BinaryOperator operator, Stack<Expression> operands ) {
		Expression rightOperand = operands.pop();
		operands.push( new BinaryExpression( operands.pop(), operator, rightOperand ) );
		return;
	}

	protected Expression parseExpression( String inputString ) {
		int curIndex = 0;
		boolean afterOperand = false;
		Stack<Expression> operands = new Stack<Expression>();
		Stack<BinaryOperator> operators = new Stack<BinaryOperator>();
		inputStringLoop: while ( curIndex < inputString.length() ) {
			int startIndex = curIndex;
			char c = inputString.charAt( curIndex++ );

			if ( Character.isWhitespace( c ) ) {
				continue;
			}

			if ( afterOperand ) {
				if ( c == ')' ) {
					BinaryOperator operator = null;
					while ( !operators.isEmpty() && ( ( operator = operators.pop() ) != BinaryOperator.LEFT ) )
						createNewOperand( operator, operands );
					continue;
				}

				afterOperand = false;
				for ( BinaryOperator operator : BinaryOperator.values() ) {
					if ( c == operator.symbol ) {
						while ( !operators.isEmpty() && ( operators.peek() != BinaryOperator.LEFT )
								&& ( operators.peek() ).precedence >= operator.precedence ) {
							createNewOperand( operators.pop(), operands );
						}

						operators.push( operator );
						continue inputStringLoop;
					}
				}
				throw new IllegalArgumentException();
			}

			if ( c == '(' ) {
				operators.push( BinaryOperator.LEFT );
				continue;
			}

			afterOperand = true;
			while ( curIndex < inputString.length() ) {
				c = inputString.charAt( curIndex );

				if ( ( ( c < '0' ) || ( c > '9' ) ) && ( c != '.' ) )
					break;
				curIndex++;
			}

			operands.push( new ConstantExpression( Integer.parseInt( inputString.substring( startIndex, curIndex ) ) ) );
		}

		while ( !operators.isEmpty() ) {
			Object operator = operators.pop();
			if ( operator == Parentheses.LEFT )
				throw new IllegalArgumentException();
			createNewOperand( (BinaryOperator) operator, operands );
		}
		
		Expression expression = operands.pop();
		if ( !operands.isEmpty() ) {
			throw new IllegalArgumentException();
		}

		return expression;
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

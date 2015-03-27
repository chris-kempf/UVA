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
				String varName = tokenizer.nextToken();
				Variable variable = symbols.getVariable( varName );

				if ( symbols.canEvaluate( varName ) ) {
					System.out.println( variable.getValue() );
				} else {
					System.out.println( UNDEF );
				}
			} else {
				String[] assignment = input.split( ":=" );
				String variableName = assignment[0].trim();
				String expression = assignment[1].trim();
				symbols.assign( variableName, parseExpression( expression, symbols ) );
			}
		}
	}

	protected static class CycleDetector {
		private SymbolTable symbols;

		public CycleDetector( SymbolTable symbols ) {
			this.symbols = symbols;
		}

		public boolean hasCycle( String startVariable ) {
			Set<String> referencedVariables = getTransitiveClosure( startVariable );

			for ( String dfsStartNode : referencedVariables ) {
				Stack<String> dfsStack = new Stack<String>();
				dfsStack.push( dfsStartNode );
				Set<String> visited = new HashSet<String>();

				while ( !dfsStack.isEmpty() ) {
					String currentStartNode = dfsStack.pop();
					visited.add( currentStartNode );
					Set<String> reachableFromCurrentNode = symbols.getVariable( currentStartNode ).getExpression().getDependencies();

					for ( String nextNode : reachableFromCurrentNode ) {
						if ( nextNode.equals( dfsStartNode ) ) {
							return true;
						}

						if ( !visited.contains( nextNode ) ) {
							dfsStack.push( currentStartNode );
							dfsStack.push( nextNode );
							continue;
						}
					}
				}
			}
			return false;
		}

		protected Set<String> getTransitiveClosure( String variable ) {
			Set<String> transitiveClosure = new HashSet<String>();
			Set<String> needDependencyFor = new HashSet<String>();
			needDependencyFor.add( variable );
			Set<String> seen = new HashSet<String>();

			while ( !needDependencyFor.isEmpty() ) {
				Set<String> nextDependencyBatch = new HashSet<String>();

				for ( String currentVar : needDependencyFor ) {
					if ( seen.contains( currentVar ) ) {
						continue;
					}

					Expression expression = symbols.getVariable( currentVar ).getExpression();

					if ( expression != null ) {
						nextDependencyBatch.addAll( expression.getDependencies() );
						transitiveClosure.addAll( expression.getDependencies() );
					} else {
						transitiveClosure.add( currentVar );
					}

					seen.add( currentVar );
				}

				needDependencyFor = nextDependencyBatch;
			}

			return transitiveClosure;
		}
	}

	protected static class SymbolTable {
		private Map<String, Variable> symbolToVariable = new HashMap<String, Variable>();
		private CycleDetector cycleCheck = new CycleDetector( this );

		public void assign( String name, Expression expression ) {
			getVariable( name ).setExpression( expression );
		}

		public boolean canEvaluate( String variableName ) {
			if ( hasCycle( variableName ) ) {
				return false;
			}

			return getVariable( variableName ).canEvaluate();
		}

		private boolean hasCycle( String variableName ) {
			return cycleCheck.hasCycle( variableName );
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
		private Expression expression = new EmptyExpression();

		public void setExpression( Expression expression ) {
			this.expression = expression;
		}

		public Expression getExpression() {
			return expression;
		}

		public boolean canEvaluate() {
			return expression == null ? false : expression.canEvaluate();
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

	protected static class EmptyExpression implements Expression {
		private static final Set<String> NO_DEPENDENCIES = new HashSet<String>();

		@Override
		public boolean canEvaluate() {
			return false;
		}

		@Override
		public int getValue() {
			return 0;
		}

		@Override
		public Set<String> getDependencies() {
			return NO_DEPENDENCIES;
		}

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
			Variable variable = symbols.getVariable( variableName );

			if ( variable == null ) {
				return false;
			}

			return variable.canEvaluate();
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

	protected Expression parseExpression( String expressionString, SymbolTable symbols ) {
		int curIndex = 0;
		boolean afterOperand = false;
		Stack<Expression> operands = new Stack<Expression>();
		Stack<BinaryOperator> operators = new Stack<BinaryOperator>();

		inputStringLoop: while ( curIndex < expressionString.length() ) {
			int startIndex = curIndex;
			char c = expressionString.charAt( curIndex++ );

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
			if ( curIndex < expressionString.length() ) {
				c = expressionString.charAt( startIndex );

				ParseResult parseResult = null;

				if ( c == '-' || Character.isDigit( c ) ) {
					parseResult = parseNumber( startIndex, expressionString );
				} else {
					parseResult = parseIdentifier( startIndex, expressionString, symbols );
				}

				operands.push( parseResult.expression );
				curIndex = parseResult.idx;
			} else {
				c = expressionString.charAt( startIndex );
				ParseResult parseResult = null;

				if ( Character.isDigit( c ) ) {
					parseResult = parseNumber( startIndex, expressionString );
				} else {
					parseResult = parseIdentifier( startIndex, expressionString, symbols );
				}

				operands.push( parseResult.expression );
				curIndex = parseResult.idx;
			}
		}

		while ( !operators.isEmpty() ) {
			BinaryOperator operator = operators.pop();

			if ( operator == BinaryOperator.LEFT ) {
				throw new IllegalArgumentException();
			}

			createNewOperand( operator, operands );
		}

		Expression expression = operands.pop();
		if ( !operands.isEmpty() ) {
			throw new IllegalArgumentException();
		}

		return expression;
	}

	private ParseResult parseIdentifier( int idx, String exp, SymbolTable symbols ) {
		String varName = "";
		char cur;
		int len = exp.length();

		while ( idx < len ) {
			cur = exp.charAt( idx );

			if ( Character.isDigit( cur ) || Character.isAlphabetic( cur ) ) {
				varName += cur;
			} else {
				return new ParseResult( idx, new VariableExpression( symbols, varName ) );
			}

			++idx;
		}

		return new ParseResult( idx + 1, new VariableExpression( symbols, varName ) );
	}

	private ParseResult parseNumber( int idx, String exp ) {
		String num = "";
		char cur;
		int len = exp.length();
		boolean first = true;

		while ( idx < len ) {
			cur = exp.charAt( idx );

			if ( cur == '-' ) {
				if ( first ) {
					num += cur;
				} else {
					return new ParseResult( idx, new ConstantExpression( Integer.parseInt( num ) ) );
				}
			} else if ( Character.isDigit( cur ) ) {
				num += cur;
			} else {
				return new ParseResult( idx, new ConstantExpression( Integer.parseInt( num ) ) );
			}

			first = false;
			++idx;
		}

		return new ParseResult( idx + 1, new ConstantExpression( Integer.parseInt( num ) ) );
	}

	private static class ParseResult {
		private final int idx;
		private final Expression expression;

		public ParseResult( int idx, Expression expression ) {
			this.idx = idx;
			this.expression = expression;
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

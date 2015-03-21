package com.kempf.uva198;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Stack;

class Main {

	void solve() throws IOException {
		String expression;
		Tokenizer tokenizer = new Tokenizer();
		Parser parser = new Parser();

		while ( ( expression = Main.readln() ) != null ) {
			if ( expression.trim().startsWith( "#" ) ) {
				break;
			}

			List<String> tokens = tokenizer.getTokens( expression.trim() );

			parser.snapshotVariables();
			parser.parseTokens( tokens );

			List<Variable> changed = parser.getChangedVariables();
			if ( changed.isEmpty() ) {
				System.out.print( "No Change" );
			} else {
				for ( int i = 0; i < changed.size(); ++i ) {
					System.out.print( changed.get( i ) );

					if ( i < changed.size() - 1 ) {
						System.out.print( ", " );
					}
				}
			}

			System.out.println();
		}
	}

	private static class Parser {
		private SymbolTable table = new SymbolTable();
		private Stack<String> valueStack = new Stack<String>();
		private Stack<TokenType> operandStack = new Stack<TokenType>();
		private SymbolTable snapshot;

		public List<Variable> getChangedVariables() {
			List<Variable> changed = new ArrayList<Variable>();

			for ( Variable currentVar : table.nameToVariable.values() ) {
				Variable snapshotVar = snapshot.getVariable( currentVar.name );

				if ( snapshotVar.value != currentVar.value ) {
					changed.add( currentVar );
				}
			}

			Collections.sort( changed );
			return changed;
		}

		public void snapshotVariables() {
			snapshot = table.snapshot();
		}

		public void parseTokens( List<String> tokens ) {
			for ( int i = 0, tokenCount = tokens.size(); i < tokenCount; ++i ) {
				String rawToken = tokens.get( i );
				TokenType tokenType = TokenType.classify( rawToken );

				switch ( tokenType ) {
					case Variable :
					case Digit :
						valueStack.push( rawToken );
						break;

					case Assign :
					case Add :
					case Sub :
					case Mult :
					case Div :
					case LeftParen :
						operandStack.push( tokenType );
						break;

					case Negate :
						String nextToken = tokens.get( i + 1 );

						if ( isNumber( nextToken ) ) {
							valueStack.push( "-" + nextToken );
							++i;
						} else {
							operandStack.push( tokenType );
						}
						break;

					case RightParen :
						evaluateToNextLeftParen();
						break;

					default:

				}
			}

			while ( !operandStack.isEmpty() ) {
				evaluateTopOperand();
			}

			valueStack.clear();
		}

		private void evaluateToNextLeftParen() {
			boolean evalFinished = false;

			while ( !operandStack.isEmpty() && !evalFinished ) {
				evaluateTopOperand();

				if ( operandStack.peek() == TokenType.LeftParen ) {
					operandStack.pop();
					evalFinished = true;
				}
			}
		}

		private void evaluateTopOperand() {
			TokenType op = operandStack.pop();

			if ( op == TokenType.LeftParen ) {
				operandStack.push( TokenType.LeftParen );
				return;
			}
			
			switch ( op ) {
				case Add :
				case Sub :
				case Div :
				case Mult :
					valueStack.push( String.valueOf( evaluate( valueStack.pop(), valueStack.pop(), op ) ) );
					break;
				case Negate :
					valueStack.push( String.valueOf( -Integer.parseInt( valueStack.pop() ) ) );
					break;
				case Assign :
					handleAssignment();
					break;
				default:
			}
		}

		private void handleAssignment() {
			String value = valueStack.pop();
			String variableName = valueStack.pop();

			table.getVariable( variableName ).setValue( Integer.parseInt( value ) );
			valueStack.push( value );
		}

		private int getValue( String value ) {
			if ( isNumber( value ) ) {
				return Integer.parseInt( value );
			} else {
				return table.getVariable( value ).value;
			}
		}

		private boolean isNumber( String val ) {
			int startIdx = val.charAt( 0 ) == '-' ? 1 : 0;

			for ( int i = startIdx; i < val.length(); ++i ) {
				if ( !Character.isDigit( val.charAt( i ) ) ) {
					return false;
				}
			}

			return true;
		}

		private int evaluate( String valueOne, String valueTwo, TokenType op ) {
			int v2 = getValue( valueOne );
			int v1 = getValue( valueTwo );

			switch ( op ) {
				case Add :
					return v1 + v2;
				case Div :
					return v1 / v2;
				case Sub :
					return v1 - v2;
				case Mult :
					return v1 * v2;
				default:
					return 0;
			}
		}
	}

	private static class SymbolTable {
		private Map<String, Variable> nameToVariable = new HashMap<String, Variable>();

		public SymbolTable snapshot() {
			SymbolTable snapshot = new SymbolTable();

			for ( Variable var : nameToVariable.values() ) {
				snapshot.getVariable( var.name ).setValue( var.value );
			}

			return snapshot;
		}

		public Variable getVariable( String name ) {
			Variable var = nameToVariable.get( name );

			if ( var == null ) {
				var = new Variable( name );
				nameToVariable.put( name, var );
			}

			return var;
		}
	}

	private static class Variable implements Comparable<Variable> {
		private String name;
		private int value;

		public Variable( Variable toCopy ) {
			this( toCopy.name, toCopy.value );
		}

		public Variable( String name ) {
			this( name, 0 );
		}

		public Variable( String name, int value ) {
			this.name = name;
			this.value = value;
		}

		public void setValue( int value ) {
			this.value = value;
		}

		public String toString() {
			return name + " = " + value;
		}

		@Override
		public int compareTo( Variable o ) {
			return name.compareTo( o.name );
		}

	}

	private static enum TokenType {
		Variable, Digit, Add, Sub, Mult, Div, Assign, LeftParen, RightParen, Negate;

		public static TokenType classify( String token ) {
			if ( "_".equals( token ) ) {
				return Negate;
			} else if ( ")".equals( token ) ) {
				return RightParen;
			} else if ( "(".equals( token ) ) {
				return LeftParen;
			} else if ( "=".equals( token ) ) {
				return Assign;
			} else if ( "/".equals( token ) ) {
				return Div;
			} else if ( "*".equals( token ) ) {
				return Mult;
			} else if ( "-".equals( token ) ) {
				return Sub;
			} else if ( "+".equals( token ) ) {
				return Add;
			} else if ( Character.isDigit( token.charAt( 0 ) ) ) {
				return Digit;
			} else {
				return Variable;
			}
		}

		public static boolean isMultiCharToken( TokenType type ) {
			return type == Variable || type == Digit;
		}
	}

	private static class Tokenizer {

		public List<String> getTokens( String exp ) {
			List<String> tokens = new ArrayList<String>();
			boolean parsingMulti = false;
			String nextMulti = "";

			for ( int i = 0, len = exp.length(); i < len; ++i ) {
				String next = exp.charAt( i ) + "";
				if ( next.equals( " " ) ) {
					continue;
				}

				TokenType type = TokenType.classify( next );

				if ( !TokenType.isMultiCharToken( type ) ) {
					if ( parsingMulti ) {
						tokens.add( nextMulti );
						nextMulti = "";
						parsingMulti = false;
					}

					tokens.add( next );
				} else {
					parsingMulti = true;
					nextMulti += next;
				}
			}

			if ( parsingMulti ) {
				tokens.add( nextMulti );
			}

			return tokens;
		}
	}

	private static BufferedReader br = new BufferedReader( new InputStreamReader( System.in ), 65536 );

	static String readln() throws IOException {
		return br.readLine();
	}

	public static void main( String args[] ) {
		Main myWork = new Main();

		try {
			myWork.solve();
		} catch ( Throwable t ) {
			t.printStackTrace();
		}
	}

}

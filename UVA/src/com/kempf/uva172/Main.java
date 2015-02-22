package com.kempf.uva172;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.HashMap;
import java.util.Map;
import java.util.Stack;

class Main {

	void solve() throws IOException {
		String expression;
		Parser parser = new Parser();
		SymbolTable table = new SymbolTable();

		while ( ( expression = Main.readln() ) != null ) {
			Stack<String> exp = parser.parse( expression.trim() );

			while ( !exp.isEmpty() ) {
				String nextExp = exp.pop();
				System.out.println( nextExp + " : " + TokenType.classify( nextExp ) );
			}
		}
	}

	private static class SymbolTable {
		private Map<String, Variable> nameToVariable = new HashMap<String, Variable>();

		public Variable getVariable( String name ) {
			Variable var = nameToVariable.get( name );

			if ( var == null ) {
				var = new Variable( name );
				nameToVariable.put( name, var );
			}

			return var;
		}
	}

	private static class Variable {
		private String name;
		private int lastValue;
		private int currentValue;

		public Variable( String name ) {
			this.name = name;
		}

		public void setCurrent( int value ) {
			lastValue = currentValue;
			currentValue = value;
		}

		public boolean changed() {
			return lastValue != currentValue;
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

	private static class Parser {

		public Stack<String> parse( String exp ) {
			Stack<String> stack = new Stack<String>();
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
						stack.push( nextMulti );
						nextMulti = "";
						parsingMulti = false;
					}

					stack.push( next );
				} else {
					parsingMulti = true;
					nextMulti += next;
				}
			}

			if ( parsingMulti ) {
				stack.push( nextMulti );
			}

			return stack;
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

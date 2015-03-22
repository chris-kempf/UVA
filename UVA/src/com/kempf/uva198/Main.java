package com.kempf.uva198;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.HashMap;
import java.util.Map;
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
				Variable variable = symbols.getVariable( tokenizer.nextToken() );

				if ( variable.isEvaluated() ) {
					System.out.println( variable.value );
				} else {
					System.out.println( UNDEF );
				}
			}
		}
	}

	private static class SymbolTable {
		private static Map<String, Variable> symbolToVariable = new HashMap<String, Variable>();

		public void assign( String name, int value ) {
			getVariable( name ).setValue( value );
		}

		public boolean isEvaluated( String variableName ) {
			Variable variable = symbolToVariable.get( variableName );

			if ( variable != null ) {
				return variable.isEvaluated();
			}

			return false;
		}

		public void reset() {
			for ( Variable variable : symbolToVariable.values() ) {
				variable.reset();
			}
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

	private static class Expression {
		
	}
	
	private static class Variable {
		private int value;
		private boolean evaluated;

		public void setValue( int value ) {
			this.value = value;
			evaluated = true;
		}

		public boolean isEvaluated() {
			return evaluated;
		}

		public void reset() {
			evaluated = false;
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

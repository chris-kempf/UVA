package com.kempf.uva10906;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.HashMap;
import java.util.Map;
import java.util.StringTokenizer;

class Main {
	private StringBuilder aux = new StringBuilder( 128 );
	private StringBuilder buffer = new StringBuilder( 16384 );

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int exps = reader.nextInt();

		for ( int i = 1; i <= exps; ++i ) {

		}

		System.out.print( buffer );
	}

	private static class ExpressionManager {
		private Map<String, Expression> nameToExp = new HashMap<String, Expression>();

		public void addExp( Expression exp ) {
			nameToExp.put( exp.name, exp );
		}

		public boolean isExpression( String e ) {
			return nameToExp.containsKey( e );
		}

	}

	private class Expression {
		private String exp;
		private String name;
		private boolean multOp;
		private boolean containsAddition;
		private boolean isCompound;

		public Expression( String exp, ExpressionManager manager ) {
			init( exp, manager );
		}

		private void init( String exp, ExpressionManager manager ) {
			StringTokenizer tokes = new StringTokenizer( exp );

			name = tokes.nextToken();
			tokes.nextToken();

			String e1 = tokes.nextToken();
			String op = tokes.nextToken();
			multOp = op.equals( "*" );
			String e2 = tokes.nextToken();

			if ( !manager.isExpression( e1 ) && !manager.isExpression( e2 ) ) {
				aux.append( e1 ).append( op ).append( e2 );
			} else if ( manager.isExpression( e1 ) && !manager.isExpression( e2 ) ) {

			}
		}

	}

	static class InputReader {
		private BufferedReader reader;
		private StringTokenizer tokenizer;

		public InputReader( InputStream stream ) {
			reader = new BufferedReader( new InputStreamReader( stream ) );
			tokenizer = null;
		}

		public String readln() throws IOException {
			return reader.readLine();
		}

		public String next() {
			while ( tokenizer == null || !tokenizer.hasMoreTokens() ) {
				try {
					tokenizer = new StringTokenizer( reader.readLine() );
				} catch ( Throwable e ) {
					return null;
				}

			}

			return tokenizer.nextToken();
		}

		public int nextInt() {
			String next = next();

			if ( next == null ) {
				return -1;
			}

			return Integer.parseInt( next );
		}
	}

	static class FastIntInputReader {
		private BufferedReader reader;
		private int idx;
		private String next;
		private int len;

		public FastIntInputReader( InputStream stream ) {
			reader = new BufferedReader( new InputStreamReader( stream ) );
		}

		public void next() throws IOException {
			next = reader.readLine().trim();
			idx = 0;
			len = next.length();
		}

		public int nextInt() throws IOException {
			if ( next == null || idx >= len ) {
				next();
			}

			while ( idx < len && next.charAt( idx ) == ' ' ) {
				++idx;
			}

			int num = 0;
			char ch;
			boolean neg = false;
			while ( idx < len && ( ch = next.charAt( idx ) ) != ' ' ) {
				if ( ch == '-' ) {
					neg = true;
				} else {
					num *= 10;
					num += ch - 48;
				}

				++idx;
			}

			return neg ? -num : num;
		}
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

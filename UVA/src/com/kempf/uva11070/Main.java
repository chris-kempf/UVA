package com.kempf.uva11070;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;
import java.util.StringTokenizer;

class Main {

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		String exp;

		while ( ( exp = reader.readln() ) != null ) {
			ExpEval eval = new ExpEval( exp );
			System.out.println( String.format( "%.3f", eval.eval() ) );
		}
	}

	private static class ExpEval {
		private List<Double> nums = new ArrayList<Double>();
		private List<Op> ops = new ArrayList<Op>();
		private int idx;

		public ExpEval( String exp ) {
			parse( exp.trim() );
		}

		public double eval() {
			evalHighPrecedenceOps();
			evalAll();

			return nums.get( 0 );
		}

		private void evalAll() {
			for ( int i = 0; i < ops.size(); ++i ) {
				evalOp( ops.get( i ), i );
				--i;
			}
		}

		private void evalHighPrecedenceOps() {
			for ( int i = 0; i < ops.size(); ++i ) {
				Op op = ops.get( i );

				if ( op == Op.div || op == Op.mult ) {
					evalOp( op, i );
					--i;
				}
			}
		}

		private void evalOp( Op op, int idx ) {
			double a = nums.remove( idx );
			double b = nums.remove( idx );
			nums.add( idx, op.eval( a, b ) );
			ops.remove( idx );
		}

		private void parse( String exp ) {
			StringBuilder buffer = new StringBuilder( 32 );
			boolean parseNum = true;
			int limit = exp.length();

			while ( idx < limit ) {
				if ( parseNum ) {
					nums.add( parseNum( exp, buffer ) );
				} else {
					ops.add( Op.parse( exp.charAt( idx++ ) ) );
				}

				parseNum = !parseNum;
			}
		}

		private double parseNum( String exp, StringBuilder buffer ) {
			buffer.setLength( 0 );

			char first = exp.charAt( idx++ );
			buffer.append( first );

			while ( idx < exp.length() ) {
				char next = exp.charAt( idx );
				if ( Op.parse( next ) != null ) {
					break;
				}

				buffer.append( next );
				++idx;
			}

			return Double.parseDouble( buffer.toString() );
		}

	}

	private static enum Op {
		add {

			@Override
			public double eval( double a, double b ) {
				return a + b;
			}

		},
		sub {

			@Override
			public double eval( double a, double b ) {
				return a - b;
			}

		},
		mult {

			@Override
			public double eval( double a, double b ) {
				return a * b;
			}

		},
		div {

			@Override
			public double eval( double a, double b ) {
				return a / b;
			}

		};

		public static Op parse( char c ) {
			switch ( c ) {
				case '+' :
					return add;
				case '-' :
					return sub;
				case '*' :
					return mult;
				case '/' :
					return div;
				default:
					return null;
			}
		}

		public abstract double eval( double a, double b );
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

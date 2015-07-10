package com.kempf.uva397;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.LinkedList;
import java.util.StringTokenizer;

class Main {

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		String eq;
		StringBuilder buffer = new StringBuilder( 4096 );
		boolean printedOne = false;

		while ( ( eq = reader.readln() ) != null ) {
			if ( printedOne ) {
				System.out.println();
			}

			evaluate( eq, buffer );
			printedOne = true;
		}
	}

	private void evaluate( String expStr, StringBuilder buffer ) {
		buffer.setLength( 0 );
		new Expression( expStr ).eval( buffer );
		System.out.print( buffer );
	}

	private static class Expression {
		private LinkedList<Integer> operands = new LinkedList<Integer>();
		private LinkedList<Op> ops = new LinkedList<Op>();
		private String var;

		public Expression( String expression ) {
			expression = expression.replaceAll( "\\s+", "" );
			String[] chunks = expression.split( "=" );
			parse( chunks[0] );
			var = chunks[1];
		}

		public void eval( StringBuilder buffer ) {
			appendExp( buffer );

			while ( !ops.isEmpty() ) {
				evalNext();
				appendExp( buffer );
			}
		}

		private void evalNext() {
			if ( !evaluate( Op.P1 ) ) {
				evaluate( Op.P2 );
			}
		}

		private boolean evaluate( Op[] os ) {
			for ( int i = 0, lim = ops.size(); i < lim; ++i ) {
				Op next = ops.get( i );

				if ( next == os[0] || next == os[1] ) {
					int o1 = operands.get( i );
					int o2 = operands.get( i + 1 );

					int eval = next.eval( o1, o2 );

					operands.remove( i + 1 );
					operands.remove( i );
					operands.add( i, Integer.valueOf( eval ) );
					ops.remove( i );

					return true;
				}
			}
			return false;
		}

		public void appendExp( StringBuilder buffer ) {
			buffer.append( operands.get( 0 ) );

			for ( int opIdx = 0, limit = ops.size(); opIdx < limit; ++opIdx ) {
				buffer.append( ' ' ).append( Op.getToken( ops.get( opIdx ) ) ).append( ' ' ).append( operands.get( opIdx + 1 ) );
			}

			buffer.append( " = " ).append( var ).append( '\n' );
		}

		private void parse( String expression ) {
			StringBuilder operandBuf = new StringBuilder( 32 );
			int idx = 0;
			int len = expression.length();

			while ( idx < len ) {
				char next = expression.charAt( idx++ );
				char lookAhead = lookAhead( idx, expression );
				if ( Op.isOp( next ) && idx == 1 ) {
					operandBuf.append( next );
					continue;
				}

				if ( next >= '0' && next <= '9' ) {
					operandBuf.append( next );
				} else {
					if ( operandBuf.length() > 0 ) {
						operands.add( Integer.parseInt( operandBuf.toString() ) );
						operandBuf.setLength( 0 );
					}

					ops.add( Op.parse( next ) );
					if ( Op.isOp( lookAhead ) ) {
						operandBuf.append( lookAhead );
						++idx;
					}
				}
			}

			if ( operandBuf.length() > 0 ) {
				operands.add( Integer.parseInt( operandBuf.toString() ) );
			}
		}

		private char lookAhead( int idx, String str ) {
			if ( idx < str.length() ) {
				return str.charAt( idx );
			}

			return 0;
		}
	}

	private static enum Op {
		Add {
			@Override
			public int eval( int a, int b ) {
				return a + b;
			}
		},
		Sub {
			@Override
			public int eval( int a, int b ) {
				return a - b;
			}
		},
		Mul {
			@Override
			public int eval( int a, int b ) {
				return a * b;
			}
		},
		Div {
			@Override
			public int eval( int a, int b ) {
				return a / b;
			}
		};

		public static final Op[] P1 = new Op[] { Op.Mul, Op.Div };
		public static final Op[] P2 = new Op[] { Op.Add, Op.Sub };

		public static boolean isOp( char c ) {
			return OPS.indexOf( c ) != -1;
		}

		public static char getToken( Op op ) {
			switch ( op ) {
				case Add :
					return '+';
				case Sub :
					return '-';
				case Mul :
					return '*';
				default:
					return '/';
			}
		}

		public static Op parse( char c ) {
			switch ( c ) {
				case '+' :
					return Add;
				case '-' :
					return Sub;
				case '/' :
					return Div;
				default:
					return Mul;
			}
		}

		public abstract int eval( int a, int b );

		private static final String OPS = "+/*-";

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

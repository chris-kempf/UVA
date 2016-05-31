package com.kempf.uva214;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.Stack;
import java.util.StringTokenizer;

class Main {

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		StringBuilder buffer = new StringBuilder( 16384 );
		String exp;

		boolean assembledOne = false;
		while ( ( exp = reader.readln() ) != null ) {
			if ( assembledOne ) {
				buffer.append( '\n' );
			}

			new Assembler( exp, buffer );
		}

		System.out.print( buffer );
	}

	private static class Assembler {
		private boolean mem;
		private int regsUsed;

		public Assembler( String exp, StringBuilder buffer ) {
			assemble( exp, buffer );
		}

		private void assemble( String exp, StringBuilder buffer ) {
			int len = exp.length();
			char[] expression = exp.toCharArray();
			boolean registerEmpty = true;
			int memoryId = 0;

			for ( int i = 0; i < len; ++i ) {
				char token = expression[i];
				AssemblerOp op = AssemblerOp.parse( token );

				if ( op == AssemblerOp.Operand ) {
					if ( registerEmpty ) {
						registerEmpty = false;
						buffer.append( "L " ).append( token ).append( '\n' );
					} else {
						AssemblerOp next = AssemblerOp.parse( lookahead( 1, expression, i ) );
						if ( next == AssemblerOp.Operand ) {
                              
						}
					}
				}
			}

			//			buffer.append( AssOp.ST ).append( " $" ).append( registerId ).append( '\n' );
		}

		private char lookahead( int spaces, char[] exp, int curIdx ) {
			if ( curIdx + spaces < exp.length ) {
				return exp[curIdx + spaces];
			}

			return 0;
		}
	}

	private static enum AssemblerOp {
		L, A, S, M, D, N, Operand, ST;

		public static AssemblerOp parse( char ch ) {
			switch ( ch ) {
				case '+' :
					return A;
				case '-' :
					return S;
				case '*' :
					return M;
				case '/' :
					return D;
				case '@' :
					return N;
				default:
					return Operand;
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

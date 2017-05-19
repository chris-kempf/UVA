package com.kempf.uva1626;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.Stack;
import java.util.StringTokenizer;

class Main {
	private StringBuilder aux = new StringBuilder( 256 );
	private StringBuilder buffer = new StringBuilder( 16384 );

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int T = reader.nextInt();
	

		for ( int t = 0; t < T; ++t ) {
			if ( t > 0 ) {
				buffer.append( '\n' );
			}
			reader.readln();
			buffer.append( even( reader.readln().trim() ) ).append( '\n' );
		}

		System.out.print( buffer );
	}

	private String even( String exp ) {
		aux.setLength( 0 );
		Stack<Paren> stack = new Stack<Paren>();

		for ( int i = 0, lim = exp.length(); i < lim; ++i ) {
			Paren p = Paren.parse( exp.charAt( i ) );

			if ( p.isClosing() ) {
				Paren top = top( stack );

				if ( top == Paren.UNSET ) {
					aux.append( p.partner().paren );
					stack.push( p.partner() );
					--i;
				} else if ( top != p.partner() ) {
					aux.append( p.partner().paren );
					aux.append( p.paren );
				} else {
					aux.append( p.paren );
					stack.pop();
				}
			} else {
				aux.append( p.paren );
				stack.push( p );
			}
		}

		while ( !stack.isEmpty() ) {
			aux.append( stack.pop().opposite );
		}

		return aux.toString();
	}

	private Paren top( Stack<Paren> s ) {
		if ( s.isEmpty() ) {
			return Paren.UNSET;
		} else {
			return s.peek();
		}
	}

	private static enum Paren {
		LP( '(', ')' ) {
			@Override
			public boolean isOpen() {
				return true;
			}

			@Override
			public boolean isClosing() {
				return false;
			}

			@Override
			public Paren partner() {
				return RP;
			}
		},
		RP( ')', '(' ) {
			@Override
			public boolean isOpen() {
				return false;
			}

			@Override
			public boolean isClosing() {
				return true;
			}

			@Override
			public Paren partner() {
				return LP;
			}
		},
		LB( '[', ']' ) {
			@Override
			public boolean isOpen() {
				return true;
			}

			@Override
			public boolean isClosing() {
				return false;
			}

			@Override
			public Paren partner() {
				return RB;
			}
		},
		RB( ']', '[' ) {
			@Override
			public boolean isOpen() {
				return false;
			}

			@Override
			public boolean isClosing() {
				return true;
			}

			@Override
			public Paren partner() {
				return LB;
			}
		},
		UNSET( ' ', ' ' ) {
			@Override
			public boolean isOpen() {
				return false;
			}

			@Override
			public boolean isClosing() {
				return false;
			}

			@Override
			public Paren partner() {
				// TODO Auto-generated method stub
				return null;
			}
		};

		public static Paren parse( char c ) {
			switch ( c ) {
				case '(' :
					return LP;
				case ')' :
					return RP;
				case '[' :
					return LB;
				case ']' :
					return RB;
				default:
					return UNSET;
			}
		}

		public abstract boolean isOpen();

		public abstract boolean isClosing();

		public abstract Paren partner();

		public char paren() {
			return paren;
		}

		public char opposite() {
			return opposite;
		}

		private char paren;
		private char opposite;

		private Paren( char paren, char opposite ) {
			this.paren = paren;
			this.opposite = opposite;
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

		public double nextDouble() {
			String next = next();

			if ( next == null ) {
				return -1;
			}

			return Double.parseDouble( next );
		}

		public long nextLong() {
			String next = next();

			if ( next == null ) {
				return -1;
			}

			return Long.parseLong( next );
		}

		public int nextInt() {
			String next = next();

			if ( next == null ) {
				return -1;
			}

			return Integer.parseInt( next );
		}
	}

	public static void main( String args[] ) throws IOException {
		new Main().solve();
	}

}

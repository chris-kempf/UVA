package com.kempf.uva1200;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Main {

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int cases = reader.nextInt();
		StringBuilder buffer = new StringBuilder( 2048 );

		for ( int i = 0; i < cases; ++i ) {
			new Equation( reader.readln() ).solve( buffer );
		}

		System.out.print( buffer );
	}

	private static class Equation {
		private EqSide left;
		private EqSide right;

		public Equation( String eq ) {
			String[] sides = eq.split( "=" );
			left = parse( sides[0] );
			right = parse( sides[1] );
		}

		public void solve( StringBuilder buffer ) {
			if ( left.equals( right ) ) {
				buffer.append( "IDENTITY\n" );
			} else {
				int x = left.x - right.x;
				int con = right.con - left.con;

				if ( x == 0 ) {
					buffer.append( "IMPOSSIBLE\n" );
				} else {
					if ( con % x == 0 ) {
						buffer.append( con / x ).append( '\n' );
					} else {
						double res = (double) con / (double) x;
						buffer.append( (int) Math.round( Math.floor( res ) ) ).append( '\n' );
					}
				}
			}
		}

		private EqSide parse( String side ) {
			EqSide eq = new EqSide();
			StringBuilder buffer = new StringBuilder();

			for ( char ch : side.toCharArray() ) {
				if ( ch == '-' ) {
					if ( buffer.length() > 0 ) {
						eq.addConst( Integer.parseInt( buffer.toString() ) );
						buffer.setLength( 0 );
						buffer.append( ch );
					} else {
						buffer.append( ch );
					}
				} else if ( ch >= '0' && ch <= '9' ) {
					buffer.append( ch );
				} else if ( ch == 'x' ) {
					if ( buffer.length() == 0 ) {
						eq.addX( 1 );
					} else {
						String val = buffer.toString();

						if ( val.equals( "-" ) ) {
							eq.addX( -1 );
						} else {
							eq.addX( Integer.parseInt( buffer.toString() ) );
						}
						
						buffer.setLength( 0 );
					}
				} else {
					if ( buffer.length() > 0 ) {
						eq.addConst( Integer.parseInt( buffer.toString() ) );
						buffer.setLength( 0 );
					}
				}
			}

			if ( buffer.length() > 0 ) {
				eq.addConst( Integer.parseInt( buffer.toString() ) );
			}

			return eq;
		}
	}

	private static class EqSide {
		private int x;
		private int con;

		public void addX( int x ) {
			this.x += x;
		}

		public void addConst( int con ) {
			this.con += con;
		}

		@Override
		public int hashCode() {
			final int prime = 31;
			int result = 1;
			result = prime * result + con;
			result = prime * result + x;
			return result;
		}

		@Override
		public boolean equals( Object obj ) {
			if ( this == obj )
				return true;
			if ( obj == null )
				return false;
			if ( getClass() != obj.getClass() )
				return false;
			EqSide other = (EqSide) obj;
			if ( con != other.con )
				return false;
			if ( x != other.x )
				return false;
			return true;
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

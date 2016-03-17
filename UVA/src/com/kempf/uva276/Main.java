package com.kempf.uva276;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Main {
	private StringBuilder buffer = new StringBuilder( 16384 );

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		String first;

		while ( ( first = reader.readln() ) != null ) {
			if ( first == null || first.isEmpty() ) {
				break;
			}

			String second = reader.readln();
			Egyption a = Egyption.parse( first );
			Egyption b = Egyption.parse( second );
			b.multiply( a, buffer );
		}

		System.out.print( buffer );
	}

	private static class Egyption {
		private static enum Numeral {
			one( 1, '|' ), ten( 10, 'n' ), hundred( 100, '9' ), thousand( 1000, '8' ), tenthousand( 10000, 'r' );

			public static Numeral classify( String group ) {
				switch ( group.charAt( 0 ) ) {
					case '|' :
						return one;
					case 'n' :
						return ten;
					case '9' :
						return hundred;
					case '8' :
						return thousand;
					case 'r' :
						return tenthousand;
				}

				return null;
			}

			public int mod() {
				return rep * 10;
			}

			private int val;
			private char rep;

			private Numeral( int val, char rep ) {
				this.val = val;
				this.rep = rep;
			}
		}

		public static Egyption parse( String e ) {
			String[] blocks = e.split( "\\s++" );
			int arabic = 0;

			for ( String block : blocks ) {
				arabic += Numeral.classify( block ).val * block.length();
			}

			return new Egyption( arabic );
		}

		private static int MAX_E = 100000;
		private int num;
		private StringBuilder buffer = new StringBuilder( 128 );

		public Egyption( int num ) {
			this.num = num % MAX_E;
		}

		public void multiply( Egyption b, StringBuilder external ) {
			boolean[] st = starred( num );
			int result = num * b.num;
			int stidx = 0;

			Egyption mult = new Egyption( 1 );
			while ( mult.num <= num ) {
				String nextMult = mult.rep();

				if ( st[stidx++] ) {
					nextMult += " *";
				}

				appendTo34( nextMult, external );
				mult.num *= 2;
				external.append( b.rep() );
				b.num *= 2;
				b.num %= MAX_E;
				external.append( '\n' );
			}

			String res = new Egyption( result ).rep();
			if ( res.length() > 0 ) {
				res = " " + res;
			}
			external.append( "The solution is:" ).append( res ).append( '\n' );
		}

		private void appendTo34( String st, StringBuilder external ) {
			int ap = st.length();
			external.append( st );

			while ( ap < 34 ) {
				external.append( ' ' );
				++ap;
			}
		}

		private boolean[] starred( int a ) {
			boolean[] st = new boolean[ 32 ];
			int mask = 1;

			for ( int i = 0; i < st.length; ++i ) {
				if ( ( a & mask ) == mask ) {
					st[i] = true;
				}

				mask <<= 1;
			}

			return st;
		}

		public String rep() {
			buffer.setLength( 0 );
			int copy = num;

			Numeral[] nums = Numeral.values();
			int numId = 0;
			boolean first = true;
			while ( copy > 0 ) {
				Numeral numeral = nums[numId];

				int numSyms = copy % 10;
				if ( numSyms != 0 ) {
					if ( !first ) {
						buffer.append( ' ' );
					}
					for ( int i = 0; i < numSyms; ++i ) {
						buffer.append( numeral.rep );
					}

					first = false;
				}

				copy /= 10;
				++numId;
			}

			return buffer.toString();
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

	public static void main( String args[] ) throws IOException {
		new Main().solve();
	}

}

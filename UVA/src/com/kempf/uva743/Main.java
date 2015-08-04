package com.kempf.uva743;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Main {

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		String num;

		while ( !( num = reader.readln() ).equals( "0" ) ) {
			if ( hasZero( num ) || !( num.startsWith( "2" ) || num.startsWith( "3" ) ) ) {
				System.out.println( "NOT ACCEPTABLE" );
			} else {
				String mtm = MTM( num );
				if ( mtm.contains( "NOT " ) ) {
					System.out.println( "NOT ACCEPTABLE" );
				} else {
					System.out.println( MTM( num ) );
				}
			}
		}
	}

	private String MTM( String num ) {
		if ( num.startsWith( "2" ) ) {
			if ( num.length() == 1 ) {
				return "NOT ACCEPTABLE";
			}
			while ( num.startsWith( "2" )  ) {
				num = num.substring( 1 );
			}
			return num.isEmpty() ? "2" : num;
		} else if ( num.startsWith( "3" ) ) {
//			if ( num.length() == 1 ) {
//				return num;
//			}
			String sub = num.substring( 1 );
			String Y = MTM( sub );

			if ( Y.isEmpty() ) {
				return "NOT ACCEPTABLE";
			}
			return Y + '2' + Y;
		} else {
			return "NOT ACCEPTABLE";
		}
	}

	private boolean hasZero( String num ) {
		for ( char ch : num.toCharArray() ) {
			if ( ch == '0' ) {
				return true;
			}
		}

		return false;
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

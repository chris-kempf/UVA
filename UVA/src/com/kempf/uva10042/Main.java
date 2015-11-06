package com.kempf.uva10042;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Main {

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		StringBuilder buffer = new StringBuilder( 8096 );

		int cases = reader.nextInt();
		for ( int i = 0; i < cases; ++i ) {
			buffer.append( smith( reader.nextInt() + 1 ) ).append( '\n' );
		}

		System.out.print( buffer );
	}

	private int smith( int smithCand ) {
		while ( true ) {
			int ds = digitSum( smithCand );
			int pfs = primeFactorSum( smithCand );

			if ( ds == pfs ) {
				return smithCand;
			}

			++smithCand;
		}
	}

	private int primeFactorSum( int num ) {
		int pfSum = 0;
		int original = num;

		while ( num > 1 ) {
			int limit = (int) Math.ceil( Math.sqrt( num ) );
			int nextDiv = -1;

			for ( int i = 2; i <= limit; ++i ) {
				if ( num % i == 0 ) {
					nextDiv = i;
					break;
				}
			}

			if ( nextDiv == -1 ) {
				nextDiv = num;
			}

			if ( nextDiv == original ) {
				return -1;
			}

			pfSum += digitSum( nextDiv );
			num /= nextDiv;
		}

		return pfSum;
	}

	private int digitSum( int num ) {
		int sum = 0;

		while ( num > 0 ) {
			sum += num % 10;
			num /= 10;
		}

		return sum;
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

	public static void main( String args[] ) {
		Main solver = new Main();

		try {
			solver.solve();
		} catch ( Throwable t ) {
			t.printStackTrace();
		}
	}

}

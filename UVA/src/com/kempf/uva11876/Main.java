package com.kempf.uva11876;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Main {
	private StringBuilder buffer = new StringBuilder( 16384 );
	private int[] counts;
	private byte[] isNOD;

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		calcNOD();
		int cases = reader.nextInt();

		for ( int i = 1; i <= cases; ++i ) {
			int s = reader.nextInt();
			int t = reader.nextInt();

			if ( t > 1000000 ) {
				t = 1000000;
			}

			if ( t < 0 ) {
				t = 0;
			}

			if ( s > 1000000 ) {
				s = 1000000;
			}

			if ( s < 0 ) {
				s = 0;
			}
			buffer.append( "Case " ).append( i ).append( ": " );
			int ns = counts[t] - counts[s];
			if ( isNOD[s] == 1 || isNOD[t] == 1 ) {
				++ns;
			}

			buffer.append( ns ).append( '\n' );
		}

		System.out.print( buffer );
	}

	private void calcNOD() {
		int[] NODSeq = new int[ 1000001 ];
		isNOD = new byte[ 1000001 ];

		NODSeq[0] = 1;
		isNOD[1] = 1;
		int idx = 0;
		while ( NODSeq[idx] <= 1000000 ) {
			int prev = NODSeq[idx++];
			NODSeq[idx] = prev + factors( prev );

			if ( NODSeq[idx] <= 1000000 ) {
				isNOD[NODSeq[idx]] = 1;
			}
		}

		counts = new int[ 1000001 ];
		for ( int i = 1; i < counts.length; ++i ) {
			counts[i] = counts[i - 1] + isNOD[i];
		}
	}

	private int factors( int N ) {
		int f = 0;
		int lim = (int) Math.sqrt( N );

		for ( int i = 1; i <= lim; ++i ) {
			if ( N % i == 0 ) {
				++f;

				if ( i * i != N ) {
					++f;
				}
			}
		}

		return f;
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

			try {
				return Integer.parseInt( next );
			} catch ( Throwable t ) {
				if ( next.length() >= 7 ) {
					return 1000000;
				}
				String n = "0";
				int idx = 0;
				while ( idx < next.length() && Character.isDigit( next.charAt( idx ) ) ) {
					n += next.charAt( idx );
					++idx;
				}

				return Integer.parseInt( n );
			}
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

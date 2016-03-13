package com.kempf.uva10101;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.Stack;
import java.util.StringTokenizer;

class Main {
	private StringBuilder buffer = new StringBuilder( 16384 );
	private static final String[] den = new String[] { "", "shata", "hajar", "lakh", "kuti", "shata", "hajar", "lakh", "kuti", "shata", "hajar",
			"lakh", "kuti" };
	private static final int[] len = new int[] { 2, 1, 2, 2, 2, 1, 2, 2, 2, 1, 2, 2 };

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		String N;
		int serial = 1;

		while ( ( N = reader.next() ) != null ) {
			if ( N.equals( "g" ) ) {
				break;
			}

			buffer.append( String.format( "%4d", serial ) ).append( '.' );
			int nidx = N.length();
			Stack<String> bang = new Stack<String>();
			int lenidx = 0;
			int denidx = 0;
			boolean first = true;

			while ( nidx > 0 ) {
				int curlen = len[lenidx++];
				nidx -= curlen;

				if ( nidx == -1 ) {
					curlen = 1;
					nidx = 0;
				}

				String nextBang = N.substring( nidx, nidx + curlen );
				String nextDen = den[denidx++];
				if ( nextBang.equals( "00" ) || nextBang.equals( "0" ) ) {
					if ( nextDen.equals( "kuti" ) ) {
						bang.push( nextDen );
					}
					first = false;
					continue;
				} else if ( nextBang.startsWith( "0" ) ) {
					nextBang = nextBang.substring( 1 );
				}
				if ( first ) {
					first = false;
					bang.push( nextBang );
				} else {
					bang.push( nextDen );
					bang.push( nextBang );
				}
			}

			if ( bang.isEmpty() ) {
				buffer.append( ' ' ).append( '0' );
			}
			while ( !bang.isEmpty() ) {
				buffer.append( ' ' ).append( bang.pop() );
			}

			buffer.append( '\n' );
			++serial;
		}

		System.out.print( buffer );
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

		public long nextLong() {
			String next = next();

			if ( next == null ) {
				return -1;
			}

			return Long.parseLong( next );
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

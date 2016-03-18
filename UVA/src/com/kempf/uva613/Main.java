package com.kempf.uva613;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.HashMap;
import java.util.Map;
import java.util.StringTokenizer;

class Main {
	private StringBuilder aux = new StringBuilder( 128 );
	private StringBuilder buffer = new StringBuilder( 16384 );

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		String N;

		while ( ( N = reader.readln() ) != null ) {
			N = N.trim();

			if ( "-1".equals( N ) ) {
				break;
			}

			classify( N );
		}

		System.out.print( buffer );
	}

	private void classify( String N ) {
		buffer.append( N );
		String inv = inventory( N );

		if ( inv.equals( N ) ) {
			buffer.append( " is self-inventorying" );
		} else {
			Map<String, Integer> invToIdx = new HashMap<String, Integer>();
			String[] prevs = new String[ 16 ];
			invToIdx.put( N, 0 );
			invToIdx.put( inv, 1 );
			prevs[0] = N;
			prevs[1] = inv;

			int idx = 1;
			boolean classified = false;
			while ( idx < 15 && !classified ) {
				++idx;
				String next = inventory( inv );

				if ( next.equals( inv ) ) {
					buffer.append( " is self-inventorying after " ).append( idx - 1 ).append( " steps" );
					classified = true;
				} else if ( invToIdx.containsKey( next ) ) {
					int invidx = invToIdx.get( next );
					buffer.append( " enters an inventory loop of length " ).append( idx - invidx );
					classified = true;
				}

				invToIdx.put( next, idx );
				inv = next;
				prevs[idx] = inv;
			}

			if ( !classified ) {
				buffer.append( " can not be classified after 15 iterations" );
			}
		}

		buffer.append( '\n' );
	}

	private String inventory( String N ) {
		aux.setLength( 0 );
		int[] count = new int[ 10 ];

		for ( char c : N.toCharArray() ) {
			++count[c - '0'];
		}

		for ( int i = 0; i < count.length; ++i ) {
			if ( count[i] > 0 ) {
				aux.append( count[i] ).append( i );
			}
		}

		return aux.toString();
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
				return 0;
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

package com.kempf.uva10450;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.math.BigInteger;
import java.util.StringTokenizer;

class Main {
	private BigInteger[] facts;
	private StringBuilder buffer = new StringBuilder( 16384 );

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		initProbs();
		int cases = reader.nextInt();

		for ( int id = 1; id <= cases; ++id ) {
			int N = reader.nextInt();
			BigInteger seqs = BigInteger.ONE;

			for ( int m = 1, lim = N / 2 + N % 2; m <= lim; ++m ) {
				BigInteger Nfact = facts[N - m + 1];
				BigInteger chooseR = facts[N - m].multiply( facts[m] );
				BigInteger next = Nfact.divide( chooseR );

				if ( !next.equals( BigInteger.ZERO ) ) {
					seqs = seqs.multiply( next );
				}
			}

			buffer.append( "Scenario #" ).append( id ).append( ":\n" );
			buffer.append( seqs ).append( "\n\n" );
		}

		System.out.print( buffer );
	}

	private void initProbs() {
		facts = new BigInteger[ 52 ];
		facts[0] = BigInteger.ONE;

		for ( int i = 1; i < facts.length; ++i ) {
			facts[i] = facts[i - 1].multiply( BigInteger.valueOf( i ) );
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

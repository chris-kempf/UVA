package com.kempf.uva10062;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.StringTokenizer;

class Main {

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		StringBuilder buffer = new StringBuilder( 16384 );
		String line = null;
		List<Freq> freqs = new ArrayList<Freq>();
		boolean didOne = false;

		while ( ( line = reader.readln() ) != null ) {
			buffer.setLength( 0 );
			int[] occ = new int[ 257 ];
			freqs.clear();

			if ( didOne ) {
				buffer.append( '\n' );
			}

			for ( char c : line.toCharArray() ) {
				++occ[(int) c];
			}

			for ( int i = 0; i < occ.length; ++i ) {
				if ( occ[i] > 0 ) {
					freqs.add( new Freq( i, occ[i] ) );
				}
			}

			Collections.sort( freqs );
			for ( Freq freq : freqs ) {
				buffer.append( freq.ascii ).append( ' ' ).append( freq.occ ).append( '\n' );
			}

			System.out.print( buffer );
			didOne = true;
		}
	}

	private static class Freq implements Comparable<Freq> {
		private int ascii;
		private int occ;

		public Freq( int ascii, int occ ) {
			this.ascii = ascii;
			this.occ = occ;
		}

		@Override
		public int compareTo( Freq o ) {
			int dif = occ - o.occ;

			if ( dif != 0 ) {
				return dif;
			}

			return o.ascii - ascii;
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

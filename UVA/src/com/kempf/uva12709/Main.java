package com.kempf.uva12709;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.StringTokenizer;

class Main {
	private StringBuilder buffer = new StringBuilder( 16384 );

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int ants;

		while ( ( ants = reader.nextInt() ) != 0 ) {
			List<Ant> a = new ArrayList<Ant>();

			for ( int i = 0; i < ants; ++i ) {
				a.add( new Ant( reader.nextInt(), reader.nextInt(), reader.nextInt() ) );
			}

			Collections.sort( a );
			buffer.append( a.get( 0 ).v ).append( '\n' );
		}

		System.out.print( buffer );
	}

	private static class Ant implements Comparable<Ant> {
		private int v;
		private int h;

		public Ant( int l, int w, int h ) {
			this.v = l * w * h;
			this.h = h;
		}

		@Override
		public int compareTo( Ant o ) {
			int d = o.h - h;

			if ( d != 0 ) {
				return d;
			}

			return o.v - v;
		};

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

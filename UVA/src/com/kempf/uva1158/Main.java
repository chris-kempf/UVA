package com.kempf.uva1158;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.StringTokenizer;

class Main {
	private StringBuilder buffer = new StringBuilder( 16384 );

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int[] cubes = cubes();
		int c;

		while ( ( c = reader.nextInt() ) != -1 ) {
			int stacks = 0;

			for ( int cidx = cubes.length - 1; cidx >= 0; --cidx ) {
				if ( c >= cubes[cidx] ) {
					++stacks;
					c -= cubes[cidx];
				}
			}

			stacks += c;
			buffer.append( stacks ).append( '\n' );
		}
		System.out.print( buffer );
	}

	private int[] cubes() {
		Set<Integer> cs = new HashSet<Integer>();
		int sum = 0;

		for ( int i = 1; i < 81; ++i ) {
			int c = i * i * i;
			cs.add( c );
			sum += c;
			cs.add( sum );
		}

		List<Integer> ls = new ArrayList<Integer>( cs );
		Collections.sort( ls );
		int[] c = new int[ ls.size() ];
		for ( int i = ls.size() - 1; i >= 0; --i ) {
			c[i] = ls.get( i );
		}
		return c;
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

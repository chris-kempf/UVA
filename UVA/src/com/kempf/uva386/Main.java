package com.kempf.uva386;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.StringTokenizer;

class Main {

	void solve() throws IOException {
		int[] cs = cubes();
		Set<Integer> cubeSet = new HashSet<Integer>();
		for ( int c : cs ) {
			cubeSet.add( c );
		}

		List<Cube> cubes = new ArrayList<Cube>();
		for ( int b = 2; b <= 200; ++b ) {
			for ( int c = b + 1; c <= 200; ++c ) {
				for ( int d = c + 1; d <= 200; ++d ) {
					if ( cubeSet.contains( cs[b] + cs[c] + cs[d] ) ) {
						int a = Arrays.binarySearch( cs, cs[b] + cs[c] + cs[d] );
						cubes.add( new Cube( a, b, c, d ) );
					}
				}
			}
		}

		Collections.sort( cubes );
		for ( Cube c : cubes ) {
			System.out.println( c );
		}
	}

	private int[] cubes() {
		int[] cubes = new int[ 201 ];

		for ( int i = 1; i <= 200; ++i ) {
			cubes[i] = i * i * i;
		}

		return cubes;
	}

	private static class Cube implements Comparable<Cube> {
		private int a;
		private int b;
		private int c;
		private int d;

		public Cube( int a, int b, int c, int d ) {
			this.a = a;
			this.b = b;
			this.c = c;
			this.d = d;
		}

		@Override
		public String toString() {
			return String.format( "Cube = %d, Triple = (%d,%d,%d)", a, b, c, d );
		}

		@Override
		public int compareTo( Cube o ) {
			return a - o.a;
		}

	}

	private static BufferedReader br = new BufferedReader( new InputStreamReader( System.in ), 65536 );

	static String readln() throws IOException {
		return br.readLine();
	}

	static class InputReader {
		private BufferedReader reader;
		private StringTokenizer tokenizer;

		public InputReader( InputStream stream ) {
			reader = new BufferedReader( new InputStreamReader( stream ) );
			tokenizer = null;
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

	public static void main( String args[] ) {
		Main solver = new Main();

		try {
			solver.solve();
		} catch ( Throwable t ) {
			t.printStackTrace();
		}
	}

}

package com.kempf.uva291;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.StringTokenizer;

class Main {
	private static int masks[][];
	private static int[][] adjs;

	static {
		masks = new int[ 6 ][];
		masks[1] = new int[] { 0, 0, 1, 2, 0, 4 };
		masks[2] = new int[] { 0, 1, 0, 8, 0, 16 };
		masks[3] = new int[] { 0, 2, 8, 0, 32, 64 };
		masks[4] = new int[] { 0, 0, 0, 32, 0, 128 };
		masks[5] = new int[] { 0, 4, 16, 64, 128, 0 };

		adjs = new int[ 6 ][];
		adjs[1] = new int[] { 2, 3, 5 };
		adjs[2] = new int[] { 1, 3, 5 };
		adjs[3] = new int[] { 1, 2, 4, 5 };
		adjs[4] = new int[] { 3, 5 };
		adjs[5] = new int[] { 1, 2, 3, 4 };
	}

	private StringBuilder buffer = new StringBuilder( 16384 );
	private List<String> paths = new ArrayList<String>();

	void solve() throws IOException {
		int[] path = new int[ 9 ];
		path[0] = 1;

		backtrack( 0, path, 1 );

		Collections.sort( paths );
		buffer.setLength( 0 );
		for ( String p : paths ) {
			buffer.append( p ).append( '\n' );
		}

		System.out.print( buffer );
	}

	private void backtrack( int state, int[] path, int pidx ) {
		if ( pidx == 9 ) {
			append( path );
		} else {
			int v = path[pidx - 1];
			int[] adj = adjs[v];

			for ( int idx = 0; idx < adj.length; ++idx ) {
				int w = adj[idx];
				int mask = masks[v][w];

				if ( ( state & mask ) != mask ) {
					path[pidx] = w;
					backtrack( state | mask, path, pidx + 1 );
				}
			}
		}
	}

	private void append( int[] path ) {
		buffer.setLength( 0 );

		for ( int i = 0; i < path.length; ++i ) {
			buffer.append( path[i] );
		}

		paths.add( buffer.toString() );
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

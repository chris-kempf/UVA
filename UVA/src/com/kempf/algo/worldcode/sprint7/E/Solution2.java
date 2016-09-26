package com.kempf.algo.worldcode.sprint7.E;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.StringTokenizer;

public class Solution2 {
	private InputReader reader;

	void solve() throws IOException {
		reader = new InputReader( System.in );
		int N = reader.nextInt();
		int vs = N * 2 - 1;
		Map<Integer, Integer> cts = treeCount( vs );

		if ( cts.size() != N ) {
			System.out.println( "NO" );
		} else {
			int[] rmq = rmq( N, cts );

			if ( canMake( rmq, cts ) ) {
				System.out.println( "YES" );
				StringBuilder buffer = new StringBuilder( N * 5 );

				for ( int i = 1; i < rmq.length; ++i ) {
					if ( i > 1 ) {
						buffer.append( ' ' );
					}

					buffer.append( rmq[i] );
				}

				System.out.println( buffer );
			} else {
				System.out.println( "NO" );
			}
		}
	}

	private boolean canMake( int[] rmq, Map<Integer, Integer> cts ) {
		for ( int i = 1; i < rmq.length; ++i ) {
			Integer occs = cts.get( rmq[i] );

			if ( occs == null ) {
				return false;
			}

			--occs;

			if ( occs == 0 ) {
				cts.remove( rmq[i] );
			} else {
				cts.put( rmq[i], occs );
			}
		}

		return cts.isEmpty();
	}

	private int[] rmq( int N, Map<Integer, Integer> cts ) {
		int[] tree = seedTree( N, cts );
		int treeIdx = N - 1;

		while ( treeIdx > 0 ) {
			int right = tree[treeIdx * 2 + 1];
			int left = tree[treeIdx * 2];

			tree[treeIdx--] = Math.min( right, left );
		}

		return tree;
	}

	private int[] seedTree( int N, Map<Integer, Integer> cts ) {
		int[] tree = new int[ N * 2 ];
		List<Integer> keys = new ArrayList<Integer>( N );

		for ( int k : cts.keySet() ) {
			keys.add( k );
		}

		Collections.sort( keys );

		int treeId = 2 * N - 1;
		for ( int n = keys.size() - 1; n >= 0; --n ) {
			tree[treeId--] = keys.get( n );
		}

		return tree;
	}

	private Map<Integer, Integer> treeCount( int vs ) {
		Map<Integer, Integer> cts = new HashMap<Integer, Integer>();

		for ( int n = 0; n < vs; ++n ) {
			int val = reader.nextInt();

			Integer occs = cts.get( val );
			if ( occs == null ) {
				occs = 0;
			}

			cts.put( val, occs + 1 );
		}

		return cts;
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
		new Solution2().solve();
	}

}

package com.kempf.algo.worldcode.dojo.merge;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.StringTokenizer;

public class Solution {
	private StringBuilder buffer = new StringBuilder( 16384 );

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int N = reader.nextInt();
		int Q = reader.nextInt();

		IUnionFind uf = new UnionFind( N + 1 );
		for ( int q = 0; q < Q; ++q ) {
			char command = reader.next().charAt( 0 );

			if ( command == 'Q' ) {
				buffer.append( uf.size( reader.nextInt() ) ).append( '\n' );
			} else {
				uf.union( reader.nextInt(), reader.nextInt() );
			}
		}

		System.out.print( buffer );
	}

	public interface IUnionFind {

		public int size( int p );

		public boolean find( int p, int q );

		public void union( int p, int q );

	}

	public class UnionFind implements IUnionFind {
		private int[] id;
		private int[] sz;

		public UnionFind( int N ) {
			init( N );
		}

		public UnionFind( int[] id, int[] sz ) {
			this.id = id;
			this.sz = sz;
		}

		private int root( int i ) {
			while ( i != id[i] ) {
				id[i] = id[id[i]];
				i = id[i];
			}

			return i;
		}

		@Override
		public int size( int p ) {
			return sz[root( p )];
		}

		@Override
		public boolean find( int p, int q ) {
			return root( p ) == root( q );
		}

		@Override
		public void union( int p, int q ) {
			int i = root( p );
			int j = root( q );

			if ( i == j ) {
				return;
			}

			if ( sz[i] < sz[j] ) {
				id[i] = j;
				sz[j] += sz[i];
			} else {
				id[j] = i;
				sz[i] += sz[j];
			}
		}

		private void init( int N ) {
			id = new int[ N ];
			for ( int i = 0; i < N; ++i ) {
				id[i] = i;
			}

			sz = new int[ N ];
			Arrays.fill( sz, 1 );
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
		new Solution().solve();
	}

}

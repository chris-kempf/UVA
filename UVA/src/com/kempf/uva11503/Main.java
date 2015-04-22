package com.kempf.uva11503;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.HashMap;
import java.util.Map;
import java.util.StringTokenizer;

public class Main {

	private static int[] FRIENDS = new int[ 100000 ];
	private static int[] SZ = new int[ 100000 ];

	static {
		for ( int i = 0; i < FRIENDS.length; ++i ) {
			FRIENDS[i] = i;
			SZ[i] = 1;
		}
	}

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int cases = reader.nextInt();
		int[] friends = new int[ 100000 ];
		int[] sz = new int[ 100000 ];

		for ( int i = 0; i < cases; ++i ) {
			System.arraycopy( FRIENDS, 0, friends, 0, 100000 );
			System.arraycopy( SZ, 0, sz, 0, 100000 );
			SymbolTable symbols = new SymbolTable();
			int f = reader.nextInt();
			UF uf = new UF( friends, sz );

			for ( int j = 0; j < f; ++j ) {
				String one = reader.next();
				String two = reader.next();
				int p = symbols.getId( one );
				int q = symbols.getId( two );
				uf.union( p, q );

				System.out.println( uf.size( p, q ) );
			}
		}

	}

	public class UF {
		private int[] id;
		private int[] sz;

		public UF( int[] id, int[] sz ) {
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

		public int size( int p, int q ) {
			return sz[root( p )];
		}

		public boolean connected( int p, int q ) {
			return root( p ) == root( q );
		}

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
	}

	private static class SymbolTable {
		private Map<String, Integer> symbolToId = new HashMap<String, Integer>();
		private int nextId;

		public int getId( String symbol ) {
			Integer id = symbolToId.get( symbol );

			if ( id == null ) {
				id = nextId;
				symbolToId.put( symbol, nextId++ );
			}

			return id;
		}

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

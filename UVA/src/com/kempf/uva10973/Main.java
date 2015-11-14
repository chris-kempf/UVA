package com.kempf.uva10973;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

class Main {
	@SuppressWarnings("rawtypes")
	private static Set[] adj;
	private StringBuilder buffer = new StringBuilder( 16384 );
	private Set<Triangle> tris = new HashSet<Triangle>();

	static {
		adj = new Set[ 3000 ];

		for ( int i = 0; i < 3000; ++i ) {
			adj[i] = new HashSet<Integer>();
		}
	}

	@SuppressWarnings("unchecked")
	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int cases = reader.nextInt();

		for ( int i = 0; i < cases; ++i ) {
			int V = reader.nextInt();
			int E = reader.nextInt();
			clear( V );

			for ( int j = 0; j < E; ++j ) {
				int v1 = reader.nextInt() - 1;
				int v2 = reader.nextInt() - 1;

				if ( v1 >= V || v2 >= V ) {
					continue;
				}
				adj[v1].add( v2 );
				adj[v2].add( v1 );
			}

			//			System.out.println( count( V ) );
			buffer.append( count( V ) ).append( '\n' );
		}

		System.out.print( buffer );
	}

	@SuppressWarnings("unchecked")
	private int count( int V ) {
		tris.clear();

		for ( int v1 = 0; v1 < V; ++v1 ) {
			Set<Integer> v1adjSet = (Set<Integer>) adj[v1];

			for ( int v2 : v1adjSet ) {
				Set<Integer> v2adjSet = (Set<Integer>) adj[v2];

				for ( int v3 : v2adjSet ) {
					if ( v1adjSet.contains( v3 ) ) {
						tris.add( new Triangle( v1, v2, v3 ) );
					}
				}
			}

			processRemovals( v1 );
		}

		return tris.size();
	}

	@SuppressWarnings("unchecked")
	private void processRemovals( int v1 ) {
		Set<Integer> adjSet = adj[v1];

		for ( int v2 : adjSet ) {
			adj[v2].remove( v1 );
		}

		adj[v1].clear();
	}

	private void clear( int V ) {
		for ( int i = 0; i < V; ++i ) {
			adj[i].clear();
		}
	}

	private static class Triangle {
		private static int[] arr = new int[ 3 ];
		private int a;
		private int b;
		private int c;

		public Triangle( int a, int b, int c ) {
			arr[0] = a;
			arr[1] = b;
			arr[2] = c;
			Arrays.sort( arr );

			this.a = arr[0];
			this.b = arr[1];
			this.c = arr[2];
		}

		@Override
		public int hashCode() {
			final int prime = 31;
			int result = 1;
			result = prime * result + a;
			result = prime * result + b;
			result = prime * result + c;
			return result;
		}

		@Override
		public boolean equals( Object obj ) {
			Triangle other = (Triangle) obj;
			if ( a != other.a )
				return false;
			if ( b != other.b )
				return false;
			if ( c != other.c )
				return false;
			return true;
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

	static class InputReader {
		private BufferedReader reader;
		private int idx;
		private String next;
		private int len;

		public InputReader( InputStream stream ) {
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

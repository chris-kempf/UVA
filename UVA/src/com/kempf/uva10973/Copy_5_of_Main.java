package com.kempf.uva10973;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

class Copy_5_of_Main {
	@SuppressWarnings("rawtypes")
	private static Set[] adj;
	private StringBuilder buffer = new StringBuilder( 16384 );
	private Set<Edge> used = new HashSet<Edge>();
	private Set<Edge> removals = new HashSet<Edge>();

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

			System.out.println( count( V ) );
			//			buffer.append( count( V ) ).append( '\n' );
		}

		//		System.out.print( buffer );
	}

	@SuppressWarnings("unchecked")
	private int count( int V ) {
		int ts = 0;
		used.clear();
		removals.clear();

		for ( int v1 = 0; v1 < V; ++v1 ) {
			processRemovals();
			Set<Integer> v1adjSet = (Set<Integer>) adj[v1];

			for ( int v2 : v1adjSet ) {
				Set<Integer> v2adjSet = (Set<Integer>) adj[v2];

				for ( int v3 : v2adjSet ) {
					if ( v1adjSet.contains( v3 ) ) {
						++ts;
						processEdges( v1, v2, v3 );
						break;
					}
				}
			}
		}

		return ts;
	}

	private void processRemovals() {
		for ( Edge e : removals ) {
			adj[e.v1].remove( e.v2 );
			adj[e.v2].remove( e.v1 );
		}

		removals.clear();
	}

	private void processEdges( int v1, int v2, int v3 ) {
		processEdge( v1, v2 );
		processEdge( v2, v3 );
		processEdge( v3, v1 );
	}

	private void processEdge( int v1, int v2 ) {
		Edge e = new Edge( v1, v2 );

		if ( used.contains( e ) ) {
			removals.add( e );
		} else {
			used.add( e );
		}
	}

	private void clear( int V ) {
		for ( int i = 0; i < V; ++i ) {
			adj[i].clear();
		}
	}

	private static class Edge {
		private int v1;
		private int v2;

		public Edge( int v1, int v2 ) {
			this.v1 = v1;
			this.v2 = v2;

			if ( v1 > v2 ) {
				this.v1 = v2;
				this.v2 = v1;
			}
		}

		@Override
		public int hashCode() {
			final int prime = 31;
			int result = 1;
			result = prime * result + v1;
			result = prime * result + v2;
			return result;
		}

		@Override
		public boolean equals( Object obj ) {
			Edge other = (Edge) obj;
			if ( v1 != other.v1 )
				return false;
			if ( v2 != other.v2 )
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
		Copy_5_of_Main solver = new Copy_5_of_Main();

		try {
			solver.solve();
		} catch ( Throwable t ) {
			t.printStackTrace();
		}
	}

}

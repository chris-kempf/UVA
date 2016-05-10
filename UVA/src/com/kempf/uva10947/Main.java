package com.kempf.uva10947;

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
	private static final double EPS = 1e-8;
	private StringBuilder buffer = new StringBuilder( 16384 );
	private IGraph G;
	private boolean[] seen;

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );

		while ( true ) {
			int K = reader.nextInt();

			if ( K == -1 ) {
				break;
			}

			int M = reader.nextInt();

			List<Island> islands = new ArrayList<Island>();
			islands.add( new Island( reader.nextInt(), reader.nextInt(), reader.nextInt() ) );
			islands.add( new Island( reader.nextInt(), reader.nextInt(), reader.nextInt() ) );

			int N = reader.nextInt();
			for ( int n = 0; n < N; ++n ) {
				islands.add( new Island( reader.nextInt(), reader.nextInt(), reader.nextInt() ) );
			}

			G = new Graph( islands.size() );
			int V = G.V();
			for ( int v = 0; v < V; ++v ) {
				Island vi = islands.get( v );

				for ( int w = v + 1; w < V; ++w ) {
					if ( vi.canReach( islands.get( w ), K, M ) ) {
						G.addEdge( v, w );
					}
				}
			}

			seen = new boolean[ V ];
			dfs( 0 );

			if ( seen[1] ) {
				buffer.append( "Larry and Ryan will escape!\n" );
			} else {
				buffer.append( "Larry and Ryan will be eaten to death.\n" );
			}
		}

		System.out.print( buffer );
	}

	private void dfs( int v ) {
		seen[v] = true;

		for ( int w : G.adj( v ) ) {
			if ( !seen[w] ) {
				dfs( w );
			}
		}
	}

	private static class Island {
		private int x;
		private int y;
		private int r;

		public Island( int x, int y, int r ) {
			this.x = x;
			this.y = y;
			this.r = r;
		}

		public boolean canReach( Island other, int K, int M ) {
			double maxGap = K * M;
			double gap = dist( other ) - r - other.r;
			return gap < maxGap || Math.abs( gap - maxGap ) < EPS;
		}

		private double dist( Island other ) {
			return Math.sqrt( ( x - other.x ) * ( x - other.x ) + ( y - other.y ) * ( y - other.y ) );
		}

	}

	protected static interface IGraph {

		public int V();

		public Set<Integer> adj( int v );

		public Set<Integer> inVerts( int v );

		public void addEdge( int v, int w );

	}

	protected static class Graph implements IGraph {
		public static enum GraphType {
			Undirected, Directed;
		}

		@SuppressWarnings( "rawtypes" )
		private Set[] outVerts;
		@SuppressWarnings( "rawtypes" )
		private Set[] inVerts;
		private GraphType type;

		public Graph( int V ) {
			this( V, GraphType.Undirected );
		}

		public Graph( int V, GraphType type ) {
			outVerts = new Set[ V ];
			inVerts = new Set[ V ];
			this.type = type;
		}

		@Override
		public int V() {
			return outVerts.length;
		}

		@SuppressWarnings( "unchecked" )
		@Override
		public Set<Integer> adj( int v ) {
			if ( outVerts[v] == null ) {
				return Collections.emptySet();
			}

			return outVerts[v];
		}

		@Override
		public Set<Integer> inVerts( int v ) {
			if ( inVerts[v] == null ) {
				return Collections.emptySet();
			}

			return inVerts[v];
		}

		@Override
		public void addEdge( int v, int w ) {
			addDirectedEdge( v, w );

			if ( type == GraphType.Undirected ) {
				addDirectedEdge( w, v );
			}
		}

		@SuppressWarnings( "unchecked" )
		private void addDirectedEdge( int v, int w ) {
			if ( outVerts[v] == null ) {
				outVerts[v] = new HashSet<Integer>();
			}
			outVerts[v].add( w );

			if ( inVerts[w] == null ) {
				inVerts[w] = new HashSet<Integer>();
			}
			inVerts[w].add( v );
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

	public static void main( String args[] ) throws IOException {
		new Main().solve();
	}

}

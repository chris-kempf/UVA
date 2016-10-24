package com.kempf.uva1013;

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

class Main3 {
	private StringBuilder buffer = new StringBuilder( 16384 );
	private Island[] is;
	private int[] pops;
	private IGraph G;
	private boolean[] seen;
	private double longestEdge;

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int V;
		int serial = 1;

		while ( ( V = reader.nextInt() ) != 0 ) {
			buffer.append( "Island Group: " ).append( serial++ ).append( "  Average " );
			pops = new int[ V ];
			is = new Island[ V ];
			long totalPop = 0;

			for ( int v = 0; v < V; ++v ) {
				is[v] = new Island( reader.nextInt(), reader.nextInt() );
				pops[v] = reader.nextInt();
				totalPop += pops[v];
			}

			G = mst();
			seen = new boolean[ V ];
			double internetTimes = dfs( 0, 0.0 );
			buffer.append( String.format( "%.2f", internetTimes / totalPop ) ).append( '\n' );
		}

		System.out.print( buffer );
	}

	private double dfs( int v, double time ) {
		seen[v] = true;
		double total = time * pops[v];
		if ( time > longestEdge ) {
			total = longestEdge * pops[v];
		}

		for ( int w : G.adj( v ) ) {
			if ( !seen[w] ) {
				total += dfs( w, time + is[v].dist( is[w] ) );
			}
		}

		return total;
	}

	private IGraph mst() {
		List<Edge> es = edges();
		Collections.sort( es );
		UF uf = new UF( is.length );
		int mstEdgesNeeded = is.length - 1;
		int mstEdges = 0;
		IGraph G = new Graph( is.length );

		for ( int e = 0, E = es.size(); e < E; ++e ) {
			Edge edge = es.get( e );

			if ( !uf.connected( edge.v, edge.w ) ) {
				G.addEdge( edge.v, edge.w );
				uf.union( edge.v, edge.w );
				longestEdge = is[edge.v].dist( is[edge.w] );
			}

			++mstEdges;
			if ( mstEdges == mstEdgesNeeded ) {
				break;
			}
		}

		return G;
	}

	private List<Edge> edges() {
		List<Edge> es = new ArrayList<Edge>();

		for ( int v = 0; v < is.length; ++v ) {
			for ( int w = v + 1; w < is.length; ++w ) {
				es.add( new Edge( v, w, is[v].dist( is[w] ) ) );
			}
		}

		return es;
	}

	private static class Edge implements Comparable<Edge> {
		private int v;
		private int w;
		private double dist;

		public Edge( int v, int w, double dist ) {
			this.v = v;
			this.w = w;
			this.dist = dist;
		}

		@Override
		public int compareTo( Edge o ) {
			return Double.compare( dist, o.dist );
		}

	}

	private static class Island {
		private int x;
		private int y;

		public Island( int x, int y ) {
			this.x = x;
			this.y = y;
		}

		public double dist( Island other ) {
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

	public class UF {
		private int[] id;
		private int[] sz;

		public UF( int N ) {
			id = new int[ N ];
			for ( int i = 0; i < N; ++i ) {
				id[i] = i;
			}

			sz = new int[ N ];
			Arrays.fill( sz, 1 );
		}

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

		public int size( int p ) {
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
		new Main3().solve();
	}

}

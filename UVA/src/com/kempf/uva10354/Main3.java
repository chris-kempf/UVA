package com.kempf.uva10354;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.PriorityQueue;
import java.util.Set;
import java.util.StringTokenizer;

class Main3 {
	private static final int INF = 100000000;
	private StringBuilder buffer = new StringBuilder( 16384 );
	private int[][] weights;
	private int V;

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );

		while ( true ) {
			V = reader.nextInt();

			if ( V == -1 ) {
				break;
			}

			int E = reader.nextInt();
			int BH = reader.nextInt();
			int OF = reader.nextInt();
			int YH = reader.nextInt();
			int M = reader.nextInt();

			weights = new int[ V + 1 ][ V + 1 ];
			IGraph G = new Graph( V + 1 );
			for ( int e = 0; e < E; ++e ) {
				int v = reader.nextInt();
				int w = reader.nextInt();
				G.addEdge( v, w );
				weights[v][w] = reader.nextInt();
				weights[w][v] = weights[v][w];
			}

			EdgeWeightProvider edgey = new GridEdgeWeightProvider( weights );

			DijkstrasSP me = new DijkstrasSP( G, YH, edgey, bossy( OF, BH ) );
			if ( me.getCost( M ) == -1 ) {
				buffer.append( "MISSION IMPOSSIBLE.\n" );
			} else {
				buffer.append( me.getCost( M ) ).append( '\n' );
			}
		}

		System.out.print( buffer );
	}

	private Set<Integer> bossy( int office, int home ) {
		Set<Integer> offlimits = new HashSet<Integer>();
		int[][][] dists = fwGrid();

		for ( int k = 1; k <= V; ++k ) {
			for ( int i = 1; i <= V; ++i ) {
				for ( int j = 1; j <= V; ++j ) {
					dists[i][j][k] = Math.min( dists[i][j][k - 1], dists[i][k][k - 1] + dists[k][j][k - 1] );
				}
			}
		}

		return offlimits;
	}

	private int[][][] fwGrid() {
		int[][][] dists = new int[ V + 1 ][ V + 1 ][ V + 1 ];

		for ( int v = 1; v <= V; ++v ) {
			for ( int w = 1; w <= V; ++w ) {
				if ( v != w ) {
					if ( weights[v][w] != 0 ) {
						dists[v][w][0] = weights[v][w];
					} else {
						dists[v][w][0] = INF;
					}
				}
			}
		}

		return dists;
	}

	protected static interface EdgeWeightProvider {

		public int getWeight( int v, int w );

	}

	protected static class GridEdgeWeightProvider implements EdgeWeightProvider {
		private int[][] weights;

		public GridEdgeWeightProvider( int[][] weights ) {
			this.weights = weights;
		}

		@Override
		public int getWeight( int v, int w ) {
			return weights[v][w];
		}

	}

	protected static class DijkstrasSP {
		private IGraph G;
		private int v;
		private boolean[] seen;
		private EdgeWeightProvider weights;
		private PriorityQueue<EdgeKey> pq = new PriorityQueue<EdgeKey>();
		private int[] cost;
		private int[] prevs;
		private Set<Integer> offlimits;

		public DijkstrasSP( IGraph G, int v, EdgeWeightProvider weights ) {
			this( G, v, weights, new HashSet<Integer>() );
		}

		public DijkstrasSP( IGraph G, int v, EdgeWeightProvider weights, Set<Integer> offlimits ) {
			this.G = G;
			this.v = v;
			this.weights = weights;
			this.offlimits = offlimits;

			cost = new int[ G.V() ];
			prevs = new int[ G.V() ];
			Arrays.fill( cost, -1 );
			seen = new boolean[ G.V() ];
			sssp();
		}

		private Set<Integer> pathVerts( int dest ) {
			Set<Integer> path = new HashSet<Integer>();
			path.add( dest );

			while ( dest != -1 ) {
				path.add( dest );
				dest = prevs[dest];
			}

			return path;
		}

		public int getCost( int w ) {
			return cost[w];
		}

		private void sssp() {
			seen = new boolean[ G.V() ];
			if ( offlimits.contains( v ) ) {
				return;
			}

			cost[v] = 0;
			seen[v] = true;
			prevs[v] = -1;
			int ns = 1;
			adjustHorizonVerts( v );
			int cur = v;

			while ( ns != G.V() ) {
				EdgeKey next = next();

				if ( next == null ) {
					break;
				}

				seen[next.head] = true;
				prevs[next.head] = next.tail;
				cost[next.head] = cost[next.tail] + weights.getWeight( next.tail, next.head );
				cur = next.head;
				adjustHorizonVerts( cur );
				++ns;
			}
		}

		private EdgeKey next() {
			while ( !pq.isEmpty() ) {
				EdgeKey next = pq.remove();

				if ( !seen[next.head] && !offlimits.contains( next.head ) ) {
					return next;
				}
			}

			return null;
		}

		private void adjustHorizonVerts( int v ) {
			Iterator<Integer> vitty = G.adj( v ).iterator();

			while ( vitty.hasNext() ) {
				int w = vitty.next();

				if ( !seen[w] ) {
					pq.add( new EdgeKey( w, v, cost[v] + weights.getWeight( v, w ) ) );
				}
			}
		}

		private class EdgeKey implements Comparable<EdgeKey> {
			private int head;
			private int tail;
			private int min;

			public EdgeKey( int head, int tail, int min ) {
				this.head = head;
				this.tail = tail;
				this.min = min;
			}

			@Override
			public int compareTo( EdgeKey o ) {
				return min - o.min;
			}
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

	protected static interface ISymbolTable {

		public int getSymbolCount();

		public String getSymbolForId( int id );

		public int getIdForSymbol( String symbol );

	}

	protected static class SymbolTable implements ISymbolTable {
		private Map<String, Integer> nameToId = new HashMap<String, Integer>();
		private Map<Integer, String> idToName = new HashMap<Integer, String>();
		private int nextId;

		@Override
		public int getSymbolCount() {
			return nameToId.size();
		}

		@Override
		public String getSymbolForId( int id ) {
			return idToName.get( id );
		}

		@Override
		public int getIdForSymbol( String symbol ) {
			Integer id = nameToId.get( symbol );

			if ( id == null ) {
				id = nextId;
				nameToId.put( symbol, id );
				idToName.put( id, symbol );
				++nextId;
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

package com.kempf.uva10596;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.StringTokenizer;

class Main {
	private StringBuilder buffer = new StringBuilder( 16384 );
	private IGraph G;
	private boolean[] seen;
	private int V;
	private int[] adjs;

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );

		while ( ( V = reader.nextInt() ) != -1 ) {
			int E = reader.nextInt();

			G = new Graph( V );
			adjs = new int[ V ];

			for ( int e = 0; e < E; ++e ) {
				int v = reader.nextInt();
				int w = reader.nextInt();

				G.addEdge( v, w );
				++adjs[v];
				++adjs[w];
			}

			seen = new boolean[ V ];
			if ( E == 0 ) {
				buffer.append( "Not Possible" ).append( '\n' );
			} else {
				buffer.append( walkable() ? "Possible" : "Not Possible" ).append( '\n' );
			}
		}

		System.out.print( buffer );
	}

	private boolean walkable() {
		boolean needToWalk = true;
		boolean canReachAllRoads = true;

		for ( int v = 0; v < V; ++v ) {
			if ( !G.adj( v ).isEmpty() ) {
				if ( needToWalk ) {
					dfs( v );
					needToWalk = false;
				} else {
					if ( !seen[v] ) {
						canReachAllRoads = false;
					}
				}
			}
		}

		return canReachAllRoads && allEvenOnPath();
	}

	private boolean hasCircuit() {
		for ( int v = 0; v < V; ++v ) {
			if ( seen[v] && adjs[v] != 1 ) {
				return false;
			}
		}

		return true;
	}

	private boolean allEvenOnPath() {
		for ( int v = 0; v < V; ++v ) {
			if ( seen[v] && adjs[v] % 2 != 0 ) {
				return false;
			}
		}

		return true;
	}

	private void dfs( int v ) {
		seen[v] = true;

		for ( int w : G.adj( v ) ) {
			if ( !seen[w] ) {
				dfs( w );
			}
		}
	}

	protected static interface IGraph {

		public int V();

		public Set<Integer> adj( int v );

		public Set<Integer> inVerts( int v );

		public void addEdge( int v, int w );

	}

	protected static interface EdgeWeightProvider {

		public int getWeight( int v, int w );

	}

	private static class MappedUndirectedWeightProvider implements EdgeWeightProvider {
		private Map<EdgeWeightKey, Integer> keyToWeight = new HashMap<EdgeWeightKey, Integer>();
		private EdgeWeightKey lookup = new EdgeWeightKey( -1, -1 );

		public void addWeight( int v, int w, int weight ) {
			EdgeWeightKey key = new EdgeWeightKey( v, w );
			Integer curWeight = getWeight( v, w );

			if ( curWeight == -1 || weight < curWeight ) {
				keyToWeight.put( key, weight );
			}
		}

		@Override
		public int getWeight( int v, int w ) {
			lookup.setEdge( v, w );
			Integer weight = keyToWeight.get( lookup );

			if ( weight == null ) {
				return -1;
			}

			return weight;
		}

		private static class EdgeWeightKey {
			private int v;
			private int w;

			public EdgeWeightKey( int v, int w ) {
				setEdge( v, w );
			}

			public void setEdge( int v, int w ) {
				this.v = v;
				this.w = w;

				if ( w < v ) {
					this.v = w;
					this.w = v;
				}
			}

			@Override
			public int hashCode() {
				final int prime = 31;
				int result = 1;
				result = prime * result + v;
				result = prime * result + w;
				return result;
			}

			@Override
			public boolean equals( Object obj ) {
				if ( this == obj )
					return true;
				if ( obj == null )
					return false;
				if ( getClass() != obj.getClass() )
					return false;
				EdgeWeightKey other = (EdgeWeightKey) obj;
				if ( v != other.v )
					return false;
				if ( w != other.w )
					return false;
				return true;
			}

		}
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
		new Main().solve();
	}

}

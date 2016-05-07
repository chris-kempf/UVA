package com.kempf.uva10557;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.StringTokenizer;

class Main {
	private StringBuilder buffer = new StringBuilder( 16384 );
	private IGraph G;
	private int[] energy;
	private boolean[] seen;

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int V;

		while ( ( V = reader.nextInt() ) != -1 ) {
			energy = new int[ V ];
			G = new Graph( V, Graph.GraphType.Directed );
			for ( int v = 0; v < V; ++v ) {
				energy[v] = reader.nextInt();

				int E = reader.nextInt();
				for ( int e = 0; e < E; ++e ) {
					G.addEdge( v, reader.nextInt() - 1 );
				}
			}

			advent();
		}

		System.out.print( buffer );
	}

	private void advent() {
		int V = G.V();
		int[][] bf = new int[ V ][ V ];
		for ( int v = 0; v < V; ++v ) {
			Arrays.fill( bf[v], -1 );
		}
		bf[0][0] = 100;

		for ( int i = 1; i < V; ++i ) {
			for ( int v = 0; v < V; ++v ) {
				int best = -1;

				for ( int w : G.inVerts( v ) ) {
					if ( bf[i - 1][w] > 0 ) {
						best = Math.max( best, bf[i - 1][w] + energy[v] );
					}
				}

				if ( v == V - 1 && i == V - 1 && best == 0 ) {
					best = 1;
				}
				bf[i][v] = Math.max( bf[i - 1][v], best );
			}
		}

		if ( bf[V - 1][V - 1] > 0 ) {
			buffer.append( "winnable" );
		} else {
			if ( hasCycle( bf ) ) {
				buffer.append( "winnable" );
			} else {
				buffer.append( "hopeless" );
			}
		}

		buffer.append( '\n' );
	}

	private boolean hasCycle( int[][] bf ) {
		int V = G.V();

		for ( int v = 0; v < V; ++v ) {
			int best = -1;

			for ( int w : G.inVerts( v ) ) {
				if ( bf[V - 1][w] > 0 ) {
					best = Math.max( best, bf[V - 1][w] + energy[v] );
				}
			}

			if ( best > bf[V - 1][v] ) {
				if ( isLastRoomReachble( v ) ) {
					return true;
				}
			}
		}

		return false;
	}

	private boolean isLastRoomReachble( int v ) {
		seen = new boolean[ G.V() ];
		dfs( v );
		return seen[G.V() - 1];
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

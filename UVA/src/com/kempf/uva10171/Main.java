package com.kempf.uva10171;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.StringTokenizer;

class Main {
	private StringBuilder buffer = new StringBuilder( 16384 );

	private ISymbolTable symbolTable;

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int E;

		while ( ( E = reader.nextInt() ) != 0 ) {
			List<EdgeDetails> edges = new ArrayList<EdgeDetails>();
			symbolTable = new SymbolTable();

			for ( int e = 0; e < E; ++e ) {
				AgeLimit ageLimit = AgeLimit.valueOf( reader.next() );
				EdgeType edgeType = EdgeType.valueOf( reader.next() );
				int s = symbolTable.getIdForSymbol( reader.next() );
				int t = symbolTable.getIdForSymbol( reader.next() );
				int exertion = reader.nextInt();

				edges.add( new EdgeDetails( ageLimit, edgeType, s, t, exertion ) );
			}

			meet( edges, symbolTable.getIdForSymbol( reader.next() ), symbolTable.getIdForSymbol( reader.next() ) );
		}

		System.out.print( buffer );
	}

	private void meet( List<EdgeDetails> edges, int man, int rev ) {
		BellmanFord bfYoung = determineCosts( edges, AgeLimit.Y, man );
		BellmanFord bfOld = determineCosts( edges, AgeLimit.M, rev );
		int minCost = Integer.MAX_VALUE;
		List<String> meetVerts = new ArrayList<String>();

		for ( int v = 0, V = symbolTable.getSymbolCount(); v < V; ++v ) {
			if ( bfYoung.reachable( v ) && bfOld.reachable( v ) ) {
				int cost = bfYoung.cost( v ) + bfOld.cost( v );

				if ( cost < minCost ) {
					minCost = cost;
					meetVerts.clear();
					meetVerts.add( symbolTable.getSymbolForId( v ) );
				} else if ( cost == minCost ) {
					meetVerts.add( symbolTable.getSymbolForId( v ) );
				}
			}
		}

		if ( minCost != Integer.MAX_VALUE ) {
			buffer.append( minCost );
			Collections.sort( meetVerts );

			for ( String meet : meetVerts ) {
				buffer.append( ' ' ).append( meet );
			}
			buffer.append( '\n' );
		} else {
			buffer.append( "You will never meet.\n" );
		}
	}

	private BellmanFord determineCosts( List<EdgeDetails> edges, AgeLimit ageLimit, int s ) {
		IGraph G = new Graph( symbolTable.getSymbolCount(), Graph.GraphType.Directed );
		int[][] weights = new int[ G.V() ][ G.V() ];

		for ( EdgeDetails e : edges ) {
			if ( e.ageLimit == ageLimit ) {
				if ( e.edgeType == EdgeType.B ) {
					G.addEdge( e.s, e.t );
					G.addEdge( e.t, e.s );
					weights[e.s][e.t] = e.exertion;
					weights[e.t][e.s] = e.exertion;
				} else {
					G.addEdge( e.s, e.t );
					weights[e.s][e.t] = e.exertion;
				}
			}
		}

		return new BellmanFord( G, weights, s );
	}

	private static class BellmanFord {
		private static final int INF = 99999999;
		private IGraph G;
		private int[][] costs;
		private int V;

		public BellmanFord( IGraph G, int[][] weights, int s ) {
			this.G = G;
			this.V = G.V();

			init( s, weights );
		}

		public boolean reachable( int v ) {
			return costs[V - 1][v] != INF;
		}

		public int cost( int v ) {
			return costs[V - 1][v];
		}

		private void init( int s, int[][] weights ) {
			costs = new int[ G.V() ][ G.V() ];
			Arrays.fill( costs[0], INF );
			costs[0][s] = 0;

			for ( int edgeBudget = 1, V = G.V(); edgeBudget < V; ++edgeBudget ) {
				for ( int v = 0; v < V; ++v ) {
					int relax = INF;

					for ( int w : G.inVerts( v ) ) {
						if ( costs[edgeBudget - 1][w] != INF ) {
							relax = Math.min( costs[edgeBudget - 1][w] + weights[w][v], relax );
						}
					}

					costs[edgeBudget][v] = Math.min( costs[edgeBudget - 1][v], relax );
				}
			}
		}

	}

	private static class EdgeDetails {
		private AgeLimit ageLimit;
		private EdgeType edgeType;
		private int s;
		private int t;
		private int exertion;

		public EdgeDetails( AgeLimit ageLimit, EdgeType edgeType, int s, int t, int exertion ) {
			this.ageLimit = ageLimit;
			this.edgeType = edgeType;
			this.s = s;
			this.t = t;
			this.exertion = exertion;
		}

	}

	protected static enum EdgeType {
		U( "uni-directional" ), B( "bi-directional" );

		public String getDesc() {
			return desc;
		}

		private String desc;

		private EdgeType( String desc ) {
			this.desc = desc;
		}
	}

	protected static enum AgeLimit {
		Y( "young" ), M( "men" );

		public String getDesc() {
			return desc;
		}

		public void setDesc( String desc ) {
			this.desc = desc;
		}

		private String desc;

		private AgeLimit( String desc ) {
			this.desc = desc;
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
		public Set<Integer> inVerts( int v ) {
			if ( inVerts[v] == null ) {
				return Collections.emptySet();
			}

			return inVerts[v];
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

	public static void main( String args[] ) throws IOException {
		new Main().solve();
	}

}

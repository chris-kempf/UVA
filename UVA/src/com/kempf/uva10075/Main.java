package com.kempf.uva10075;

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
	private static final double INF = 1e10;
	private StringBuilder buffer = new StringBuilder( 16384 );
	private ISymbolTable symbols;
	private double[][][] dists;
	private int V;

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int serial = 1;

		while ( true ) {
			V = reader.nextInt();
			int E = reader.nextInt();
			int Q = reader.nextInt();

			if ( V == 0 && E == 0 && Q == 0 ) {
				break;
			}

			if ( serial > 1 ) {
				buffer.append( '\n' );
			}

			buffer.append( "Case #" ).append( serial++ ).append( '\n' );
			symbols = new SymbolTable();
			Airport[] airports = new Airport[ V ];
			for ( int v = 0; v < V; ++v ) {
				symbols.getIdForSymbol( reader.next() );
				airports[v] = new Airport( reader.nextDouble(), reader.nextDouble() );
			}

			dists = floydWarshallInit( V );
			for ( int e = 0; e < E; ++e ) {
				int v = symbols.getIdForSymbol( reader.next() );
				int w = symbols.getIdForSymbol( reader.next() );

				double dist = airports[v].dist( airports[w] );
				dists[v][w][0] = dist;
				dists[w][v][0] = dist;
			}

			apsp();
			process( reader, Q );
		}

		System.out.print( buffer );
	}

	private void process( InputReader reader, int Q ) {
		for ( int q = 0; q < Q; ++q ) {
			int v = symbols.getIdForSymbol( reader.next() );
			int w = symbols.getIdForSymbol( reader.next() );

			if ( dists[v][w][V - 1] < INF ) {
				buffer.append( (int) Math.round( dists[v][w][V - 1] ) ).append( " km\n" );
			} else {
				buffer.append( "no route exists\n" );
			}
		}
	}

	private void apsp() {
		for ( int k = 1; k < V; ++k ) {
			for ( int i = 1; i < V; ++i ) {
				for ( int j = 1; j < V; ++j ) {
					double bestBeforeK = dists[i][j][k - 1];
					double bestWithK = INF;

					if ( dists[i][k][k - 1] < INF && dists[k][j][k - 1] < INF ) {
						bestWithK = dists[i][k][k - 1] + dists[k][j][k - 1];
					}

					dists[i][j][k] = Math.min( bestBeforeK, bestWithK );
				}
			}
		}
	}

	private double[][][] floydWarshallInit( int V ) {
		double[][][] fw = new double[ V ][ V ][ V ];

		for ( int i = 0; i < V; ++i ) {
			for ( int j = 0; j < V; ++j ) {
				if ( i != j ) {
					fw[i][j][0] = INF;
				}
			}
		}

		return fw;
	}

	protected static class Airport {
		private static final double PI = 3.141592653589793;
		private static final double EARTH_RAD_KM = 6378;
		private static final double EARTH_RAD_SQ = EARTH_RAD_KM * EARTH_RAD_KM;
		private static final double EARTH_CIRC = 2.0 * PI * EARTH_RAD_KM;
		private static final double EARTH_CIRC_PER_RAD = EARTH_CIRC / ( 2 * PI );
		private static final double LAT_KM = EARTH_RAD_KM / 90.0;
		private static final double LONG_KM = EARTH_RAD_KM / 90.0;
		private double latitude;
		private double longitude;

		public Airport( double latitude, double longitude ) {
			this.latitude = latitude;
			this.longitude = longitude;
		}

		public double dist( Airport other ) {
			double longDist = shortestLongitudeDelta( other ) * LONG_KM;
			double latDist = shortestLatitudeDelta( other ) * LAT_KM;
			double arc = Math.sqrt( longDist * longDist + latDist * latDist );

			double angle = Math.acos( ( EARTH_RAD_SQ + EARTH_RAD_SQ - arc * arc ) / ( 2.0 * EARTH_RAD_SQ ) );
			return angle * EARTH_CIRC_PER_RAD;
		}

		protected double shortestLongitudeDelta( Airport other ) {
			double distFrom0 = Math.abs( longitude ) + Math.abs( other.longitude );
			double distFrom180 = 360 - ( Math.abs( longitude ) + Math.abs( other.longitude ) );
			double rawDist = Math.abs( longitude - other.longitude );

			return Math.min( distFrom0, Math.min( distFrom180, rawDist ) );
		}

		protected double shortestLatitudeDelta( Airport other ) {
			return Math.max( latitude, other.latitude ) - Math.min( latitude, other.latitude );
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

		@SuppressWarnings( "unchecked" )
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

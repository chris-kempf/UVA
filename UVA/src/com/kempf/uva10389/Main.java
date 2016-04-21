package com.kempf.uva10389;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.PriorityQueue;
import java.util.Set;
import java.util.StringTokenizer;

class Main {
	private static final double KM_HR_TRAIN = 1000.0 * 40.0;
	private static final double KM_HR_WALK = 1000.0 * 10.0;
	private InputReader reader;
	private StringBuilder buffer = new StringBuilder( 16384 );
	private IGraph G;
	private double[][] costs;

	void solve() throws IOException {
		reader = new InputReader( System.in );
		int cases = reader.nextInt();

		for ( int i = 0; i < cases; ++i ) {
			if ( i > 0 ) {
				buffer.append( '\n' );
			}

			VertManager vert = new VertManager();
			Point home = new Point( reader.nextInt(), reader.nextInt() );
			Point school = new Point( reader.nextInt(), reader.nextInt() );
			int homeVert = vert.getVid( home );
			int schoolVert = vert.getVid( school );
			G = new Graph( 202 );
			costs = new double[ G.V() ][ G.V() ];
			for ( int v = 0, V = G.V(); v < V; ++v ) {
				Arrays.fill( costs[v], Integer.MAX_VALUE );
			}
			List<Point> allStops = new ArrayList<Point>();

			while ( true ) {
				String itinerary = reader.readln();

				if ( itinerary == null || itinerary.isEmpty() ) {
					break;
				}

				List<Point> line = loadStops( itinerary );
				for ( int v = 0, lim = line.size() - 1; v < lim; ++v ) {
					Point p1 = line.get( v );
					Point p2 = line.get( v + 1 );
					int v1 = vert.getVid( p1 );
					int v2 = vert.getVid( p2 );

					addEdge( v1, v2, ( p1.dist( p2 ) / KM_HR_TRAIN ) * 60.0 );
					addEdge( homeVert, v1, ( home.dist( p1 ) / KM_HR_WALK ) * 60.0 );
					addEdge( schoolVert, v1, ( school.dist( p1 ) / KM_HR_WALK ) * 60.0 );
					addEdge( homeVert, v2, ( home.dist( p2 ) / KM_HR_WALK ) * 60.0 );
					addEdge( schoolVert, v2, ( school.dist( p2 ) / KM_HR_WALK ) * 60.0 );
				}

				allStops.addAll( line );
			}

			for ( int v = 0, V = allStops.size(); v < V; ++v ) {
				Point stop1 = allStops.get( v );
				int v1 = vert.getVid( stop1 );

				for ( int w = v + 1; w < V; ++w ) {
					Point stop2 = allStops.get( w );
					int v2 = vert.getVid( stop2 );
					addEdge( v1, v2, ( stop1.dist( stop2 ) / KM_HR_WALK ) * 60.0 );
				}
			}

			DijkstrasSP sp = new DijkstrasSP( G, homeVert, new GridEdgeWeightProvider( costs ) );
			buffer.append( (int) Math.round( sp.getCost( schoolVert ) ) ).append( '\n' );
		}

		System.out.print( buffer );
	}

	private void addEdge( int v1, int v2, double mins ) {
		if ( v1 == v2 ) {
			return;
		}

		G.addEdge( v1, v2 );
		costs[v1][v2] = Math.min( mins, costs[v1][v2] );
		costs[v2][v1] = Math.min( mins, costs[v2][v1] );
	}

	private List<Point> loadStops( String lineDesc ) {
		List<Point> line = new ArrayList<Point>();
		String[] chunks = lineDesc.split( "\\s+" );
		int idx = 0;
		while ( true ) {
			int x = Integer.parseInt( chunks[idx++] );
			int y = Integer.parseInt( ( chunks[idx++] ) );

			if ( x == -1 && y == -1 ) {
				break;
			}

			line.add( new Point( x, y ) );
		}

		return line;
	}

	private static class VertManager {
		private Map<Point, Integer> ptToVert = new HashMap<Point, Integer>();
		int vid;

		public int getVid( Point p ) {
			if ( ptToVert.get( p ) == null ) {
				ptToVert.put( p, vid++ );
			}

			return ptToVert.get( p );
		}

	}

	protected static interface EdgeWeightProvider {

		public double getWeight( int v, int w );

	}

	protected static class Point {
		private int x;
		private int y;

		public Point( int x, int y ) {
			this.x = x;
			this.y = y;
		}

		public double dist( Point other ) {
			return Math.sqrt( ( other.x - x ) * ( other.x - x ) + ( other.y - y ) * ( other.y - y ) );
		}

		@Override
		public int hashCode() {
			final int prime = 31;
			int result = 1;
			result = prime * result + x;
			result = prime * result + y;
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
			Point other = (Point) obj;
			if ( x != other.x )
				return false;
			if ( y != other.y )
				return false;
			return true;
		}

	}

	protected static class GridEdgeWeightProvider implements EdgeWeightProvider {
		private double[][] weights;

		public GridEdgeWeightProvider( double[][] weights ) {
			this.weights = weights;
		}

		@Override
		public double getWeight( int v, int w ) {
			return weights[v][w];
		}

	}

	protected static class DijkstrasSP {
		private IGraph G;
		private int v;
		private boolean[] seen;
		private EdgeWeightProvider weights;
		private PriorityQueue<EdgeKey> pq = new PriorityQueue<EdgeKey>();
		private double[] cost;

		public DijkstrasSP( IGraph G, int v, EdgeWeightProvider weights ) {
			this.G = G;
			this.v = v;
			this.weights = weights;

			cost = new double[ G.V() ];
			Arrays.fill( cost, -1 );
			seen = new boolean[ G.V() ];
			sssp();
		}

		public double getCost( int w ) {
			return cost[w];
		}

		private void sssp() {
			seen = new boolean[ G.V() ];
			cost[v] = 0;
			seen[v] = true;
			int ns = 1;
			adjustHorizonVerts( v );
			int cur = v;

			while ( ns != G.V() ) {
				EdgeKey next = next();

				if ( next == null ) {
					break;
				}

				seen[next.head] = true;
				cost[next.head] = cost[next.tail] + weights.getWeight( next.tail, next.head );
				cur = next.head;
				adjustHorizonVerts( cur );
				++ns;
			}
		}

		private EdgeKey next() {
			while ( !pq.isEmpty() ) {
				EdgeKey next = pq.remove();

				if ( !seen[next.head] ) {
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
			private double min;

			public EdgeKey( int head, int tail, double min ) {
				this.head = head;
				this.tail = tail;
				this.min = min;
			}

			@Override
			public int compareTo( EdgeKey o ) {
				return Double.compare( min, o.min );
			}
		}
	}

	protected static interface IGraph {

		public int V();

		public Set<Integer> adj( int v );

		public void addEdge( int v, int w );

	}

	protected static class Graph implements IGraph {
		public static enum GraphType {
			Undirected, Directed;
		}

		@SuppressWarnings( "rawtypes" )
		private Set[] verts;
		private GraphType type;

		public Graph( int V ) {
			this( V, GraphType.Undirected );
		}

		public Graph( int V, GraphType type ) {
			verts = new Set[ V ];
			this.type = type;
		}

		@Override
		public int V() {
			return verts.length;
		}

		@SuppressWarnings( "unchecked" )
		@Override
		public Set<Integer> adj( int v ) {
			return verts[v];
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
			if ( verts[v] == null ) {
				verts[v] = new HashSet<Integer>();
			}

			verts[v].add( w );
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

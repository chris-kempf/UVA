package com.kempf.uva10816;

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
import java.util.Stack;
import java.util.StringTokenizer;

class Main {
	private static final double INF = 100000000;
	private static final double EPS = 1e-2;

	private StringBuilder buffer = new StringBuilder( 16384 );
	private int V;
	private int E;
	private int S;
	private int T;
	private double minTemp;
	private double maxTemp;
	private double[][] dists;
	private boolean[] seen;
	private int[] from;
	private IGraph G;
	private EdgeManager[][] edges;

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );

		while ( true ) {
			V = reader.nextInt();

			if ( V == -1 ) {
				break;
			}

			E = reader.nextInt();
			S = reader.nextInt() - 1;
			T = reader.nextInt() - 1;

			dists = new double[ V ][ V ];
			edges = new EdgeManager[ V ][ V ];
			for ( int v = 0; v < V; ++v ) {
				Arrays.fill( edges[v], null );
			}

			minTemp = INF;
			maxTemp = Double.MIN_VALUE;
			for ( int e = 0; e < E; ++e ) {
				int v = reader.nextInt() - 1;
				int w = reader.nextInt() - 1;
				double temp = reader.nextDouble();
				double len = reader.nextDouble();

				EdgeManager em = edges[v][w];
				if ( em == null ) {
					em = new EdgeManager();
					edges[v][w] = em;
					edges[w][v] = em;
				}

				em.addEdge( new Edge( len, temp ) );

				if ( temp < minTemp ) {
					minTemp = temp;
				}
				if ( temp > maxTemp ) {
					maxTemp = temp;
				}
			}

			findPath();
		}

		System.out.print( buffer );
	}

	private void findPath() {
		double left = minTemp - 10.0;
		double right = maxTemp + 10.0;
		from = new int[ V ];
		seen = new boolean[ V ];

		while ( Math.abs( right - left ) > EPS || !seen[T] ) {
			double temp = ( right + left ) / 2.0;

			Arrays.fill( seen, false );
			Arrays.fill( from, -1 );

			G = G( temp );
			dfs( S );

			if ( seen[T] ) {
				right = temp;
			} else {
				left = temp;
			}
		}

		outputResults( left );
	}

	private void outputResults( double temp ) {
		double dist = printPathGetTotalDist();
		buffer.append( String.format( "%.1f %.1f%n", dist, temp ) );
	}

	private double printPathGetTotalDist() {
		double d = 0;
		Stack<Integer> p = getPath();
		boolean appended = false;

		while ( !p.isEmpty() ) {
			if ( appended ) {
				buffer.append( ' ' );
			}

			int next = p.pop();
			appended = true;
			buffer.append( next );

			if ( !p.isEmpty() ) {
				d += dists[next - 1][p.peek() - 1];
			}
		}

		buffer.append( '\n' );
		return d;
	}

	private Stack<Integer> getPath() {
		Stack<Integer> path = new Stack<Integer>();
		int v = T;
		path.push( T + 1 );

		while ( v != -1 ) {
			v = from[v];

			if ( v == -1 ) {
				break;
			} else {
				path.push( v + 1 );
			}
		}

		return path;
	}

	private void dfs( int v ) {
		seen[v] = true;

		for ( int w : G.adj( v ) ) {
			if ( !seen[w] ) {
				dfs( w );
				from[w] = v;
			}
		}
	}

	private IGraph G( double maxTemp ) {
		IGraph G = new Graph( V );

		for ( int v = 0; v < V; ++v ) {
			Arrays.fill( dists[v], INF );
		}

		for ( int v = 0; v < V; ++v ) {
			for ( int w = v + 1; w < V; ++w ) {
				EdgeManager em = edges[v][w];

				if ( em != null ) {
					Edge e = em.getEdge( maxTemp );
					if ( e != null ) {
						G.addEdge( v, w );
						dists[v][w] = e.len;
						dists[w][v] = e.len;
					}
				}
			}
		}

		return G;
	}

	private static class EdgeManager {
		private List<Edge> es = new ArrayList<Edge>();
		private boolean sorted = false;
		private Edge key = new Edge( 0.0, 0.0 );

		public void addEdge( Edge e ) {
			es.add( e );
		}

		public Edge getEdge( double maxTemp ) {
			if ( !sorted ) {
				Collections.sort( es );
			}

			key.temp = maxTemp;
			int idx = Collections.binarySearch( es, key );
			if ( idx < 0 ) {
				idx = -( idx + 1 );

				if ( idx >= es.size() ) {
					idx = es.size() - 1;
				}
			}

			Edge best = es.get( idx );
			if ( best.temp > maxTemp ) {
				return null;
			}
			
			while ( idx >= 0 ) {
				Edge next = es.get( idx-- );

				if ( next.len < best.len ) {
					best = next;
				}
			}

			return best;
		}
	}

	private static class Edge implements Comparable<Edge> {
		private double len;
		private double temp;

		public Edge( double len, double temp ) {
			this.len = len;
			this.temp = temp;
		}

		@Override
		public int compareTo( Edge o ) {
			return Double.compare( temp, o.temp );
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

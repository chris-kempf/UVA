package com.kempf.uva11474;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.StringTokenizer;

class Main {
	private StringBuilder buffer = new StringBuilder( 16384 );
	private boolean saved;
	private boolean[] seen;

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int cases = reader.nextInt();

		for ( int i = 0; i < cases; ++i ) {
			int trees = reader.nextInt();
			int docs = reader.nextInt();
			int minTreeCommunication = reader.nextInt();
			int minDrDist = reader.nextInt();
			List<ForestDweller> fd = new ArrayList<ForestDweller>();

			for ( int d = 0; d < docs; ++d ) {
				ForestDweller doc = new ForestDweller();
				doc.addPoint( new Point( reader.nextInt(), reader.nextInt() ) );
				fd.add( doc );
			}

			for ( int t = 0; t < trees; ++t ) {
				ForestDweller tree = new ForestDweller();
				int bs = reader.nextInt();
				for ( int b = 0; b < bs; ++b ) {
					tree.addPoint( new Point( reader.nextInt(), reader.nextInt() ) );
				}
				fd.add( tree );
			}

			IGraph G = new Graph( trees + docs );
			int V = G.V();

			for ( int d = 0; d < docs; ++d ) {
				ForestDweller doctor = fd.get( d );

				for ( int t = docs; t < V; ++t ) {
					if ( doctor.canReach( fd.get( t ), minDrDist ) ) {
						G.addEdge( d, t );
					}
				}
			}

			for ( int v = docs; v < V; ++v ) {
				ForestDweller tree = fd.get( v );
				for ( int w = v + 1; w < V; ++w ) {
					if ( tree.canReach( fd.get( w ), minTreeCommunication ) ) {
						G.addEdge( v, w );
					}
				}
			}

			saved = false;
			seen = new boolean[ V ];
			dfs( G, docs, docs - 1 );
			buffer.append( saved ? "Tree can be saved :)" : "Tree can't be saved :(" ).append( '\n' );
		}

		System.out.print( buffer );
	}

	private void dfs( IGraph G, int v, int lastDoc ) {
		seen[v] = true;
		if ( v <= lastDoc ) {
			saved = true;
		}

		for ( int w : G.adj( v ) ) {
			if ( !seen[w] ) {
				dfs( G, w, lastDoc );
			}
		}
	}

	private static class Point {
		private double x;
		private double y;

		public Point( double x, double y ) {
			this.x = x;
			this.y = y;
		}

		private double dist( Point o ) {
			return Math.sqrt( ( x - o.x ) * ( x - o.x ) + ( y - o.y ) * ( y - o.y ) );
		}

	}

	private static class ForestDweller {
		private static final double EPS = 1e-8;
		private List<Point> points = new ArrayList<Point>();

		public void addPoint( Point p ) {
			points.add( p );
		}

		public List<Point> getPoints() {
			return points;
		}

		public boolean canReach( ForestDweller other, double minDist ) {
			for ( Point p1 : points ) {
				for ( Point p2 : other.getPoints() ) {
					double d = p1.dist( p2 );

					if ( d < minDist ) {
						return true;
					}

					if ( Math.abs( d - minDist ) < EPS ) {
						return true;
					}
				}
			}

			return false;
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

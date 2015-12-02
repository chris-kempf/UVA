package com.kempf.uva10687;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.StringTokenizer;

class Main {
	private static final double EPS = 1e-8;
	private StringBuilder buffer = new StringBuilder( 16384 );
	private List<Point> points = new ArrayList<Point>( 1024 );
	private List<DistanceResult> dists = new ArrayList<DistanceResult>( 1024 );
	private List<Point> closest = new ArrayList<Point>( 1024 );
	private Comparator<DistanceResult> comp = new DistComparator();
	private KempfBitSet marked = new KempfBitSet( 2000 );

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int V;

		while ( ( V = reader.nextInt() ) != 0 ) {
			points.clear();

			for ( int v = 0; v < V; ++v ) {
				points.add( new Point( reader.nextInt(), reader.nextInt(), v ) );
			}

			if ( V <= 3 ) {
				buffer.append( "All stations are reachable.\n" );
			} else {
				buffer.append( paddle( V ) ? "All stations are reachable.\n" : "There are stations that are unreachable.\n" );
			}
		}

		System.out.print( buffer );
	}

	private boolean paddle( int N ) {
		Graph G = new DirectedGraph( N );

		for ( int n = 0; n < N; ++n ) {
			dists.clear();
			Point cur = points.get( n );

			for ( int m = 0; m < N; ++m ) {
				if ( m != n ) {
					dists.add( cur.dist( points.get( m ) ) );
				}
			}

			Collections.sort( dists, comp );
			addClosest( G, n, N );
		}

		return checkReach( G, N );
	}

	private boolean checkReach( Graph G, int V ) {
		marked.clear();
		dfs( G, 0 );

		for ( int v = 0; v < V; ++v ) {
			if ( !marked.isBitSet( v ) ) {
				return false;
			}
		}

		return true;
	}

	private void dfs( Graph G, int v ) {
		marked.setBit( v );

		for ( int adj : G.adj( v ) ) {
			if ( !marked.isBitSet( adj ) ) {
				dfs( G, adj );
			}
		}
	}

	private void addClosest( Graph G, int head, int N ) {
		DistanceResult res1 = dists.get( 0 );
		DistanceResult res2 = dists.get( 1 );

		if ( !eq( res1.dist, res2.dist ) ) {
			G.addEdge( head, res1.pidx );

			loadAllEqs( res2.dist, 1, N );
			List<Point> criticals = Point.westernMost( closest );
			if ( criticals.size() == 2 ) {
				G.addEdge( head, Point.southernMost( criticals ).get( 0 ).idx );
			} else {
				G.addEdge( head, criticals.get( 0 ).idx );
			}
		} else {
			loadAllEqs( res1.dist, 0, N );
			addCriticals( G, head );
		}
	}

	private void addCriticals( Graph G, int head ) {
		List<Point> criticals = Point.westernMost( closest );

		if ( criticals.size() == 2 ) {
			G.addEdge( head, criticals.get( 0 ).idx );
			G.addEdge( head, criticals.get( 1 ).idx );
		} else {
			Point c1 = criticals.get( 0 );
			G.addEdge( head, c1.idx );
			closest.remove( c1 );
			G.addEdge( head, Point.southernMost( closest ).get( 0 ).idx );
		}
	}

	private void loadAllEqs( double dist, int idx, int N ) {
		closest.clear();

		for ( int i = idx; i < N - 1; ++i ) {
			if ( eq( dists.get( i ).dist, dist ) ) {
				closest.add( points.get( dists.get( i ).pidx ) );
			}
		}
	}

	public static boolean eq( double x1, double x2 ) {
		return Math.abs( x1 - x2 ) < EPS;
	}

	private static class DistanceResult {
		private double dist;
		private int pidx;

		public DistanceResult( double dist, int pidx ) {
			this.dist = dist;
			this.pidx = pidx;
		}

	}

	protected static class Point {
		protected int x;
		protected int y;
		private int idx;

		public Point( int x, int y, int idx ) {
			this.x = x;
			this.y = y;
			this.idx = idx;
		}

		public static enum Dir {
			West {
				@Override
				public int comp( Point p ) {
					return p.x;
				}
			},
			South {
				@Override
				public int comp( Point p ) {
					return p.y;
				}
			};

			public abstract int comp( Point p );
		}

		public static List<Point> westernMost( List<Point> ps ) {
			return closestInDir( ps, Dir.West );
		}

		public static List<Point> southernMost( List<Point> ps ) {
			return closestInDir( ps, Dir.South );
		}

		public static List<Point> closestInDir( List<Point> ps, Dir dir ) {
			Point closest = ps.get( 0 );
			int eqs = 1;
			int comp = dir.comp( closest );
			List<Point> close = new ArrayList<Point>();
			close.add( closest );

			for ( int i = 1, lim = ps.size(); i < lim; ++i ) {
				if ( dir.comp( ps.get( i ) ) < comp ) {
					closest = ps.get( i );
					close.clear();
					close.add( closest );
					eqs = 1;
					comp = dir.comp( closest );
				} else if ( dir.comp( ps.get( i ) ) == comp ) {
					close.add( ps.get( i ) );
				}
			}

			return close;
		}

		public DistanceResult dist( Point o ) {
			return new DistanceResult( Math.sqrt( ( x - o.x ) * ( x - o.x ) + ( y - o.y ) * ( y - o.y ) ), o.idx );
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

	protected static class DistComparator implements Comparator<DistanceResult> {

		@Override
		public int compare( DistanceResult d1, DistanceResult d2 ) {
			return Double.compare( d1.dist, d2.dist );
		}

	}

	protected static interface Graph {

		public int V();

		public int E();

		public Collection<Integer> adj( int vertex );

		public void addEdge( int v1, int v2 );

		public boolean haveEdge( int v1, int v2 );

	}

	protected static class UndirectedGraph extends DirectedGraph {

		public UndirectedGraph( int V ) {
			super( V );
		}

		@SuppressWarnings("unchecked")
		@Override
		public void addEdge( int v1, int v2 ) {
			super.addEdge( v1, v2 );

			++E;
			adjSets[v2].add( v1 );
		}

	}

	@SuppressWarnings("rawtypes")
	protected static class DirectedGraph implements Graph {
		protected Set[] adjSets;
		protected int E;

		public DirectedGraph( int V ) {
			adjSets = new Set[ V ];

			for ( int i = 0; i < V; ++i ) {
				adjSets[i] = new HashSet<Integer>();
			}
		}

		@Override
		public int V() {
			return adjSets.length;
		}

		@Override
		public int E() {
			return E;
		}

		@SuppressWarnings("unchecked")
		@Override
		public Collection<Integer> adj( int vertex ) {
			return adjSets[vertex];
		}

		@SuppressWarnings("unchecked")
		@Override
		public void addEdge( int v1, int v2 ) {
			++E;
			adjSets[v1].add( v2 );
		}

		@Override
		public boolean haveEdge( int v1, int v2 ) {
			return adjSets[v1].contains( v2 );
		}

	}

	protected static class SymbolTable {
		private Map<String, Integer> nameToId = new HashMap<String, Integer>();
		private Map<Integer, String> idToName = new HashMap<Integer, String>();
		private int nextId;

		public int getSymbolCount() {
			return nameToId.size();
		}

		public String getSymbolForId( int id ) {
			return idToName.get( id );
		}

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

	protected static class UF {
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

	protected static class KempfBitSet {
		private static long[] bitOffsets;
		private static long[] bitMasks;

		static {
			bitOffsets = new long[ 64 ];
			bitMasks = new long[ 64 ];
			long offset = 1;

			for ( int i = 0; i < 64; ++i ) {
				bitOffsets[i] = offset;
				bitMasks[i] = Long.MAX_VALUE - offset;
				offset <<= 1;
			}

		}

		private int capacity;
		private long[] bits;

		public KempfBitSet( KempfBitSet other ) {
			this.bits = new long[ other.bits.length ];
			this.capacity = other.capacity;

			System.arraycopy( other.bits, 0, this.bits, 0, bits.length );
		}

		public KempfBitSet( int numBits ) {
			bits = new long[ getNumLongsNeeded( numBits ) ];
			capacity = bits.length * 64;
		}

		public void clear() {
			for ( int i = 0; i < bits.length; ++i ) {
				bits[i] = 0;
			}
		}

		public int getCapacity() {
			return capacity;
		}

		public boolean isBitSet( int bit ) {
			int idx = bit / 64;
			int offset = bit % 64;

			return ( bits[idx] & bitOffsets[offset] ) == bitOffsets[offset];
		}

		public void clearBit( int bit ) {
			int idx = bit / 64;
			int offset = bit % 64;
			bits[idx] &= bitMasks[offset];
		}

		public void setBit( int bit ) {
			int idx = bit / 64;
			int offset = bit % 64;
			bits[idx] |= bitOffsets[offset];
		}

		private int getNumLongsNeeded( int numBits ) {
			int bits = numBits / 64;

			if ( numBits % 64 != 0 ) {
				++bits;
			}

			return bits;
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

	public static void main( String args[] ) {
		Main solver = new Main();

		try {
			solver.solve();
		} catch ( Throwable t ) {
			t.printStackTrace();
		}
	}

}

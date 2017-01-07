package com.kempf.uva11418;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import java.util.StringTokenizer;

class Main {
	private static final String S = "s";
	private static final String T = "This is the end";

	private StringBuilder buffer = new StringBuilder( 16384 );
	private ISymbolTable table;
	private String[][] grid;

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int C = reader.nextInt();

		for ( int t = 1; t <= C; ++t ) {
			int probs = reader.nextInt();
			FlowNetwork G = init( probs );
			grid = new String[ probs ][ 26 ];

			for ( int p = 0; p < probs; ++p ) {
				int names = reader.nextInt();

				for ( int n = 0; n < names; ++n ) {
					String name = reader.next();
					char start = Character.toUpperCase( name.charAt( 0 ) );
					String bucketStart = String.valueOf( start );

					if ( table.contains( bucketStart ) ) {
						grid[p][start - 'A'] = Character.toUpperCase( name.charAt( 0 ) ) + name.substring( 1 ).toLowerCase();
						int bucketStartId = table.getIdForSymbol( bucketStart );
						G.addEdge( new FlowEdge( p, bucketStartId, 1 ) );
					}
				}
			}

			buffer.append( "Case #" ).append( t ).append( ":\n" );
			List<String> ns = getNames( G, probs );

			for ( String n : ns ) {
				buffer.append( n ).append( '\n' );
			}
		}

		System.out.print( buffer );
	}

	private List<String> getNames( FlowNetwork G, int P ) {
		FFMaxFlow flow = new FFMaxFlow( G );
		flow.maxFlow( table.getIdForSymbol( S ), table.getIdForSymbol( T ) );

		Set<String> names = new HashSet<String>();
		for ( int v = 0; v < G.V(); ++v ) {
			for ( FlowEdge fe : G.adj( v ) ) {
				if ( fe.flow() > 0 && fe.from() < P ) {
					names.add( grid[fe.from()][table.getSymbolForId( fe.to() ).charAt( 0 ) - 'A'] );
				}
			}
		}

		List<String> ns = new ArrayList<String>( names );
		Collections.sort( ns );
		return ns;
	}

	private FlowNetwork init( int probs ) {
		table = new SymbolTable( 26 );
		int s = table.getIdForSymbol( S );
		int t = table.getIdForSymbol( T );
		FlowNetwork G = new FlowNetwork( 100 );

		for ( int p = 0; p < probs; ++p ) {
			G.addEdge( new FlowEdge( s, p, 1 ) );
		}

		for ( int p = 0; p < probs; ++p ) {
			int endConnection = table.getIdForSymbol( String.valueOf( (char) ( p + 'A' ) ) );
			G.addEdge( new FlowEdge( endConnection, t, 1 ) );
		}

		return G;
	}

	protected static interface Edge {

		public int from();

		public int to();

		public int other( int v );

	}

	protected static abstract class AbstractEdge implements Edge {
		private final int from;
		private final int to;

		public AbstractEdge( int from, int to ) {
			this.from = from;
			this.to = to;
		}

		@Override
		public int from() {
			return from;
		}

		@Override
		public int to() {
			return to;
		}

		@Override
		public int other( int v ) {
			if ( v == from ) {
				return to;
			} else {
				return from;
			}
		}

	}

	protected static class WeightedEdge<T extends Number> extends AbstractEdge {
		private final T weight;

		public WeightedEdge( int from, int to, T weight ) {
			super( from, to );

			this.weight = weight;
		}

		public T getWeight() {
			return weight;
		}

	}

	protected static class FlowEdge extends AbstractEdge {
		private final double capacity;
		private double flow;

		public FlowEdge( int from, int to, double capacity ) {
			super( from, to );

			this.capacity = capacity;
		}

		public double capacity() {
			return capacity;
		}

		public double flow() {
			return flow;
		}

		public double residualCapacity( int v ) {
			if ( v == from() ) {
				return flow;
			} else {
				return capacity - flow;
			}
		}

		public void addResidualFlow( int v, double delta ) {
			if ( v == from() ) {
				flow -= delta;
			} else {
				flow += delta;
			}
		}

	}

	protected static interface INetwork<E extends Edge> {

		public int V();

		public Set<E> adj( int v );

		public void addEdge( E edge );

	}

	protected static class FFMaxFlow {
		private boolean[] seen;
		private FlowEdge[] edgeTo;
		private FlowNetwork G;
		private int V;

		public FFMaxFlow( FlowNetwork G ) {
			this.G = G;
			this.V = G.V();

			init();
		}

		public double maxFlow( int s, int t ) {
			double maxFlow = 0;

			while ( hasAugmentingPath( s, t ) ) {
				double bottleneck = Double.MAX_VALUE;

				for ( int v = t; v != s; v = edgeTo[v].other( v ) ) {
					bottleneck = Math.min( bottleneck, edgeTo[v].residualCapacity( v ) );
				}

				for ( int v = t; v != s; v = edgeTo[v].other( v ) ) {
					edgeTo[v].addResidualFlow( v, bottleneck );
				}

				maxFlow += bottleneck;
			}

			return maxFlow;
		}

		private boolean hasAugmentingPath( int s, int t ) {
			Arrays.fill( seen, false );
			Arrays.fill( edgeTo, null );

			Queue<Integer> q = new LinkedList<Integer>();
			q.add( s );
			seen[s] = true;

			while ( !q.isEmpty() ) {
				int v = q.remove();

				for ( FlowEdge fe : G.adj( v ) ) {
					int w = fe.other( v );

					if ( !seen[w] && fe.residualCapacity( w ) > 0 ) {
						edgeTo[w] = fe;
						seen[w] = true;
						q.add( w );
					}
				}
			}

			return edgeTo[t] != null;
		}

		private void init() {
			seen = new boolean[ V ];
			edgeTo = new FlowEdge[ V ];
		}

	}

	protected static class FlowNetwork implements INetwork<FlowEdge> {
		private Set<FlowEdge>[] edges;

		@SuppressWarnings( "unchecked" )
		public FlowNetwork( int V ) {
			edges = new Set[ V ];
		}

		@Override
		public int V() {
			return edges.length;
		}

		@Override
		public Set<FlowEdge> adj( int v ) {
			if ( edges[v] == null ) {
				return Collections.emptySet();
			}

			return edges[v];
		}

		@Override
		public void addEdge( FlowEdge edge ) {
			addEdge( edge.from(), edge );
			addEdge( edge.to(), edge );
		}

		private void addEdge( int from, FlowEdge edge ) {
			if ( edges[from] == null ) {
				edges[from] = new HashSet<FlowEdge>();
			}

			edges[from].add( edge );
		}

	}

	protected static interface ISymbolTable {

		public int getSymbolCount();

		public String getSymbolForId( int id );

		public int getIdForSymbol( String symbol );

		public boolean contains( String symbol );

	}

	protected static class SymbolTable implements ISymbolTable {
		private Map<String, Integer> nameToId = new HashMap<String, Integer>();
		private Map<Integer, String> idToName = new HashMap<Integer, String>();
		private int nextId;

		public SymbolTable( int nextId ) {
			this.nextId = nextId;
		}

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

		@Override
		public boolean contains( String symbol ) {
			return nameToId.containsKey( symbol );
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

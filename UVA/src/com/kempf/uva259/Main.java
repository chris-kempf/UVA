package com.kempf.uva259;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import java.util.StringTokenizer;

class Main {
	private static final int VIRT_COMP_ID = 10;
	private static final int VIRT_USER_ID = 11;
	private static final int MAX_VERT = 21;
	private static final double P_INF = 100000.0;

	private StringBuilder buffer = new StringBuilder( 16384 );
	private FlowNetwork G;
	private ISymbolTable table;
	private int jobs;

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );

		String line = null;
		while ( true ) {
			line = reader.readln();

			if ( line == null || line.equals( "-1" ) ) {
				break;
			}

			jobs = 0;
			G = initNetwork();
			table = new SymbolTable( VIRT_USER_ID + 1 );
			boolean added = addFlow( line );

			while ( ( line = reader.readln() ) != null ) {
				if ( line.isEmpty() ) {
					break;
				}

				added = addFlow( line );
			}

			if ( !added ) {
				buffer.append( "!\n" );
			} else {
				process();
			}
		}

		System.out.print( buffer );
	}

	private void process() {
		FFMaxFlow flow = new FFMaxFlow( G );
		int max = (int) flow.maxFlow( VIRT_USER_ID, VIRT_COMP_ID );

		if ( max == jobs ) {
			char[] assignment = new char[ 10 ];
			Arrays.fill( assignment, '_' );
			FlowEdge[] es = flow.getFlowPaths();

			for ( FlowEdge e : es ) {
				if ( e != null ) {
					if ( e.flow > 0 && e.from() > VIRT_USER_ID ) {
						int comp = e.to();
						String app = table.getSymbolForId( e.from() );

						if ( app != null ) {
							assignment[comp] = app.charAt( 0 );
						}
					}
				}
			}

			buffer.append( assignment );
			buffer.append( "\n" );
		} else {
			buffer.append( "!\n" );
		}
	}

	private boolean addFlow( String line ) {
		String[] chunks = line.split( "\\s+" );

		char job = chunks[0].charAt( 0 );
		int P = chunks[0].charAt( 1 ) - '0';
		char[] comps = chunks[1].toCharArray();

		for ( int p = 0; p < P; ++p ) {
			String nj = String.valueOf( job ) + (char) ( p + '0' );
			int v = table.getIdForSymbol( nj );

			if ( v > MAX_VERT ) {
				return false;
			}

			++jobs;
			G.addEdge( new FlowEdge( VIRT_USER_ID, v, 1 ) );
			for ( int cid = 0, lim = comps.length - 1; cid < lim; ++cid ) {
				int comp = comps[cid] - '0';
				G.addEdge( new FlowEdge( v, comp, P_INF ) );
			}
		}

		return true;
	}

	private FlowNetwork initNetwork() {
		FlowNetwork G = new FlowNetwork( 22 );

		for ( int v = 0; v < 10; ++v ) {
			G.addEdge( new FlowEdge( v, VIRT_COMP_ID, 1 ) );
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
		private FlowEdge[] flowPaths;
		private FlowNetwork G;
		private int V;

		public FFMaxFlow( FlowNetwork G ) {
			this.G = G;
			this.V = G.V();

			init();
		}

		public FlowEdge[] getFlowPaths() {
			return flowPaths;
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
			System.arraycopy( edgeTo, 0, flowPaths, 0, V );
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
			flowPaths = new FlowEdge[ V ];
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

	}

	protected static class SymbolTable implements ISymbolTable {
		private Map<String, Integer> nameToId = new HashMap<String, Integer>();
		private Map<Integer, String> idToName = new HashMap<Integer, String>();
		private int nextId;

		public SymbolTable() {
			this( 0 );
		}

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

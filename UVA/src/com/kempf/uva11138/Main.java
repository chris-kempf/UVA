package com.kempf.uva11138;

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
	private static final int INF = 100000;
	private StringBuilder buffer = new StringBuilder( 16384 );

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int T = reader.nextInt();

		for ( int t = 0; t < T; ++t ) {
			int bolts = reader.nextInt();
			int nuts = reader.nextInt();
			int sink = bolts + nuts + 1;

			FlowNetwork G = G( bolts, nuts, sink );

			for ( int b = 0; b < bolts; ++b ) {
				for ( int n = 0; n < nuts; ++n ) {
					if ( reader.nextInt() == 1 ) {
						G.addEdge( new FlowEdge( b + 1, bolts + n + 1, INF ) );
					}
				}
			}

			buffer.append( String.format( "Case %d: a maximum of %d nuts and bolts can be fitted together", t + 1,
					(int) new FFMaxFlow( G ).maxFlow( 0, sink ) ) ).append( '\n' );
		}

		System.out.print( buffer );
	}

	private FlowNetwork G( int bolts, int nuts, int sink ) {
		FlowNetwork G = new FlowNetwork( bolts + nuts + 2 );

		for ( int v = 1; v <= bolts; ++v ) {
			G.addEdge( new FlowEdge( 0, v, 1 ) );
		}

		for ( int v = bolts + 1, ns = 0; ns < nuts; ++v ) {
			G.addEdge( new FlowEdge( v, sink, 1 ) );
			++ns;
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

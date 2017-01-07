package com.kempf.uva11262;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;
import java.util.Set;
import java.util.StringTokenizer;

class Main {
	private static final int RED_VIRTUAL = 0;
	private static final int BLUE_VIRTUAL = 1;
	private static final double INF = 10000000;

	private StringBuilder buffer = new StringBuilder( 16384 );
	private int posts;
	private int fencesNeeded;
	private List<Fence> fences;
	private Post[] ps;

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int cases = reader.nextInt();

		for ( int i = 1; i <= cases; ++i ) {
			posts = reader.nextInt();
			fencesNeeded = reader.nextInt();

			int reds = 0;
			int blues = 0;
			ps = new Post[ posts ];
			for ( int j = 0; j < posts; ++j ) {
				ps[j] = new Post( new Point( reader.nextInt(), reader.nextInt() ), Color.valueOf( reader.next() ) );

				if ( ps[j].color == Color.blue ) {
					++blues;
				} else {
					++reds;
				}
			}

			int fencesPossible = Math.min( reds, blues );
			if ( fencesPossible < fencesNeeded ) {
				buffer.append( "Impossible\n" );
			} else {
				createPossibleFences();
				buildFences();
			}
		}

		System.out.print( buffer );
	}

	private void createPossibleFences() {
		fences = new ArrayList<Fence>();

		for ( int k = 0; k < posts; ++k ) {
			Post kp = ps[k];

			for ( int m = k + 1; m < posts; ++m ) {
				if ( kp.color != ps[m].color ) {
					if ( kp.color == Color.red ) {
						fences.add( new Fence( k, m, kp.dist( ps[m] ) ) );
					} else {
						fences.add( new Fence( m, k, kp.dist( ps[m] ) ) );
					}
				}
			}
		}

		Collections.sort( fences );
	}

	private void buildFences() {
		double left = fences.get( 0 ).len;
		double right = fences.get( fences.size() - 1 ).len;

		while ( Math.abs( left - right ) > 1e-4 ) {
			double mid = ( left + right ) / 2.0;
			int ct = getFenceCountForDist( mid );

			if ( ct < fencesNeeded ) {
				left = mid;
			} else {
				right = mid;
			}
		}

		buffer.append( (int) Math.ceil( right ) ).append( '\n' );
	}

	private int getFenceCountForDist( double maxDist ) {
		boolean[] virtsLinked = new boolean[ posts ];
		FlowNetwork G = new FlowNetwork( posts + 2 );

		for ( Fence f : fences ) {
			if ( f.len > maxDist ) {
				break;
			}

			if ( !virtsLinked[f.redPost] ) {
				G.addEdge( new FlowEdge( RED_VIRTUAL, f.redPost + 2, 1 ) );
				virtsLinked[f.redPost] = true;
			}

			if ( !virtsLinked[f.bluePost] ) {
				G.addEdge( new FlowEdge( f.bluePost + 2, BLUE_VIRTUAL, 1 ) );
				virtsLinked[f.bluePost] = true;
			}

			G.addEdge( new FlowEdge( f.redPost + 2, f.bluePost + 2, INF ) );
		}

		return (int) new FFMaxFlow( G ).maxFlow( RED_VIRTUAL, BLUE_VIRTUAL );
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

					if ( edgeTo[t] != null ) {
						return true;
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

	private static class Fence implements Comparable<Fence> {
		private int redPost;
		private int bluePost;
		private double len;

		public Fence( int redPost, int bluePost, double len ) {
			this.redPost = redPost;
			this.bluePost = bluePost;
			this.len = len;
		}

		@Override
		public int compareTo( Fence o ) {
			return Double.compare( len, o.len );
		}

	}

	private static class Post {
		private Point p;
		private Color color;

		public Post( Point p, Color color ) {
			this.p = p;
			this.color = color;
		}

		public double dist( Post o ) {
			return p.dist( o.p );
		}

	}

	private static class Point {
		private int x;
		private int y;

		public Point( int x, int y ) {
			this.x = x;
			this.y = y;
		}

		public double dist( Point o ) {
			return Math.sqrt( ( o.x - x ) * ( o.x - x ) + ( o.y - y ) * ( o.y - y ) );
		}
	}

	private static enum Color {
		red, blue;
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

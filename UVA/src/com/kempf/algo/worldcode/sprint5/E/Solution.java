package com.kempf.algo.worldcode.sprint5.E;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.StringTokenizer;

public class Solution {
	private StringBuilder buffer = new StringBuilder( 16384 );
	private IGraph G;
	private boolean[] seen;
	private long[] compVal;
	private int V;
	private long[] vertVals;

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		compVal = new long[ 3 ];
		int cases = reader.nextInt();

		for ( int i = 0; i < cases; ++i ) {
			V = reader.nextInt();
			int E = V - 1;
			vertVals = new long[ V ];

			for ( int v = 0; v < V; ++v ) {
				vertVals[v] = reader.nextInt();
			}

			G = new Graph( V );
			List<Edge> es = new ArrayList<Edge>();
			for ( int e = 0; e < E; ++e ) {
				es.add( new Edge( reader.nextInt() - 1, reader.nextInt() - 1 ) );
				G.addEdge( es.get( e ).getV(), es.get( e ).getW() );
			}

			if ( V == 2 ) {
				if ( vertVals[0] == vertVals[1] ) {
					buffer.append( vertVals[0] ).append( '\n' );
				} else {
					buffer.append( "-1\n" );
				}
				continue;
			}
			
			seen = new boolean[ V ];
			long minW = Long.MAX_VALUE;
			for ( int e1 = 0; e1 < E; ++e1 ) {
				Edge edge1 = es.get( e1 );
				G.removeEdge( edge1.v, edge1.w );

				for ( int e2 = e1 + 1; e2 < E; ++e2 ) {
					Edge edge2 = es.get( e2 );
					G.removeEdge( edge2.v, edge2.w );

					w();
					Arrays.sort( compVal );
					if ( compVal[1] == compVal[2] ) {
						long w = compVal[1] - compVal[0];

						if ( w < minW ) {
							minW = w;
						}
					}

					G.addEdge( edge2.v, edge2.w );
				}

				G.addEdge( edge1.v, edge1.w );
			}

			if ( minW == Long.MAX_VALUE ) {
				buffer.append( "-1\n" );
			} else {
				buffer.append( minW ).append( '\n' );
			}
		}

		System.out.print( buffer );
	}

	private void w() {
		Arrays.fill( seen, false );
		Arrays.fill( compVal, 0 );
		int comp = 0;

		for ( int v = 0; v < V; ++v ) {
			if ( !seen[v] ) {
				dfs( v, comp++ );
			}
		}
	}

	private void dfs( int v, int comp ) {
		seen[v] = true;
		compVal[comp] += vertVals[v];

		for ( int w : G.adj( v ) ) {
			if ( !seen[w] ) {
				dfs( w, comp );
			}
		}
	}

	private static class Edge {
		private final int v;
		private final int w;

		public Edge( int v, int w ) {
			this.v = v;
			this.w = w;
		}

		public final int getV() {
			return v;
		}

		public final int getW() {
			return w;
		}

	}

	protected static interface IGraph {

		public int V();

		public Set<Integer> adj( int v );

		public void addEdge( int v, int w );

		public void removeEdge( int v, int w );

	}

	protected static class Graph implements IGraph {

		@SuppressWarnings( "rawtypes" )
		private Set[] outVerts;

		public Graph( int V ) {
			outVerts = new Set[ V ];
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
		public void addEdge( int v, int w ) {
			addDirectedEdge( v, w );
			addDirectedEdge( w, v );
		}

		@SuppressWarnings( "unchecked" )
		private void addDirectedEdge( int v, int w ) {
			if ( outVerts[v] == null ) {
				outVerts[v] = new HashSet<Integer>();
			}

			outVerts[v].add( w );
		}

		@Override
		public void removeEdge( int v, int w ) {
			outVerts[v].remove( w );
			outVerts[w].remove( v );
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
		new Solution().solve();
	}

}

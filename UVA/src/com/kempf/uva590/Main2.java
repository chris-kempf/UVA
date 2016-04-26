package com.kempf.uva590;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.StringTokenizer;

class Main2 {
	private static final long INF = Long.MAX_VALUE;
	private StringBuilder buffer = new StringBuilder( 16384 );
	private FlightSchedule[][] schedules;

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int serial = 1;

		while ( true ) {
			int V = reader.nextInt();
			int flights = reader.nextInt();

			if ( V == 0 && flights == 0 ) {
				break;
			}

			buffer.append( "Scenario #" ).append( serial++ ).append( '\n' );
			schedules = new FlightSchedule[ V ][ V ];
			for ( int i = 0; i < V; ++i ) {
				for ( int j = 0; j < V; ++j ) {
					if ( i != j ) {
						int cycle = reader.nextInt();
						FlightSchedule schedule = new FlightSchedule( cycle );
						schedules[i][j] = schedule;

						for ( int k = 0; k < cycle; ++k ) {
							schedule.add( reader.nextInt() );
						}
					} else {
						schedules[i][j] = new FlightSchedule( 0 );
					}
				}
			}

			fly( V, flights );
			buffer.append( '\n' );
		}

		System.out.print( buffer );
	}

	private void fly( int V, int flights ) {
		long[][] costs = new long[ flights + 1 ][ V ];
		Arrays.fill( costs[0], INF );
		costs[0][0] = 0;

		for ( int day = 1; day <= flights; ++day ) {
			for ( int v = 0; v < V; ++v ) {
				if ( v == V - 1 && day != flights ) {
					continue;
				}

				long best = INF;
				for ( int w = 0; w < V - 1; ++w ) {
					if ( costs[day - 1][w] != INF ) {
						FlightSchedule schedule = schedules[w][v];
						int cost = schedule.cost( day - 1 );

						if ( cost > 0 ) {
							if ( cost + costs[day - 1][w] < best ) {
								best = cost + costs[day - 1][w];
							}
						}
					}
				}

				costs[day][v] = best;
			}
		}

		if ( costs[flights][V - 1] == INF ) {
			buffer.append( "No flight possible.\n" );
		} else {
			buffer.append( "The best flight costs " ).append( costs[flights][V - 1] ).append( ".\n" );
		}
	}

	private static class FlightSchedule {
		private int[] costs;
		private int idx;

		public FlightSchedule( int cycleLen ) {
			costs = new int[ cycleLen ];
		}

		public void add( int cost ) {
			costs[idx++] = cost;
		}

		public int cost( int day ) {
			if ( costs.length == 0 ) {
				return 0;
			}

			return costs[day % costs.length];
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
		new Main2().solve();
	}

}

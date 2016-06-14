package com.kempf.uva10859;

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

class Main2 {
	private StringBuilder buffer = new StringBuilder( 16384 );
	private List<OutVerts> outs = new ArrayList<OutVerts>();
	private IGraph G;
	private boolean[] lit;
	private boolean[] lightLocs;
	private int lights;

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int cases = reader.nextInt();

		for ( int i = 0; i < cases; ++i ) {
			int V = reader.nextInt();
			int E = reader.nextInt();

			G = new Graph( V );
			for ( int e = 0; e < E; ++e ) {
				G.addEdge( reader.nextInt(), reader.nextInt() );
			}

			loadOutVerts();
			lights = 0;
			lit = new boolean[ V ];
			lightLocs = new boolean[ V ];

			lightWhenAllAdjUnlit();
			lightRemaining();

			int twoLights = 0;

			for ( int v = 0; v < V; ++v ) {
				if ( lightLocs[v] ) {
					for ( int w : G.adj( v ) ) {
						if ( lightLocs[w] ) {
							++twoLights;
						}
					}
				}
			}

			twoLights /= 2;
			buffer.append( lights ).append( ' ' ).append( twoLights ).append( ' ' ).append( E - twoLights ).append( '\n' );
		}

		System.out.print( buffer );
	}

	private void lightRemaining() {
		for ( OutVerts out : outs ) {
			boolean light = false;

			for ( int w : G.adj( out.v ) ) {
				if ( !lit[w] ) {
					light = true;
					break;
				}
			}

			if ( light ) {
				++lights;
				lightLocs[out.v] = true;
				lit[out.v] = true;
				for ( int w : G.adj( out.v ) ) {
					lit[w] = true;
				}
			}
		}
	}

	private void lightWhenAllAdjUnlit() {
		for ( OutVerts out : outs ) {
			int unlit = 0;

			Set<Integer> outSet = G.adj( out.v );
			for ( int w : outSet ) {
				if ( !lit[w] ) {
					++unlit;
				}
			}

			if ( outSet.size() == unlit ) {
				++lights;
				lightLocs[out.v] = true;
				lit[out.v] = true;
				for ( int w : G.adj( out.v ) ) {
					lit[w] = true;
				}
			}
		}
	}

	private void loadOutVerts() {
		int V = G.V();
		outs.clear();

		for ( int v = 0; v < V; ++v ) {
			if ( !G.adj( v ).isEmpty() ) {
				outs.add( new OutVerts( v, G.adj( v ).size() ) );
			}
		}

		Collections.sort( outs );
	}

	private static class OutVerts implements Comparable<OutVerts> {
		private int v;
		private int outs;

		public OutVerts( int v, int outs ) {
			this.v = v;
			this.outs = outs;
		}

		@Override
		public int compareTo( OutVerts o ) {
			return o.outs - outs;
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
		private Map<EdgeKey, Integer> keyToWeight = new HashMap<EdgeKey, Integer>();
		private EdgeKey lookup = new EdgeKey( -1, -1 );

		public void addWeight( int v, int w, int weight ) {
			EdgeKey key = new EdgeKey( v, w );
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

		private static class EdgeKey {
			private int v;
			private int w;

			public EdgeKey( int v, int w ) {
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
				EdgeKey other = (EdgeKey) obj;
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
		new Main2().solve();
	}

}

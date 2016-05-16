package com.kempf.uva1247;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.StringTokenizer;

class Main {
	private static final int INF = 100000000;
	private StringBuilder buffer = new StringBuilder( 16384 );
	private int[][][] G;
	private int[][] P;
	private int V;
	private ISymbolTable table;
	private InputReader reader;

	void solve() throws IOException {
		reader = new InputReader( System.in );

		while ( ( V = reader.nextInt() ) != -1 ) {
			initGraph( V );
			table = new SymbolTable();
			table.getIdForSymbol( "unused" );
			int E = reader.nextInt();

			for ( int e = 0; e < E; ++e ) {
				String v = reader.next();
				String w = reader.next();
				int cost = reader.nextInt();
				int vid = table.getIdForSymbol( v );
				int wid = table.getIdForSymbol( w );

				if ( cost < G[vid][wid][0] ) {
					G[vid][wid][0] = cost;
					G[wid][vid][0] = cost;
					P[vid][wid] = wid;
					P[wid][vid] = vid;
				}
			}

			fwWithPath();
			process( reader.nextInt() );
		}

		System.out.print( buffer );
	}

	private void process( int Q ) {
		for ( int q = 0; q < Q; ++q ) {
			int v = table.getIdForSymbol( reader.next() );
			int w = table.getIdForSymbol( reader.next() );
			List<Integer> path = reconstructPath( v, w );

			for ( int i = 0, lim = path.size(); i < lim; ++i ) {
				if ( i > 0 ) {
					buffer.append( ' ' );
				}

				buffer.append( table.getSymbolForId( path.get( i ) ) );
			}

			buffer.append( '\n' );
		}
	}

	private void fwWithPath() {
		for ( int k = 1; k <= V; ++k ) {
			for ( int i = 1; i <= V; ++i ) {
				for ( int j = 1; j <= V; ++j ) {
					int withoutK = G[i][j][k - 1];
					int withK = INF;

					if ( G[i][k][k - 1] != INF && G[k][j][k - 1] != INF ) {
						withK = G[i][k][k - 1] + G[k][j][k - 1];
					}

					G[i][j][k] = Math.min( withoutK, withK );
					if ( withK < withoutK ) {
						P[i][j] = P[i][k];
					}
				}
			}
		}
	}

	private List<Integer> reconstructPath( int s, int t ) {
		List<Integer> p = new ArrayList<Integer>();

		if ( P[s][t] == 0 ) {
			return p;
		}

		p.add( s );
		while ( s != t ) {
			s = P[s][t];

			if ( s != t ) {
				p.add( s );
			}
		}

		p.add( t );
		return p;
	}

	private void initGraph( int V ) {
		G = new int[ V + 1 ][ V + 1 ][ V + 1 ];
		P = new int[ V + 1 ][ V + 1 ];

		for ( int i = 0; i <= V; ++i ) {
			for ( int j = 0; j <= V; ++j ) {
				if ( i != j ) {
					G[i][j][0] = INF;
				}
			}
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

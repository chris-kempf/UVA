package com.kempf.uva336;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.Stack;
import java.util.StringTokenizer;

class Main {
	private StringBuilder buffer = new StringBuilder( 16384 );

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int N;
		int caseid = 1;

		while ( ( N = reader.nextInt() ) > 0 ) {
			int[][] adjMatrix = new int[ 30 ][ 30 ];
			SymbolTable table = new SymbolTable();

			for ( int i = 0; i < N; ++i ) {
				String v1 = reader.next();
				String v2 = reader.next();

				int v1idx = table.getIdForSymbol( v1 );
				int v2idx = table.getIdForSymbol( v2 );
				adjMatrix[v1idx][v2idx] = 1;
				adjMatrix[v2idx][v1idx] = 1;
			}

			while ( true ) {
				String node = reader.next();
				int ttl = reader.nextInt();

				if ( "0".equals( node ) && ttl == 0 ) {
					break;
				}

				process( table, adjMatrix, node, ttl, caseid++ );
			}
		}

		System.out.print( buffer );
	}

	private void process( SymbolTable table, int[][] adjMatrix, String start, int ttl, int caseid ) {
		Set<String> reachable = new HashSet<String>();
		Stack<State> bfsStack = new Stack<State>();

		if ( table.contains( start ) ) {
			bfsStack.add( new State( start, ttl ) );
		}

		int vertCount = table.getSymbolCount();
		int[] ttlForVert = ttlArrival( table );

		while ( !bfsStack.isEmpty() ) {
			State next = bfsStack.pop();
			reachable.add( next.node );

			if ( next.ttl > 0 ) {
				int nextTtl = next.ttl - 1;
				int vidx = table.getIdForSymbol( next.node );

				for ( int k = 0; k < vertCount; ++k ) {
					if ( adjMatrix[vidx][k] == 1 ) {
						String node = table.getSymbolForId( k );

						if ( !reachable.contains( node ) ) {
							bfsStack.push( new State( node, nextTtl ) );
							ttlForVert[k] = nextTtl;
						} else {
							if ( ttlForVert[k] < nextTtl ) {
								bfsStack.push( new State( node, nextTtl ) );
								ttlForVert[k] = nextTtl;
							}
						}
					}
				}
			}
		}

		int unreachable = table.getSymbolCount() - reachable.size();
		buffer.append( "Case " ).append( caseid ).append( ": " ).append( unreachable ).append( " nodes not reachable from node " ).append( start )
				.append( " with TTL = " ).append( ttl ).append( ".\n" );
	}

	private int[] ttlArrival( SymbolTable table ) {
		int verts = table.getSymbolCount();
		int[] ttl = new int[ verts ];

		for ( int i = 0; i < verts; ++i ) {
			ttl[i] = verts + 1;
		}

		return ttl;
	}

	private static class State {
		private String node;
		private int ttl;

		public State( String node, int ttl ) {
			this.node = node;
			this.ttl = ttl;
		}

	}

	protected static class SymbolTable {
		private Map<String, Integer> nameToId = new HashMap<String, Integer>();
		private Map<Integer, String> idToName = new HashMap<Integer, String>();
		private int nextId;

		public int getSymbolCount() {
			return nameToId.size();
		}

		public boolean contains( String symbol ) {
			return nameToId.containsKey( symbol );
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

package com.kempf.uva539;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;
import java.util.StringTokenizer;

class Main {

	private int longestRoad;

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );

		while ( true ) {
			int V = reader.nextInt();
			int E = reader.nextInt();

			if ( V == 0 && E == 0 ) {
				break;
			}

			Graph G = new Graph( V );
			EdgeManager edges = new EdgeManager( E );

			for ( int i = 0; i < E; ++i ) {
				Edge edge = new Edge( reader.nextInt(), reader.nextInt(), i );
				G.addEdge( edge );
				edges.addEdge( edge );
			}

			findLongestRoad( G, edges, V, E );
		}
	}

	private void findLongestRoad( Graph G, EdgeManager edges, int V, int E ) {
		longestRoad = 1;

		for ( int v = 0; v < V; ++v ) {
			boolean[] edgesUsed = new boolean[ E ];
			travel( v, 0, G, edges, edgesUsed );
		}

		System.out.println( longestRoad );
	}

	private void travel( int v, int len, Graph G, EdgeManager edges, boolean[] edgesUsed ) {
		if ( len > longestRoad ) {
			longestRoad = len;
		}

		for ( int edgeId : G.getAdjacentEdges( v ) ) {
			Edge edge = edges.getEdge( edgeId );
			int nextV = edge.getOtherVertex( v );

			if ( !edgesUsed[edge.id] ) {
				edgesUsed[edge.id] = true;
				travel( nextV, len + 1, G, edges, edgesUsed );
				edgesUsed[edge.id] = false;
			}
		}
	}

	private static class Edge {
		private int id;
		private int start;
		private int end;

		public Edge( int start, int end, int id ) {
			this.start = start;
			this.end = end;
			this.id = id;
		}

		public int getOtherVertex( int a ) {
			if ( start == a ) {
				return end;
			} else {
				return start;
			}
		}
	}

	private static class EdgeManager {
		private Edge[] edges;

		public EdgeManager( int E ) {
			edges = new Edge[ E ];
		}

		public Edge getEdge( int id ) {
			return edges[id];
		}

		public void addEdge( Edge edge ) {
			edges[edge.id] = edge;
		}
	}

	private static class Graph {
		@SuppressWarnings("rawtypes")
		private List[] adjLists;

		public Graph( int verts ) {
			adjLists = new List[ verts ];

			for ( int i = 0; i < verts; ++i ) {
				adjLists[i] = new ArrayList<Integer>();
			}
		}

		@SuppressWarnings("unchecked")
		public List<Integer> getAdjacentEdges( int vert ) {
			return (List<Integer>) adjLists[vert];
		}

		@SuppressWarnings("unchecked")
		public void addEdge( Edge edge ) {
			adjLists[edge.start].add( edge.id );
			adjLists[edge.end].add( edge.id );
		}
	}

	static class InputReader {
		private BufferedReader reader;
		private StringTokenizer tokenizer;

		public InputReader( InputStream stream ) {
			reader = new BufferedReader( new InputStreamReader( stream ) );
			tokenizer = null;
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

	public static void main( String args[] ) {
		Main solver = new Main();

		try {
			solver.solve();
		} catch ( Throwable t ) {
			t.printStackTrace();
		}
	}

}

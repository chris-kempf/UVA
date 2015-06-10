package com.kempf.uva539;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;
import java.util.Stack;
import java.util.StringTokenizer;

class Copy_2_of_Main {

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
		int longestRoad = 1;

		for ( int v = 0; v < V; ++v ) {
			int curRoad = dfs( v, G, edges, E, V );

			if ( curRoad > longestRoad ) {
				longestRoad = curRoad;
			}
		}

		System.out.println( longestRoad );
	}

	private int dfs( int startVert, Graph G, EdgeManager edges, int E, int V ) {
		boolean[] visited = new boolean[ V ];
		Stack<Integer> dfsStack = new Stack<Integer>();
		dfsStack.add( startVert );
		int len = 0;

		while ( !dfsStack.isEmpty() ) {
			int v = dfsStack.pop();
			visited[v] = true;

			for ( int edgeId : G.getAdjacentEdges( v ) ) {
				Edge edge = edges.getEdge( edgeId );
				int nextV = edge.getOtherVertex( v );

				if ( !visited[nextV] ) {
					dfsStack.push( v );
					dfsStack.push( nextV );

					if ( dfsStack.size() - 1 > len ) {
						len = dfsStack.size() - 1;
					}
					break;
				} else if ( dfsStack.size() + 1 > len ) {
					len = dfsStack.size() + 1;
				}
			}
		}

		return len;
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
		Copy_2_of_Main solver = new Copy_2_of_Main();

		try {
			solver.solve();
		} catch ( Throwable t ) {
			t.printStackTrace();
		}
	}

}

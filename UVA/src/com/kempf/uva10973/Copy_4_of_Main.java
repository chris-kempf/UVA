package com.kempf.uva10973;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

class Copy_4_of_Main {

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int cases = reader.nextInt();

		for ( int i = 0; i < cases; ++i ) {
			int V = reader.nextInt();
			int E = reader.nextInt();

			Graph G = new Graph( V );

			for ( int j = 0; j < E; ++j ) {
				Edge edge = new Edge( reader.nextInt() - 1, reader.nextInt() - 1, j );
				G.addEdge( edge );
			}

			triangles( G );
		}
	}

	private void triangles( Graph G ) {
		Set<Triangle> triangles = new HashSet<Triangle>();
		EdgeMan edges = new EdgeMan();

		for ( int startVertId = 0; startVertId < G.verts; ++startVertId ) {
			List<Edge> level1Adjs = G.getAdjacentEdges( startVertId );
			int numLevel1Adjs = level1Adjs.size();

			for ( int i = 0; i < numLevel1Adjs; ++i ) {
				Edge level1Edge = level1Adjs.get( i );

				if ( edges.used( level1Edge.id ) ) {
					continue;
				}

				int level1VertId = level1Edge.getOtherVertex( startVertId );
				if ( level1VertId <= startVertId ) {
					continue;
				}

				List<Edge> level2Adjs = G.getAdjacentEdges( level1VertId );
				int numLevel2Adjs = level2Adjs.size();

				for ( int j = 0; j < numLevel2Adjs; ++j ) {
					Edge level2Edge = level2Adjs.get( j );

					if ( edges.used( level2Edge.id ) ) {
						continue;
					}

					int level2VertId = level2Edge.getOtherVertex( level1VertId );
					if ( level2VertId <= startVertId || level2VertId == level1VertId ) {
						continue;
					}

					if ( level2VertId != startVertId && G.areVertsAdjacent( level2VertId, startVertId ) ) {
						Triangle t = new Triangle( startVertId, level1VertId, level2VertId );

						if ( !triangles.contains( t ) ) {
							triangles.add( t );
							edges.mark( level1Edge.id );
							edges.mark( level2Edge.id );
						}
					}
				}
			}
		}

		System.out.println( triangles.size() );
	}

	private static class EdgeMan {
		private Map<Integer, Integer> idToOcc = new HashMap<Integer, Integer>();

		public boolean used( int id ) {
			Integer count = idToOcc.get( id );
			return count != null && count >= 2;
		}

		public void mark( int id ) {
			Integer count = idToOcc.get( id );

			if ( count == null ) {
				count = 0;
			}

			++count;
			idToOcc.put( id, count );
		}

	}

	private static class Triangle {

		private final int a;
		private final int b;
		private final int c;
		private int hashcode;

		public Triangle( int a, int b, int c ) {
			int[] ids = new int[] { a, b, c };
			Arrays.sort( ids );
			this.a = ids[0];
			this.b = ids[1];
			this.c = ids[2];

			hashcode = hash();
		}

		@Override
		public String toString() {
			return "Triangle [a=" + a + ", b=" + b + ", c=" + c + "]";
		}

		private int hash() {
			final int prime = 31;
			int result = 1;
			result = prime * result + a;
			result = prime * result + b;
			result = prime * result + c;
			return result;
		}

		@Override
		public int hashCode() {
			return hashcode;
		}

		@Override
		public boolean equals( Object obj ) {
			if ( this == obj )
				return true;
			if ( obj == null )
				return false;
			if ( getClass() != obj.getClass() )
				return false;
			Triangle other = (Triangle) obj;
			if ( a != other.a )
				return false;
			if ( b != other.b )
				return false;
			if ( c != other.c )
				return false;
			return true;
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

		@Override
		public int hashCode() {
			final int prime = 31;
			int result = 1;
			result = prime * result + id;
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
			Edge other = (Edge) obj;
			if ( id != other.id )
				return false;
			return true;
		}

	}

	@SuppressWarnings("rawtypes")
	private static class Graph {
		private List[] adjLists;
		private Set[] adjSets;
		private int verts;

		public Graph( int verts ) {
			this.verts = verts;
			adjLists = new List[ verts ];
			adjSets = new Set[ verts ];

			for ( int i = 0; i < verts; ++i ) {
				adjLists[i] = new ArrayList<Edge>();
				adjSets[i] = new HashSet<Integer>();
			}
		}

		@SuppressWarnings("unchecked")
		public List<Edge> getAdjacentEdges( int vert ) {
			return (List<Edge>) adjLists[vert];
		}

		public boolean areVertsAdjacent( int i, int j ) {
			return adjSets[i].contains( j );
		}

		@SuppressWarnings("unchecked")
		public void addEdge( Edge edge ) {
			adjLists[edge.start].add( edge );
			adjLists[edge.end].add( edge );
			adjSets[edge.start].add( edge.end );
			adjSets[edge.end].add( edge.start );
		}
	}

	static class InputReader {
		private BufferedReader reader;
		private int idx;
		private String next;
		private int len;

		public InputReader( InputStream stream ) {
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
		Copy_4_of_Main solver = new Copy_4_of_Main();

		try {
			solver.solve();
		} catch ( Throwable t ) {
			t.printStackTrace();
		}
	}

}

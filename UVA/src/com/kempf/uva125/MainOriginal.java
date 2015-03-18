package com.kempf.uva125;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.Stack;
import java.util.StringTokenizer;

class MainOriginal {
	private static final int UNSET = -1;

	void solve() throws IOException {
		String input;
		StringTokenizer data;
		int streetsProcessed = 0;
		int numStreets = UNSET;
		int i = UNSET;
		int j = UNSET;
		int cityIdx = 0;
		List<Edge> edges = new ArrayList<Edge>();
		int highestVertName = UNSET;

		while ( ( input = readNextNonEmptyLine() ) != null ) {
			data = new StringTokenizer( input );

			while ( data.hasMoreTokens() ) {
				if ( numStreets == UNSET ) {
					numStreets = Integer.parseInt( data.nextToken() );
					streetsProcessed = 0;
				} else if ( numStreets == streetsProcessed ) {
					process( edges, highestVertName, cityIdx++ );
					numStreets = Integer.parseInt( data.nextToken() );
					streetsProcessed = 0;
					highestVertName = UNSET;
					i = UNSET;
					j = UNSET;
				} else if ( i == UNSET ) {
					i = Integer.parseInt( data.nextToken() );
				} else if ( j == UNSET ) {
					j = Integer.parseInt( data.nextToken() );

					if ( i > highestVertName || j > highestVertName ) {
						highestVertName = Math.max( i, j );
					}

					edges.add( new Edge( i, j, 1 ) );
					i = UNSET;
					j = UNSET;
					++streetsProcessed;
				}

				if ( numStreets == streetsProcessed ) {
					process( edges, highestVertName, cityIdx++ );
					i = UNSET;
					j = UNSET;
					streetsProcessed = 0;
					numStreets = UNSET;
					highestVertName = UNSET;
				}
			}
		}
	}

	private void process( List<Edge> edges, int highestVertName, int cityIdx ) {
		System.out.println( "matrix for city " + cityIdx );
		Graph graph = loadGraph( edges, highestVertName );
		Set<Integer> cycleVerts = getVerticesWithCycles( graph );
		int vertCount = graph.getVertexCount();

		int[][] grid = new int[ vertCount ][ vertCount ];
		for ( int i = 0; i < vertCount; ++i ) {
			for ( int j = 0; j < vertCount; ++j ) {
				if ( i == j && cycleVerts.contains( i ) ) {
					grid[i][j] = -1;
				} else if ( graph.getVertex( i ).hasArcToVert( j ) && cycleVerts.contains( j ) ) {
					grid[i][j] = -1;
				} else {
					grid[i][j] = getPathCount( graph, i, j );
				}
			}
		}

		printGrid( grid );
	}

	private void printGrid( int[][] grid ) {
		int len = grid.length;

		for ( int i = 0; i < len; ++i ) {
			for ( int j = 0; j < len; ++j ) {
				System.out.print( grid[i][j] );

				if ( j < len - 1 ) {
					System.out.print( ' ' );
				}
			}

			System.out.println();
		}
	}

	private int getPathCount( Graph graph, int i, int j ) {

		return 0;
	}

	private Graph loadGraph( List<Edge> edges, int highestVertName ) {
		Graph graph = new Graph( highestVertName + 1 );

		for ( Edge edge : edges ) {
			graph.addEdge( edge );
		}

		edges.clear();
		return graph;
	}

	private Set<Integer> getVerticesWithCycles( Graph graph ) {
		Set<Integer> cycleVerts = new HashSet<Integer>();

		for ( int startVert = 0; startVert < graph.getVertexCount(); ++startVert ) {
			boolean[] visited = new boolean[ graph.getVertexCount() ];
			Stack<Vertex> dfsStack = new Stack<Vertex>();
			dfsStack.push( graph.getVertex( startVert ) );
			boolean foundCycle = false;

			while ( !dfsStack.isEmpty() && !foundCycle ) {
				Vertex vertex = dfsStack.pop();

				for ( Edge adjacentEdge : graph.getOutgoingEdges( vertex.getId() ) ) {
					if ( adjacentEdge.endVertex == startVert ) {
						cycleVerts.add( startVert );
						foundCycle = true;
						break;
					}

					if ( !visited[adjacentEdge.endVertex] ) {
						dfsStack.push( vertex );
						dfsStack.push( graph.getVertex( adjacentEdge.endVertex ) );
						break;
					}
				}

				visited[vertex.getId()] = true;
			}
		}

		return cycleVerts;
	}

	private String readNextNonEmptyLine() throws IOException {
		String input = MainOriginal.readln();

		while ( input.trim().isEmpty() ) {
			input = MainOriginal.readln();
		}

		return input;
	}

	protected static class Graph {
		private Vertex[] vertices;
		private List<Edge> edges = new ArrayList<Edge>();
		private Map<Integer, List<Edge>> vertexIdToOutgoingEdges = new HashMap<Integer, List<Edge>>();

		public Graph( int numVertices ) {
			vertices = new Vertex[ numVertices ];

			for ( int i = 0; i < numVertices; ++i ) {
				vertices[i] = new Vertex( i );
			}
		}

		public int getVertexCount() {
			return vertices.length;
		}

		public Vertex getVertex( int vertexId ) {
			return vertices[vertexId];
		}

		public int getEdgeCount() {
			return edges.size();
		}

		public List<Edge> getAllEdges() {
			return new ArrayList<Edge>( edges );
		}

		public List<Edge> getOutgoingEdges( int vertexId ) {
			return getEdgeListForVertex( vertexId );
		}

		public void addEdge( Edge edge ) {
			vertices[edge.getStartVertex()].addOutgoingEdgeEndPoint( edge.getEndVertex() );
			vertices[edge.getEndVertex()].addIncomingEdgeStartPoint( edge.getStartVertex() );

			getEdgeListForVertex( edge.getStartVertex() ).add( edge );
			edges.add( edge );
		}

		private List<Edge> getEdgeListForVertex( int vertexId ) {
			List<Edge> edgeList = vertexIdToOutgoingEdges.get( vertexId );

			if ( edgeList == null ) {
				edgeList = new ArrayList<Edge>();
				vertexIdToOutgoingEdges.put( vertexId, edgeList );
			}

			return edgeList;
		}

	}

	protected static class Edge {
		private final int startVertex;
		private final int endVertex;
		private int weight;

		public Edge( int startVertex, int endVertex, int weight ) {
			this.startVertex = startVertex;
			this.endVertex = endVertex;
			this.weight = weight;
		}

		public int getStartVertex() {
			return startVertex;
		}

		public int getEndVertex() {
			return endVertex;
		}

		public int getWeight() {
			return weight;
		}

	}

	protected static class Vertex {
		private int id;
		private List<Integer> vertexIdsOfOutgoingEdgeEndPoint = new ArrayList<Integer>();
		private List<Integer> vertexIdsOfIncomingEdgeStartPoint = new ArrayList<Integer>();

		public Vertex( int id ) {
			this.id = id;
		}

		public int getId() {
			return id;
		}

		public int getDegree() {
			return getOutgoingEdgeCount() + getIncomingEdgeCount();
		}

		public void addOutgoingEdgeEndPoint( int vertexId ) {
			vertexIdsOfOutgoingEdgeEndPoint.add( vertexId );
		}

		public int getOutgoingEdgeCount() {
			return vertexIdsOfOutgoingEdgeEndPoint.size();
		}

		public void addIncomingEdgeStartPoint( int vertexId ) {
			vertexIdsOfIncomingEdgeStartPoint.add( vertexId );
		}

		public int getIncomingEdgeCount() {
			return vertexIdsOfIncomingEdgeStartPoint.size();
		}

		public boolean hasArcToVert( int endVert ) {
			return vertexIdsOfOutgoingEdgeEndPoint.contains( endVert );
		}

	}

	private static BufferedReader br = new BufferedReader( new InputStreamReader( System.in ), 65536 );

	static String readln() throws IOException {
		return br.readLine();
	}

	public static void main( String args[] ) {
		MainOriginal solver = new MainOriginal();

		try {
			solver.solve();
		} catch ( Throwable t ) {
			t.printStackTrace();
		}
	}

}

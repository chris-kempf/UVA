package com.kempf.uva193;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.StringTokenizer;

class Main {

	void solve() throws IOException {
		StringTokenizer data;
		int numGraphs = Integer.parseInt( readNextNonEmptyLine() );

		for ( int graphIdx = 0; graphIdx < numGraphs; ++graphIdx ) {
			data = new StringTokenizer( readNextNonEmptyLine() );
			int nodes = Integer.parseInt( data.nextToken() );
			int edges = Integer.parseInt( data.nextToken() );

			Graph graph = new Graph( nodes );
			for ( int edgeIdx = 0; edgeIdx < edges; ++edgeIdx ) {
				data = new StringTokenizer( readNextNonEmptyLine() );
				int vertexOne = Integer.parseInt( data.nextToken() ) - 1;
				int vertexTwo = Integer.parseInt( data.nextToken() ) - 1;
				graph.addEdge( new Edge( vertexOne, vertexTwo, 1 ) );
				graph.addEdge( new Edge( vertexTwo, vertexOne, 1 ) );
			}

			colorGraph( graph );
		}
	}

	private String readNextNonEmptyLine() throws IOException {
		String input = Main.readln();

		while ( input.trim().isEmpty() ) {
			input = Main.readln();
		}

		return input;
	}

	protected void colorGraph( Graph graph ) {
		List<Integer> blackVerts = new ArrayList<Integer>();
		graph.resetColors();

		color( graph, 0, blackVerts );

		System.out.println( blackVerts.size() );
		for ( int i = 0; i < blackVerts.size(); ++i ) {
			System.out.print( blackVerts.get( i ) );

			if ( i < blackVerts.size() - 1 ) {
				System.out.print( " " );
			}
		}

		System.out.println();
	}

	private void color( Graph graph, int vertToColor, List<Integer> blackVerts ) {
		if ( vertToColor == graph.getVertexCount() ) {
			List<Integer> currentBlackVerts = graph.getBlackVerts();

			if ( currentBlackVerts.size() > blackVerts.size() ) {
				blackVerts.clear();
				blackVerts.addAll( currentBlackVerts );
			}

			return;
		}

		if ( graph.allNeighborsAreWhite( vertToColor ) ) {
			graph.getVertex( vertToColor ).setVertColor( VertColor.Black );
			color( graph, vertToColor + 1, blackVerts );
			graph.getVertex( vertToColor ).setVertColor( VertColor.White );
		}

		color( graph, vertToColor + 1, blackVerts );
	}

	protected static enum VertColor {
		Black, White, Unset;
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

		public boolean allNeighborsAreWhite( int vertIdx ) {
			for ( int adjacentVertIdx : getVertex( vertIdx ).getOutgoingVertexIds() ) {
				if ( getVertex( adjacentVertIdx ).getColor() == VertColor.Black ) {
					return false;
				}
			}

			return true;
		}

		public List<Integer> getBlackVerts() {
			List<Integer> blackVerts = new ArrayList<Integer>();

			for ( int vertId = 0; vertId < getVertexCount(); ++vertId ) {
				if ( getVertex( vertId ).getColor() == VertColor.Black ) {
					blackVerts.add( vertId + 1 );
				}
			}

			return blackVerts;
		}

		public void resetColors() {
			for ( Vertex vert : vertices ) {
				vert.resetVertColor();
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
		private VertColor color = VertColor.Unset;

		public Vertex( int id ) {
			this.id = id;
		}

		public void setVertColor( VertColor color ) {
			this.color = color;
		}

		public VertColor getColor() {
			return color;
		}

		public void resetVertColor() {
			color = VertColor.White;
		}

		public int getId() {
			return id;
		}

		public int getDegree() {
			return getOutgoingEdgeCount() + getIncomingEdgeCount();
		}

		public List<Integer> getOutgoingVertexIds() {
			return vertexIdsOfOutgoingEdgeEndPoint;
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

	}

	private static BufferedReader br = new BufferedReader( new InputStreamReader( System.in ), 65536 );

	static String readln() throws IOException {
		return br.readLine();
	}

	public static void main( String args[] ) {
		Main myWork = new Main();

		try {
			myWork.solve();
		} catch ( Throwable t ) {
			t.printStackTrace();
		}
	}

}

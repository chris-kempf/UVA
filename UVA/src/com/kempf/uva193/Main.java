package com.kempf.uva193;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;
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
		int bestColorCount = 0;
		List<Integer> coloredNodes = Collections.emptyList();

		for ( int startNode = 0; startNode < graph.getVertexCount(); ++startNode ) {
			graph.resetColors();
			graph.setAllSinglesToBlack();
			List<Integer> blackNodes = colorMeBfs( graph, startNode );

			if ( blackNodes.size() > bestColorCount ) {
				bestColorCount = blackNodes.size();
				coloredNodes = blackNodes;
			}
		}

		System.out.println( bestColorCount );
		for ( int i = 0; i < coloredNodes.size(); ++i ) {
			System.out.print( coloredNodes.get( i ) );

			if ( i < coloredNodes.size() - 1 ) {
				System.out.print( " " );
			}
		}

		System.out.println();
	}

	private List<Integer> colorMeBfs( Graph graph, int startVert ) {
		graph.getVertex( startVert ).setVertColor( VertColor.Black );
		boolean[] visited = new boolean[ graph.getVertexCount() ];
		Queue<Vertex> bfsQueue = new LinkedList<Vertex>();
		bfsQueue.add( graph.getVertex( startVert ) );

		while ( !bfsQueue.isEmpty() ) {
			Vertex vert = bfsQueue.remove();
			visited[vert.getId()] = true;

			if ( vert.getColor() == VertColor.White ) {
				boolean allNeighborsWhite = true;

				for ( int adjacentVertIdx : vert.getOutgoingVertexIds() ) {
					if ( graph.getVertex( adjacentVertIdx ).getColor() == VertColor.Black ) {
						allNeighborsWhite = false;
						break;
					}
				}

				if ( allNeighborsWhite ) {
					vert.setVertColor( VertColor.Black );
				}
			}

			for ( int adjacentVertIdx : vert.getOutgoingVertexIds() ) {
				Vertex adjacentVert = graph.getVertex( adjacentVertIdx );

				if ( !visited[adjacentVertIdx] ) {
					bfsQueue.add( adjacentVert );
				}
			}
		}

		List<Integer> blackVerts = new ArrayList<Integer>();
		for ( int vertId = 0; vertId < graph.getVertexCount(); ++vertId ) {
			if ( graph.getVertex( vertId ).getColor() == VertColor.Black ) {
				blackVerts.add( vertId + 1 );
			}
		}

		return blackVerts;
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

		public void setAllSinglesToBlack() {
			for ( Vertex vertex : vertices ) {
				if ( vertex.getDegree() == 0 ) {
					vertex.setVertColor( VertColor.Black );
				}
			}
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

package com.kempf.algo.graph;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Graph {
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

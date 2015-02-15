package com.kempf.algo.graph;

import junit.framework.TestCase;

public class TestGraph extends TestCase {

	public void testSimple() {
		Graph graph = new Graph( 2 );

		graph.addEdge( new Edge( 1, 0, 4 ) );
		graph.addEdge( new Edge( 0, 1, 6 ) );

		assertEquals( 2, graph.getVertexCount() );
		assertEquals( 2, graph.getEdgeCount() );
		assertEquals( 2, graph.getAllEdges().size() );

		assertEquals( 1, graph.getOutgoingEdges( 0 ).size() );
		assertEquals( 1, graph.getOutgoingEdges( 1 ).size() );

		Vertex vertexZero = graph.getVertex( 0 );
		assertEquals( 1, vertexZero.getIncomingEdgeCount() );
		assertEquals( 1, vertexZero.getOutgoingEdgeCount() );
	}
}

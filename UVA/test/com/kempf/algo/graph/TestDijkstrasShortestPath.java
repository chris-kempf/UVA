package com.kempf.algo.graph;

import junit.framework.TestCase;

public class TestDijkstrasShortestPath extends TestCase {

	public void testRoughgradenAlgoOneExample() {
		Graph graph = createGraph();
		DijkstrasShortestPath sssp = new DijkstrasShortestPath( graph, 0 );

		assertEquals( 0, sssp.getShortestPath( 0 ) );
		assertEquals( 1, sssp.getShortestPath( 1 ) );
		assertEquals( 3, sssp.getShortestPath( 2 ) );
		assertEquals( 6, sssp.getShortestPath( 3 ) );
	}

	private Graph createGraph() {
		Graph graph = new Graph( 4 );

		graph.addEdge( new Edge( 0, 1, 1 ) );
		graph.addEdge( new Edge( 0, 2, 4 ) );
		graph.addEdge( new Edge( 1, 3, 6 ) );
		graph.addEdge( new Edge( 1, 2, 2 ) );
		graph.addEdge( new Edge( 2, 3, 3 ) );

		return graph;
	}
}

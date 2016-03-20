package com.kempf.uva.graph.clean.dijkstra;

import static org.junit.Assert.assertEquals;

import org.junit.Test;

import com.kempf.uva.graph.clean.dijkstra.Main.DijkstrasSP;
import com.kempf.uva.graph.clean.dijkstra.Main.EdgeWeightProvider;
import com.kempf.uva.graph.clean.dijkstra.Main.Graph;
import com.kempf.uva.graph.clean.dijkstra.Main.GridEdgeWeightProvider;

public class TestSSSP {

	@Test
	public void testSSSP() {
		Graph G = new Graph( 5 );
		int[][] weights = new int[ 5 ][ 5 ];

		EdgeWeightProvider edgey = new GridEdgeWeightProvider( weights );
		G.addEdge( 0, 1 );
		weights[0][1] = 4;
		weights[1][0] = 4;

		G.addEdge( 0, 2 );
		weights[0][2] = 1;
		weights[2][0] = 1;

		G.addEdge( 1, 2 );
		weights[1][2] = 2;
		weights[2][1] = 2;

		G.addEdge( 2, 3 );
		weights[3][2] = 2;
		weights[2][3] = 2;

		G.addEdge( 1, 3 );
		weights[3][1] = 5;
		weights[1][3] = 5;

		DijkstrasSP sp = new DijkstrasSP( G, 0, edgey );
		assertEquals( 1, sp.getCost( 2 ) );
		assertEquals( 0, sp.getCost( 0 ) );
		assertEquals( 3, sp.getCost( 1 ) );
		assertEquals( 3, sp.getCost( 3 ) );
	}

}

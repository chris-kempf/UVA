package com.kempf.algo.graph;

import java.util.Comparator;
import java.util.HashSet;
import java.util.PriorityQueue;
import java.util.Set;

public class DijkstrasShortestPath {
	private Graph graph;
	private int[] shortestToVert;

	public DijkstrasShortestPath( Graph graph, int startVertex ) {
		this.graph = graph;
		shortestToVert = new int[ graph.getVertexCount() ];

		calcShortest( startVertex );
	}

	public int getShortestPath( int endVertex ) {
		return shortestToVert[endVertex];
	}

	private void calcShortest( int startVertex ) {
		Set<Integer> seen = new HashSet<Integer>();
		PriorityQueue<Edge> edgesAcrossExploredHorizon = new PriorityQueue<Edge>( graph.getEdgeCount(), new DijkstraNextArcComparator() );
		seen.add( startVertex );
		edgesAcrossExploredHorizon.addAll( graph.getOutgoingEdges( startVertex ) );
		cleanHorizonEdgeSet( edgesAcrossExploredHorizon, seen );

		while ( seen.size() != graph.getVertexCount() ) {
			Edge nextEdge = edgesAcrossExploredHorizon.remove();
			shortestToVert[nextEdge.getEndVertex()] = evaluateDijkstraGreedyCriterion( nextEdge );
			edgesAcrossExploredHorizon.addAll( graph.getOutgoingEdges( nextEdge.getEndVertex() ) );
			seen.add( nextEdge.getEndVertex() );
			cleanHorizonEdgeSet( edgesAcrossExploredHorizon, seen );
		}
	}

	private void cleanHorizonEdgeSet( PriorityQueue<Edge> edgesAcrossExploredHorizon, Set<Integer> seenVertices ) {
		Set<Edge> removalSet = new HashSet<Edge>();

		for ( Edge current : edgesAcrossExploredHorizon ) {
			if ( seenVertices.contains( current.getStartVertex() ) && seenVertices.contains( current.getEndVertex() ) ) {
				removalSet.add( current );
			}
		}

		edgesAcrossExploredHorizon.removeAll( removalSet );
	}

	private int evaluateDijkstraGreedyCriterion( Edge edge ) {
		return shortestToVert[edge.getStartVertex()] + edge.getWeight();
	}

	private class DijkstraNextArcComparator implements Comparator<Edge> {

		@Override
		public int compare( Edge one, Edge two ) {
			return evaluateDijkstraGreedyCriterion( one ) - evaluateDijkstraGreedyCriterion( two );
		}
	}

}

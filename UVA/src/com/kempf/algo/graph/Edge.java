package com.kempf.algo.graph;

public class Edge {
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

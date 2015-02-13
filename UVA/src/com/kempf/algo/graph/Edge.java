package com.kempf.algo.graph;

public class Edge<T> {
	private final int vertexOneId;
	private final int vertexTwoId;
	private T payload;

	public Edge( int vertexOneId, int vertexTwoId, T payload ) {
		this.vertexOneId = vertexOneId;
		this.vertexTwoId = vertexTwoId;
		this.payload = payload;
	}

	public int getVertexOneId() {
		return vertexOneId;
	}

	public int getVertexTwoId() {
		return vertexTwoId;
	}

	public T getPayload() {
		return payload;
	}

	public void setPayload( T payload ) {
		this.payload = payload;
	}

}

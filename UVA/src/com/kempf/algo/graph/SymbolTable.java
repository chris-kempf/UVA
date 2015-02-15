package com.kempf.algo.graph;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class SymbolTable {
	private Map<String, Integer> nameToId = new HashMap<String, Integer>();
	private Map<Integer, String> idToName = new HashMap<Integer, String>();
	private int nextId;

	public int[] getSortedIdArray() {
		int[] nodes = new int[ nameToId.size() ];
		int idx = 0;

		for ( int id : nameToId.values() ) {
			nodes[idx++] = id;
		}

		Arrays.sort( nodes );
		return nodes;
	}

	public String getSymbolForId( int id ) {
		return idToName.get( id );
	}

	public int getIdForSymbol( String symbol ) {
		Integer id = nameToId.get( symbol );

		if ( id == null ) {
			id = nextId;
			nameToId.put( symbol, id );
			idToName.put( id, symbol );
			++nextId;
		}

		return id;
	}
}

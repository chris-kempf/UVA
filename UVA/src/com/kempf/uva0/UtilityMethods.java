package com.kempf.uva0;

public class UtilityMethods {

	private StringBuilder aux = new StringBuilder( 128 );

	private static final int[] dr = new int[] { -1, -1, 0, 1, 1, 1, 0, -1 };
	private static final int[] dc = new int[] { 0, -1, -1, -1, 0, 1, 1, 1 };

	protected String extendToN( String bin, char pack, int n ) {
		aux.setLength( 0 );
		aux.append( bin );

		while ( aux.length() < n ) {
			aux.insert( 0, pack );
		}

		return aux.toString();
	}

}

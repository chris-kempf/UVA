package com.kempf.uva0;

public class UtilityMethods {

	private StringBuilder aux = new StringBuilder( 128 );

	protected String extendToN( String bin, char pack, int n ) {
		aux.setLength( 0 );
		aux.append( bin );

		while ( aux.length() < n ) {
			aux.insert( 0, pack );
		}

		return aux.toString();
	}

}

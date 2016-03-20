package com.kempf.uva11816;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class InGen {
	private static final int CASES = 1;
	private static final int T = 10;
	private static final int P = 10;
	private static StringBuilder aux = new StringBuilder( 32 );

	public static void main( String[] args ) {
		Random r = new Random( System.currentTimeMillis() );
		StringBuilder b = new StringBuilder( 16192 );
		b.append( CASES ).append( '\n' );

		for ( int j = 0; j < CASES; ++j ) {
			int taxes = r.nextInt( 10 ) + 10;
			int purch = r.nextInt( 5 ) + 100000;

//			int taxes = T;
//			int purch = P;

			b.append( taxes ).append( ' ' ).append( purch ).append( '\n' );

			List<String> n = new ArrayList<String>();
			for ( int i = 0; i < taxes; ++i ) {
				next( r, b, n );
				nextD( r, b );
				nextD( r, b );
				nextD( r, b );
				b.append( '\n' );
			}

			for ( int i = 0; i < purch; ++i ) {
				int id = r.nextInt( taxes );
				b.append( n.get( id ) );
				nextDD( r, b );
				b.append( '\n' );
			}
		}

		System.out.print( b );
	}

	private static void nextDD( Random r, StringBuilder b ) {
		int d = r.nextInt( 1000000 );
		int c = r.nextInt( 100 );
		b.append( " $" ).append( d ).append( '.' ).append( c );
	}

	private static void nextD( Random r, StringBuilder b ) {
		int d = r.nextInt( 100 );
		int c = r.nextInt( 100 );
		b.append( ' ' ).append( d ).append( '.' ).append( c ).append( '%' );
	}

	private static void next( Random r, StringBuilder b, List<String> names ) {
		int len = r.nextInt( 25 ) + 2;

		aux.setLength( 0 );
		for ( int i = 0; i < len; ++i ) {
			aux.append( (char) ( r.nextInt( 26 ) + 'a' ) );
		}

		String n = aux.toString();
		b.append( n );
		names.add( n );
	}

}

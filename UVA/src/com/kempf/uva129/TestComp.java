package com.kempf.uva129;

public class TestComp {

	public static void main( String[] args ) {
		if ( "ABAC ABCA CBAB CABA CABC ACBA CABA CBAB CABA CABC ACBA BCAB ACAB"
				.compareTo( "ABAC ABCA CBAB CABA CABC ACBA CABA CBAB CABA CABC ACBA BCAB ACBAAAAAAAAAAAAAAA" ) < 0 ) {

			System.out.println( "good" );
		}
	}

}

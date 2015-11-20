package com.kempf.uva.verify;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class CheckResults {

	public static void main( String[] args ) throws IOException {
		BufferedReader reader1 = new BufferedReader( new FileReader( args[0] ) );
		BufferedReader reader2 = new BufferedReader( new FileReader( args[1] ) );

		int lineNo = 0;
		String l1;

		while ( ( l1 = reader1.readLine() ) != null ) {
			String l2 = reader2.readLine();

			if ( !l1.equals( l2 ) ) {
				System.out.println( "error on line - " + lineNo );
			}

			++lineNo;
		}

		reader1.close();
		reader2.close();
	}

}

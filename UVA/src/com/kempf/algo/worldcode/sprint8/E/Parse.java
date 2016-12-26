package com.kempf.algo.worldcode.sprint8.E;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class Parse {

	public static void main( String[] args ) throws IOException {
		BufferedReader reader = new BufferedReader( new FileReader( "C:/Users/anacharis/Desktop/rsc/ans.txt" ) );
		String line = null;
		int nums = 0;
		int total = 0;

		while ( ( line = reader.readLine() ) != null && total < 9002 ) {
			if ( nums > 20 ) {
				System.out.println();
				nums = 0;
			}

			++nums;
			System.out.print( "," + line );
			++total;

			if ( total == 4500 ) {
				System.out.println( "\n\n**************************************************************\n\n" );
			}
		}

		reader.close();
	}

}

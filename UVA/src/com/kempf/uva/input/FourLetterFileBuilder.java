package com.kempf.uva.input;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;

public class FourLetterFileBuilder {

	public static void main( String[] args ) throws IOException {
		BufferedReader reader = new BufferedReader( new FileReader( "rsc/4let.txt" ) );
		PrintWriter outs = new PrintWriter( new FileWriter( "rsc/word.txt" ) );

		String line = null;
		while ( ( line = reader.readLine() ) != null ) {
			String[] chunks = line.split( " " );

			for ( String word : chunks ) {
				outs.println( word );
			}
		}
		
		reader.close();
		outs.close();
	}

}

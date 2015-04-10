package com.kempf.uva458;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;

class Main {

	void solve() throws IOException {
		String input;
		StringBuilder buffer = new StringBuilder( 1096 );
		BufferedReader br = new BufferedReader( new InputStreamReader( System.in, "ISO-8859-1" ), 65536 );
		OutputStreamWriter outs = new OutputStreamWriter( System.out, "ISO-8859-1" );

		while ( ( input = br.readLine() ) != null ) {
			char[] cs = input.toCharArray();
			buffer.setLength( 0 );

			for ( int i = 0; i < cs.length; ++i ) {
				buffer.append( (char) ( cs[i] - 7 ) );
			}

			outs.write( buffer.toString() + '\n' );
			outs.flush();
		}
	}

	public static void main( String args[] ) {
		Main solver = new Main();

		try {
			solver.solve();
		} catch ( Throwable t ) {
			t.printStackTrace();
		}
	}

}

package com.kempf.uva448;

import java.util.Random;

import com.kempf.uva448.Main.OpCode;

public class InGen {
	private static final int MAX = 16384;

	public static void main( String[] args ) {
		Random randy = new Random( System.currentTimeMillis() );
		StringBuilder buffer = new StringBuilder( MAX );
		OpCode[] codes = OpCode.values();

		while ( buffer.length() < MAX ) {
			int op = randy.nextInt( 16 );
			OpCode code = codes[op];
			buffer.append( code.getHex() );

			for ( int i = 0; i < code.getArgs(); ++i ) {
				int t1m = randy.nextInt( 2 );
				int t2m = randy.nextInt( 2 );

				int opVal = t1m * Main.mask[15];
				opVal += t2m * Main.mask[14];

				if ( opVal == 0 ) {
					opVal += randy.nextInt( 1024 );
				} else {
					opVal += randy.nextInt( 16384 );
				}

				String hexOp = Integer.toHexString( opVal );
				while ( hexOp.length() < 4 ) {
					hexOp = '0' + hexOp;
				}

				buffer.append( hexOp.toUpperCase() );
			}
		}

		int lim = buffer.length();
		for ( int i = 0; i < lim; i += 30 ) {
			if ( i + 30 > lim ) {
				System.out.println( buffer.substring( i ) );
			} else {
				System.out.println( buffer.substring( i, i + 30 ) );
			}
		}
	}

}

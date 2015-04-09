package com.kempf.uva11926;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.BitSet;
import java.util.StringTokenizer;

class Main {
	static BitSet S = new BitSet( 2000005 );

	static boolean update( int l, int r ) {
		for ( int i = l; i <= r; i++ )
			if ( S.get( i ) )
				return false;
			else
				S.set( i );
		return true;
	}

	public static void main( String[] args ) throws Exception {
		InputReader in = new InputReader( System.in );
		while ( true ) {
			S.clear();
			int n = in.nextInt();
			int m = in.nextInt();
			if ( n == 0 && m == 0 )
				break;
			boolean okay = true;
			for ( int i = 0; i < n; i++ ) {
				int a = in.nextInt() * 2 + 1;
				int b = in.nextInt() * 2;
				if ( okay )
					okay = update( a, b );

			}
			for ( int i = 0; i < m; i++ ) {
				int a = in.nextInt();
				int b = in.nextInt();
				int c = in.nextInt();
				for ( int j = 0; j * c + b <= 1000000; j++ ) {
					int na = ( a + j * c ) * 2 + 1;
					int nb = ( b + j * c ) * 2;
					if ( okay )
						okay = update( na, nb );
				}
			}
			if ( okay )
				System.out.println( "NO CONFLICT" );
			else
				System.out.println( "CONFLICT" );
		}
	}

	static class InputReader {
		private BufferedReader reader;
		private StringTokenizer tokenizer;

		public InputReader( InputStream stream ) {
			reader = new BufferedReader( new InputStreamReader( stream ) );
			tokenizer = null;
		}

		public String next() {
			while ( tokenizer == null || !tokenizer.hasMoreTokens() ) {
				try {
					tokenizer = new StringTokenizer( reader.readLine() );
				} catch ( IOException e ) {
					throw new RuntimeException( e );
				}
			}
			return tokenizer.nextToken();
		}

		public int nextInt() {
			return Integer.parseInt( next() );
		}
	}

}

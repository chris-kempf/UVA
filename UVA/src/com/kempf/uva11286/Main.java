package com.kempf.uva11286;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.StringTokenizer;

class Main {

	void solve() throws IOException {
		String input;
		StringTokenizer data;
		Map<ClassKey, Integer> keyToCount = new HashMap<ClassKey, Integer>();

		while ( ( input = Main.readln() ) != null ) {
			int students = Integer.parseInt( input.trim() );

			if ( students == 0 ) {
				break;
			}

			keyToCount.clear();
			for ( int i = 0; i < students; ++i ) {
				int[] cs = new int[ 5 ];
				data = new StringTokenizer( Main.readln() );

				for ( int j = 0; j < 5; ++j ) {
					cs[j] = Integer.parseInt( data.nextToken() );
				}
				ClassKey key = new ClassKey( cs );

				if ( keyToCount.containsKey( key ) ) {
					keyToCount.put( key, keyToCount.get( key ) + 1 );
				} else {
					keyToCount.put( key, 1 );
				}
			}

			int studentsTaking = -1;
			int max = 0;
			for ( int count : keyToCount.values() ) {
				if ( count > max ) {
					max = count;
					studentsTaking = count;
				} else if ( count == studentsTaking ) {
					max += studentsTaking;
				}
			}

			if ( max == 1 ) {
				System.out.println( students );
			} else {
				System.out.println( max );
			}
		}
	}

	private static class ClassKey {
		private int[] classes = new int[ 5 ];

		public ClassKey( int[] classes ) {
			Arrays.sort( classes );
			this.classes = classes;
		}

		@Override
		public int hashCode() {
			final int prime = 31;
			int result = 1;
			result = prime * result + Arrays.hashCode( classes );
			return result;
		}

		@Override
		public boolean equals( Object obj ) {
			if ( this == obj )
				return true;
			if ( obj == null )
				return false;
			if ( getClass() != obj.getClass() )
				return false;
			ClassKey other = (ClassKey) obj;
			if ( !Arrays.equals( classes, other.classes ) )
				return false;
			return true;
		}

	}

	private static BufferedReader br = new BufferedReader( new InputStreamReader( System.in ), 65536 );

	static String readln() throws IOException {
		return br.readLine();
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

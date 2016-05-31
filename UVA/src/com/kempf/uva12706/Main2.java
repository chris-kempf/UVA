package com.kempf.uva12706;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.HashMap;
import java.util.Map;
import java.util.StringTokenizer;

class Main2 {
	private StringBuilder buffer = new StringBuilder( 16384 );

	void solve() throws IOException {
		FastIntInputReader reader = new FastIntInputReader( System.in );
		int cases = reader.nextInt();

		for ( int i = 0; i < cases; ++i ) {
			int sn = reader.nextInt();
			int[] S = new int[ sn ];
			int m = reader.nextInt();

			for ( int j = 0; j < sn; ++j ) {
				S[j] = reader.nextInt();
			}

			Pattern master = new Pattern();
			for ( int j = 0; j < m; ++j ) {
				master.addElement( reader.nextInt() );
			}

			Pattern slave = new Pattern( master );
			long sum = 0;
			for ( int j = 0; j <= sn - m; ++j ) {
				boolean matched = true;
				int broke = 0;

				for ( int k = j; k < j + m; ++k ) {
					if ( slave.have( S[k] ) ) {
						slave.consume( S[k] );
					} else {
						matched = false;
						broke = k;
						break;
					}
				}

				if ( matched ) {
					sum += ( j + 1 ) * ( j + 1 );

//					while ( true ) {
//						slave.i
//					}
					for ( int k = j; k < j + m; ++k ) {
						slave.reset( S[k] );
					}
				} else {
					for ( int k = j; k <= broke; ++k ) {
						slave.reset( S[k] );
					}

					if ( !master.have( S[broke] ) ) {
						j = broke;
					}
				}
			}

			buffer.append( sum ).append( '\n' );
		}

		System.out.print( buffer );
	}

	private static class Pattern {
		private Key k = new Key( 0 );
		private Map<Key, MutableValue> elementToCount = new HashMap<Key, MutableValue>();

		public Pattern() {

		}

		public Pattern( Pattern other ) {
			for ( Key k : other.elementToCount.keySet() ) {
				MutableValue o = other.elementToCount.get( k );
				elementToCount.put( k, new MutableValue( o.val, o.max ) );
			}
		}

		public boolean have( int element ) {
			k.k = element;
			MutableValue val = elementToCount.get( k );
			return val != null && val.val > 0;
		}

		public void reset( int element ) {
			k.k = element;
			MutableValue val = elementToCount.get( k );

			if ( val != null ) {
				val.reset();
			}
		}

		public void consume( int element ) {
			k.k = element;
			elementToCount.get( k ).dec();
		}

		public void addElement( int element ) {
			Key key = new Key( element );
			MutableValue occs = elementToCount.get( key );

			if ( occs == null ) {
				occs = new MutableValue( 0, 0 );
				elementToCount.put( key, occs );
			}

			occs.initInc();
		}
	}

	private static class MutableValue {
		private int val;
		private int max;

		public MutableValue( int val, int max ) {
			this.val = val;
			this.max = max;
		}

		public void dec() {
			--val;
		}

		public void inc() {
			++val;
		}

		public void initInc() {
			++val;
			max = val;
		}

		public void reset() {
			val = max;
		}

	}

	private static class Key {
		private int k;

		public Key( int k ) {
			this.k = k;
		}

		@Override
		public int hashCode() {
			//			return k * 1553;
			return hash32shift( k );
		}

		private int hash32shift( int key ) {
			key = ~key + ( key << 15 ); // key = (key << 15) - key - 1;
			key = key ^ ( key >>> 12 );
			key = key + ( key << 2 );
			key = key ^ ( key >>> 4 );
			key = key * 2057; // key = (key + (key << 3)) + (key << 11);
			key = key ^ ( key >>> 16 );
			return key;
		}

		@Override
		public boolean equals( Object obj ) {
			if ( this == obj )
				return true;
			if ( obj == null )
				return false;
			if ( getClass() != obj.getClass() )
				return false;
			Key other = (Key) obj;
			if ( k != other.k )
				return false;
			return true;
		}

	}

	static class InputReader {
		private BufferedReader reader;
		private StringTokenizer tokenizer;

		public InputReader( InputStream stream ) {
			reader = new BufferedReader( new InputStreamReader( stream ) );
			tokenizer = null;
		}

		public String readln() throws IOException {
			return reader.readLine();
		}

		public String next() {
			while ( tokenizer == null || !tokenizer.hasMoreTokens() ) {
				try {
					tokenizer = new StringTokenizer( reader.readLine() );
				} catch ( Throwable e ) {
					return null;
				}

			}

			return tokenizer.nextToken();
		}

		public double nextDouble() {
			String next = next();

			if ( next == null ) {
				return -1;
			}

			return Double.parseDouble( next );
		}

		public long nextLong() {
			String next = next();

			if ( next == null ) {
				return -1;
			}

			return Long.parseLong( next );
		}

		public int nextInt() {
			String next = next();

			if ( next == null ) {
				return -1;
			}

			return Integer.parseInt( next );
		}
	}

	static class FastIntInputReader {
		private BufferedReader reader;
		private int idx;
		private String next;
		private int len;

		public FastIntInputReader( InputStream stream ) {
			reader = new BufferedReader( new InputStreamReader( stream ) );
		}

		public void next() throws IOException {
			next = reader.readLine().trim();
			idx = 0;
			len = next.length();
		}

		public int nextInt() throws IOException {
			if ( next == null || idx >= len ) {
				next();
			}

			while ( idx < len && next.charAt( idx ) == ' ' ) {
				++idx;
			}

			int num = 0;
			char ch;
			boolean neg = false;
			while ( idx < len && ( ch = next.charAt( idx ) ) != ' ' ) {
				if ( ch == '-' ) {
					neg = true;
				} else {
					num *= 10;
					num += ch - 48;
				}

				++idx;
			}

			return neg ? -num : num;
		}
	}

	public static void main( String args[] ) throws IOException {
		new Main2().solve();
	}

}

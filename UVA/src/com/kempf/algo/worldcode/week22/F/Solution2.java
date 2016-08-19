package com.kempf.algo.worldcode.week22.F;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Solution2 {
	private StringBuilder buffer = new StringBuilder( 16384 );

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int Q = reader.nextInt();

		IList<Integer> list = new ResizableArrayListSimple<Integer>( 1024 );
		for ( int q = 0; q < Q; ++q ) {
			String op = reader.next();

			if ( "+".equals( op ) ) {
				list.add( reader.nextInt() );
			} else {
				list.dropLast();
			}

			int left = list.size() / 2;
			int right = left;
			if ( list.size() % 2 == 0 ) {
				--left;
			}

			if ( list.size() > 1 ) {
				boolean prefix = true;
				while ( left >= 0 ) {
					if ( list.get( left ) != list.get( right ) ) {
						prefix = false;
						break;
					}
					--left;
					++right;
				}

				if ( prefix ) {
					int k = list.size() / 2;
					if ( list.size() % 2 != 0 ) {
						++k;
					}
					buffer.append( k ).append( '\n' );
				} else {
					buffer.append( "0\n" );
				}
			} else {
				buffer.append( "0\n" );
			}
		}
		System.out.print( buffer );
	}

	protected interface IList<T> {

		public void dropLast();

		public void add( T object );

		public int size();

		public T get( int idx );

	}

	protected class ResizableArrayListSimple<T> implements IList<T> {
		private static final int DEFAULT_SZ = 32;

		private T[] array;
		private int sz;

		public ResizableArrayListSimple() {
			this( DEFAULT_SZ );
		}

		@SuppressWarnings( "unchecked" )
		public ResizableArrayListSimple( int size ) {
			array = (T[]) new Object[ size ];
		}

		@Override
		public void dropLast() {
			--sz;

			if ( sz < 0 ) {
				sz = 0;
			}
		}

		@Override
		public void add( T object ) {
			if ( sz == array.length ) {
				doubleBacking();
			}

			array[sz++] = object;
		}

		@Override
		public int size() {
			return sz;
		}

		@Override
		public T get( int idx ) {
			return array[idx];
		}

		@SuppressWarnings( "unchecked" )
		private void doubleBacking() {
			T[] doubled = (T[]) new Object[ array.length * 2 ];
			System.arraycopy( array, 0, doubled, 0, array.length );
			array = doubled;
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

	public static void main( String args[] ) throws IOException {
		new Solution2().solve();
	}

}

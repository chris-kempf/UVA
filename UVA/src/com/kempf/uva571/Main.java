package com.kempf.uva571;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Set;
import java.util.StringTokenizer;

class Main {

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		StringBuilder buffer = new StringBuilder( 2048 );
		Queue<JugState> bfsQ = new LinkedList<JugState>();
		Set<JugState> seen = new HashSet<JugState>();

		while ( true ) {
			bfsQ.clear();
			seen.clear();
			buffer.setLength( 0 );
			int Ca = reader.nextInt();
			int Cb = reader.nextInt();
			int N = reader.nextInt();

			JugState start = new JugState( 0, 0, new ResizingArray<JugAct>() );
			bfsQ.add( start );
			JugState sol = null;

			while ( !bfsQ.isEmpty() ) {
				JugState next = bfsQ.remove();
				seen.add( next );

				if ( next.done( N ) ) {
					next.acts.add( JugAct.Sucess );
					sol = next;
					bfsQ.clear();
				} else {
					for ( JugState gen : next.expand( Ca, Cb ) ) {
						if ( !seen.contains( gen ) ) {
							bfsQ.add( gen );
						}
					}
				}
			}

			writeSolution( sol, buffer );
			System.out.print( buffer );
		}
	}

	private void writeSolution( JugState sol, StringBuilder buffer ) {
		for ( int i = 0; i < sol.acts.size(); ++i ) {
			buffer.append( sol.acts.get( i ).desc ).append( '\n' );
		}
	}

	private static class JugState {
		private int a;
		private int b;
		private ResizingArray<JugAct> acts = new ResizingArray<JugAct>();

		public JugState( int a, int b, ResizingArray<JugAct> acts ) {
			this.a = a;
			this.b = b;
			this.acts = new ResizingArray<JugAct>( acts );
		}

		@Override
		public int hashCode() {
			final int prime = 31;
			int result = 1;
			result = prime * result + a;
			result = prime * result + b;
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
			JugState other = (JugState) obj;
			if ( a != other.a )
				return false;
			if ( b != other.b )
				return false;
			return true;
		}

		public boolean done( int N ) {
			return b == N || a == N;
		}

		public Set<JugState> expand( int Ca, int Cb ) {
			Set<JugState> next = new HashSet<JugState>();

			if ( a < Ca ) {
				next.add( nextState( Ca, b, JugAct.FillA ) );
			}

			if ( b < Cb ) {
				next.add( nextState( a, Cb, JugAct.FillB ) );
			}

			if ( a > 0 ) {
				next.add( nextState( 0, b, JugAct.EmptyA ) );
			}

			if ( b > 0 ) {
				next.add( nextState( a, 0, JugAct.EmptyB ) );
			}

			if ( b != 0 && a < Ca ) {
				int aCap = Ca - a;
				int na = a;
				int nb = b;

				if ( b <= aCap ) {
					nb = 0;
					na += b;
				} else {
					nb -= aCap;
					na = Ca;
				}

				next.add( nextState( na, nb, JugAct.PourBA ) );
			}

			if ( a != 0 && b < Cb ) {
				int bCap = Cb - b;
				int na = a;
				int nb = b;

				if ( a <= bCap ) {
					na = 0;
					nb += a;
				} else {
					na -= bCap;
					nb = Cb;
				}

				next.add( nextState( na, nb, JugAct.PourAB ) );
			}

			return next;
		}

		private JugState nextState( int na, int nb, JugAct act ) {
			ResizingArray<JugAct> nextAct = new ResizingArray<JugAct>( acts );
			nextAct.add( act );
			return new JugState( na, nb, nextAct );
		}

	}

	private static class ResizingArray<T> {
		private static final int DEFAULT_SZ = 10;

		private T[] array;
		private int sz;

		public ResizingArray() {
			this( DEFAULT_SZ );
		}

		@SuppressWarnings("unchecked")
		public ResizingArray( ResizingArray other ) {
			this.sz = other.sz;
			array = (T[]) new Object[ other.array.length ];
			System.arraycopy( other.array, 0, array, 0, sz );
		}

		@SuppressWarnings("unchecked")
		public ResizingArray( int size ) {
			array = (T[]) new Object[ size ];
		}

		public void add( T object ) {
			if ( sz == array.length ) {
				doubleBacking();
			}

			array[sz++] = object;
		}

		public int size() {
			return sz;
		}

		public T get( int idx ) {
			return array[idx];
		}

		@SuppressWarnings("unchecked")
		private void doubleBacking() {
			T[] doubled = (T[]) new Object[ array.length * 2 ];
			System.arraycopy( array, 0, doubled, 0, array.length );
			array = doubled;
		}

	}

	private static enum JugAct {
		FillA(
				"fill A" ),
		FillB(
				"fill B" ),
		EmptyA(
				"empty A" ),
		EmptyB(
				"empty B" ),
		PourAB(
				"pour A B" ),
		PourBA(
				"pour B A" ),
		Sucess(
				"success" );

		private String desc;

		private JugAct( String desc ) {
			this.desc = desc;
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

	public static void main( String args[] ) {
		Main solver = new Main();

		try {
			solver.solve();
		} catch ( Throwable t ) {
			t.printStackTrace();
		}
	}

}

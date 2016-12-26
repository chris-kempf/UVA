package com.kempf.algo.worldcode.week27.D;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Stack;
import java.util.StringTokenizer;

public class Solution2 {
	private StringBuilder buffer = new StringBuilder( 16384 );

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int Q = reader.nextInt();

		for ( int q = 0; q < Q; ++q ) {
			int N = reader.nextInt();
			int[] ns = new int[ N ];
			for ( int n = 0; n < N; ++n ) {
				ns[n] = reader.nextInt();
			}

			boolean won = true;

			GameState state = new GameState( ns, new boolean[ N ], true );
			Stack<GameState> states = new Stack<GameState>();
			states.push( state );

			while ( !states.isEmpty() ) {
				GameState next = states.pop();
				Collection<GameState> moves = next.move();

				if ( moves.isEmpty() ) {
					if ( next.player1 ) {
						won = false;
						break;
					}
				} else {
					states.addAll( moves );
				}
			}

			buffer.append( won ? 'W' : 'L' ).append( '\n' );
		}

		System.out.print( buffer );
	}

	private static class GameState {
		private int[] ns;
		private boolean[] useds;
		private boolean player1;
		private int nimber;

		public GameState( int[] ns, boolean[] useds, boolean player1 ) {
			this.ns = ns;
			this.useds = useds;
			this.player1 = player1;
			nimber = nimber();
		}

		public Collection<GameState> move() {
			Collection<GameState> states = new ArrayList<GameState>();
			states.addAll( specialMove() );

			if ( nimber != 0 ) {
				for ( int n = 0; n < ns.length; ++n ) {
					if ( ns[n] > 0 ) {
						int nval = nimber ^ ns[n];

						if ( nval <= ns[n] ) {
							int[] nns = new int[ ns.length ];
							System.arraycopy( ns, 0, nns, 0, ns.length );
							nns[n] = nval;
							states.add( new GameState( nns, useds, !player1 ) );
						}
					}
				}
			}

			return states;
		}

		private Collection<GameState> specialMove() {
			Collection<GameState> states = new ArrayList<GameState>();

			for ( int n = 0; n < ns.length; ++n ) {
				if ( !useds[n] && ns[n] > 0 ) {
					boolean[] nuseds = new boolean[ ns.length ];
					System.arraycopy( useds, 0, nuseds, 0, ns.length );
					nuseds[n] = true;
					states.add( new GameState( ns, nuseds, !player1 ) );
				}
			}

			return states;
		}

		private int nimber( int[] ns ) {
			int xor = 0;

			for ( int n : ns ) {
				xor ^= n;
			}

			return xor;
		}

		private int nimber() {
			return nimber( ns );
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

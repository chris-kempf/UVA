package com.kempf.uva10357;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;
import java.util.StringTokenizer;

class Main {
	private List<Player> ps;
	private StringBuilder buffer = new StringBuilder( 16384 );

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		String players;

		while ( ( players = reader.readln() ) != null ) {
			if ( "-1".equals( players ) ) {
				break;
			}
			int P = Integer.parseInt( players.split( "=" )[1].trim() );
			ps = new ArrayList<Player>( P );

			for ( int p = 0; p < P; ++p ) {
				ps.add( new Player( reader.nextInt(), reader.nextInt(), reader.nextInt() ) );
			}

			int B = Integer.parseInt( reader.readln().split( "=" )[1].trim() );
			int[] bargs = new int[ 7 ];
			for ( int b = 1; b <= B; ++b ) {
				for ( int bidx = 0; bidx < bargs.length; ++bidx ) {
					bargs[bidx] = reader.nextInt();
				}

				playBall( b, new Ball( bargs ) );
			}
		}

		System.out.print( buffer );
	}

	private void playBall( int bidx, Ball b ) {
		buffer.append( "Ball " ).append( bidx ).append( " was " );
		if ( b.foul() ) {
			buffer.append( "foul" );
		} else {
			boolean safe = true;
			for ( Player p : ps ) {
				if ( p.canPlay( b ) ) {
					safe = false;
					break;
				}
			}

			buffer.append( safe ? "safe" : "caught" );
		}

		buffer.append( " at (" ).append( b.x ).append( ',' ).append( b.y ).append( ")\n" );
	}

	private static class Ball {
		private int time;
		private int x;
		private int y;
		private int[] args;

		public Ball( int[] args ) {
			this.args = args;
			time = t();

			x = args[3] * time + args[4];
			y = args[5] * time + args[6];
		}

		public boolean foul() {
			return x < 0 || y < 0;
		}

		private int t() {
			double det = Math.sqrt( args[1] * args[1] - ( 4 * args[0] * args[2] ) );
			double t = ( -args[1] - det ) / ( 2 * args[0] );

			if ( Math.abs( t - Math.round( t ) ) < 1e-8 ) {
				return (int) Math.round( t );
			}

			return (int) Math.ceil( t );
		}
	}

	private static class Player {
		private int x;
		private int y;
		private int speed;

		public Player( int x, int y, int speed ) {
			this.x = x;
			this.y = y;
			this.speed = speed;
		}

		public boolean canPlay( Ball b ) {
			double dist = Math.sqrt( ( x - b.x ) * ( x - b.x ) + ( y - b.y ) * ( y - b.y ) );
			double time = dist / speed;

			return ( b.time - time > 0 || ( Math.abs( b.time - time ) < 1e-8 ) );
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
		new Main().solve();
	}

}

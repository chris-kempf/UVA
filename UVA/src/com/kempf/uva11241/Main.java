package com.kempf.uva11241;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Main {
	private StringBuilder buffer = new StringBuilder( 16384 );

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		String desc;

		while ( ( desc = reader.next() ) != null ) {
			if ( "E".equals( desc ) ) {
				break;
			}

			Measure a = new Measure( Unit.valueOf( desc ), reader.nextDouble() );
			Measure b = new Measure( Unit.valueOf( reader.next() ), reader.nextDouble() );

			WeatherData data = new WeatherData( a, b );
			buffer.append( Unit.T ).append( ' ' ).append( data.format( Unit.T ) ).append( ' ' ).append( Unit.D ).append( ' ' )
					.append( data.format( Unit.D ) ).append( ' ' ).append( Unit.H ).append( ' ' ).append( data.format( Unit.H ) ).append( '\n' );
		}

		System.out.print( buffer );
	}

	private static class WeatherData {
		private static final double h1 = 0.5555;
		private static final double e1 = 6.11;
		private static final double e2 = 5417.7530;
		private static final double e3 = 273.16;
		private static final double e4 = 1.0 / e3;

		private Measure[] ms = new Measure[ 3 ];

		public WeatherData( Measure a, Measure b ) {
			ms[a.unit.ordinal()] = a;
			ms[b.unit.ordinal()] = b;

			calc();
		}

		public String format( Unit unit ) {
			return String.format( "%.1f", get( unit ) );
		}

		public void calc() {
			if ( haveT() && haveD() ) {
				ms[Unit.H.ordinal()] = new Measure( Unit.H, getT() + getLilH() );
			} else if ( haveD() && haveH() ) {
				ms[Unit.T.ordinal()] = new Measure( Unit.T, getH() - getLilH() );
			} else if ( haveT() && haveH() ) {
				double h = getH() - getT();
				double e = ( h / h1 ) + 10.0;
				double xst = Math.log( e / e1 ) / e2 - e4;
				double d = ( -1 - e3 * xst ) / xst;
				ms[Unit.D.ordinal()] = new Measure( Unit.D, d );
			}
		}

		private double getLilH() {
			double ep = e2 * ( e4 - ( 1.0 / ( getD() + e3 ) ) );
			double e = e1 * Math.pow( Math.E, ep );
			return h1 * ( e - 10.0 );
		}

		public boolean haveH() {
			return ms[Unit.H.ordinal()] != null;
		}

		public double getH() {
			return get( Unit.H );
		}

		public boolean haveT() {
			return ms[Unit.T.ordinal()] != null;
		}

		public double getT() {
			return get( Unit.T );
		}

		public boolean haveD() {
			return ms[Unit.D.ordinal()] != null;
		}

		public double getD() {
			return get( Unit.D );
		}

		private double get( Unit unit ) {
			return ms[unit.ordinal()].measure;
		}
	}

	private static class Measure {
		private Unit unit;
		private double measure;

		public Measure( Unit unit, double measure ) {
			this.unit = unit;
			this.measure = measure;
		}

	}

	private static enum Unit {
		T, D, H;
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
		new Main().solve();
	}

}

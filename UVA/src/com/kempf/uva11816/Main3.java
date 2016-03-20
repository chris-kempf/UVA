package com.kempf.uva11816;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.math.BigInteger;
import java.util.HashMap;
import java.util.Map;
import java.util.StringTokenizer;

class Main3 {
	private StringBuilder buffer = new StringBuilder( 16384 );

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int cases = reader.nextInt();

		for ( int i = 0; i < cases; ++i ) {
			int cat = reader.nextInt();
			int purchases = reader.nextInt();

			IRS irs = new IRS();
			for ( int j = 0; j < cat; ++j ) {
				String desc = reader.next();
				String pst = reader.next();
				String gst = reader.next();
				String hst = reader.next();
				irs.addTax( desc, new Tax( pst, gst, hst ) );
			}

			for ( int p = 0; p < purchases; ++p ) {
				irs.tax( reader.next(), reader.next() );
			}

			BigInteger dif = irs.hst.subtract( ( irs.pst.add( irs.gst ) ) );
			if ( dif.signum() < 0 ) {
				buffer.append( '-' );
				dif = dif.multiply( BigInteger.valueOf( -1 ) );
			}

			long cents = dif.mod( BigInteger.valueOf( 100 ) ).intValue();
			String centStr = String.valueOf( cents );
			if ( cents == 0 ) {
				centStr = "00";
			} else if ( cents < 10 ) {
				centStr = '0' + centStr;
			}

			buffer.append( dif.divide( BigInteger.valueOf( 100 ) ) ).append( '.' ).append( centStr ).append( '\n' );
		}

		System.out.print( buffer );
	}

	private static class IRS {
		private Map<String, Tax> nt = new HashMap<String, Tax>();
		private BigInteger pst = BigInteger.ZERO;
		private BigInteger gst = BigInteger.ZERO;
		private BigInteger hst = BigInteger.ZERO;

		public void addTax( String desc, Tax tax ) {
			nt.put( desc, tax );
		}

		public void tax( String desc, String amt ) {
			Tax tax = nt.get( desc );
			String[] dc = amt.substring( 1 ).split( "\\." );
			long c = Long.parseLong( dc[0] ) * 100;

			if ( dc.length == 2 ) {
				String cents = dc[1];
				if ( cents.length() == 1 ) {
					c += Integer.parseInt( cents ) * 10;
				} else if ( cents.length() == 2 ) {
					c += Integer.parseInt( cents );
				}
			}

			pst = pst.add( getTax( tax.pst, c ) );
			gst = gst.add( getTax( tax.gst, c ) );
			hst = hst.add( getTax( tax.hst, c ) );
		}

		private BigInteger getTax( long rate, long amt ) {
			BigInteger a = BigInteger.valueOf( rate ).multiply( BigInteger.valueOf( amt ) );
			BigInteger t = a.divide( BigInteger.valueOf( 10000 ) );

			return t;
		}

	}

	private static class Tax {
		private long pst;
		private long gst;
		private long hst;

		public Tax( String pst, String gst, String hst ) {
			this.pst = perc( pst );
			this.gst = perc( gst );
			this.hst = perc( hst );
		}

		private long perc( String st ) {
			return (long) ( Double.parseDouble( st.substring( 0, st.length() - 1 ) ) * 100.0 );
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
		new Main3().solve();
	}

}

package com.kempf.uva377;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.HashMap;
import java.util.Map;
import java.util.StringTokenizer;

class Main {

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		StringBuilder buffer = new StringBuilder( 8096 );
		buffer.append( "COWCULATIONS OUTPUT\n" );
		int cases = reader.nextInt();

		for ( int i = 0; i < cases; ++i ) {
			String num1 = reader.next();
			String num2 = reader.next();

			for ( int j = 0; j < 3; ++j ) {
				switch ( reader.next().charAt( 0 ) ) {
					case 'A' :
						num2 = add( num1, num2 );
						break;
					case 'L' :
						num2 = leftShift( num2 );
						break;
					case 'R' :
						num2 = rightShift( num2 );
						break;
				}
			}

			num2 = pad( num2 );
			String res = reader.next();
			if ( num2.equals( res ) ) {
				buffer.append( "YES\n" );
			} else {
				buffer.append( "NO\n" );
			}
		}

		buffer.append( "END OF OUTPUT\n" );
		System.out.print( buffer );
	}

	private String rightShift( String num ) {
		return "V" + num.substring( 0, num.length() - 1 );
	}

	private String leftShift( String num ) {
		return num + "V";
	}

	protected String add( String num1, String num2 ) {
		int resLen = Math.max( num1.length() + 1, num2.length() + 1 );
		char[] res = new char[ resLen ];
		char carry = 0;

		char[] n1 = getAddArray( num1, resLen );
		char[] n2 = getAddArray( num2, resLen );

		int idx = resLen - 1;
		while ( idx >= 0 ) {
			if ( n1[idx] == CowAddend.NULL && n2[idx] == CowAddend.NULL ) {
				res[idx] = carry;
				break;
			}

			CowAddend res1 = new CowAddend( n1[idx], carry );
			CowAddend res2 = new CowAddend( n2[idx], CowAddend.NULL );

			CowAddend ans = res1.add( res2 );
			res[idx] = ans.res;
			carry = ans.carry;
			--idx;
		}

		return new String( res ).trim();
	}

	private char[] getAddArray( String num, int len ) {
		char[] add = new char[ len ];

		int nidx = num.length() - 1;
		for ( int i = len - 1; i >= 0 && nidx >= 0; --i ) {
			add[i] = num.charAt( nidx-- );
		}

		return add;
	}

	private String pad( String num2 ) {
		while ( num2.length() != 8 ) {
			num2 = "V" + num2;
		}

		return num2;
	}

	private static class AddKey {
		private char n1;
		private char n2;

		public AddKey( char n1, char n2 ) {
			this.n1 = n1;
			this.n2 = n2;
		}

		@Override
		public int hashCode() {
			final int prime = 31;
			int result = 1;
			result = prime * result + n1;
			result = prime * result + n2;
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
			AddKey other = (AddKey) obj;
			if ( n1 != other.n1 )
				return false;
			if ( n2 != other.n2 )
				return false;
			return true;
		}

	}

	private static class CowAdditionRules {
		private static Map<AddKey, CowAddend> keyToRes;

		public static CowAddend getResult( AddKey key ) {
			if ( keyToRes == null ) {
				init();
			}

			return keyToRes.get( key );
		}

		private static void init() {
			keyToRes = new HashMap<AddKey, CowAddend>();

			keyToRes.put( new AddKey( CowAddend.V, CowAddend.NULL ), new CowAddend( CowAddend.V,
					CowAddend.NULL ) );
			keyToRes.put( new AddKey( CowAddend.U, CowAddend.NULL ), new CowAddend( CowAddend.U,
					CowAddend.NULL ) );
			keyToRes.put( new AddKey( CowAddend.C, CowAddend.NULL ), new CowAddend( CowAddend.C,
					CowAddend.NULL ) );
			keyToRes.put( new AddKey( CowAddend.D, CowAddend.NULL ), new CowAddend( CowAddend.D,
					CowAddend.NULL ) );

			keyToRes.put( new AddKey( CowAddend.NULL, CowAddend.V ), new CowAddend( CowAddend.V,
					CowAddend.NULL ) );
			keyToRes.put( new AddKey( CowAddend.NULL, CowAddend.U ), new CowAddend( CowAddend.U,
					CowAddend.NULL ) );
			keyToRes.put( new AddKey( CowAddend.NULL, CowAddend.C ), new CowAddend( CowAddend.C,
					CowAddend.NULL ) );
			keyToRes.put( new AddKey( CowAddend.NULL, CowAddend.D ), new CowAddend( CowAddend.D,
					CowAddend.NULL ) );

			keyToRes.put( new AddKey( CowAddend.V, CowAddend.V ), new CowAddend( CowAddend.V, CowAddend.NULL ) );
			keyToRes.put( new AddKey( CowAddend.V, CowAddend.U ), new CowAddend( CowAddend.U, CowAddend.NULL ) );
			keyToRes.put( new AddKey( CowAddend.V, CowAddend.C ), new CowAddend( CowAddend.C, CowAddend.NULL ) );
			keyToRes.put( new AddKey( CowAddend.V, CowAddend.D ), new CowAddend( CowAddend.D, CowAddend.NULL ) );

			keyToRes.put( new AddKey( CowAddend.U, CowAddend.V ), new CowAddend( CowAddend.U, CowAddend.NULL ) );
			keyToRes.put( new AddKey( CowAddend.U, CowAddend.U ), new CowAddend( CowAddend.C, CowAddend.NULL ) );
			keyToRes.put( new AddKey( CowAddend.U, CowAddend.C ), new CowAddend( CowAddend.D, CowAddend.NULL ) );
			keyToRes.put( new AddKey( CowAddend.U, CowAddend.D ), new CowAddend( CowAddend.V, CowAddend.U ) );

			keyToRes.put( new AddKey( CowAddend.C, CowAddend.V ), new CowAddend( CowAddend.C, CowAddend.NULL ) );
			keyToRes.put( new AddKey( CowAddend.C, CowAddend.U ), new CowAddend( CowAddend.D, CowAddend.NULL ) );
			keyToRes.put( new AddKey( CowAddend.C, CowAddend.C ), new CowAddend( CowAddend.V, CowAddend.U ) );
			keyToRes.put( new AddKey( CowAddend.C, CowAddend.D ), new CowAddend( CowAddend.U, CowAddend.U ) );

			keyToRes.put( new AddKey( CowAddend.D, CowAddend.V ), new CowAddend( CowAddend.D, CowAddend.NULL ) );
			keyToRes.put( new AddKey( CowAddend.D, CowAddend.U ), new CowAddend( CowAddend.V, CowAddend.U ) );
			keyToRes.put( new AddKey( CowAddend.D, CowAddend.C ), new CowAddend( CowAddend.U, CowAddend.U ) );
			keyToRes.put( new AddKey( CowAddend.D, CowAddend.D ), new CowAddend( CowAddend.C, CowAddend.U ) );
		}
	}

	private static class CowAddend {
		private static final char V = 'V';
		private static final char U = 'U';
		private static final char C = 'C';
		private static final char D = 'D';
		private static final char NULL = 0;
		private static AddKey key = new AddKey( NULL, NULL );

		private char res;
		private char carry;

		public CowAddend( CowAddend other ) {
			res = other.res;
			carry = other.carry;
		}

		public CowAddend( char res, char carry ) {
			this.res = res;
			this.carry = carry;
		}

		public CowAddend add( CowAddend other ) {
			if ( other.haveCarry() ) {
				key.n1 = other.res;
				key.n2 = other.carry;

				CowAddend temp = new CowAddend( CowAdditionRules.getResult( key ) );

				key.n1 = temp.res;
				key.n2 = this.res;

				CowAddend val = new CowAddend( CowAdditionRules.getResult( key ) );
				if ( temp.haveCarry() ) {
					val.carry = temp.carry;
				}

				return temp;
			} else if ( haveCarry() ) {
				key.n1 = res;
				key.n2 = carry;

				CowAddend temp = new CowAddend( CowAdditionRules.getResult( key ) );

				key.n1 = temp.res;
				key.n2 = other.res;

				CowAddend val = new CowAddend( CowAdditionRules.getResult( key ) );
				if ( temp.haveCarry() ) {
					val.carry = temp.carry;
				}

				return val;
			} else {
				key.n1 = res;
				key.n2 = other.res;

				return new CowAddend( CowAdditionRules.getResult( key ) );
			}
		}

		public boolean haveCarry() {
			return carry != NULL;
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

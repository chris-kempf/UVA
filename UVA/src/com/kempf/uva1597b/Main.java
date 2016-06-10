package com.kempf.uva1597b;

import java.util.*;

public class Main {

	public static void main( String[] args ) {
		Scanner scan = new Scanner( System.in );
		int t = scan.nextInt();
		String s = scan.nextLine();
		String[][] str = new String[ 105 ][ 1500 ];
		int[] row = new int[ t ];
		Arrays.fill( row, 0 );
		for ( int i = 0; i < t; i++ ) {
			while ( true ) {
				str[i][row[i]] = scan.nextLine();
				if ( str[i][row[i]].equals( "**********" ) ) {
					break;
				}
				row[i]++;
			}
		}
		int n = scan.nextInt();
		String ss = scan.nextLine();
		for ( int j = 0; j < n; j++ ) {
			String line = scan.nextLine();
			String[][] ans = new String[ t ][ 1000 ];
			int[] cnt = new int[ 1000 ];
			Arrays.fill( cnt, 0 );
			if ( line.contains( " AND " ) ) {
				int end = 0;
				while ( line.charAt( end ) != ' ' )
					end++;
				String A = line.substring( 0, end );
				String B = line.substring( end + 5, line.length() );
				for ( int i = 0; i < t; i++ ) {
					int a = 0, b = 0;
					for ( int r = 0; r < row[i]; r++ ) {
						if ( str[i][r].toLowerCase().contains( A ) ) {
							a = 1;
						}
						if ( str[i][r].toLowerCase().contains( B ) ) {
							b = 1;
						}
					}
					if ( a == 1 && b == 1 ) {
						for ( int r = 0; r < row[i]; r++ ) {
							if ( str[i][r].toLowerCase().contains( A ) || str[i][r].toLowerCase().contains( B ) ) {
								ans[i][cnt[i]++] = str[i][r];
							}
						}
					}
				}
			} else if ( line.contains( " OR " ) ) {
				int end = 0;
				while ( line.charAt( end ) != ' ' )
					end++;
				String A = line.substring( 0, end );
				String B = line.substring( end + 4, line.length() );
				for ( int i = 0; i < t; i++ ) {
					for ( int r = 0; r < row[i]; r++ ) {
						if ( str[i][r].toLowerCase().contains( A ) || str[i][r].toLowerCase().contains( B ) ) {
							ans[i][cnt[i]++] = str[i][r];
						}
					}
				}
			} else if ( line.contains( "NOT " ) ) {
				int end = 0;
				while ( line.charAt( end ) != ' ' )
					end++;
				//String A = line.substring(0, end);
				String B = line.substring( 4, line.length() );
				for ( int i = 0; i < t; i++ ) {
					int con = 0;
					for ( int r = 0; r < row[i]; r++ ) {
						if ( !str[i][r].toLowerCase().contains( B ) ) {
							//ans[i][cnt[i]++] = str[i][r];
							con++;
						}
					}
					if ( con == row[i] ) {
						for ( int r = 0; r < row[i]; r++ ) {
							ans[i][cnt[i]++] = str[i][r];
						}
					}
				}
			} else {
				for ( int i = 0; i < t; i++ ) {
					for ( int r = 0; r < row[i]; r++ ) {
						if ( str[i][r].toLowerCase().contains( line ) ) {
							ans[i][cnt[i]++] = str[i][r];
						}
					}
				}
			}
			int flag = 0, m = 0;
			for ( int k = 0; k < t; k++ ) {
				if ( m > 0 && cnt[k] != 0 )
					System.out.println( "----------" );
				for ( int l = 0; l < cnt[k]; l++ ) {
					//System.out.println("----------");
					System.out.println( ans[k][l] );
					flag = 1;
					m++;
				}
			}
			if ( flag == 0 )
				System.out.println( "Sorry, I found nothing." );
			System.out.println( "==========" );
		}
	}
}
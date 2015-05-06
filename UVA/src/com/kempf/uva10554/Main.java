package com.kempf.uva10554;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Main {

	void solve() throws IOException {
		String record;
		CalorieWhore cals = new CalorieWhore();
		StringTokenizer toke;

		while ( true ) {
			record = Main.readln();

			if ( record.equals( "-" ) ) {
				if ( cals.processedAtLeastOne() ) {
					System.out.println( cals.getFatPerc() );
					cals = new CalorieWhore();
					continue;
				} else {
					break;
				}
			}

			toke = new StringTokenizer( record );
			DietGuru guru = new DietGuru();

			for ( CalorieType type : CalorieType.values() ) {
				record = toke.nextToken();
				int val = Integer.parseInt( record.substring( 0, record.length() - 1 ) );
				String unitStr = record.substring( record.length() - 1 );

				guru.addRecord( new CalorieRecord( val, Unit.fromStr( unitStr ), type ) );
			}

			cals.processGuru( guru );
		}
	}

	private static class CalorieWhore {
		private int totalCals;
		private int totalFatCals;
		private boolean processedAtLeastOne;

		public String getFatPerc() {
			int perc = 100 * totalFatCals / totalCals;
			return perc + "%";
		}

		public boolean processedAtLeastOne() {
			return processedAtLeastOne;
		}

		public void processGuru( DietGuru guru ) {
			totalCals += guru.totalCals;
			totalFatCals += guru.fatCals;
			processedAtLeastOne = true;
		}
	}

	private static class DietGuru {
		private CalorieRecord[] calories = new CalorieRecord[ 5 ];
		private int idx;
		private int fatCals;
		private int totalCals;

		public void addRecord( CalorieRecord record ) {
			calories[idx++] = record;

			if ( isFull() ) {
				calcTotals();
			}
		}

		public boolean isFull() {
			return idx == 5;
		}

		private void calcTotals() {
			int totalPerc = 0;
			int knownCals = 0;

			for ( CalorieRecord record : calories ) {
				if ( record.isPercent() ) {
					totalPerc += record.getPercent();
				} else {
					knownCals += record.getCalorieCount();
				}
			}

			if ( totalPerc == 0 ) {
				totalCals = knownCals;
				fatCals = calories[0].getCalorieCount();
			} else {
				totalCals = knownCals * 100 / totalPerc;

				if ( calories[0].isPercent() ) {
					fatCals = calories[0].getPercent() * totalCals / 100;
				} else {
					fatCals = calories[0].getCalorieCount();
				}
			}
		}

	}

	private static enum Unit {
		Calorie, Percent, Gram;

		public static Unit fromStr( String str ) {
			if ( "C".equals( str ) ) {
				return Calorie;
			} else if ( "g".equals( str ) ) {
				return Gram;
			} else {
				return Percent;
			}
		}
	}

	private static enum CalorieType {
		Fat, Protein, Sugar, Starch, Alcohol;

		public static int caloriesPerGram( CalorieType type ) {
			switch ( type ) {
				case Protein :
				case Sugar :
				case Starch :
					return 4;
				case Alcohol :
					return 7;
				default:
					return 9;
			}
		}
	}

	private static class CalorieRecord {
		private int val;
		private Unit unit;
		private CalorieType type;

		public CalorieRecord( int val, Unit unit, CalorieType type ) {
			this.val = val;
			this.unit = unit;
			this.type = type;
		}

		public boolean isPercent() {
			return unit == Unit.Percent;
		}

		public int getPercent() {
			return val;
		}

		public int getCalorieCount() {
			if ( unit == Unit.Calorie ) {
				return val;
			}

			if ( unit == Unit.Gram ) {
				return val * CalorieType.caloriesPerGram( type );
			}

			return -1;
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

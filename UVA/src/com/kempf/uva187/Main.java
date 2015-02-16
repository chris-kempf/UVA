package com.kempf.uva187;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

class Main {

	void solve() throws IOException {
		String input;

		AccountManager accountManager = new AccountManager();
		accountManager.addAccount( new Account( "999", "Out of Balance" ) );
		TransactionManager transactionManager = new TransactionManager( accountManager );
		boolean loadingAccounts = true;
		while ( ( input = Main.readln() ) != null ) {
			input = input.trim();

			if ( loadingAccounts ) {
				if ( input.startsWith( "000" ) ) {
					loadingAccounts = false;
				} else {
					String id = input.substring( 0, 3 );
					String name = input.substring( 3 );

					if ( name.length() > 30 ) {
						name = name.substring( 0, 30 );
					}

					accountManager.addAccount( new Account( id, name ) );
				}
			} else {
				if ( input.startsWith( "000" ) ) {
					if ( transactionManager.haveCurrentTransaction() ) {
						transactionManager.processTransaction();
					}
					break;
				} else {
					String sequenceNumber = input.substring( 0, 3 );
					String accountId = input.substring( 3, 6 );
					String amountString = input.substring( 6 );
					long amount = Long.parseLong( amountString.trim() );

					if ( transactionManager.shouldProcessCurrentTransaction( sequenceNumber ) ) {
						transactionManager.processTransaction();
					}

					transactionManager.setSequenceNumber( sequenceNumber );
					transactionManager.addTransaction( new Transaction( accountId, amount ) );
				}
			}
		}
	}

	private static class TransactionManager {
		private AccountManager accountManager;
		private List<Transaction> transactions = new ArrayList<Transaction>();
		private String sequenceNumber;
		private long difference;

		public TransactionManager( AccountManager accountManager ) {
			this.accountManager = accountManager;
		}

		public boolean haveCurrentTransaction() {
			return transactions.size() > 0;
		}

		public void processTransaction() {
			calcDifference();

			if ( !balances() ) {
				printImbalance();
				System.out.println();
			}

			transactions.clear();
		}

		private void printImbalance() {
			System.out.println( String.format( "*** Transaction %3s is out of balance ***", sequenceNumber ) );

			for ( Transaction transaction : transactions ) {
				printTransaction( transaction );
			}

			printTransaction( new Transaction( "999", -difference ) );
		}

		private void printTransaction( Transaction transaction ) {
			String accountId = transaction.getAccountId();
			String accountName = accountManager.getAccount( accountId ).getName();

			System.out.println( String.format( "%3s %-30s %10s", accountId, accountName, amountAsString( transaction.getAmount() ) ) );
		}

		private String amountAsString( long amount ) {
			boolean isNegative = false;

			if ( amount < 0 ) {
				amount = -amount;
				isNegative = true;
			}

			String dollars = String.valueOf( amount / 100 );
			String cents = String.valueOf( amount % 100 );

			if ( cents.length() != 2 ) {
				cents = "0" + cents;
			}

			String amountAsString = dollars + '.' + cents;
			if ( isNegative ) {
				return "-" + amountAsString;
			}

			return amountAsString;
		}

		private boolean balances() {
			return difference == 0;
		}

		private void calcDifference() {
			difference = 0;

			for ( Transaction transaction : transactions ) {
				difference += transaction.getAmount();
			}
		}

		public void addTransaction( Transaction transaction ) {
			transactions.add( transaction );
		}

		public boolean shouldProcessCurrentTransaction( String seqNum ) {
			return sequenceNumber != null && !sequenceNumber.equals( seqNum );
		}

		public void setSequenceNumber( String sequenceNumber ) {
			this.sequenceNumber = sequenceNumber;
		}

	}

	private static class Transaction {
		private final String accountId;
		private final long amount;

		public Transaction( String accountId, long amount ) {
			this.accountId = accountId;
			this.amount = amount;
		}

		public String getAccountId() {
			return accountId;
		}

		public long getAmount() {
			return amount;
		}

	}

	private static class AccountManager {
		private Map<String, Account> idToAccount = new HashMap<String, Account>();

		public void addAccount( Account account ) {
			idToAccount.put( account.id, account );
		}

		public Account getAccount( String id ) {
			Account account = idToAccount.get( id );

			if ( account == null ) {
				account = new Account( id, "" );
				idToAccount.put( id, account );
			}

			return account;
		}
	}

	private static class Account {
		private String id;
		private String name;

		public Account( String id, String name ) {
			this.id = id;
			this.name = name;
		}

		public String getName() {
			return name;
		}

	}

	private static BufferedReader br = new BufferedReader( new InputStreamReader( System.in ), 65536 );

	static String readln() throws IOException {
		return br.readLine();
	}

	public static void main( String args[] ) {
		Main myWork = new Main();

		try {
			myWork.solve();
		} catch ( Throwable t ) {
			t.printStackTrace();
		}
	}

}

# interview-standardjava

A blank slate for hands on coding sessions during interviews.

Some quiz examples:

1. Build a ledger system. Transactions can arrive from multiple services and can be error prone.
   1. Rules:
      1. amount is positive means 'credit'
      2. amount is negative means 'debit'
      3. timestamps are in UTC
      4. transaction IDs should be unique, but not guaranteed
      5. transaction looks like this: record Transaction(
         String id,
         String userId,
         BigDecimal amount,
         Instant timestamp
         ) {}
      6. large amount of data at processing (100k+)
   2. Tasks:
      1. Create a method that returns each user's balance after a set of transactions: Map<String, BigDecimal> computeBalances(List<Transaction> txs)
      2. Detect suspicious users (if total daily debit exceeds $10,000 on any UTC day)
      3. Return the last N unique transactions sorted descending by timestamp: List<Transaction> recentUnique(List<Transaction> txs, int n)

class SavingsAccount extends Account {
    public void addInterest(double percentage) {
        balance += balance * (percentage / 100);
    }
}
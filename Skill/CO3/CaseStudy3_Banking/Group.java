record Group(java.util.List<Account> children) implements Account {
    public long balance(){
        return children.stream().mapToLong(Account::balance).sum();
    }
}

    public class Account {
        private String owner;
        private int balance;
        private String number;

        public Account(String owner, int balance, String number){
            this.owner=owner;
            this.balance=balance;
            this.number=number;
        }
        public String getOwner(){
            return owner;
        }
        public void setOwner(String owner){
            this.owner=owner;
        }
        public int getBalance(){
            return balance;
        }
        public void setBalance(int balance){
            this.balance=balance;
        }
        public String getNumber(){
            return number;
        }
        public void setNumber(String number){
            this.number=number;
        }

        public void transfer(int amount) throws NoMoneyException{
            if (amount>balance){
                throw new NoMoneyException("Not enough funds for transfer!");
            }
            balance-=amount;
        }

    }

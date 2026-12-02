public class BankingDemo {
    static State step(State s,String e){
        if(e.equals("fail") && s!=State.SETTLED && s!=State.FAILED)
            return State.FAILED;
        if(s==State.CREATED && e.equals("validate")) return State.VALIDATED;
        if(s==State.VALIDATED && e.equals("authorize")) return State.AUTHORIZED;
        if(s==State.AUTHORIZED && e.equals("settle")) return State.SETTLED;
        throw new IllegalStateException("Invalid transition");
    }
    public static void main(String[] args){
        Gateway g=new Logging(new Security(new AdapterA(new A()),true));
        State s=step(State.CREATED,"validate");
        s=step(s,"authorize");
        s=step(s,g.pay("T1",500)?"settle":"fail");
        System.out.println(s);
        new Logging(new AdapterB(new B())).pay("T2",200);
    }
}

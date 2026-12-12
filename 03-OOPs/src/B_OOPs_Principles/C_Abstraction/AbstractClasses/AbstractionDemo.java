package B_OOPs_Principles.C_Abstraction.AbstractClasses;

import B_OOPs_Principles.C_Abstraction.AbstractClasses.B_ChildClass.B_CurrentAccount;
import B_OOPs_Principles.C_Abstraction.AbstractClasses.B_ChildClass.A_SavingAccount;
import B_OOPs_Principles.C_Abstraction.AbstractClasses.A_ParentClass.BankAccount;

public class AbstractionDemo {
    public static void main(String[] args) {

        // QUICK RULES:
        // BankAccount acc = new BankAccount();     -> Compile Error (Cannot instantiate an abstract class)
        // BankAccount acc = new A_SavingAccount(); -> Allowed (Upcasting: Parent reference -> Child object)
        // A_SavingAccount acc = new A_SavingAccount(); -> Allowed (Normal object creation)

        // 1. Normal Object Creation (Child reference -> Child object)
        A_SavingAccount savingAccount = new A_SavingAccount("892766423", 6000);
        savingAccount.deposit(5000);
        System.out.println(savingAccount.getAccountNumber());
        System.out.println(savingAccount.getBalance());

        System.out.println();

        // 2. Upcasting (Parent reference -> Child object)
        // BankAccount is abstract, so its object cannot be created directly.
        BankAccount savingAccount1 = new A_SavingAccount("98367934", 890);
        savingAccount1.deposit(5000);
        System.out.println(savingAccount1.getAccountNumber());
        System.out.println(savingAccount1.getBalance());

        System.out.println();

        // 3. Reusing One Parent Reference for Different Child Objects (Polymorphism)
        BankAccount account = new A_SavingAccount("09877890", 870); // Points to A_SavingAccount
        account.deposit(900);

        // Same parent reference now points to a B_CurrentAccount object (Upcasting)
        account = new B_CurrentAccount("2313254", 3400);
        System.out.println(account.getAccountNumber());

        // Reused again for another B_CurrentAccount object
        account = new B_CurrentAccount("90219021", 1000);
        System.out.println(account.getAccountNumber());
        account.deposit(1230);
    }
}

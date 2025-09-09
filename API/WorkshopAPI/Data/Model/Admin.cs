namespace ExperianDatabaseModelMockup.Model
{
    public class Admin : Account
    {
        public AccountType Type { get; set; } = AccountType.Admin;
    }
}

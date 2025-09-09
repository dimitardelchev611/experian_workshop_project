using ExperianDatabaseModelMockup.Model;

namespace Data.Repositories.IRepositories
{
    public interface IAccountRepository : IBaseRepository<Account>
    {
        public Task<Account?> GetByEmail(string email);
    }
}

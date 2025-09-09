using ExperianDatabaseModelMockup.Model;

namespace Data.Repositories.IRepositories
{
    public interface ITransactionRepository : IBaseRepository<Transaction>
    {
        public Task<List<Transaction>> GetAllBySender(Guid id);
    }
}

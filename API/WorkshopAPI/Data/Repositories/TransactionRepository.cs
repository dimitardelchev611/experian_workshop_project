using Data.Repositories.IRepositories;
using ExperianDatabaseModelMockup.Model;

namespace Data.Repositories
{
    public class TransactionRepository : BaseRepository<Transaction>, ITransactionRepository
    {
        public TransactionRepository(APIDbContext context) : base(context)
        {
        }

        public async Task<List<Transaction>> GetAllBySender(Guid id)
        {
            return await GetAllAsync(tr => tr.Sender.Id == id);
        }
    }
}

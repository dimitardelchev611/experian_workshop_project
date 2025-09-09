using Data.Repositories.IRepositories;
using ExperianDatabaseModelMockup.Model;
using Microsoft.EntityFrameworkCore;

namespace Data.Repositories
{
    public class AccountRepository : BaseRepository<Account>, IAccountRepository
    {
        public AccountRepository(APIDbContext context) : base(context)
        {
        }

        public async Task<Account?> GetByEmail(string email)
        {
            return await _context.Set<Account>().SingleOrDefaultAsync(a => a.Email == email);
        }
    }
}

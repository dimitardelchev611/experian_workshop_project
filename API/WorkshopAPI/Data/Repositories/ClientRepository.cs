using Data.Repositories.IRepositories;
using ExperianDatabaseModelMockup.Model;
using Microsoft.EntityFrameworkCore;

namespace Data.Repositories
{
    public class ClientRepository : BaseRepository<Client>, IClientRepository
    {
        public ClientRepository(APIDbContext context) : base(context)
        {
        }

        public async Task<Client?> GetByPhoneAsync(string phoneNumber)
        {
            return await _context.Set<Client>().SingleOrDefaultAsync(c =>  c.PhoneNumber == phoneNumber);
        }
    }
}

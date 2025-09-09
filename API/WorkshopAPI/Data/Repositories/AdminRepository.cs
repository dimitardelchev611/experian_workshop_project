using Data.Repositories.IRepositories;
using ExperianDatabaseModelMockup.Model;

namespace Data.Repositories
{
    public class AdminRepository : BaseRepository<Admin>, IAdminRepository
    {
        public AdminRepository(APIDbContext context) : base(context)
        {
        }
    }
}

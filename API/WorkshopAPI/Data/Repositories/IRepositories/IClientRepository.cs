using ExperianDatabaseModelMockup.Model;

namespace Data.Repositories.IRepositories
{
    public interface IClientRepository : IBaseRepository<Client>
    {
        public Task<Client?> GetByPhoneAsync(string phoneNumber);
    }
}

using ExperianDatabaseModelMockup.Model;
using System.Linq.Expressions;

namespace Data.Repositories.IRepositories
{
    public interface IBaseRepository<T> where T : Entity
    {
        public Task<Guid> CreateAsync(T entity);
        public Task<Guid> UpdateAsync(T entity);
        public Task<Guid> DeleteAsync(Guid id);
        public ValueTask<T> GetByIdAsync(Guid id);
        public Task<List<T>> GetAllAsync(Expression<Func<T, bool>>? filter = null);
    }
}

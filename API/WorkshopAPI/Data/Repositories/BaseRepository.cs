using Data.Repositories.IRepositories;
using ExperianDatabaseModelMockup.Model;
using Microsoft.EntityFrameworkCore;
using System.Linq.Expressions;

namespace Data.Repositories
{
    public class BaseRepository<T> : IBaseRepository<T> where T : Entity
    {
        public readonly APIDbContext _context;
        public BaseRepository(APIDbContext context)
        {
            _context = context;
        }


        public async Task<Guid> CreateAsync(T entity)
        {
            var entry = await _context.Set<T>().AddAsync(entity);
            await _context.SaveChangesAsync();

            return entry.Entity.Id;
        }

        public async Task<Guid> DeleteAsync(Guid id)
        {
            var entry = await GetByIdAsync(id);

            if (entry == null)
                throw new ArgumentException($"There is no such {typeof(T)} with id: {id}");

            _context.Set<T>().Remove(entry);
            await _context.SaveChangesAsync();
            return id;
        }

        public async Task<List<T>> GetAllAsync(Expression<Func<T, bool>>? filter = null)
        {
            var set = _context.Set<T>().AsQueryable();

            if (filter != null)
                set = set.Where(filter);

            return await set.ToListAsync();
        }

        public async ValueTask<T> GetByIdAsync(Guid id)
        {
            return await _context.Set<T>().FindAsync(id);
        }

        public async Task<Guid> UpdateAsync(T entity)
        {
            var dbEntry = await GetByIdAsync(entity.Id);

            if (dbEntry == null ) 
                throw new ArgumentException($"No such {typeof(T)} with id: {entity.Id}");

            _context.Entry(dbEntry).CurrentValues.SetValues(entity);
            await _context.SaveChangesAsync();

            return entity.Id;

        }
    }
}

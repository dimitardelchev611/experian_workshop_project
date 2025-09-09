using ExperianDatabaseModelMockup.Model;
using Microsoft.EntityFrameworkCore;
using Microsoft.Extensions.DependencyInjection;

namespace Data
{
    public class APIDbContext : DbContext
    {
        public readonly string connectionString = "Server=(localdb)\\mssqllocaldb;Database=WorkshopAPI";
        
        public APIDbContext() { }

        public APIDbContext(DbContextOptions<APIDbContext> options) : base(options) { }


        protected override void OnModelCreating(ModelBuilder modelBuilder)
        {
            modelBuilder.Entity<Account>().HasIndex(cl => cl.Email).IsUnique();
            modelBuilder.Entity<Client>().HasIndex(cl => cl.PhoneNumber).IsUnique();
            modelBuilder.Entity<Client>().HasIndex(cl => cl.GovermentId).IsUnique();
            modelBuilder.Entity<Client>().HasIndex(cl => cl.IBAN).IsUnique();



            modelBuilder.Entity<Transaction>(tr =>
            {
                tr.HasKey(tr => tr.Id);

                tr.HasOne(s => s.Sender)
                    .WithMany(tr => tr.SentTransactions)
                    //.HasForeignKey(n => n.SenderId)
                    .OnDelete(DeleteBehavior.Cascade);

                tr.HasOne(r => r.Receiver)
                    .WithMany(tr => tr.ReceivedTransactions)
                    //.HasForeignKey(n => n.ReceiverId)
                    .OnDelete(DeleteBehavior.Restrict);

            });



            modelBuilder.Entity<Client>(cl =>
            {
                cl.HasMany<Transaction>(tr => tr.SentTransactions);
                cl.HasMany<Transaction>(tr => tr.ReceivedTransactions);
            });

            base.OnModelCreating(modelBuilder);
        }

        protected override void OnConfiguring(DbContextOptionsBuilder optionsBuilder)
        {
            optionsBuilder.UseSqlServer(connectionString);


            base.OnConfiguring(optionsBuilder);
        }

        public DbSet<Account> Accounts { get; set; }
        public DbSet<Client> Clients { get; set; }
        public DbSet<Admin> Admins { get; set; }
        public DbSet<Transaction> Transactions { get; set; }
    }
}

using System.ComponentModel.DataAnnotations;

namespace ExperianDatabaseModelMockup.Model
{
    public class Entity
    {
        [Key]
        public Guid Id { get; set; }
    }
}

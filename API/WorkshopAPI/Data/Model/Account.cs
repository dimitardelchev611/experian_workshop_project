using System.ComponentModel;
using System.ComponentModel.DataAnnotations;

namespace ExperianDatabaseModelMockup.Model
{
    public enum AccountType
    {
        Client,
        Admin
    }

    public class Account : Entity
    {
        [Required][MinLength(6), MaxLength(30)]
        public string FirstName { get; set; } = string.Empty;
        [Required]
        [MinLength(6), MaxLength(30)]
        public string LastName { get; set; } = string.Empty;

        [Required]
        [EmailAddress]
        public string Email { get; set; } = string.Empty;

        [Required]
        [PasswordPropertyText]
        [RegularExpression(@"^(?=.*[a-z])(?=.*[A-Z])(?=.*\d)(?=.*[@$!%*?&])[A-Za-z\d@$!%*?&]{8,}$", ErrorMessage = "The password must contain at least one digit, one upper case letter, one lower case letter and one special symbol(@$!%*?&)!")]
        public string Password { get; set; } = string.Empty;
        
    }
}

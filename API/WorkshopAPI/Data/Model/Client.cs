using System.ComponentModel.DataAnnotations;
using System.Globalization;

namespace ExperianDatabaseModelMockup.Model
{
    public class Client : Account
    {

        public AccountType Type { get; set; } = AccountType.Client;

        private string? country;

        [Required]
        public string? Country {
            get { return country; }
            set
            {
                Exception ex = new Exception("Invalid Country Name.");
                try
                {
                    if (value != null)
                    {
                        RegionInfo country = new RegionInfo(value);
                        this.country = country.EnglishName;
                    }
                }
                catch (Exception)
                {

                    throw ex;
                }
            }
        }

        [Required]
        [RegularExpression("^\\+?\\d{1,4}?[-.\\s]?\\(?\\d{1,3}?\\)?[-.\\s]?\\d{1,4}[-.\\s]?\\d{1,4}[-.\\s]?\\d{1,9}$")]
        public string? PhoneNumber { get; set; }


        [Required]
        [RegularExpression("^[A - Z]{2}[0 - 9]{2} (?: []?[0 - 9]{ 4}){ 4} (?: []?[0 - 9]{ 1,2})?$")]
        public string? IBAN { get; set; }

        [Required]
        public DateOnly BirthDate { get; set; }

        [Required]
        //[RegularExpression(@"^\d{10}$")]
        public string? GovermentId { get; set; }

        [Required]
        public double Balance { get; set; }

        public virtual ICollection<Transaction>? SentTransactions { get; set; }
        public virtual ICollection<Transaction>? ReceivedTransactions { get; set; }
    }
}

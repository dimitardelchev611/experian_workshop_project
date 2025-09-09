using System.ComponentModel.DataAnnotations;
using System.ComponentModel.DataAnnotations.Schema;
using System.Globalization;

namespace ExperianDatabaseModelMockup.Model
{
    public class Transaction : Entity
    {
        [Required]
        public Client? Sender { get; set; }

        [Required]
        public Client? Receiver { get; set; }

        private string? currency;

        [Required]
        public string? Currency
        {
            get { return currency; }
            set
            {
                try
                {
                    RegionInfo info = new RegionInfo(value);
                    currency = info.CurrencyEnglishName;
                }
                catch (Exception)
                {

                    throw;
                }
                
            }
        }

        [Required]
        public double Amount { get; set; }

        [Required]
        public DateTime Date { get; set; }

        [Required]
        public string? Description { get; set; }

    }
}


public class DateTime implements IDateTime {
	// d7d7 file 
    private final int year;
    private final int month;
    private final int day;
    private final int hour;
    private final int minute;
		
		public DateTime(int year, int month, int day, int hour, int minute)
		{
	        if (year >= 1000 && year <= 9999) {
	            this.year = year;
	        } else {
	            this.year = 2026; 
	        }

	        if (month >= 1 && month <= 12) {
	            this.month = month;
	        } else {
	            this.month = 1;
	        }

	        
	        if (day >= 1 && day <= 31) {
	            this.day = day;
	        } else {
	            this.day = 1;
	        }

	        
	        if (hour >= 0 && hour <= 23) {
	            this.hour = hour;
	        } else {
	            this.hour = 0;
	        }

	        if (minute >= 0 && minute <= 59) {
	            this.minute = minute;
	        } else {
	            this.minute = 0;
	        }
			
		}
		
		@Override
		public int getYear() {
			return year;
		}

		@Override
		public int getMonth() {
			return month;
		}

		@Override
		public int getDay() {
			return day;
		}

		@Override
		public int getHour() {
			return hour;
		}

		@Override
		public int getMinute() {
			return minute;
		}
		@Override
		public String format() {
			
			return String.format("%02d/%02d/%04d %02d:%02d", month,day,year,hour,minute);
		}

		@Override
		public int compareTo(IDateTime other) {
			// TODO Auto-generated method stub
			return 0;
		}
	}

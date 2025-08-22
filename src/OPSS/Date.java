package OPSS;

/**
 * Represents the date that will be used for defining expiry dates.
 */
public class Date {

	private final String day;
	private final String month;
	private final String year;

	/**
	 * Constructor to define date
	 */
	public Date(String date) {
		String[] dateParts = date.split("/");
		this.day = dateParts[0];
		this.month = dateParts[1];
		this.year = dateParts[2];
	}

	public String getDate() {
		return String.format("%s/%s/%s", day, month, year);
	}

	private int dateToInt(){
		int day = Integer.parseInt(this.day);
		int month = Integer.parseInt(this.month);
		int year = Integer.parseInt(this.year);

		return day + (month * 100) + (year*10000);
	}

	public boolean isAfter(Date date) {
		String[] dateToCompare = date.getDate().split("/");

		int thisYear = Integer.parseInt(this.year);
		int thisMonth = Integer.parseInt(this.month);
		int thisDay = Integer.parseInt(this.day);

		int toCompareYear = Integer.parseInt(dateToCompare[2]);
		int toCompareMonth = Integer.parseInt(dateToCompare[1]);
		int toCompareDay = Integer.parseInt(dateToCompare[0]);


		if(toCompareDay == thisDay){
			if(toCompareMonth == thisMonth){
				if(toCompareYear == thisYear){
					return true;
				}
			}
		}


		if(toCompareYear > thisYear){
			return true;
		}else if(toCompareYear < thisYear){
			return false;
		}

		if(toCompareMonth > thisMonth){
			return true;
		}else if(toCompareMonth < thisMonth){
			return false;
		}

		if(toCompareDay > thisDay){
			return true;
		}else if(toCompareDay < thisDay){
			return false;
		}

		return false;
	}
}

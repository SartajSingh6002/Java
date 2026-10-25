package week3;

public class MyTime {
    private int hour;
    private int min;


    public MyTime (int hour, int min){
        if (hour<0 || hour>23 || min<0 || min>59){
            this.hour = 0;
            this.min = 0;
        }
        else{
            this.hour = hour;
            this.min = min;
        }



    }

    public String twelveClock(){
        String period;
        if (this.hour >=12){
            period = "pm";
        } else {
            period = "am";
        }



        int h12;
        if (this.hour == 0){
            h12 = 12;
        } else if (this.hour > 12) {
            h12 = this.hour -12;
        } else{
            h12 = this.hour;
        }

        String minText;
        if (this.min<10){
            minText = "0"+this.min;
        }else {
            minText = ""+this.min;
        }
        return h12 + ":" + minText +period;
    }

    public String  TwentyFourclock(){
        String period;
        if (this.hour >=12){
            period = "pm";
        } else {
            period = "am";
        }
        String hourText;
        if (this.hour<10){
            hourText = "0" + this.hour;
        } else{
            hourText =""+ this .hour;
        }

        String minText;
        if (this.min<10){
            minText = "0"+this.min;
        }else {
            minText = ""+this.min;
        }
        return hourText + ":" + minText + period;
    }
}

class Solution {
    public String intToRoman(int num) {
        String x="";
        while(num>0)
        {
            if(num>=1000)
            {
                num=num-1000;
                x+="M";
            }
            else if(num>=900)
            {
                num=num-900;
                x+="CM";
            }
            else if(num>=500)
            {
                num=num-500;
                x+="D";
            }
            else if(num>=400)
            {
                num=num-400;
                x+="CD";
            }
            else if(num>=100)
            {
                num=num-100;
                x+="C";
            }
            else if(num>=90)
            {
                num=num-90;
                x+="XC";
            }
            else if(num>=50)
            {
                num=num-50;
                x+="L";
            }
            else if(num>=40)
            {
                num=num-40;
                x+="XL";
            }
            else if(num>=10)
            {
                num=num-10;
                x+="X";
            }
            else if(num>=9)
            {
                num=num-9;
                x+="IX";
            }
            else if(num>=5)
            {
                num=num-5;
                x+="V";
            }
            else if(num>=4)
            {
                num=num-4;
                x+="IV";
            }
            else if(num>=1)
            {
                num=num-1;
                x+="I";
            }
        }
        return x;
    }
}
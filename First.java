class First{

    public static void main(String[] args){
        System.out.println("Hello Mr."+args[0]+". Your Email Id is "+args[1]+". This is your first java program.");
        
        System.out.println("Your Favriote food is: "+ args[2]);
        int a=Integer.parseInt(args[3]);
        int b=Integer.parseInt(args[4]);
        int sum=a+b;
        System.out.println("The sum of "+a+" and "+b+" is: "+sum);
        
    
    }
}
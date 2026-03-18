public class UC4 {
    public static void main(String[] args){
        StringBuilder nameBuilder = new StringBuilder();
        String name = "world";
        for(int i=0;i<args.length;i++){
            nameBuilder. append (args [i]);
            if(i<args.length-1){
                nameBuilder.append (", ");
            }
            name = nameBuilder.toString();
        }
        System.out.println("Hello, " + name + "!");
    }
}
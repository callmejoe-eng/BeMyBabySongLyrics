public class BeMyBabyLyrics {

    public record Word(String text, int delayMs, boolean newLine) {}

    public static void main(String[] args) {
        Word lyrics[]={
                    new Word("The", 400, false),
                    new Word("night", 400, false),
                    new Word("we", 600, false),
                    new Word("met", 500, false),
                    new Word("I", 400, false),
                    new Word("knew", 500, false),
                    new Word("I", 1200, true),
                    new Word("Needed", 400, false),
                    new Word("you", 400, false),
                    new Word("so", 2600, true),
                    new Word("and", 400, false),
                    new Word("if", 400, false),
                    new Word("I", 400, false),
                    new Word("had", 300, false),
                    new Word("the", 400, false),
                    new Word("chance", 400, false),
                    new Word("I'd", 900, true),
                    new Word("never", 500, false),
                    new Word("let", 400, false),
                    new Word("you", 500, false),
                    new Word("go", 2700,true),
                    new Word("so", 200, false),
                    new Word("won't", 400, false),
                    new Word("you", 400, false),    
                    new Word("say", 400, false),
                    new Word("you", 400, false),
                    new Word("love", 400, false),
                    new Word("me?", 1200, true),
                    new Word("I'll", 400, false),
                    new Word("make", 400, false),
                    new Word("you", 400, false),
                    new Word("so", 600, false),
                    new Word("proud", 400, false),
                    new Word("of", 400, false),
                    new Word("me", 1000, true),
                    new Word("we'll", 400, false),
                    new Word("make", 400, false),
                    new Word("'em", 400, false),
                    new Word("turn", 500, false),
                    new Word("their", 400, false),
                    new Word("heads", 1000, true),
                    new Word("every", 700, false),
                    new Word("place", 500, false),
                    new Word("we", 400, false),
                    new Word("go", 600, true),
                    new Word("so", 400, false),
                    new Word("won't", 400, false),
                    new Word("you", 400, false),
                    new Word("please", 400, true),
                    new Word("(be", 400, false),
                    new Word("my", 800, false),
                    new Word("be", 400, false),
                    new Word("my", 400, false),
                    new Word("baby)", 400, false),
                    new Word("be", 200, false),
                    new Word("my", 300, false),
                    new Word("little", 200, false),
                    new Word("baby", 400, true),
                    new Word("my", 600, false),
                    new Word("one", 900, false),
                    new Word("and", 400, false),
                    new Word("only", 500, false),
                    new Word("baby", 400, true),
                    new Word("say", 200, false),
                    new Word("you'll", 300, false),
                    new Word("be", 150, false),
                    new Word("my", 200, false),
                    new Word("darlin", 400, true),
                    new Word("(be", 400, false),
                    new Word("my", 400, false),
                    new Word("be", 400, false),
                    new Word("my", 400, false),
                    new Word("baby)", 400, false),
                    new Word("be", 300, false),
                    new Word("my", 300, false),
                    new Word("baby", 300, false),
                    new Word("now", 1900, true),
                    new Word("WHOA", 400, false),
                    new Word("OH", 300, false),
                    new Word("OH", 300, false),
                    new Word("Oh", 400, false),
        };
        try{
            Thread.sleep(2000);
        }
        catch(InterruptedException e){
            e.printStackTrace();
        }

        for(Word w : lyrics){
            System.out.print(w.text+" ");
            try{
            Thread.sleep(w.delayMs);
        }
        catch(InterruptedException e){
            e.printStackTrace();
        }
        if(w.newLine) System.out.println();
        }
        
    }
}

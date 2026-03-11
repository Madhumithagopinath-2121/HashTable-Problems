import java.util.*;

public class Problem4PlagiarismDetector {

    HashMap<String,Set<String>> index = new HashMap<>();

    public List<String> ngrams(String text,int n){

        String[] words=text.split(" ");
        List<String> list=new ArrayList<>();

        for(int i=0;i<=words.length-n;i++){

            String gram="";

            for(int j=0;j<n;j++){
                gram+=words[i+j]+" ";
            }

            list.add(gram.trim());
        }

        return list;
    }

    public void addDocument(String id,String text){

        for(String gram:ngrams(text,5)){

            index.putIfAbsent(gram,new HashSet<>());
            index.get(gram).add(id);
        }
    }

    public static void main(String[] args) {

        Problem4PlagiarismDetector p=new Problem4PlagiarismDetector();

        p.addDocument("doc1","this is a sample plagiarism detection example");
        p.addDocument("doc2","this is a sample plagiarism detection test");

        System.out.println("Documents indexed");
    }
}
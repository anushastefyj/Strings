import java.util.*;
public class Graph {
    private Map<String, List<String>>adjacencyList;
    public Graph(){
        adjacencyList = new HashMap<>();
    }
    public void addStringEdge(String v){
        adjacencyList.putIfAbsent(v, new ArrayList<>());
        for(String node:adjacencyList.keySet()){
            if(node!=v){
                addStringEdge(node, v);
            }
        }
    }
    public void addStringEdge(String u,String v){
        if(!adjacencyList.containsKey(u)) addStringEdge(u);
        if(!adjacencyList.containsKey(v)) addStringEdge(v);
        if(!adjacencyList.get(u).contains(v)) adjacencyList.get(u).add(v);
        if(!adjacencyList.get(v).contains(u)) adjacencyList.get(v).add(u);
    }
    public void printStringGraph(){
        for(String node:adjacencyList.keySet()){
            System.out.println(node+"->"+adjacencyList.get(node));
        }
    }
    public void main(String[] args){
        Graph g= new Graph();
        g.addStringEdge("ram charan");
        g.addStringEdge("NTR");
        g.addStringEdge("Mahesh babu");
        g.addStringEdge("Prabhas");
        /*g.addStringEdge("YAsh");
        g.addStringEdge("Allu Arjun");
        g.addStringEdge("Vijay");*/
        g.printStringGraph();
    }
}
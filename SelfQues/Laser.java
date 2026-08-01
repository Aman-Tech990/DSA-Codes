import java.util.*;

public class Laser
{
	public static void main (String[] args)
	{
        Scanner sc = new Scanner(System.in);
        
        String s = sc.nextLine();
        String[] arr = s.split(" ");
        
        Deque<String> stk = new ArrayDeque<>();
        Set<String> seen = new HashSet<>();
        
        for (String laser: arr) {
            
            if (!seen.contains(laser)) {
                seen.add(laser);
                stk.push(laser);
            } else {
                
                List<String> curr = new ArrayList<>();
                
                
                while (!stk.isEmpty() && !stk.peek().equals(laser)) {
                    curr.add(stk.pop());
                } 
                
                // if (!curr.isEmpty()) {
                //     curr.add(laser);
                // }
                
                curr.sort((a,b) -> Integer.compare(
                        Integer.parseInt(a.substring(1)),
                        Integer.parseInt(b.substring(1))
                    ));
                    
                for (String str: curr) {
                    System.out.print(str + " ");
                }
                    
                if (!stk.isEmpty()) {
                    stk.pop();
                }
            }
        }
        
	}
}

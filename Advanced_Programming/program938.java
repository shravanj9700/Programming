// Employye Attendance Analyzer

import java.util.*;

class program938
{
    public static void main(String A[])
    {
        int Arr[] = {101,102,103,101,104,102,101,105,105};

        HashMap <Integer, Integer> frequency = new HashMap <Integer, Integer>();    // Object of HashMap

        for(int id : Arr)   // for each loop
        {
            if(frequency.containsKey(id))
            {
                frequency.put(id,(frequency.get(id) + 1));
            }
            else
            {
                frequency.put(id,1);
            }            
        }

        for(int id : frequency.keySet())
        {
            System.out.println(id+"->"+frequency.get(id));
        }
    }
}
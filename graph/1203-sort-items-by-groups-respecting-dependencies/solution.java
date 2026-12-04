// 1203. Sort Items by Groups Respecting Dependencies
// https://leetcode.com/problems/sort-items-by-groups-respecting-dependencies/
// Hard | Java | Accepted 2026-12-03
// Runtime 24 ms | Memory 68.2 MB

class Solution {
    public int[] sortItems(int n, int m, int[] group, List<List<Integer>> beforeItems) {
        //Create a DAG of both the groups and the values
        //Run Kahn's on the values first to get the correct order for them
        //Then put the items into their respective groups in DAG order
        //Finally run Kahn's on the groups and copy the sorted items when you poll a group into the final array
        for(int i = 0; i<n; i++) //Make each item that isn't in a group their own group
        {   
            if(group[i]==-1)
            {
                group[i] = m++;
            }
        }
        ArrayList<Integer>[] dagGroups = new ArrayList[m]; //DAG for groups with count 
        int[] countGroups = new int[m];
        ArrayList<Integer>[] dagValues = new ArrayList[n]; //DAG for values with count
        int[] countValues = new int[n];
        for(int i = 0; i<m; i++)
        {
            dagGroups[i] = new ArrayList<>();
        }
        for(int i = 0; i<n; i++)
        {
            dagValues[i] = new ArrayList<>();
        }
        for(int i = 0; i<n; i++) //Create the DAG for the groups 
        {
            List<Integer> dep = beforeItems.get(i);
            if(!dep.isEmpty())
            {
                for(int j = 0; j<dep.size(); j++)
                {
                    dagGroups[group[dep.get(j)]].add(group[i]);
                    if(group[dep.get(j)]!=group[i])
                    {
                        countGroups[group[i]]++;
                    }
                }
            }
        }
        for(int i = 0; i<n; i++) //Create the DAG for the values
        {
            List<Integer> dep = beforeItems.get(i);
            countValues[i]+=dep.size();
            if(!dep.isEmpty())
            {
                for(int j = 0; j<dep.size(); j++)
                {
                    dagValues[dep.get(j)].add(i);
                }
            }
        }
        int count = 0; //Count how many items we processed off the queue to detect cycles
        ArrayList<Integer>[] groupItems = new ArrayList[m]; //Put all items in the same group together
        for(int i = 0; i<m; i++)
        {
            groupItems[i] = new ArrayList<>();
        }
        ArrayList<Integer> order = new ArrayList<>(); //Record the order we processed elements
        Queue<Integer> kahn = new ArrayDeque<>();
        for(int i = 0; i<n; i++)
        {
            if(countValues[i]==0) //Add all the initial items with 0 dependencies
            {
                kahn.add(i);
            }
        }
        while(!kahn.isEmpty())
        {
            int curr = kahn.poll(); //Poll the item
            count++; //Increment processed items count
            order.add(curr); //Add the item to the DAG order record
            ArrayList<Integer> neigh = dagValues[curr]; //Get all the items that depend on this item
            for(int i = 0; i<neigh.size(); i++)
            {
                countValues[neigh.get(i)]--; //Decrement their dependencies' count by 1
                if(countValues[neigh.get(i)]==0) //If we've fulfilled all the dependencies for this item, add it to the queue
                {
                    kahn.add(neigh.get(i));
                }
            }
        }
        if(count<n) //If we didn't process all n items, there's a cycle
        {
            return new int[0];
        }
        for(int i = 0; i<order.size(); i++) //Go through the DAG record and keep the items that are in the same group together
        {
            groupItems[group[order.get(i)]].add(order.get(i));
        }
        order = new ArrayList<>();
        count = 0;
        int[] sorted = new int[n];
        int ind = 0;
        for(int i = 0; i<m; i++) //Now do the same with the groups
        { 
            if(countGroups[i]==0)
            {
                kahn.add(i);
            }
        }
        while(!kahn.isEmpty())
        {
            int currGroup = kahn.poll(); //Poll the group
            count++; //Increment the groups processed count
            for(int i : groupItems[currGroup]) //Now, since we already sorted the items before grouping them, we can just get the list of items belonging to a group and put them into the sorted array
            {
                sorted[ind++] = i;
            }
            ArrayList<Integer> neigh = dagGroups[currGroup]; //Process the dependencies
            for(int i = 0; i<neigh.size(); i++)
            {
                countGroups[neigh.get(i)]--;
                if(countGroups[neigh.get(i)]==0) //If a group has all its dependencies fulfilled, add it to the queue
                {
                    kahn.add(neigh.get(i));
                }
            }
        }
        if(count<m) //Check if we processed all groups
        {
            return new int[0];
        }
        return sorted; //Return the sorted array
    }
}

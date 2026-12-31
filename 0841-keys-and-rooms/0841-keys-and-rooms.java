class Solution {
    public boolean canVisitAllRooms(List<List<Integer>> rooms) {

        HashSet<Integer> visited = new HashSet<>();

        dfs(0, rooms, visited);

        return visited.size() == rooms.size();
    }

    public void dfs(int room, List<List<Integer>> rooms, HashSet<Integer> visited) {

        visited.add(room);

        for (int key : rooms.get(room)) {

            if (!visited.contains(key)) {
                dfs(key, rooms, visited);
            }
        }
    }
}
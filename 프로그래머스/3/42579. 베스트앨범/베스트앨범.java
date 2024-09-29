import java.util.*;

class Solution {
    public int[] solution(String[] genres, int[] plays) {
        HashMap<String, Integer> genreTotalCount = new HashMap<>();
        HashMap<String, ArrayList<int[]>> genreSongInfo = new HashMap<>();
        for(int i = 0; i < plays.length; i++){
            String genre = genres[i];
            int count = plays[i];
            if(genreTotalCount.containsKey(genre)){
                genreTotalCount.put(genre, genreTotalCount.get(genre) + count);
            }else{
                genreTotalCount.put(genre, count);
            }
            if(genreSongInfo.containsKey(genre)){
                genreSongInfo.get(genre).add(new int[]{i, count});
            }else{
                ArrayList<int[]> song = new ArrayList<>();
                song.add(new int[]{i, count});
                genreSongInfo.put(genre, song);
            }
        }
        List<String> sortedGenres = new ArrayList<>(genreTotalCount.keySet());
        sortedGenres.sort((g1, g2) -> genreTotalCount.get(g2) - genreTotalCount.get(g1));
        
        List<Integer> bestAlbum = new ArrayList<>();
        
        for (String genre : sortedGenres) {
            ArrayList<int[]> songs = genreSongInfo.get(genre);
            
            songs.sort((s1, s2) -> {
                if (s2[1] != s1[1]) {
                    return s2[1] - s1[1]; 
                } else {
                    return s1[0] - s2[0]; 
                }
            });
            
            int count = 0;
            for (int[] song : songs) {
                bestAlbum.add(song[0]);
                count++;
                if (count == 2) break;
            }
        }
        
        return bestAlbum.stream().mapToInt(i -> i).toArray();
    }
}
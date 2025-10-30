public class DanceRoutine {
    private Boohbah[] boohbah;
    public DanceRoutine(Boohbah[] boohbah){
        this.boohbah = boohbah;
    }

    public String buildRoutine(){
        StringBuilder stringBuilder = new StringBuilder();
        for (Boohbah b : boohbah){
            stringBuilder.append(b.performMove()).append("\n");
        }
        return stringBuilder.toString();
    }

    public StringBuilder modifyRoutine(){
        StringBuilder routine = new StringBuilder();
        for (Boohbah b: boohbah){
            routine.append(b.performMove().replace("performs", "dances to")).append("\n");
        }
        return routine;
    }

   public String remixRoutine(){
       StringBuilder routineremix = new StringBuilder(buildRoutine());
       routineremix.insert(0,"---REMIX---\n");
       routineremix.delete(routineremix.length()-1,routineremix.length());
       routineremix.append("\n(Backwards Boohbah Shuffle! )");
       routineremix.reverse();
       return routineremix.toString();
    }
}

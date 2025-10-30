public class BoohbahDanceTest {

    public static void main(String[] args) {
        Boohbah God = new Boohbah("Zing Zing Zingbah", "Ascendance");
        Boohbah attentionTheif = new Boohbah("Humbbah", "Wiggle Wiggle");
        Boohbah peon = new Boohbah("Jumbah", "Twirl of Joy");

        Boohbah[] Boohbahs = {God, attentionTheif, peon};
        DanceRoutine danceRoutine = new DanceRoutine(Boohbahs);
        System.out.println("Original Routine: ");
        System.out.println(danceRoutine.buildRoutine());
        System.out.println("Modified Routine: ");
        System.out.println(danceRoutine.modifyRoutine());
        System.out.println("Remixed Routine: ");
        System.out.println(danceRoutine.remixRoutine());
    }

}

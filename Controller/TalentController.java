package Controller;

import java.util.List;
import Model.Contestant;

public class TalentController {

    private List<Contestant> contestants;

    public TalentController(List<Contestant> contestants) {
        this.contestants = contestants;
    }

    public List<Contestant> getContestants() {
        return contestants;
    }
}
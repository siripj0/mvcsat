import java.util.ArrayList;
import java.util.List;

import Model.Contestant;
import Controller.TalentController;
import view.TalentView;

public class Main {

    public static void main(String[] args) {

        List<Contestant> contestants = new ArrayList<>();


        contestants.add (
            new Contestant("P01", "Nono Loyal", "ร้องเพลงและกีตาร์", "PENDING"));

        contestants.add(new Contestant( "P02", "Bug Number Five", "มายากล", "PENDING"));

        contestants.add(new Contestant( "P03", "Segmentation Fault", "เต้น", "PENDING"));

        contestants.add(new Contestant("P04", "Null Pointer", "ตลกเดี่ยว", "PENDING"));
        contestants.add(new Contestant("P05", "Git Push Force", "วงดนตรี", "PENDING"));
        contestants.add(new Contestant("P06", "CSS Center Div", "ความสามารถพิเศษ", "PENDING"));

        TalentController controller =
                new TalentController(contestants);

        TalentView view =
                new TalentView(controller);

        view.page();
    }
}


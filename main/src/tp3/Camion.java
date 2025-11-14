package tp3;

import java.io.Serial;

public class Camion extends AutoMobile {

    @Serial
    private static final long serialVersionUID = 1L;

    int benneSize;

    public int getBenneSize() {
        return benneSize;
    }

    public void setBenneSize(int benneSize) {
        this.benneSize = benneSize;
    }

}

package BTVN.Bai4;

import java.util.ArrayList;
import java.util.List;

interface Observer {
    void update(int temperature);
}

interface Subject {
    void attach(Observer o);
    void detach(Observer o);
    void notifyObservers();
}
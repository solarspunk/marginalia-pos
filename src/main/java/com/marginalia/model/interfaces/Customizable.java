package com.marginalia.model.interfaces;
import com.marginalia.model.Addon;
import java.util.List;

public interface Customizable {
    void addAddon(Addon addon);
    void removeAddon(Addon addon);
    List<Addon> getAddons();
}

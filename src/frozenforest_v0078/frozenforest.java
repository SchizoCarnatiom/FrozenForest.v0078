package frozenforest_v0078;

import mindustry.mod.Mod;
import frozenforest_v0078.content.FFItems;

public class frozenforest extends Mod {
    @Override
    public void loadContent() {
        // 在这里加载你的物品
        FFItems.load();
    }
}
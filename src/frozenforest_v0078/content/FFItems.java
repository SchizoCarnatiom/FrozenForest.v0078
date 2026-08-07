package frozenforest_v0078.content;

import arc.graphics.Color;
import mindustry.content.Items;
import mindustry.type.Item;

public class FFItems {
    //Modded Item
    public static Item blueGlowingWood, clay, hematite, ice, ironIngot, rawIron,redSoil, siderite;
    public static void load() {
        new Item("blueGlowingWood",Color.valueOf("#b0BEEC")){{
            flammability = 0.45f;
        }};
        new Item("clay",Color.valueOf("#9d7f7f")){{
        }};
        new Item("hematite",Color.valueOf("#be5d5a")){{
        }};
        new Item("ice",Color.valueOf("#b2c5fb")){{
        }};
        new Item("ironIngot",Color.valueOf("#e1e1e1")){{
        }};
        new Item("rawIron",Color.valueOf("#f0cab0")){{
        }};
        new Item("redSoil",Color.valueOf("#feb380")){{
        }};
        new Item("siderite",Color.valueOf("#88899a")){{
        }};
    }
}
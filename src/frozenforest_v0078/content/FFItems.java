package frozenforest_v0078.content;

import minedusty.graphics.*;
import arc.graphics.Color;
import mindustry.type.Item;

public class FFItems {
    //Modded Item
    public static Item blueGlowingWood, clay, hematite, ice, ironIngot, rawIron,redSoil, siderite;
    public static void load() {
        new Item("blueGlowingWood",Color."#b0BEEC"){{
            flammability = 0.45f;
        }};
        new Item("clay",Color."#9d7f7f"){{
        }};
        new Item("hematite",Color."#be5d5a"){{
        }};
        new Item("ice",Color."#b2c5fb"){{
        }};
        new Item("ironIngot",Color."#e1e1e1"){{
        }};
        new Item("rawIron",Color."#f0cab0"){{
        }};
        new Item("redSoil",Color."#feb380"){{
        }};
        new Item("siderite",Color."#88899a"){{
        }};
    }
}
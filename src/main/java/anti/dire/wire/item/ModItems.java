package anti.dire.wire.item;

import anti.dire.wire.AntiDireWireMod;
import anti.dire.wire.item.custom.ChiselItem;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.Item;
import net.minecraftforge.eventbus.api.bus.BusGroup;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModItems {
    public static final DeferredRegister<Item> ITEMS = DeferredRegister.create(ForgeRegistries.ITEMS, AntiDireWireMod.MODID);

    public static final RegistryObject<Item> ALEXANDRITE = ITEMS.register("alexandrite",
            () -> new Item(new Item.Properties().setId(ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(AntiDireWireMod.MODID, "alexandrite"))))
            );

    public static final RegistryObject<Item> RAW_ALEXANDRITE = ITEMS.register("raw_alexandrite",
            () -> new Item(new Item.Properties().setId(ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(AntiDireWireMod.MODID, "raw_alexandrite"))))
    );

    public static final RegistryObject<Item> CHISEL = ITEMS.register("chisel",
            () -> new ChiselItem(new Item.Properties().durability(32).setId(ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(AntiDireWireMod.MODID, "chisel"))))
    );

    public static void register(BusGroup busGroup){
        ITEMS.register(busGroup);
    }
}

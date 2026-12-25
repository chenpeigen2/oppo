package com.coui.appcompat.poplist;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
final class MenuRotationHelper$PhysicalHAlign {
    public static final /* synthetic */ MenuRotationHelper$PhysicalHAlign[] $VALUES;
    public static final MenuRotationHelper$PhysicalHAlign CENTER;
    public static final MenuRotationHelper$PhysicalHAlign LEFT;
    public static final MenuRotationHelper$PhysicalHAlign RIGHT;

    static {
        MenuRotationHelper$PhysicalHAlign menuRotationHelper$PhysicalHAlign = new MenuRotationHelper$PhysicalHAlign("LEFT", 0);
        LEFT = menuRotationHelper$PhysicalHAlign;
        MenuRotationHelper$PhysicalHAlign menuRotationHelper$PhysicalHAlign2 = new MenuRotationHelper$PhysicalHAlign("CENTER", 1);
        CENTER = menuRotationHelper$PhysicalHAlign2;
        MenuRotationHelper$PhysicalHAlign menuRotationHelper$PhysicalHAlign3 = new MenuRotationHelper$PhysicalHAlign("RIGHT", 2);
        RIGHT = menuRotationHelper$PhysicalHAlign3;
        $VALUES = new MenuRotationHelper$PhysicalHAlign[]{menuRotationHelper$PhysicalHAlign, menuRotationHelper$PhysicalHAlign2, menuRotationHelper$PhysicalHAlign3};
    }

    public static MenuRotationHelper$PhysicalHAlign valueOf(String str) {
        return (MenuRotationHelper$PhysicalHAlign) Enum.valueOf(MenuRotationHelper$PhysicalHAlign.class, str);
    }

    public static MenuRotationHelper$PhysicalHAlign[] values() {
        return (MenuRotationHelper$PhysicalHAlign[]) $VALUES.clone();
    }
}

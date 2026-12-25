package androidx.compose.ui.platform.actionmodecallback;

import android.R;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class MenuItemOption {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ MenuItemOption[] $VALUES;
    public static final MenuItemOption Autofill;
    public static final MenuItemOption Copy;
    public static final MenuItemOption Cut;
    public static final MenuItemOption Paste;
    public static final MenuItemOption SelectAll;
    private final int id;
    private final int order;

    static {
        MenuItemOption menuItemOption = new MenuItemOption("Copy", 0, R.id.copy, 0);
        Copy = menuItemOption;
        MenuItemOption menuItemOption2 = new MenuItemOption("Paste", 1, R.id.paste, 1);
        Paste = menuItemOption2;
        MenuItemOption menuItemOption3 = new MenuItemOption("Cut", 2, R.id.cut, 2);
        Cut = menuItemOption3;
        MenuItemOption menuItemOption4 = new MenuItemOption("SelectAll", 3, R.id.selectAll, 3);
        SelectAll = menuItemOption4;
        MenuItemOption menuItemOption5 = new MenuItemOption("Autofill", 4, R.id.autofill, 4);
        Autofill = menuItemOption5;
        MenuItemOption[] menuItemOptionArr = {menuItemOption, menuItemOption2, menuItemOption3, menuItemOption4, menuItemOption5};
        $VALUES = menuItemOptionArr;
        $ENTRIES = EnumEntriesKt.enumEntries(menuItemOptionArr);
    }

    public MenuItemOption(String str, int i, int i2, int i3) {
        this.id = i2;
        this.order = i3;
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static MenuItemOption valueOf(String str) {
        return (MenuItemOption) Enum.valueOf(MenuItemOption.class, str);
    }

    public static MenuItemOption[] values() {
        return (MenuItemOption[]) $VALUES.clone();
    }

    public final int getId() {
        return this.id;
    }

    public final int getOrder() {
        return this.order;
    }

    public final int getTitleResource() {
        int iOrdinal = ordinal();
        if (iOrdinal == 0) {
            return R.string.copy;
        }
        if (iOrdinal == 1) {
            return R.string.paste;
        }
        if (iOrdinal == 2) {
            return R.string.cut;
        }
        if (iOrdinal == 3) {
            return R.string.selectAll;
        }
        if (iOrdinal == 4) {
            return R.string.autofill;
        }
        LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
        return 0;
    }
}

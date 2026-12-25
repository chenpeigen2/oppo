package com.oplus.systemui.qs.base.res.model;

import com.android.systemui.R;
import com.android.systemui.statusbar.pipeline.wifi.shared.model.WifiNetworkModelKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public abstract class TileViewFlag {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ TileViewFlag[] $VALUES;
    public static final TileViewFlag Active;
    public static final TileViewFlag Deform;
    public static final TileViewFlag Dragged;
    public static final TileViewFlag Inactive;
    public static final TileViewFlag Inoperable;
    public static final TileViewFlag Toggleable;
    public static final TileViewFlag Unavailable;
    private final int attr;
    private final int[] flag;
    private final int[] reverse;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    final class Active extends TileViewFlag {
        @Override // java.lang.Enum
        public String toString() {
            return WifiNetworkModelKt.TYPE_ACTIVE;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    final class Deform extends TileViewFlag {
        @Override // java.lang.Enum
        public String toString() {
            return "Deform";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    final class Dragged extends TileViewFlag {
        @Override // java.lang.Enum
        public String toString() {
            return "Dragged";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    final class Inactive extends TileViewFlag {
        @Override // java.lang.Enum
        public String toString() {
            return WifiNetworkModelKt.TYPE_INACTIVE;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    final class Inoperable extends TileViewFlag {
        @Override // java.lang.Enum
        public String toString() {
            return "Inoperable";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    final class Toggleable extends TileViewFlag {
        @Override // java.lang.Enum
        public String toString() {
            return "Toggleable";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    final class Unavailable extends TileViewFlag {
        @Override // java.lang.Enum
        public String toString() {
            return WifiNetworkModelKt.TYPE_UNAVAILABLE;
        }
    }

    static {
        Active active = new Active(WifiNetworkModelKt.TYPE_ACTIVE, 0, R.attr.state_active);
        Active = active;
        Deform deform = new Deform("Deform", 1, R.attr.state_deform);
        Deform = deform;
        Inactive inactive = new Inactive(WifiNetworkModelKt.TYPE_INACTIVE, 2, R.attr.state_inactive);
        Inactive = inactive;
        Inoperable inoperable = new Inoperable("Inoperable", 3, R.attr.state_inoperable);
        Inoperable = inoperable;
        Unavailable unavailable = new Unavailable(WifiNetworkModelKt.TYPE_UNAVAILABLE, 4, R.attr.state_unavailable);
        Unavailable = unavailable;
        Dragged dragged = new Dragged("Dragged", 5, R.attr.state_dragged);
        Dragged = dragged;
        Toggleable toggleable = new Toggleable("Toggleable", 6, R.attr.state_toggleable);
        Toggleable = toggleable;
        TileViewFlag[] tileViewFlagArr = {active, deform, inactive, inoperable, unavailable, dragged, toggleable};
        $VALUES = tileViewFlagArr;
        $ENTRIES = EnumEntriesKt.enumEntries(tileViewFlagArr);
    }

    public TileViewFlag(String str, int i, int i2) {
        this.attr = i2;
        this.flag = new int[]{i2};
        this.reverse = new int[]{-i2};
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static TileViewFlag valueOf(String str) {
        return (TileViewFlag) Enum.valueOf(TileViewFlag.class, str);
    }

    public static TileViewFlag[] values() {
        return (TileViewFlag[]) $VALUES.clone();
    }

    public final int getAttr() {
        return this.attr;
    }

    public final int[] getFlag() {
        return this.flag;
    }

    public final int[] getReverse() {
        return this.reverse;
    }
}

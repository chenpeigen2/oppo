package com.oplus.pantanal.seedling.bean;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class CancelPanelActionConfigEnum {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ CancelPanelActionConfigEnum[] $VALUES;
    public static final Companion Companion;
    private final int action;
    private final String desc;
    public static final CancelPanelActionConfigEnum Unknown = new CancelPanelActionConfigEnum("Unknown", 0, -1, "无效的面板事件目的配置");
    public static final CancelPanelActionConfigEnum Retract = new CancelPanelActionConfigEnum("Retract", 1, 1, "收起面板为胶囊");
    public static final CancelPanelActionConfigEnum Disappear = new CancelPanelActionConfigEnum("Disappear", 2, 2, "让面板消失");
    public static final CancelPanelActionConfigEnum NoAction = new CancelPanelActionConfigEnum("NoAction", 3, 3, "不做任何响应");

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final CancelPanelActionConfigEnum create(int i) {
            CancelPanelActionConfigEnum cancelPanelActionConfigEnum = CancelPanelActionConfigEnum.Retract;
            if (i == cancelPanelActionConfigEnum.getAction()) {
                return cancelPanelActionConfigEnum;
            }
            CancelPanelActionConfigEnum cancelPanelActionConfigEnum2 = CancelPanelActionConfigEnum.Disappear;
            if (i == cancelPanelActionConfigEnum2.getAction()) {
                return cancelPanelActionConfigEnum2;
            }
            CancelPanelActionConfigEnum cancelPanelActionConfigEnum3 = CancelPanelActionConfigEnum.NoAction;
            return i == cancelPanelActionConfigEnum3.getAction() ? cancelPanelActionConfigEnum3 : CancelPanelActionConfigEnum.Unknown;
        }
    }

    private static final /* synthetic */ CancelPanelActionConfigEnum[] $values() {
        return new CancelPanelActionConfigEnum[]{Unknown, Retract, Disappear, NoAction};
    }

    static {
        CancelPanelActionConfigEnum[] cancelPanelActionConfigEnumArr$values = $values();
        $VALUES = cancelPanelActionConfigEnumArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(cancelPanelActionConfigEnumArr$values);
        Companion = new Companion();
    }

    private CancelPanelActionConfigEnum(String str, int i, int i2, String str2) {
        this.action = i2;
        this.desc = str2;
    }

    public static final CancelPanelActionConfigEnum create(int i) {
        return Companion.create(i);
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static CancelPanelActionConfigEnum valueOf(String str) {
        return (CancelPanelActionConfigEnum) Enum.valueOf(CancelPanelActionConfigEnum.class, str);
    }

    public static CancelPanelActionConfigEnum[] values() {
        return (CancelPanelActionConfigEnum[]) $VALUES.clone();
    }

    public final int getAction() {
        return this.action;
    }

    public final String getDesc() {
        return this.desc;
    }
}

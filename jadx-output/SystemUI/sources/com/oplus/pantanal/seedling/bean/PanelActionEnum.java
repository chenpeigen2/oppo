package com.oplus.pantanal.seedling.bean;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class PanelActionEnum {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ PanelActionEnum[] $VALUES;
    public static final Companion Companion;
    private final int action;
    private final String desc;
    public static final PanelActionEnum Unknown = new PanelActionEnum("Unknown", 0, -100, "无效的面板事件");
    public static final PanelActionEnum PANEL_SLIDE = new PanelActionEnum("PANEL_SLIDE", 1, 100, "流体云面板内滑动事件");
    public static final PanelActionEnum OUTSIDE_CLICK = new PanelActionEnum("OUTSIDE_CLICK", 2, 101, "流体云面板外点击空白区域事件");

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final PanelActionEnum create(int i) {
            PanelActionEnum panelActionEnum = PanelActionEnum.PANEL_SLIDE;
            if (i == panelActionEnum.getAction()) {
                return panelActionEnum;
            }
            PanelActionEnum panelActionEnum2 = PanelActionEnum.OUTSIDE_CLICK;
            return i == panelActionEnum2.getAction() ? panelActionEnum2 : PanelActionEnum.Unknown;
        }
    }

    private static final /* synthetic */ PanelActionEnum[] $values() {
        return new PanelActionEnum[]{Unknown, PANEL_SLIDE, OUTSIDE_CLICK};
    }

    static {
        PanelActionEnum[] panelActionEnumArr$values = $values();
        $VALUES = panelActionEnumArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(panelActionEnumArr$values);
        Companion = new Companion();
    }

    private PanelActionEnum(String str, int i, int i2, String str2) {
        this.action = i2;
        this.desc = str2;
    }

    public static final PanelActionEnum create(int i) {
        return Companion.create(i);
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static PanelActionEnum valueOf(String str) {
        return (PanelActionEnum) Enum.valueOf(PanelActionEnum.class, str);
    }

    public static PanelActionEnum[] values() {
        return (PanelActionEnum[]) $VALUES.clone();
    }

    public final int getAction() {
        return this.action;
    }

    public final String getDesc() {
        return this.desc;
    }
}

package com.oplus.deviceplugin.sdk.entity;

import androidx.annotation.Keep;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
@Keep
/* loaded from: classes4.dex */
public final class PanelStyle {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ PanelStyle[] $VALUES;
    public static final Companion Companion;
    public static final PanelStyle FLAT = new PanelStyle("FLAT", 0);
    public static final PanelStyle GENERIC = new PanelStyle("GENERIC", 1);

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final boolean isGenericStyle(PanelStyle panelStyle) {
            return panelStyle == PanelStyle.GENERIC;
        }
    }

    private static final /* synthetic */ PanelStyle[] $values() {
        return new PanelStyle[]{FLAT, GENERIC};
    }

    static {
        PanelStyle[] panelStyleArr$values = $values();
        $VALUES = panelStyleArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(panelStyleArr$values);
        Companion = new Companion();
    }

    private PanelStyle(String str, int i) {
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static PanelStyle valueOf(String str) {
        return (PanelStyle) Enum.valueOf(PanelStyle.class, str);
    }

    public static PanelStyle[] values() {
        return (PanelStyle[]) $VALUES.clone();
    }
}

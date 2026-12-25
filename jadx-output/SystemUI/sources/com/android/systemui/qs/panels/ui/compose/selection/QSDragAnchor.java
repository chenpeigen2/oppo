package com.android.systemui.qs.panels.ui.compose.selection;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class QSDragAnchor {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ QSDragAnchor[] $VALUES;
    public static final QSDragAnchor Icon;
    public static final QSDragAnchor Large;

    static {
        QSDragAnchor qSDragAnchor = new QSDragAnchor("Icon", 0);
        Icon = qSDragAnchor;
        QSDragAnchor qSDragAnchor2 = new QSDragAnchor("Large", 1);
        Large = qSDragAnchor2;
        QSDragAnchor[] qSDragAnchorArr = {qSDragAnchor, qSDragAnchor2};
        $VALUES = qSDragAnchorArr;
        $ENTRIES = EnumEntriesKt.enumEntries(qSDragAnchorArr);
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static QSDragAnchor valueOf(String str) {
        return (QSDragAnchor) Enum.valueOf(QSDragAnchor.class, str);
    }

    public static QSDragAnchor[] values() {
        return (QSDragAnchor[]) $VALUES.clone();
    }
}

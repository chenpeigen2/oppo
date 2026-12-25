package com.android.systemui.statusbar.notification.promoted;

import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.SolidColor;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
final class AodPromotedNotificationColor {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ AodPromotedNotificationColor[] $VALUES;
    public static final AodPromotedNotificationColor PrimaryText;
    public static final AodPromotedNotificationColor SecondaryText;
    private final SolidColor brush;
    private final int colorInt;

    static {
        AodPromotedNotificationColor aodPromotedNotificationColor = new AodPromotedNotificationColor("Background", 0, -16777216);
        AodPromotedNotificationColor aodPromotedNotificationColor2 = new AodPromotedNotificationColor("PrimaryText", 1, -1);
        PrimaryText = aodPromotedNotificationColor2;
        AodPromotedNotificationColor aodPromotedNotificationColor3 = new AodPromotedNotificationColor("SecondaryText", 2, -1);
        SecondaryText = aodPromotedNotificationColor3;
        AodPromotedNotificationColor[] aodPromotedNotificationColorArr = {aodPromotedNotificationColor, aodPromotedNotificationColor2, aodPromotedNotificationColor3};
        $VALUES = aodPromotedNotificationColorArr;
        $ENTRIES = EnumEntriesKt.enumEntries(aodPromotedNotificationColorArr);
    }

    public AodPromotedNotificationColor(String str, int i, int i2) {
        this.colorInt = i2;
        this.brush = new SolidColor(ColorKt.Color(i2));
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static AodPromotedNotificationColor valueOf(String str) {
        return (AodPromotedNotificationColor) Enum.valueOf(AodPromotedNotificationColor.class, str);
    }

    public static AodPromotedNotificationColor[] values() {
        return (AodPromotedNotificationColor[]) $VALUES.clone();
    }

    public final SolidColor getBrush() {
        return this.brush;
    }

    public final int getColorInt() {
        return this.colorInt;
    }
}

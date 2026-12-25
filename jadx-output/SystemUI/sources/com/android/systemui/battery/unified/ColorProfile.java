package com.android.systemui.battery.unified;

import com.android.systemui.statusbar.pipeline.wifi.shared.model.WifiNetworkModelKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ColorProfile {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ColorProfile[] $VALUES;
    public static final ColorProfile Active;
    public static final ColorProfile Error;
    public static final ColorProfile None;
    public static final ColorProfile Warning;

    static {
        ColorProfile colorProfile = new ColorProfile("None", 0);
        None = colorProfile;
        ColorProfile colorProfile2 = new ColorProfile(WifiNetworkModelKt.TYPE_ACTIVE, 1);
        Active = colorProfile2;
        ColorProfile colorProfile3 = new ColorProfile("Warning", 2);
        Warning = colorProfile3;
        ColorProfile colorProfile4 = new ColorProfile("Error", 3);
        Error = colorProfile4;
        ColorProfile[] colorProfileArr = {colorProfile, colorProfile2, colorProfile3, colorProfile4};
        $VALUES = colorProfileArr;
        $ENTRIES = EnumEntriesKt.enumEntries(colorProfileArr);
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static ColorProfile valueOf(String str) {
        return (ColorProfile) Enum.valueOf(ColorProfile.class, str);
    }

    public static ColorProfile[] values() {
        return (ColorProfile[]) $VALUES.clone();
    }
}

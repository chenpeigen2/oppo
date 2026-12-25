package com.oplus.systemui.notification.row.menupanel.session;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OverlayMenuTrack {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ OverlayMenuTrack[] $VALUES;
    public static final OverlayMenuTrack CUSTOM;
    public static final OverlayMenuTrack NOTIFICATION;

    static {
        OverlayMenuTrack overlayMenuTrack = new OverlayMenuTrack("NOTIFICATION", 0);
        NOTIFICATION = overlayMenuTrack;
        OverlayMenuTrack overlayMenuTrack2 = new OverlayMenuTrack("CUSTOM", 1);
        CUSTOM = overlayMenuTrack2;
        OverlayMenuTrack[] overlayMenuTrackArr = {overlayMenuTrack, overlayMenuTrack2};
        $VALUES = overlayMenuTrackArr;
        $ENTRIES = EnumEntriesKt.enumEntries(overlayMenuTrackArr);
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static OverlayMenuTrack valueOf(String str) {
        return (OverlayMenuTrack) Enum.valueOf(OverlayMenuTrack.class, str);
    }

    public static OverlayMenuTrack[] values() {
        return (OverlayMenuTrack[]) $VALUES.clone();
    }
}

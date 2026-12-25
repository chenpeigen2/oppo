package com.oplus.systemui.notification.row.menupanel.session;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OverlayMenuHost {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ OverlayMenuHost[] $VALUES;
    public static final Companion Companion;
    public static final OverlayMenuHost LOCKSCREEN;
    public static final OverlayMenuHost UNLOCKED;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final OverlayMenuHost fromKeyguardShowing(boolean z) {
            return z ? OverlayMenuHost.LOCKSCREEN : OverlayMenuHost.UNLOCKED;
        }
    }

    static {
        OverlayMenuHost overlayMenuHost = new OverlayMenuHost("LOCKSCREEN", 0);
        LOCKSCREEN = overlayMenuHost;
        OverlayMenuHost overlayMenuHost2 = new OverlayMenuHost("UNLOCKED", 1);
        UNLOCKED = overlayMenuHost2;
        OverlayMenuHost[] overlayMenuHostArr = {overlayMenuHost, overlayMenuHost2};
        $VALUES = overlayMenuHostArr;
        $ENTRIES = EnumEntriesKt.enumEntries(overlayMenuHostArr);
        Companion = new Companion();
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static OverlayMenuHost valueOf(String str) {
        return (OverlayMenuHost) Enum.valueOf(OverlayMenuHost.class, str);
    }

    public static OverlayMenuHost[] values() {
        return (OverlayMenuHost[]) $VALUES.clone();
    }
}

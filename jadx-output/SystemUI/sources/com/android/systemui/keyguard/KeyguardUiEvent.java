package com.android.systemui.keyguard;

import com.android.internal.logging.UiEventLogger;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class KeyguardUiEvent implements UiEventLogger.UiEventEnum {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ KeyguardUiEvent[] $VALUES;
    private final int mId;

    static {
        KeyguardUiEvent[] keyguardUiEventArr = {new KeyguardUiEvent("LOCKSCREEN_OPEN_SECURE", 0, 405), new KeyguardUiEvent("LOCKSCREEN_OPEN_INSECURE", 1, 406), new KeyguardUiEvent("LOCKSCREEN_CLOSE_SECURE", 2, 407), new KeyguardUiEvent("LOCKSCREEN_CLOSE_INSECURE", 3, 408), new KeyguardUiEvent("BOUNCER_OPEN_SECURE", 4, 409), new KeyguardUiEvent("BOUNCER_OPEN_INSECURE", 5, 410), new KeyguardUiEvent("BOUNCER_CLOSE_SECURE", 6, 411), new KeyguardUiEvent("BOUNCER_CLOSE_INSECURE", 7, 412)};
        $VALUES = keyguardUiEventArr;
        $ENTRIES = EnumEntriesKt.enumEntries(keyguardUiEventArr);
    }

    public KeyguardUiEvent(String str, int i, int i2) {
        this.mId = i2;
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static KeyguardUiEvent valueOf(String str) {
        return (KeyguardUiEvent) Enum.valueOf(KeyguardUiEvent.class, str);
    }

    public static KeyguardUiEvent[] values() {
        return (KeyguardUiEvent[]) $VALUES.clone();
    }

    public int getId() {
        return this.mId;
    }
}

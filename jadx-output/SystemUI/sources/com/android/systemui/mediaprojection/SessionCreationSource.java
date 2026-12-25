package com.android.systemui.mediaprojection;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class SessionCreationSource {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ SessionCreationSource[] $VALUES;
    public static final SessionCreationSource APP;
    public static final SessionCreationSource CAST;
    public static final SessionCreationSource SYSTEM_UI_SCREEN_RECORDER;

    static {
        SessionCreationSource sessionCreationSource = new SessionCreationSource("APP", 0);
        APP = sessionCreationSource;
        SessionCreationSource sessionCreationSource2 = new SessionCreationSource("CAST", 1);
        CAST = sessionCreationSource2;
        SessionCreationSource sessionCreationSource3 = new SessionCreationSource("SYSTEM_UI_SCREEN_RECORDER", 2);
        SYSTEM_UI_SCREEN_RECORDER = sessionCreationSource3;
        SessionCreationSource[] sessionCreationSourceArr = {sessionCreationSource, sessionCreationSource2, sessionCreationSource3, new SessionCreationSource("UNKNOWN", 3)};
        $VALUES = sessionCreationSourceArr;
        $ENTRIES = EnumEntriesKt.enumEntries(sessionCreationSourceArr);
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static SessionCreationSource valueOf(String str) {
        return (SessionCreationSource) Enum.valueOf(SessionCreationSource.class, str);
    }

    public static SessionCreationSource[] values() {
        return (SessionCreationSource[]) $VALUES.clone();
    }
}

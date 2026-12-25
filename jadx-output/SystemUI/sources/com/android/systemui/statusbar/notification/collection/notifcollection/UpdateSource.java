package com.android.systemui.statusbar.notification.collection.notifcollection;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class UpdateSource {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ UpdateSource[] $VALUES;
    public static final UpdateSource App;
    public static final UpdateSource SystemServer;
    public static final UpdateSource SystemUi;

    static {
        UpdateSource updateSource = new UpdateSource("App", 0);
        App = updateSource;
        UpdateSource updateSource2 = new UpdateSource("SystemServer", 1);
        SystemServer = updateSource2;
        UpdateSource updateSource3 = new UpdateSource("SystemUi", 2);
        SystemUi = updateSource3;
        UpdateSource[] updateSourceArr = {updateSource, updateSource2, updateSource3};
        $VALUES = updateSourceArr;
        $ENTRIES = EnumEntriesKt.enumEntries(updateSourceArr);
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static UpdateSource valueOf(String str) {
        return (UpdateSource) Enum.valueOf(UpdateSource.class, str);
    }

    public static UpdateSource[] values() {
        return (UpdateSource[]) $VALUES.clone();
    }
}

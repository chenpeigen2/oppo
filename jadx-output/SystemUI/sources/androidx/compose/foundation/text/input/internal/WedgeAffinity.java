package androidx.compose.foundation.text.input.internal;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class WedgeAffinity {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ WedgeAffinity[] $VALUES;
    public static final WedgeAffinity End;
    public static final WedgeAffinity Start;

    static {
        WedgeAffinity wedgeAffinity = new WedgeAffinity("Start", 0);
        Start = wedgeAffinity;
        WedgeAffinity wedgeAffinity2 = new WedgeAffinity("End", 1);
        End = wedgeAffinity2;
        WedgeAffinity[] wedgeAffinityArr = {wedgeAffinity, wedgeAffinity2};
        $VALUES = wedgeAffinityArr;
        $ENTRIES = EnumEntriesKt.enumEntries(wedgeAffinityArr);
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static WedgeAffinity valueOf(String str) {
        return (WedgeAffinity) Enum.valueOf(WedgeAffinity.class, str);
    }

    public static WedgeAffinity[] values() {
        return (WedgeAffinity[]) $VALUES.clone();
    }
}

package com.android.systemui.shared.plugins;

import android.os.Build;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class BuildVariant {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ BuildVariant[] $VALUES;
    private static final BuildVariant CURRENT;
    public static final Companion Companion;
    public static final BuildVariant Eng;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final BuildVariant getCURRENT() {
            return BuildVariant.CURRENT;
        }
    }

    static {
        BuildVariant buildVariant = new BuildVariant("Eng", 0);
        Eng = buildVariant;
        BuildVariant buildVariant2 = new BuildVariant("UserDebug", 1);
        BuildVariant buildVariant3 = new BuildVariant("User", 2);
        BuildVariant[] buildVariantArr = {buildVariant, buildVariant2, buildVariant3};
        $VALUES = buildVariantArr;
        $ENTRIES = EnumEntriesKt.enumEntries(buildVariantArr);
        Companion = new Companion();
        CURRENT = Build.IS_ENG ? buildVariant : Build.IS_USERDEBUG ? buildVariant2 : buildVariant3;
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static BuildVariant valueOf(String str) {
        return (BuildVariant) Enum.valueOf(BuildVariant.class, str);
    }

    public static BuildVariant[] values() {
        return (BuildVariant[]) $VALUES.clone();
    }
}

package com.android.app.displaylib;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class ExternalDisplayConnectionType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ExternalDisplayConnectionType[] $VALUES;
    public static final ExternalDisplayConnectionType DESKTOP;
    public static final ExternalDisplayConnectionType MIRROR;
    public static final ExternalDisplayConnectionType NOT_SPECIFIED;
    private final int preference;

    static {
        ExternalDisplayConnectionType externalDisplayConnectionType = new ExternalDisplayConnectionType("NOT_SPECIFIED", 0, 0);
        NOT_SPECIFIED = externalDisplayConnectionType;
        ExternalDisplayConnectionType externalDisplayConnectionType2 = new ExternalDisplayConnectionType("DESKTOP", 1, 1);
        DESKTOP = externalDisplayConnectionType2;
        ExternalDisplayConnectionType externalDisplayConnectionType3 = new ExternalDisplayConnectionType("MIRROR", 2, 2);
        MIRROR = externalDisplayConnectionType3;
        ExternalDisplayConnectionType[] externalDisplayConnectionTypeArr = {externalDisplayConnectionType, externalDisplayConnectionType2, externalDisplayConnectionType3};
        $VALUES = externalDisplayConnectionTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(externalDisplayConnectionTypeArr);
    }

    public ExternalDisplayConnectionType(String str, int i, int i2) {
        this.preference = i2;
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static ExternalDisplayConnectionType valueOf(String str) {
        return (ExternalDisplayConnectionType) Enum.valueOf(ExternalDisplayConnectionType.class, str);
    }

    public static ExternalDisplayConnectionType[] values() {
        return (ExternalDisplayConnectionType[]) $VALUES.clone();
    }

    public final int getPreference() {
        return this.preference;
    }
}

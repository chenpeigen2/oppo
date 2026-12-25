package com.oplus.pantaconnect.sdk.connection;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class ConnectionArgsType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ ConnectionArgsType[] $VALUES;
    public static final ConnectionArgsType AUTH_MESSAGE = new ConnectionArgsType("AUTH_MESSAGE", 0);

    private static final /* synthetic */ ConnectionArgsType[] $values() {
        return new ConnectionArgsType[]{AUTH_MESSAGE};
    }

    static {
        ConnectionArgsType[] connectionArgsTypeArr$values = $values();
        $VALUES = connectionArgsTypeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(connectionArgsTypeArr$values);
    }

    private ConnectionArgsType(String str, int i) {
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static ConnectionArgsType valueOf(String str) {
        return (ConnectionArgsType) Enum.valueOf(ConnectionArgsType.class, str);
    }

    public static ConnectionArgsType[] values() {
        return (ConnectionArgsType[]) $VALUES.clone();
    }
}

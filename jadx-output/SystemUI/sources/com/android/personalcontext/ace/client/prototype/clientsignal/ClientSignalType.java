package com.android.personalcontext.ace.client.prototype.clientsignal;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class ClientSignalType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ClientSignalType[] $VALUES;

    static {
        ClientSignalType[] clientSignalTypeArr = {new ClientSignalType("CONTAINS_PII", 0)};
        $VALUES = clientSignalTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(clientSignalTypeArr);
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static ClientSignalType valueOf(String str) {
        return (ClientSignalType) Enum.valueOf(ClientSignalType.class, str);
    }

    public static ClientSignalType[] values() {
        return (ClientSignalType[]) $VALUES.clone();
    }
}

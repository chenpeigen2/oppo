package com.android.settingslib.datastore;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class EntityBackupResult {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ EntityBackupResult[] $VALUES;
    public static final EntityBackupResult DELETE;
    public static final EntityBackupResult INTACT;
    public static final EntityBackupResult UPDATE;

    static {
        EntityBackupResult entityBackupResult = new EntityBackupResult("UPDATE", 0);
        UPDATE = entityBackupResult;
        EntityBackupResult entityBackupResult2 = new EntityBackupResult("INTACT", 1);
        INTACT = entityBackupResult2;
        EntityBackupResult entityBackupResult3 = new EntityBackupResult("DELETE", 2);
        DELETE = entityBackupResult3;
        EntityBackupResult[] entityBackupResultArr = {entityBackupResult, entityBackupResult2, entityBackupResult3};
        $VALUES = entityBackupResultArr;
        $ENTRIES = EnumEntriesKt.enumEntries(entityBackupResultArr);
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static EntityBackupResult valueOf(String str) {
        return (EntityBackupResult) Enum.valueOf(EntityBackupResult.class, str);
    }

    public static EntityBackupResult[] values() {
        return (EntityBackupResult[]) $VALUES.clone();
    }
}

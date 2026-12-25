package androidx.room.util;

import androidx.room.DatabaseConfiguration;
import androidx.room.RoomDatabase;
import androidx.room.migration.Migration;
import java.util.Map;
import java.util.Set;
import kotlin.collections.MapsKt__MapsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class MigrationUtil {
    public static final boolean contains(RoomDatabase.MigrationContainer migrationContainer, int i, int i2) {
        Map<Integer, Map<Integer, Migration>> migrations = migrationContainer.getMigrations();
        if (!migrations.containsKey(Integer.valueOf(i))) {
            return false;
        }
        Map<Integer, Migration> mapEmptyMap = migrations.get(Integer.valueOf(i));
        if (mapEmptyMap == null) {
            mapEmptyMap = MapsKt__MapsKt.emptyMap();
        }
        return mapEmptyMap.containsKey(Integer.valueOf(i2));
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x001c  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0021  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0028  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0069 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.util.List<androidx.room.migration.Migration> findMigrationPath(androidx.room.RoomDatabase.MigrationContainer r8, int r9, int r10) {
        /*
            if (r9 != r10) goto L7
            java.util.List r8 = kotlin.collections.CollectionsKt__CollectionsKt.emptyList()
            return r8
        L7:
            r0 = 0
            r1 = 1
            if (r10 <= r9) goto Ld
            r2 = r1
            goto Le
        Ld:
            r2 = r0
        Le:
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
        L13:
            if (r2 == 0) goto L18
            if (r9 >= r10) goto L6b
            goto L1a
        L18:
            if (r9 <= r10) goto L6b
        L1a:
            if (r2 == 0) goto L21
            kotlin.Pair r4 = r8.getSortedDescendingNodes$room_runtime(r9)
            goto L25
        L21:
            kotlin.Pair r4 = r8.getSortedNodes$room_runtime(r9)
        L25:
            if (r4 != 0) goto L28
            goto L69
        L28:
            java.lang.Object r5 = r4.component1()
            java.util.Map r5 = (java.util.Map) r5
            java.lang.Object r4 = r4.component2()
            java.lang.Iterable r4 = (java.lang.Iterable) r4
            java.util.Iterator r4 = r4.iterator()
        L38:
            boolean r6 = r4.hasNext()
            if (r6 == 0) goto L66
            java.lang.Object r6 = r4.next()
            java.lang.Number r6 = (java.lang.Number) r6
            int r6 = r6.intValue()
            if (r2 == 0) goto L51
            int r7 = r9 + 1
            if (r7 > r6) goto L38
            if (r6 > r10) goto L38
            goto L55
        L51:
            if (r10 > r6) goto L38
            if (r6 >= r9) goto L38
        L55:
            java.lang.Integer r9 = java.lang.Integer.valueOf(r6)
            java.lang.Object r9 = r5.get(r9)
            r9.getClass()
            r3.add(r9)
            r4 = r1
            r9 = r6
            goto L67
        L66:
            r4 = r0
        L67:
            if (r4 != 0) goto L13
        L69:
            r8 = 0
            return r8
        L6b:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.room.util.MigrationUtil.findMigrationPath(androidx.room.RoomDatabase$MigrationContainer, int, int):java.util.List");
    }

    public static final boolean isMigrationRequired(DatabaseConfiguration databaseConfiguration, int i, int i2) {
        if (i > i2 && databaseConfiguration.allowDestructiveMigrationOnDowngrade) {
            return false;
        }
        Set<Integer> migrationNotRequiredFrom$room_runtime = databaseConfiguration.getMigrationNotRequiredFrom$room_runtime();
        return databaseConfiguration.requireMigration && (migrationNotRequiredFrom$room_runtime == null || !migrationNotRequiredFrom$room_runtime.contains(Integer.valueOf(i)));
    }
}

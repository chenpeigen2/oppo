package com.android.systemui.qs.pipeline.shared;

import android.support.v4.content.FileProvider$$ExternalSyntheticOutline0;
import com.android.systemui.log.core.Logger;
import com.android.systemui.qs.pipeline.shared.TileSpec;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class InternetTileMigration {
    public static final InternetTileMigration INSTANCE = new InternetTileMigration();
    private static final TileSpec internetTileSpec;
    private static final String migrationInternetToWifi = "internet -> wifi";
    private static final String migrationString;
    private static final String migrationWifiToInternet = "wifi -> internet";
    private static final TileSpec wifiTileSpec;

    static {
        TileSpec.Companion companion = TileSpec.Companion;
        internetTileSpec = companion.create("internet");
        wifiTileSpec = companion.create("wifi");
        migrationString = migrationInternetToWifi;
    }

    public static final TileSpec access$fromInternetToWifi(InternetTileMigration internetTileMigration, TileSpec tileSpec) {
        internetTileMigration.getClass();
        return Intrinsics.areEqual(tileSpec, internetTileSpec) ? wifiTileSpec : tileSpec;
    }

    private final Function1 getFlagCheckedMap() {
        return new InternetTileMigration$flagCheckedMap$1(this);
    }

    public static final String getMigrationString() {
        return migrationString;
    }

    public static /* synthetic */ void getMigrationString$annotations() {
    }

    public static final Set<TileSpec> migrateInternetTile(Set<? extends TileSpec> set) {
        return CollectionsKt___CollectionsKt.toSet(INSTANCE.migrateInternetTileInternal(set));
    }

    public final void logMigration(Logger logger) {
        Logger.i$default(logger, FileProvider$$ExternalSyntheticOutline0.m("Migration performed: ", migrationString), null, 2, null);
    }

    public final List migrateInternetTileInternal(Collection collection) {
        Collection collection2 = collection;
        InternetTileMigration$flagCheckedMap$1 internetTileMigration$flagCheckedMap$1 = new InternetTileMigration$flagCheckedMap$1(this);
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(collection2, 10));
        Iterator it = collection2.iterator();
        while (it.hasNext()) {
            arrayList.add(internetTileMigration$flagCheckedMap$1.invoke(it.next()));
        }
        return arrayList;
    }

    public static final List<TileSpec> migrateInternetTile(List<? extends TileSpec> list) {
        return INSTANCE.migrateInternetTileInternal(list);
    }
}

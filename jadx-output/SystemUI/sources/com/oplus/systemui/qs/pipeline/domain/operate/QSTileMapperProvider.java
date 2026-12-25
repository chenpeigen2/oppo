package com.oplus.systemui.qs.pipeline.domain.operate;

import android.content.res.Resources;
import com.android.systemui.R;
import com.oplus.systemui.qs.tiles.ScreenRecorderTile;
import com.oplusos.systemui.common.feature.QSFeatureOption;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import javax.inject.Provider;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.ArraysKt___ArraysJvmKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class QSTileMapperProvider {
    public static final Companion Companion = new Companion();
    private static final String SEPARATOR = ":";
    private static final String TAG = "QSTileMapperProvider";
    private final Resources resources;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.qs.pipeline.domain.operate.QSTileMapperProvider$getBatterySaverMapper$1, reason: invalid class name */
    public final class AnonymousClass1 implements Provider {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        @Override // javax.inject.Provider, jakarta.inject.Provider
        public final List<String> get() {
            QSFeatureOption.INSTANCE.getClass();
            if (QSFeatureOption.isPowerSaveCustomTileSupport) {
                return CollectionsKt__CollectionsJVMKt.listOf("custom(com.oplus.battery/com.oplus.powermanager.powersave.PowerSaveTileService)");
            }
            return null;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.qs.pipeline.domain.operate.QSTileMapperProvider$getBatterySaverMapper$2, reason: invalid class name */
    public final class AnonymousClass2 implements Provider {
        public static final AnonymousClass2 INSTANCE = new AnonymousClass2();

        @Override // javax.inject.Provider, jakarta.inject.Provider
        public final List<String> get() {
            QSFeatureOption.INSTANCE.getClass();
            if (QSFeatureOption.isPowerSaveCustomTileSupport) {
                return null;
            }
            return CollectionsKt__CollectionsJVMKt.listOf("battery");
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.qs.pipeline.domain.operate.QSTileMapperProvider$getScreenRecorderMapper$1, reason: invalid class name and case insensitive filesystem */
    public final class C22211 implements Provider {
        public static final C22211 INSTANCE = new C22211();

        @Override // javax.inject.Provider, jakarta.inject.Provider
        public final List<String> get() {
            ScreenRecorderTile.Companion.getClass();
            if (ScreenRecorderTile.Companion.useSysRecordTile()) {
                return CollectionsKt__CollectionsJVMKt.listOf(ScreenRecorderTile.TILE_SPEC);
            }
            return null;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.qs.pipeline.domain.operate.QSTileMapperProvider$getScreenRecorderMapper$2, reason: invalid class name and case insensitive filesystem */
    public final class C22222 implements Provider {
        public static final C22222 INSTANCE = new C22222();

        @Override // javax.inject.Provider, jakarta.inject.Provider
        public final List<String> get() {
            ScreenRecorderTile.Companion.getClass();
            return ScreenRecorderTile.Companion.useSysRecordTile() ? CollectionsKt__CollectionsJVMKt.listOf(ScreenRecorderTile.TILE_SPEC) : CollectionsKt__CollectionsJVMKt.listOf("custom(com.oplus.screenrecorder/.floatwindow.services.QuickPanelService)");
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.qs.pipeline.domain.operate.QSTileMapperProvider$getScreenRecorderMapper$3, reason: invalid class name */
    public final class AnonymousClass3 implements Provider {
        public static final AnonymousClass3 INSTANCE = new AnonymousClass3();

        @Override // javax.inject.Provider, jakarta.inject.Provider
        public final List<String> get() {
            ScreenRecorderTile.Companion.getClass();
            if (ScreenRecorderTile.Companion.useSysRecordTile()) {
                return null;
            }
            return CollectionsKt__CollectionsJVMKt.listOf("custom(com.oplus.screenrecorder/.floatwindow.services.QuickPanelService)");
        }
    }

    public QSTileMapperProvider(Resources resources) {
        this.resources = resources;
    }

    public final Map<String, Provider> getBatterySaverMapper() {
        return MapsKt__MapsKt.mapOf(TuplesKt.to("battery", AnonymousClass1.INSTANCE), TuplesKt.to("custom(com.oplus.battery/com.oplus.powermanager.powersave.PowerSaveTileService)", AnonymousClass2.INSTANCE));
    }

    public final Map<String, Provider> getScreenRecorderMapper() {
        return MapsKt__MapsKt.mapOf(TuplesKt.to("custom(com.oplus.screenrecorder/.floatwindow.services.QuickPanelService)", C22211.INSTANCE), TuplesKt.to("custom(com.coloros.screenrecorder/.services.QuickPanelService)", C22222.INSTANCE), TuplesKt.to(ScreenRecorderTile.TILE_SPEC, AnonymousClass3.INSTANCE));
    }

    public final Map<String, Provider> getTileMappers() {
        return MapsKt__MapsKt.plus(MapsKt__MapsKt.plus(getTileStaticMappers(), getBatterySaverMapper()), getScreenRecorderMapper());
    }

    public final Map<String, Provider> getTileStaticMappers() {
        Pair pair;
        String[] strArr = (String[]) ArraysKt___ArraysJvmKt.plus((Object[]) this.resources.getStringArray(R.array.quick_settings_tiles_static_common_mapper), (Object[]) this.resources.getStringArray(R.array.quick_settings_tiles_static_diff_mapper));
        ArrayList arrayList = new ArrayList();
        for (String str : strArr) {
            str.getClass();
            List listSplit$default = StringsKt__StringsKt.split$default(str, new String[]{":"}, 2, 2);
            if (listSplit$default.size() != 2 || Intrinsics.areEqual(listSplit$default.get(0), listSplit$default.get(1))) {
                LogUtil.w$default(LogUtil.TAG_QS, TAG, "Malformed item in array: ".concat(str), null, 8);
                pair = null;
            } else {
                Object obj = listSplit$default.get(0);
                QSTileMapperProvider$getTileStaticMappers$1$1 qSTileMapperProvider$getTileStaticMappers$1$1 = new QSTileMapperProvider$getTileStaticMappers$1$1();
                qSTileMapperProvider$getTileStaticMappers$1$1.$elements = listSplit$default;
                VarHandle.storeStoreFence();
                pair = TuplesKt.to(obj, qSTileMapperProvider$getTileStaticMappers$1$1);
            }
            if (pair != null) {
                arrayList.add(pair);
            }
        }
        return MapsKt__MapsKt.toMap(arrayList);
    }
}

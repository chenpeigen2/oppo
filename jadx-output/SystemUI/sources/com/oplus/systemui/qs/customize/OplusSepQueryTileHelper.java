package com.oplus.systemui.qs.customize;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.ArraySet;
import android.widget.Button;
import com.android.systemui.DependencyEx;
import com.android.systemui.plugins.qs.QSTile;
import com.android.systemui.plugins.qs.SepQSTileQueryHelper;
import com.android.systemui.qs.OplusQuickSettingsEx;
import com.android.systemui.qs.QSHost;
import com.android.systemui.qs.tileimpl.QSTileImpl;
import com.android.systemui.settings.UserTracker;
import com.oplus.systemui.qs.helper.QSTileFilterHelper;
import com.oplusos.systemui.common.feature.FlavorOneFeatureOption;
import com.oplusos.systemui.common.util.TileHandlerThread;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.function.Predicate;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OplusSepQueryTileHelper extends SepQSTileQueryHelper {
    public static final Companion Companion = new Companion();
    private static final String SETTING_SEPARATOR = ":";
    private static final String TAG = "OplusSepQueryTileHelper";
    private final Looper backgroundLooper;
    private final Handler bgHandler;
    private final Context context;
    public List currentSettingSpecs;
    private final CopyOnWriteArraySet<String> currentSpecs;
    private final ArrayList<SepQSTileQueryHelper.TileInfo> currentTiles;
    private final ArrayList<String> extraDefaultTiles;
    private final ArraySet<String> extraSpecs;
    private final LinkedHashMap<String, SepQSTileQueryHelper.TileInfo> extraTilesInfo;
    private final ArrayList<String> filterCustomTiles;
    private final Handler mainHandler;
    private Function1 onStockTilesChanged;
    private final QSHost qsHost;
    private final CopyOnWriteArraySet<String> stockSpecs;
    public List stockSplit;
    private final CopyOnWriteArrayList<SepQSTileQueryHelper.TileInfo> stockTiles;
    private final UserTracker userTracker;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Factory {
        private final Context context;
        private final Looper mainLooper;
        private final QSHost qsHost;
        private final UserTracker userTracker;

        public Factory(Context context, UserTracker userTracker, QSHost qSHost, Looper looper) {
            this.context = context;
            this.userTracker = userTracker;
            this.qsHost = qSHost;
            this.mainLooper = looper;
        }

        public final OplusSepQueryTileHelper create() {
            return new OplusSepQueryTileHelper(this.context, this.userTracker, this.qsHost, this.mainLooper);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.qs.customize.OplusSepQueryTileHelper$addTile$1, reason: invalid class name */
    public final class AnonymousClass1 implements Predicate {
        public /* synthetic */ String $spec;

        @Override // java.util.function.Predicate
        public final boolean test(Object obj) {
            return Intrinsics.areEqual(((SepQSTileQueryHelper.TileInfo) obj).getSpec(), this.$spec);
        }
    }

    public OplusSepQueryTileHelper(Context context, UserTracker userTracker, QSHost qSHost, Looper looper) {
        this.context = context;
        this.userTracker = userTracker;
        this.qsHost = qSHost;
        Looper looper2 = TileHandlerThread.Companion.getInstance().getLooper();
        this.backgroundLooper = looper2;
        this.mainHandler = new Handler(looper);
        this.bgHandler = new Handler(looper2);
        this.currentTiles = new ArrayList<>();
        this.stockTiles = new CopyOnWriteArrayList<>();
        this.extraTilesInfo = new LinkedHashMap<>();
        this.currentSpecs = new CopyOnWriteArraySet<>();
        this.stockSpecs = new CopyOnWriteArraySet<>();
        this.extraSpecs = new ArraySet<>();
        ArrayList<String> arrayList = new ArrayList<>();
        this.extraDefaultTiles = arrayList;
        this.filterCustomTiles = new ArrayList<>();
        arrayList.addAll(((OplusQuickSettingsEx) DependencyEx.sDependency.getDependency(OplusQuickSettingsEx.class)).getQsTileHostHelperEx().getExtraTileSpecs(context));
    }

    public static final void access$createStateAndAddTile(OplusSepQueryTileHelper oplusSepQueryTileHelper, String str, Drawable drawable, CharSequence charSequence, CharSequence charSequence2, boolean z) {
        QSTile.State state = new QSTile.State();
        state.state = 1;
        state.label = charSequence;
        state.contentDescription = charSequence;
        state.icon = new QSTileImpl.DrawableIcon(drawable);
        state.toggleable = ((OplusQuickSettingsEx) DependencyEx.sDependency.getDependency(OplusQuickSettingsEx.class)).isCustomTileCnTips(str);
        if (oplusSepQueryTileHelper.filterCustomTiles.contains(str)) {
            for (SepQSTileQueryHelper.TileInfo tileInfo : oplusSepQueryTileHelper.stockTiles) {
                if (Intrinsics.areEqual(tileInfo.getSpec(), str)) {
                    tileInfo.getState().label = charSequence;
                }
            }
        }
        oplusSepQueryTileHelper.addTile(str, charSequence2, state, z, false);
    }

    public static final void access$notifyTilesChanged(OplusSepQueryTileHelper oplusSepQueryTileHelper) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList<String> arrayList3 = oplusSepQueryTileHelper.extraDefaultTiles;
        int size = arrayList3.size();
        int i = 0;
        while (i < size) {
            String str = arrayList3.get(i);
            i++;
            SepQSTileQueryHelper.TileInfo tileInfo = oplusSepQueryTileHelper.extraTilesInfo.get(str);
            if (tileInfo != null) {
                arrayList2.add(tileInfo);
            }
        }
        arrayList.addAll(oplusSepQueryTileHelper.currentTiles);
        arrayList.addAll(arrayList2);
        arrayList.addAll(oplusSepQueryTileHelper.stockTiles);
        Function1 function1 = oplusSepQueryTileHelper.onStockTilesChanged;
        if (function1 != null) {
            function1.invoke(arrayList);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x00a5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final boolean access$shouldSkipTile(com.oplus.systemui.qs.customize.OplusSepQueryTileHelper r11, android.content.pm.ServiceInfo r12, android.content.ComponentName r13, java.lang.String r14) {
        /*
            Method dump skipped, instructions count: 244
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.qs.customize.OplusSepQueryTileHelper.access$shouldSkipTile(com.oplus.systemui.qs.customize.OplusSepQueryTileHelper, android.content.pm.ServiceInfo, android.content.ComponentName, java.lang.String):boolean");
    }

    public final void addTile(String str, CharSequence charSequence, QSTile.State state, boolean z, boolean z2) {
        if (z2 && this.currentSpecs.contains(str)) {
            return;
        }
        if (z2 || !(this.stockSpecs.contains(str) || this.extraSpecs.contains(str))) {
            if (QSTileFilterHelper.SPACE_GESTRUE_TILE.equals(str)) {
                FlavorOneFeatureOption.INSTANCE.getClass();
                if (!FlavorOneFeatureOption.isSupportActiveSpaceGesture()) {
                    return;
                }
            }
            SepQSTileQueryHelper.TileInfo tileInfo = new SepQSTileQueryHelper.TileInfo(str, state, z);
            tileInfo.getState().expandedAccessibilityClassName = Button.class.getName();
            QSTile.State state2 = tileInfo.getState();
            if (z || TextUtils.equals(state.label, charSequence)) {
                charSequence = null;
            }
            state2.secondaryLabel = charSequence;
            if (z2) {
                this.currentTiles.add(tileInfo);
                this.currentSpecs.add(str);
                return;
            }
            if (this.currentSpecs.contains(str)) {
                ArrayList<SepQSTileQueryHelper.TileInfo> arrayList = this.currentTiles;
                AnonymousClass1 anonymousClass1 = new AnonymousClass1();
                anonymousClass1.$spec = str;
                VarHandle.storeStoreFence();
                arrayList.removeIf(anonymousClass1);
                this.currentSpecs.remove(str);
            }
            if (this.extraDefaultTiles.contains(str)) {
                this.extraTilesInfo.put(str, tileInfo);
                this.extraSpecs.add(str);
            } else {
                this.stockTiles.add(tileInfo);
                this.stockSpecs.add(str);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0118  */
    @Override // com.android.systemui.plugins.qs.SepQSTileQueryHelper
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void querySepTile(java.util.List<java.lang.String> r11, java.util.List<java.lang.String> r12, kotlin.jvm.functions.Function1 r13) {
        /*
            Method dump skipped, instructions count: 349
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.qs.customize.OplusSepQueryTileHelper.querySepTile(java.util.List, java.util.List, kotlin.jvm.functions.Function1):void");
    }
}

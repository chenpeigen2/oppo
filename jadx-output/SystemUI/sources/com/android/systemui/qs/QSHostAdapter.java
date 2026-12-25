package com.android.systemui.qs;

import android.content.ComponentName;
import android.content.Context;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.systemui.dump.DumpManager;
import com.android.systemui.plugins.qs.QSTile;
import com.android.systemui.qs.QSHost;
import com.android.systemui.qs.external.TileServiceRequestController;
import com.android.systemui.qs.pipeline.domain.interactor.CurrentTilesInteractor;
import com.android.systemui.qs.pipeline.domain.model.TileModel;
import com.android.systemui.qs.pipeline.shared.TileSpec;
import com.android.systemui.qs.tile.QSTileEx;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class QSHostAdapter implements QSHost {
    public static final Companion Companion = new Companion();
    private static final String TAG = "QSTileHost";
    private final Map<QSHost.Callback, Job> callbacksMap = new LinkedHashMap();
    private final Context context;
    private final CurrentTilesInteractor interactor;
    private final QSTileEx.Provider qsTileExProvider;
    private final CoroutineScope scope;
    private final TileServiceRequestController.Builder tileServiceRequestControllerBuilder;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.qs.QSHostAdapter$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        int label;

        public AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return QSHostAdapter.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            QSHostAdapter.this.tileServiceRequestControllerBuilder.create(QSHostAdapter.this).init();
            return Unit.INSTANCE;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public QSHostAdapter(CurrentTilesInteractor currentTilesInteractor, Context context, TileServiceRequestController.Builder builder, CoroutineScope coroutineScope, DumpManager dumpManager, QSTileEx.Provider provider) {
        this.interactor = currentTilesInteractor;
        this.context = context;
        this.tileServiceRequestControllerBuilder = builder;
        this.scope = coroutineScope;
        this.qsTileExProvider = provider;
        CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new AnonymousClass1(null), 7);
        dumpManager.registerCriticalDumpable(TAG, currentTilesInteractor);
    }

    @Override // com.android.systemui.qs.QSHost
    public void addCallback(QSHost.Callback callback) {
        Job jobLaunchTraced$default = CoroutineTracingKt.launchTraced$default(this.scope, null, null, null, new QSHostAdapter$addCallback$job$1(this, callback, null), 7);
        synchronized (this.callbacksMap) {
            this.callbacksMap.put(callback, jobLaunchTraced$default);
        }
    }

    @Override // com.android.systemui.qs.QSHost
    public void addTile(ComponentName componentName, boolean z) {
        this.interactor.addTile(TileSpec.Companion.create(componentName), z ? -1 : 0);
    }

    @Override // com.android.systemui.qs.QSHost
    public void changeTilesByUser(List<String> list, List<String> list2) {
        CurrentTilesInteractor currentTilesInteractor = this.interactor;
        List<String> list3 = list2;
        TileSpec.Companion companion = TileSpec.Companion;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list3, 10));
        Iterator<T> it = list3.iterator();
        while (it.hasNext()) {
            arrayList.add(companion.create((String) it.next()));
        }
        currentTilesInteractor.setTiles(arrayList);
    }

    @Override // com.android.systemui.qs.QSHost
    public void clickTile(ComponentName componentName) {
        Object next;
        QSTile tile;
        TileSpec.CustomTileSpec customTileSpecCreate = TileSpec.Companion.create(componentName);
        Iterator it = ((Iterable) this.interactor.getCurrentTiles().getValue()).iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            } else {
                next = it.next();
                if (Intrinsics.areEqual(((TileModel) next).getSpec(), customTileSpecCreate)) {
                    break;
                }
            }
        }
        TileModel tileModel = (TileModel) next;
        if (tileModel == null || (tile = tileModel.getTile()) == null) {
            return;
        }
        tile.click(null);
    }

    @Override // com.android.systemui.qs.QSHost
    public QSTile createTile(String str) {
        return this.interactor.createTileSync(TileSpec.Companion.create(str));
    }

    @Override // com.android.systemui.qs.QSHost
    public Context getContext() {
        return this.context;
    }

    @Override // com.android.systemui.qs.QSHost
    public QSTileEx getQSTileEx(String str) {
        return this.qsTileExProvider.get(str);
    }

    @Override // com.android.systemui.qs.QSHost
    public List<String> getSpecs() {
        List<TileSpec> currentTilesSpecs = this.interactor.getCurrentTilesSpecs();
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(currentTilesSpecs, 10));
        Iterator<T> it = currentTilesSpecs.iterator();
        while (it.hasNext()) {
            arrayList.add(((TileSpec) it.next()).getSpec());
        }
        return arrayList;
    }

    @Override // com.android.systemui.qs.QSHost
    public Collection<QSTile> getTiles() {
        return this.interactor.getCurrentQSTiles();
    }

    @Override // com.android.systemui.qs.QSHost
    public Context getUserContext() {
        return (Context) this.interactor.getUserContext().getValue();
    }

    @Override // com.android.systemui.qs.QSHost
    public int getUserId() {
        return ((Number) this.interactor.getUserId().getValue()).intValue();
    }

    @Override // com.android.systemui.qs.QSHost
    public int indexOf(String str) {
        return getSpecs().indexOf(str);
    }

    @Override // com.android.systemui.qs.QSHost
    public void removeCallback(QSHost.Callback callback) {
        synchronized (this.callbacksMap) {
            Job jobRemove = this.callbacksMap.remove(callback);
            if (jobRemove != null) {
                Job.Key key = Job.Key;
                jobRemove.cancel(null);
            }
        }
    }

    @Override // com.android.systemui.qs.QSHost
    public void removeTile(String str) {
        this.interactor.removeTiles(CollectionsKt__CollectionsJVMKt.listOf(TileSpec.Companion.create(str)));
    }

    @Override // com.android.systemui.qs.QSHost
    public void removeTileByUser(ComponentName componentName) {
        this.interactor.removeTiles(CollectionsKt__CollectionsJVMKt.listOf(TileSpec.Companion.create(componentName)));
    }

    public void removeTiles(Collection<String> collection) {
        CurrentTilesInteractor currentTilesInteractor = this.interactor;
        Collection<String> collection2 = collection;
        TileSpec.Companion companion = TileSpec.Companion;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(collection2, 10));
        Iterator<T> it = collection2.iterator();
        while (it.hasNext()) {
            arrayList.add(companion.create((String) it.next()));
        }
        currentTilesInteractor.removeTiles(arrayList);
    }

    public void addTile(String str, int i) {
        this.interactor.addTile(TileSpec.Companion.create(str), i);
    }

    public void addTile(String str) {
        addTile(str, -1);
    }

    public void addTile(ComponentName componentName) {
        addTile(componentName, false);
    }
}

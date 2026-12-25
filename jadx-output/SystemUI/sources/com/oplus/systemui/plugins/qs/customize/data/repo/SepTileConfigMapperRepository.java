package com.oplus.systemui.plugins.qs.customize.data.repo;

import com.android.app.tracing.coroutines.flow.FlowExtKt;
import com.oplus.systemui.plugins.qs.customize.data.model.GridInfoEntity;
import com.oplus.systemui.plugins.qs.customize.data.model.TileConfig;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class SepTileConfigMapperRepository {
    public static final Companion Companion = new Companion();
    private static final GridInfoEntity DEFAULT_GRID_INFO = new GridInfoEntity(0, 4, 4);
    private static final String TAG = "SepTileConfigMapperRepoRepository";
    public StateFlow _mappedTileConfig;
    private final CoroutineScope mainScope;
    private final Flow srcGridInfo;
    private final Flow srcTileConfigFlow;
    private final MutableStateFlow _mappedGridInfo = FlowExtKt.traceAs(StateFlowKt.MutableStateFlow(DEFAULT_GRID_INFO), "SepTileConfigMapperRepoRepository-mappedGridInfo");
    private final Mutex mutex = MutexKt.Mutex(false);

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class TileConfigAndGrid {
        private final GridInfoEntity gridInfo;
        private final Pair<List<TileConfig>, List<TileConfig>> tileConfig;

        /* JADX WARN: Multi-variable type inference failed */
        public TileConfigAndGrid(Pair<? extends List<TileConfig>, ? extends List<TileConfig>> pair, GridInfoEntity gridInfoEntity) {
            this.tileConfig = pair;
            this.gridInfo = gridInfoEntity;
        }

        public final Pair<List<TileConfig>, List<TileConfig>> component1() {
            return this.tileConfig;
        }

        public final GridInfoEntity component2() {
            return this.gridInfo;
        }

        public final TileConfigAndGrid copy(Pair<? extends List<TileConfig>, ? extends List<TileConfig>> pair, GridInfoEntity gridInfoEntity) {
            return new TileConfigAndGrid(pair, gridInfoEntity);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof TileConfigAndGrid)) {
                return false;
            }
            TileConfigAndGrid tileConfigAndGrid = (TileConfigAndGrid) obj;
            return Intrinsics.areEqual(this.tileConfig, tileConfigAndGrid.tileConfig) && Intrinsics.areEqual(this.gridInfo, tileConfigAndGrid.gridInfo);
        }

        public final GridInfoEntity getGridInfo() {
            return this.gridInfo;
        }

        public final Pair<List<TileConfig>, List<TileConfig>> getTileConfig() {
            return this.tileConfig;
        }

        public final int hashCode() {
            return this.gridInfo.hashCode() + (this.tileConfig.hashCode() * 31);
        }

        public String toString() {
            return "TileConfigAndGrid(tileConfig=" + this.tileConfig + ", gridInfo=" + this.gridInfo + ")";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.plugins.qs.customize.data.repo.SepTileConfigMapperRepository$getMappedTileConfigs$1, reason: invalid class name */
    final class AnonymousClass1 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SepTileConfigMapperRepository.this.getMappedTileConfigs(this);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.plugins.qs.customize.data.repo.SepTileConfigMapperRepository$initFlow$1, reason: invalid class name and case insensitive filesystem */
    final class C21561 extends ContinuationImpl {
        int I$0;
        int I$1;
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C21561(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SepTileConfigMapperRepository.this.initFlow(this);
        }
    }

    public SepTileConfigMapperRepository(Flow flow, Flow flow2, CoroutineScope coroutineScope) {
        this.srcTileConfigFlow = flow;
        this.srcGridInfo = flow2;
        this.mainScope = coroutineScope;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object getMappedTileConfigs(kotlin.coroutines.Continuation r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof com.oplus.systemui.plugins.qs.customize.data.repo.SepTileConfigMapperRepository.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r6
            com.oplus.systemui.plugins.qs.customize.data.repo.SepTileConfigMapperRepository$getMappedTileConfigs$1 r0 = (com.oplus.systemui.plugins.qs.customize.data.repo.SepTileConfigMapperRepository.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.oplus.systemui.plugins.qs.customize.data.repo.SepTileConfigMapperRepository$getMappedTileConfigs$1 r0 = new com.oplus.systemui.plugins.qs.customize.data.repo.SepTileConfigMapperRepository$getMappedTileConfigs$1
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L30
            if (r2 != r4) goto L2a
            kotlin.ResultKt.throwOnFailure(r6)
            goto L3c
        L2a:
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r5)
            return r3
        L30:
            kotlin.ResultKt.throwOnFailure(r6)
            r0.label = r4
            java.lang.Object r6 = r5.initFlow(r0)
            if (r6 != r1) goto L3c
            return r1
        L3c:
            kotlinx.coroutines.flow.StateFlow r5 = r5._mappedTileConfig
            if (r5 != 0) goto L41
            return r3
        L41:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.plugins.qs.customize.data.repo.SepTileConfigMapperRepository.getMappedTileConfigs(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object initFlow(kotlin.coroutines.jvm.internal.ContinuationImpl r12) throws java.lang.Throwable {
        /*
            r11 = this;
            boolean r0 = r12 instanceof com.oplus.systemui.plugins.qs.customize.data.repo.SepTileConfigMapperRepository.C21561
            if (r0 == 0) goto L13
            r0 = r12
            com.oplus.systemui.plugins.qs.customize.data.repo.SepTileConfigMapperRepository$initFlow$1 r0 = (com.oplus.systemui.plugins.qs.customize.data.repo.SepTileConfigMapperRepository.C21561) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.oplus.systemui.plugins.qs.customize.data.repo.SepTileConfigMapperRepository$initFlow$1 r0 = new com.oplus.systemui.plugins.qs.customize.data.repo.SepTileConfigMapperRepository$initFlow$1
            r0.<init>(r12)
        L18:
            java.lang.Object r12 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 0
            r4 = 2
            r5 = 1
            r6 = 0
            if (r2 == 0) goto L4a
            if (r2 == r5) goto L3f
            if (r2 != r4) goto L39
            java.lang.Object r11 = r0.L$1
            com.oplus.systemui.plugins.qs.customize.data.repo.SepTileConfigMapperRepository r11 = (com.oplus.systemui.plugins.qs.customize.data.repo.SepTileConfigMapperRepository) r11
            java.lang.Object r0 = r0.L$0
            kotlinx.coroutines.sync.Mutex r0 = (kotlinx.coroutines.sync.Mutex) r0
            kotlin.ResultKt.throwOnFailure(r12)     // Catch: java.lang.Throwable -> L36
            goto L94
        L36:
            r11 = move-exception
            goto La7
        L39:
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r11)
            return r6
        L3f:
            int r2 = r0.I$0
            java.lang.Object r5 = r0.L$0
            kotlinx.coroutines.sync.Mutex r5 = (kotlinx.coroutines.sync.Mutex) r5
            kotlin.ResultKt.throwOnFailure(r12)
            r12 = r5
            goto L61
        L4a:
            kotlin.ResultKt.throwOnFailure(r12)
            kotlinx.coroutines.flow.StateFlow r12 = r11._mappedTileConfig
            if (r12 != 0) goto Lab
            kotlinx.coroutines.sync.Mutex r12 = r11.mutex
            r0.L$0 = r12
            r0.I$0 = r3
            r0.label = r5
            java.lang.Object r2 = r12.lock(r6, r0)
            if (r2 != r1) goto L60
            goto L90
        L60:
            r2 = r3
        L61:
            kotlinx.coroutines.flow.StateFlow r5 = r11._mappedTileConfig     // Catch: java.lang.Throwable -> La0
            if (r5 != 0) goto La3
            kotlinx.coroutines.flow.Flow r5 = r11.srcTileConfigFlow     // Catch: java.lang.Throwable -> La0
            kotlinx.coroutines.flow.Flow r7 = r11.srcGridInfo     // Catch: java.lang.Throwable -> La0
            com.oplus.systemui.plugins.qs.customize.data.repo.SepTileConfigMapperRepository$initFlow$2$1 r8 = new com.oplus.systemui.plugins.qs.customize.data.repo.SepTileConfigMapperRepository$initFlow$2$1     // Catch: java.lang.Throwable -> La0
            r9 = 3
            r8.<init>(r9, r6)     // Catch: java.lang.Throwable -> La0
            kotlinx.coroutines.flow.Flow r5 = kotlinx.coroutines.flow.FlowKt.combine(r5, r7, r8)     // Catch: java.lang.Throwable -> La0
            kotlinx.coroutines.flow.MutableStateFlow r7 = r11._mappedGridInfo     // Catch: java.lang.Throwable -> La0
            com.oplus.systemui.plugins.qs.customize.data.repo.SepTileConfigMapperRepository$initFlow$2$2 r8 = new com.oplus.systemui.plugins.qs.customize.data.repo.SepTileConfigMapperRepository$initFlow$2$2     // Catch: java.lang.Throwable -> La0
            r8.<init>(r9, r6)     // Catch: java.lang.Throwable -> La0
            kotlinx.coroutines.flow.Flow r5 = kotlinx.coroutines.flow.FlowKt.flowCombine(r5, r7, r8)     // Catch: java.lang.Throwable -> La0
            kotlinx.coroutines.CoroutineScope r7 = r11.mainScope     // Catch: java.lang.Throwable -> La0
            r0.L$0 = r12     // Catch: java.lang.Throwable -> La0
            r0.L$1 = r11     // Catch: java.lang.Throwable -> La0
            r0.I$0 = r2     // Catch: java.lang.Throwable -> La0
            r0.I$1 = r3     // Catch: java.lang.Throwable -> La0
            r0.label = r4     // Catch: java.lang.Throwable -> La0
            java.lang.Object r0 = kotlinx.coroutines.flow.FlowKt.stateIn(r5, r7, r0)     // Catch: java.lang.Throwable -> La0
            if (r0 != r1) goto L91
        L90:
            return r1
        L91:
            r10 = r0
            r0 = r12
            r12 = r10
        L94:
            kotlinx.coroutines.flow.StateFlow r12 = (kotlinx.coroutines.flow.StateFlow) r12     // Catch: java.lang.Throwable -> L36
            java.lang.String r1 = "SepTileConfigMapperRepoRepository-mappedTileConfig"
            kotlinx.coroutines.flow.StateFlow r12 = com.android.app.tracing.coroutines.flow.FlowExtKt.traceAs(r12, r1)     // Catch: java.lang.Throwable -> L36
            r11._mappedTileConfig = r12     // Catch: java.lang.Throwable -> L36
            r12 = r0
            goto La3
        La0:
            r11 = move-exception
            r0 = r12
            goto La7
        La3:
            r12.unlock(r6)
            goto Lab
        La7:
            r0.unlock(r6)
            throw r11
        Lab:
            kotlin.Unit r11 = kotlin.Unit.INSTANCE
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.plugins.qs.customize.data.repo.SepTileConfigMapperRepository.initFlow(kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    public final Object setMappedGridInfo(int i, int i2, Continuation continuation) {
        Object objEmit;
        return (!(i == ((GridInfoEntity) this._mappedGridInfo.getValue()).getGridCol() && i2 == ((GridInfoEntity) this._mappedGridInfo.getValue()).getGridRow()) && (objEmit = this._mappedGridInfo.emit(new GridInfoEntity(0, i, i2), continuation)) == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) ? objEmit : Unit.INSTANCE;
    }
}

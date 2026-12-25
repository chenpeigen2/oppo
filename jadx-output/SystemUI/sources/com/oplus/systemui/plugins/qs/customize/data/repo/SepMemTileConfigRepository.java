package com.oplus.systemui.plugins.qs.customize.data.repo;

import com.android.systemui.plugins.qs.TileSpecOperate;
import com.oplus.systemui.plugins.qs.customize.data.model.GridInfoEntity;
import com.oplus.systemui.plugins.qs.customize.data.model.TileConfig;
import com.oplus.systemui.plugins.qs.customize.data.repo.changeaction.BaseActionForAB;
import com.oplusos.systemui.common.model.Loc;
import com.oplusos.systemui.common.model.SpanSize;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class SepMemTileConfigRepository implements ISepTileConfigRepository, ISepTileConfigCtrlA, ISepTileConfigCtrlB, ISepTileConfigCtrlAB {
    public static final Companion Companion = new Companion();
    private static final String TAG = "SepMemTileConfigRepository";
    public final /* synthetic */ SepTileConfigCtrlADefault $$delegate_0;
    public final /* synthetic */ SepTileConfigCtrlBDefault $$delegate_1;
    public final /* synthetic */ SepTileConfigCtrlABDefault $$delegate_2;
    public StateFlow _tileConfigs;
    private final MutableSharedFlow changeEvents;
    private final GridInfoEntity initGridInfoEntity;
    private final Pair<List<TileConfig>, List<TileConfig>> initTileUiConfigs;
    private final CoroutineScope mainScope;
    private final Mutex mutex = MutexKt.Mutex(false);
    private final SepUserTileConfigRepository sepUserTileConfigRepository;
    private final SepStaticTileConfigRepository staticTileConfigRepo;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes8.dex */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.plugins.qs.customize.data.repo.SepMemTileConfigRepository$addTileWithLoc$1, reason: invalid class name */
    /* loaded from: classes8.dex */
    final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SepMemTileConfigRepository.this.addTileWithLoc(null, 0, null, null, false, this);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.plugins.qs.customize.data.repo.SepMemTileConfigRepository$addTilesNonLoc$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes8.dex */
    final class C21431 extends ContinuationImpl {
        int I$0;
        int I$1;
        int I$2;
        int I$3;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        Object L$8;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        public C21431(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SepMemTileConfigRepository.this.addTilesNonLoc(null, 0, false, this);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.plugins.qs.customize.data.repo.SepMemTileConfigRepository$initFlow$1, reason: invalid class name and case insensitive filesystem */
    final class C21441 extends ContinuationImpl {
        int I$0;
        int I$1;
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C21441(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SepMemTileConfigRepository.this.initFlow(this);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.plugins.qs.customize.data.repo.SepMemTileConfigRepository$persistAllToSrcRepo$2, reason: invalid class name */
    public final class AnonymousClass2 extends BaseActionForAB {
        public AnonymousClass2() {
            super(true);
        }

        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
        @Override // com.oplus.systemui.plugins.qs.customize.data.repo.changeaction.BaseActionForAB
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object applyAB(java.util.List r6, com.oplus.systemui.plugins.qs.customize.data.model.GridInfoEntity r7, java.util.List r8, kotlin.coroutines.Continuation r9) {
            /*
                r5 = this;
                boolean r0 = r9 instanceof com.oplus.systemui.plugins.qs.customize.data.repo.SepMemTileConfigRepository$persistAllToSrcRepo$2$applyAB$1
                if (r0 == 0) goto L13
                r0 = r9
                com.oplus.systemui.plugins.qs.customize.data.repo.SepMemTileConfigRepository$persistAllToSrcRepo$2$applyAB$1 r0 = (com.oplus.systemui.plugins.qs.customize.data.repo.SepMemTileConfigRepository$persistAllToSrcRepo$2$applyAB$1) r0
                int r1 = r0.label
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.label = r1
                goto L18
            L13:
                com.oplus.systemui.plugins.qs.customize.data.repo.SepMemTileConfigRepository$persistAllToSrcRepo$2$applyAB$1 r0 = new com.oplus.systemui.plugins.qs.customize.data.repo.SepMemTileConfigRepository$persistAllToSrcRepo$2$applyAB$1
                r0.<init>(r5, r9)
            L18:
                java.lang.Object r9 = r0.result
                java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r2 = r0.label
                r3 = 1
                if (r2 == 0) goto L44
                if (r2 != r3) goto L3d
                java.lang.Object r5 = r0.L$4
                kotlin.Pair r5 = (kotlin.Pair) r5
                java.lang.Object r5 = r0.L$3
                kotlin.Pair r5 = (kotlin.Pair) r5
                java.lang.Object r6 = r0.L$2
                java.util.List r6 = (java.util.List) r6
                java.lang.Object r6 = r0.L$1
                com.oplus.systemui.plugins.qs.customize.data.model.GridInfoEntity r6 = (com.oplus.systemui.plugins.qs.customize.data.model.GridInfoEntity) r6
                java.lang.Object r6 = r0.L$0
                java.util.List r6 = (java.util.List) r6
                kotlin.ResultKt.throwOnFailure(r9)
                return r5
            L3d:
                java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                okio.Path$$ExternalSyntheticBUOutline0.m$1(r5)
                r5 = 0
                return r5
            L44:
                kotlin.ResultKt.throwOnFailure(r9)
                kotlin.Pair r9 = new kotlin.Pair
                r9.<init>(r6, r8)
                com.oplus.systemui.plugins.qs.customize.data.repo.SepMemTileConfigRepository r5 = com.oplus.systemui.plugins.qs.customize.data.repo.SepMemTileConfigRepository.this
                com.oplus.systemui.plugins.qs.customize.data.repo.SepUserTileConfigRepository r5 = com.oplus.systemui.plugins.qs.customize.data.repo.SepMemTileConfigRepository.access$getSepUserTileConfigRepository$p(r5)
                java.lang.Object r2 = r9.getFirst()
                java.util.List r2 = (java.util.List) r2
                java.lang.Object r4 = r9.getSecond()
                java.util.List r4 = (java.util.List) r4
                java.lang.Object r6 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r6)
                r0.L$0 = r6
                java.lang.Object r6 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r7)
                r0.L$1 = r6
                java.lang.Object r6 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r8)
                r0.L$2 = r6
                r0.L$3 = r9
                java.lang.Object r6 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r9)
                r0.L$4 = r6
                r6 = 0
                r0.I$0 = r6
                r0.label = r3
                java.lang.Object r5 = r5.setTileConfigs(r2, r4, r0)
                if (r5 != r1) goto L84
                return r1
            L84:
                return r9
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.plugins.qs.customize.data.repo.SepMemTileConfigRepository.AnonymousClass2.applyAB(java.util.List, com.oplus.systemui.plugins.qs.customize.data.model.GridInfoEntity, java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.plugins.qs.customize.data.repo.SepMemTileConfigRepository$tileConfigs$1, reason: invalid class name and case insensitive filesystem */
    final class C21451 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public C21451(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SepMemTileConfigRepository.this.tileConfigs(this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public SepMemTileConfigRepository(SepUserTileConfigRepository sepUserTileConfigRepository, Pair<? extends List<TileConfig>, ? extends List<TileConfig>> pair, GridInfoEntity gridInfoEntity, CoroutineScope coroutineScope, SepStaticTileConfigRepository sepStaticTileConfigRepository, MutableSharedFlow mutableSharedFlow) {
        this.$$delegate_0 = new SepTileConfigCtrlADefault(mutableSharedFlow, sepStaticTileConfigRepository);
        this.$$delegate_1 = new SepTileConfigCtrlBDefault(mutableSharedFlow, sepStaticTileConfigRepository);
        this.$$delegate_2 = new SepTileConfigCtrlABDefault(mutableSharedFlow, sepStaticTileConfigRepository);
        this.sepUserTileConfigRepository = sepUserTileConfigRepository;
        this.initTileUiConfigs = pair;
        this.initGridInfoEntity = gridInfoEntity;
        this.mainScope = coroutineScope;
        this.staticTileConfigRepo = sepStaticTileConfigRepository;
        this.changeEvents = mutableSharedFlow;
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x010a, code lost:
    
        if (r0.addTileWithLoc(r10, r5, r9, r8, r1, r3) != r4) goto L33;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    @Override // com.oplus.systemui.plugins.qs.customize.data.repo.ISepTileConfigRepository, com.oplus.systemui.plugins.qs.customize.data.repo.ISepTileConfigCtrlA
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object addTileWithLoc(java.lang.String r17, int r18, com.oplusos.systemui.common.model.Loc r19, com.oplusos.systemui.common.model.SpanSize r20, boolean r21, kotlin.coroutines.Continuation r22) {
        /*
            Method dump skipped, instructions count: 272
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.plugins.qs.customize.data.repo.SepMemTileConfigRepository.addTileWithLoc(java.lang.String, int, com.oplusos.systemui.common.model.Loc, com.oplusos.systemui.common.model.SpanSize, boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:37:0x0192, code lost:
    
        if (r0.addTilesNonLoc(r9, r6, r4, r2) != r3) goto L39;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x013c  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Type inference failed for: r13v6, types: [java.util.Collection] */
    /* JADX WARN: Type inference failed for: r15v5, types: [java.util.Collection] */
    /* JADX WARN: Type inference failed for: r5v10, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r6v12, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r9v11, types: [java.util.List] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:30:0x0123 -> B:31:0x012e). Please report as a decompilation issue!!! */
    @Override // com.oplus.systemui.plugins.qs.customize.data.repo.ISepTileConfigRepository, com.oplus.systemui.plugins.qs.customize.data.repo.ISepTileConfigCtrlB
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object addTilesNonLoc(java.util.Collection<java.lang.String> r18, int r19, boolean r20, kotlin.coroutines.Continuation r21) {
        /*
            Method dump skipped, instructions count: 408
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.plugins.qs.customize.data.repo.SepMemTileConfigRepository.addTilesNonLoc(java.util.Collection, int, boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // com.oplus.systemui.plugins.qs.customize.data.repo.ISepTileConfigRepository, com.oplus.systemui.plugins.qs.customize.data.repo.ISepTileConfigCtrlA
    public Object changeGridInfo(int i, int i2, Continuation continuation) {
        return this.$$delegate_0.changeGridInfo(i, i2, continuation);
    }

    @Override // com.oplus.systemui.plugins.qs.customize.data.repo.ISepTileConfigRepository, com.oplus.systemui.plugins.qs.customize.data.repo.ISepTileConfigCtrlA
    public Object clipSize(String str, SpanSize spanSize, Continuation continuation) {
        return this.$$delegate_0.clipSize(str, spanSize, continuation);
    }

    @Override // com.oplus.systemui.plugins.qs.customize.data.repo.ISepTileConfigRepository, com.oplus.systemui.plugins.qs.customize.data.repo.ISepTileConfigCtrlA
    public Object deform(int i, SpanSize spanSize, boolean z, Continuation continuation) {
        return this.$$delegate_0.deform(i, spanSize, z, continuation);
    }

    @Override // com.oplus.systemui.plugins.qs.customize.data.repo.ISepTileConfigRepository, com.oplus.systemui.plugins.qs.customize.data.repo.ISepTileConfigCtrlB
    public Object dragItem(int i, int i2, boolean z, Continuation continuation) {
        return this.$$delegate_1.dragItem(i, i2, z, continuation);
    }

    @Override // com.oplus.systemui.plugins.qs.customize.data.repo.ISepTileConfigRepository, com.oplus.systemui.plugins.qs.customize.data.repo.ISepTileConfigFlow
    public Object gridInfo(Continuation continuation) {
        return StateFlowKt.MutableStateFlow(this.initGridInfoEntity);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object initFlow(kotlin.coroutines.jvm.internal.ContinuationImpl r11) throws java.lang.Throwable {
        /*
            r10 = this;
            boolean r0 = r11 instanceof com.oplus.systemui.plugins.qs.customize.data.repo.SepMemTileConfigRepository.C21441
            if (r0 == 0) goto L13
            r0 = r11
            com.oplus.systemui.plugins.qs.customize.data.repo.SepMemTileConfigRepository$initFlow$1 r0 = (com.oplus.systemui.plugins.qs.customize.data.repo.SepMemTileConfigRepository.C21441) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.oplus.systemui.plugins.qs.customize.data.repo.SepMemTileConfigRepository$initFlow$1 r0 = new com.oplus.systemui.plugins.qs.customize.data.repo.SepMemTileConfigRepository$initFlow$1
            r0.<init>(r11)
        L18:
            java.lang.Object r11 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 0
            r4 = 1
            r5 = 2
            r6 = 0
            if (r2 == 0) goto L4a
            if (r2 == r4) goto L3f
            if (r2 != r5) goto L39
            java.lang.Object r10 = r0.L$1
            com.oplus.systemui.plugins.qs.customize.data.repo.SepMemTileConfigRepository r10 = (com.oplus.systemui.plugins.qs.customize.data.repo.SepMemTileConfigRepository) r10
            java.lang.Object r0 = r0.L$0
            kotlinx.coroutines.sync.Mutex r0 = (kotlinx.coroutines.sync.Mutex) r0
            kotlin.ResultKt.throwOnFailure(r11)     // Catch: java.lang.Throwable -> L36
            goto L91
        L36:
            r10 = move-exception
            goto La4
        L39:
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r10)
            return r6
        L3f:
            int r2 = r0.I$0
            java.lang.Object r4 = r0.L$0
            kotlinx.coroutines.sync.Mutex r4 = (kotlinx.coroutines.sync.Mutex) r4
            kotlin.ResultKt.throwOnFailure(r11)
            r11 = r4
            goto L61
        L4a:
            kotlin.ResultKt.throwOnFailure(r11)
            kotlinx.coroutines.flow.StateFlow r11 = r10._tileConfigs
            if (r11 != 0) goto La8
            kotlinx.coroutines.sync.Mutex r11 = r10.mutex
            r0.L$0 = r11
            r0.I$0 = r3
            r0.label = r4
            java.lang.Object r2 = r11.lock(r6, r0)
            if (r2 != r1) goto L60
            goto L8d
        L60:
            r2 = r3
        L61:
            kotlinx.coroutines.flow.StateFlow r4 = r10._tileConfigs     // Catch: java.lang.Throwable -> L9d
            if (r4 != 0) goto La0
            kotlinx.coroutines.flow.MutableSharedFlow r4 = r10.changeEvents     // Catch: java.lang.Throwable -> L9d
            kotlin.Pair<java.util.List<com.oplus.systemui.plugins.qs.customize.data.model.TileConfig>, java.util.List<com.oplus.systemui.plugins.qs.customize.data.model.TileConfig>> r7 = r10.initTileUiConfigs     // Catch: java.lang.Throwable -> L9d
            com.oplus.systemui.plugins.qs.customize.data.repo.SepMemTileConfigRepository$initFlow$2$1 r8 = new com.oplus.systemui.plugins.qs.customize.data.repo.SepMemTileConfigRepository$initFlow$2$1     // Catch: java.lang.Throwable -> L9d
            r8.<init>(r10, r6)     // Catch: java.lang.Throwable -> L9d
            kotlinx.coroutines.flow.Flow r4 = kotlinx.coroutines.flow.FlowKt.scan(r4, r7, r8)     // Catch: java.lang.Throwable -> L9d
            com.oplus.systemui.plugins.qs.customize.data.repo.SepMemTileConfigRepository$initFlow$2$2 r7 = new com.oplus.systemui.plugins.qs.customize.data.repo.SepMemTileConfigRepository$initFlow$2$2     // Catch: java.lang.Throwable -> L9d
            r7.<init>(r5, r6)     // Catch: java.lang.Throwable -> L9d
            kotlinx.coroutines.flow.Flow r4 = kotlinx.coroutines.flow.FlowKt.onEach(r4, r7)     // Catch: java.lang.Throwable -> L9d
            kotlinx.coroutines.CoroutineScope r7 = r10.mainScope     // Catch: java.lang.Throwable -> L9d
            r0.L$0 = r11     // Catch: java.lang.Throwable -> L9d
            r0.L$1 = r10     // Catch: java.lang.Throwable -> L9d
            r0.I$0 = r2     // Catch: java.lang.Throwable -> L9d
            r0.I$1 = r3     // Catch: java.lang.Throwable -> L9d
            r0.label = r5     // Catch: java.lang.Throwable -> L9d
            java.lang.Object r0 = kotlinx.coroutines.flow.FlowKt.stateIn(r4, r7, r0)     // Catch: java.lang.Throwable -> L9d
            if (r0 != r1) goto L8e
        L8d:
            return r1
        L8e:
            r9 = r0
            r0 = r11
            r11 = r9
        L91:
            kotlinx.coroutines.flow.StateFlow r11 = (kotlinx.coroutines.flow.StateFlow) r11     // Catch: java.lang.Throwable -> L36
            java.lang.String r1 = "SepMemTileConfigRepository-tileConfigs"
            kotlinx.coroutines.flow.StateFlow r11 = com.android.app.tracing.coroutines.flow.FlowExtKt.traceAs(r11, r1)     // Catch: java.lang.Throwable -> L36
            r10._tileConfigs = r11     // Catch: java.lang.Throwable -> L36
            r11 = r0
            goto La0
        L9d:
            r10 = move-exception
            r0 = r11
            goto La4
        La0:
            r11.unlock(r6)
            goto La8
        La4:
            r0.unlock(r6)
            throw r10
        La8:
            kotlin.Unit r10 = kotlin.Unit.INSTANCE
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.plugins.qs.customize.data.repo.SepMemTileConfigRepository.initFlow(kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    @Override // com.oplus.systemui.plugins.qs.customize.data.repo.ISepTileConfigRepository, com.oplus.systemui.plugins.qs.customize.data.repo.ISepTileConfigCtrlAB
    public Object moveTile(List<String> list, int i, Loc loc, boolean z, Continuation continuation) {
        return this.$$delegate_2.moveTile(list, i, loc, z, continuation);
    }

    @Override // com.oplus.systemui.plugins.qs.customize.data.repo.ISepTileConfigRepository, com.oplus.systemui.plugins.qs.customize.data.repo.ISepTileConfigCtrlAB
    public Object operateTiles(List<? extends TileSpecOperate> list, Continuation continuation) {
        return this.$$delegate_2.operateTiles(list, continuation);
    }

    public final Object persistAllToSrcRepo(Continuation continuation) {
        Object objEmit = this.changeEvents.emit(new AnonymousClass2(), continuation);
        return objEmit == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objEmit : Unit.INSTANCE;
    }

    @Override // com.oplus.systemui.plugins.qs.customize.data.repo.ISepTileConfigRepository, com.oplus.systemui.plugins.qs.customize.data.repo.ISepTileConfigCtrlAB
    public Object prependDefault(Continuation continuation) {
        return this.$$delegate_2.prependDefault(continuation);
    }

    @Override // com.oplus.systemui.plugins.qs.customize.data.repo.ISepTileConfigRepository, com.oplus.systemui.plugins.qs.customize.data.repo.ISepTileConfigCtrlAB
    public Object reconcileRestore(String str, boolean z, Set<String> set, Set<String> set2, Continuation continuation) {
        return this.$$delegate_2.reconcileRestore(str, z, set, set2, continuation);
    }

    @Override // com.oplus.systemui.plugins.qs.customize.data.repo.ISepTileConfigRepository, com.oplus.systemui.plugins.qs.customize.data.repo.ISepTileConfigCtrlA
    public Object removeEmptyPage(Continuation continuation) {
        return this.$$delegate_0.removeEmptyPage(continuation);
    }

    @Override // com.oplus.systemui.plugins.qs.customize.data.repo.ISepTileConfigRepository, com.oplus.systemui.plugins.qs.customize.data.repo.ISepTileConfigCtrlAB
    public Object removeTiles(Collection<String> collection, Continuation continuation) {
        return this.$$delegate_2.removeTiles(collection, continuation);
    }

    @Override // com.oplus.systemui.plugins.qs.customize.data.repo.ISepTileConfigRepository, com.oplus.systemui.plugins.qs.customize.data.repo.ISepTileConfigCtrlAB
    public Object restoreTileConfig(List<TileConfig> list, List<TileConfig> list2, boolean z, Continuation continuation) {
        return this.$$delegate_2.restoreTileConfig(list, list2, z, continuation);
    }

    @Override // com.oplus.systemui.plugins.qs.customize.data.repo.ISepTileConfigRepository, com.oplus.systemui.plugins.qs.customize.data.repo.ISepTileConfigCtrlAB
    public Object setTileConfigs(List<TileConfig> list, List<TileConfig> list2, Continuation continuation) {
        return this.$$delegate_2.setTileConfigs(list, list2, continuation);
    }

    @Override // com.oplus.systemui.plugins.qs.customize.data.repo.ISepTileConfigRepository, com.oplus.systemui.plugins.qs.customize.data.repo.ISepTileConfigCtrlAB
    public Object setTiles(List<String> list, Continuation continuation) {
        return this.$$delegate_2.setTiles(list, continuation);
    }

    @Override // com.oplus.systemui.plugins.qs.customize.data.repo.ISepTileConfigRepository, com.oplus.systemui.plugins.qs.customize.data.repo.ISepTileConfigCtrlAB
    public Object swapTile(String str, String str2, boolean z, Continuation continuation) {
        return this.$$delegate_2.swapTile(str, str2, z, continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.oplus.systemui.plugins.qs.customize.data.repo.ISepTileConfigRepository, com.oplus.systemui.plugins.qs.customize.data.repo.ISepTileConfigFlow
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object tileConfigs(kotlin.coroutines.Continuation r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof com.oplus.systemui.plugins.qs.customize.data.repo.SepMemTileConfigRepository.C21451
            if (r0 == 0) goto L13
            r0 = r6
            com.oplus.systemui.plugins.qs.customize.data.repo.SepMemTileConfigRepository$tileConfigs$1 r0 = (com.oplus.systemui.plugins.qs.customize.data.repo.SepMemTileConfigRepository.C21451) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.oplus.systemui.plugins.qs.customize.data.repo.SepMemTileConfigRepository$tileConfigs$1 r0 = new com.oplus.systemui.plugins.qs.customize.data.repo.SepMemTileConfigRepository$tileConfigs$1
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
            kotlinx.coroutines.flow.StateFlow r5 = r5._tileConfigs
            if (r5 != 0) goto L41
            return r3
        L41:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.plugins.qs.customize.data.repo.SepMemTileConfigRepository.tileConfigs(kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // com.oplus.systemui.plugins.qs.customize.data.repo.ISepTileConfigRepository, com.oplus.systemui.plugins.qs.customize.data.repo.ISepTileConfigCtrlA
    public Object dragItem(int i, Loc loc, boolean z, Continuation continuation) {
        return this.$$delegate_0.dragItem(i, loc, z, continuation);
    }
}

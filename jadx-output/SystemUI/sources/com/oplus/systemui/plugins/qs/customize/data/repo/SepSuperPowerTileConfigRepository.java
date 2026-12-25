package com.oplus.systemui.plugins.qs.customize.data.repo;

import com.android.systemui.plugins.qs.TileSpecOperate;
import com.oplus.systemui.plugins.qs.Dumpable;
import com.oplus.systemui.plugins.qs.customize.data.model.GridInfoEntity;
import com.oplus.systemui.plugins.qs.customize.data.model.TileConfig;
import com.oplus.systemui.plugins.qs.customize.data.repo.changeaction.BaseAction;
import com.oplus.systemui.plugins.qs.customize.data.repo.changeaction.OperateTile;
import java.io.PrintWriter;
import java.util.List;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.SharedFlowKt;
import kotlinx.coroutines.flow.StateFlow;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class SepSuperPowerTileConfigRepository implements Dumpable {
    public static final Companion Companion = new Companion();
    private static final String TAG = "SepSuperPowerTileConfigRepository";
    private final MutableSharedFlow changeEvents = SharedFlowKt.MutableSharedFlow$default(0, 10, null, 5);
    private final CoroutineScope mainScope;
    private final SepDefaultTileSpecRepository sepDefaultTileSpecRepo;
    private final SepStaticTileConfigRepository staticTileConfigRepo;
    public StateFlow superPowerSaveTileUiConfigs;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.plugins.qs.customize.data.repo.SepSuperPowerTileConfigRepository$loadSuperPowerSaveTilesFromDefault$1, reason: invalid class name */
    /* loaded from: classes8.dex */
    final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        int I$1;
        int I$2;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        Object L$8;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SepSuperPowerTileConfigRepository.this.loadSuperPowerSaveTilesFromDefault(this);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.plugins.qs.customize.data.repo.SepSuperPowerTileConfigRepository$superPowerSaveTileConfigs$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes8.dex */
    final class C21551 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public C21551(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SepSuperPowerTileConfigRepository.this.superPowerSaveTileConfigs(this);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.plugins.qs.customize.data.repo.SepSuperPowerTileConfigRepository$superPowerSaveTileConfigs$2, reason: invalid class name */
    /* loaded from: classes8.dex */
    final class AnonymousClass2 extends SuspendLambda implements Function3 {
        final /* synthetic */ GridInfoEntity $gridInfo;
        /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(GridInfoEntity gridInfoEntity, Continuation continuation) {
            super(3, continuation);
            this.$gridInfo = gridInfoEntity;
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$gridInfo, (Continuation) obj3);
            anonymousClass2.L$0 = (Pair) obj;
            anonymousClass2.L$1 = (BaseAction) obj2;
            return anonymousClass2.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Pair pair = (Pair) this.L$0;
            BaseAction baseAction = (BaseAction) this.L$1;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                    return obj;
                }
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            List<TileConfig> list = (List) pair.getFirst();
            GridInfoEntity gridInfoEntity = this.$gridInfo;
            List<TileConfig> list2 = (List) pair.getSecond();
            this.L$0 = SpillingKt.nullOutSpilledVariable(pair);
            this.L$1 = SpillingKt.nullOutSpilledVariable(baseAction);
            this.label = 1;
            Object objApply = baseAction.apply(list, gridInfoEntity, list2, this);
            return objApply == coroutine_suspended ? coroutine_suspended : objApply;
        }
    }

    public SepSuperPowerTileConfigRepository(SepDefaultTileSpecRepository sepDefaultTileSpecRepository, SepStaticTileConfigRepository sepStaticTileConfigRepository, CoroutineScope coroutineScope) {
        this.sepDefaultTileSpecRepo = sepDefaultTileSpecRepository;
        this.staticTileConfigRepo = sepStaticTileConfigRepository;
        this.mainScope = coroutineScope;
    }

    @Override // com.oplus.systemui.plugins.qs.Dumpable
    public void dump(PrintWriter printWriter, String[] strArr) {
        printWriter.println("  superPowerSaveModeTileSpecs: " + this.sepDefaultTileSpecRepo.getSuperPowerSaveModeTileSpecs());
        StateFlow stateFlow = this.superPowerSaveTileUiConfigs;
        if (stateFlow == null) {
            stateFlow = null;
        }
        printWriter.println("  superPowerSaveTileUiConfigs: " + stateFlow);
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x013e  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0199  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x01f9  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:29:0x0110 -> B:30:0x0114). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:41:0x01d5 -> B:42:0x01dc). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object loadSuperPowerSaveTilesFromDefault(kotlin.coroutines.jvm.internal.ContinuationImpl r24) {
        /*
            Method dump skipped, instructions count: 546
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.plugins.qs.customize.data.repo.SepSuperPowerTileConfigRepository.loadSuperPowerSaveTilesFromDefault(kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    public final Object operateTiles(List<? extends TileSpecOperate> list, Continuation continuation) {
        Object objEmit = this.changeEvents.emit(new OperateTile(list, true), continuation);
        return objEmit == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objEmit : Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0093 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0094 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object superPowerSaveTileConfigs(kotlin.coroutines.Continuation r8) {
        /*
            r7 = this;
            boolean r0 = r8 instanceof com.oplus.systemui.plugins.qs.customize.data.repo.SepSuperPowerTileConfigRepository.C21551
            if (r0 == 0) goto L13
            r0 = r8
            com.oplus.systemui.plugins.qs.customize.data.repo.SepSuperPowerTileConfigRepository$superPowerSaveTileConfigs$1 r0 = (com.oplus.systemui.plugins.qs.customize.data.repo.SepSuperPowerTileConfigRepository.C21551) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.oplus.systemui.plugins.qs.customize.data.repo.SepSuperPowerTileConfigRepository$superPowerSaveTileConfigs$1 r0 = new com.oplus.systemui.plugins.qs.customize.data.repo.SepSuperPowerTileConfigRepository$superPowerSaveTileConfigs$1
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 0
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L43
            if (r2 == r5) goto L3f
            if (r2 != r4) goto L39
            java.lang.Object r1 = r0.L$2
            com.oplus.systemui.plugins.qs.customize.data.repo.SepSuperPowerTileConfigRepository r1 = (com.oplus.systemui.plugins.qs.customize.data.repo.SepSuperPowerTileConfigRepository) r1
            java.lang.Object r2 = r0.L$1
            com.oplus.systemui.plugins.qs.customize.data.model.GridInfoEntity r2 = (com.oplus.systemui.plugins.qs.customize.data.model.GridInfoEntity) r2
            java.lang.Object r0 = r0.L$0
            kotlin.Pair r0 = (kotlin.Pair) r0
            kotlin.ResultKt.throwOnFailure(r8)
            goto L85
        L39:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r7)
            return r3
        L3f:
            kotlin.ResultKt.throwOnFailure(r8)
            goto L53
        L43:
            kotlin.ResultKt.throwOnFailure(r8)
            kotlinx.coroutines.flow.StateFlow r8 = r7.superPowerSaveTileUiConfigs
            if (r8 != 0) goto L8f
            r0.label = r5
            java.lang.Object r8 = r7.loadSuperPowerSaveTilesFromDefault(r0)
            if (r8 != r1) goto L53
            goto L83
        L53:
            kotlin.Pair r8 = (kotlin.Pair) r8
            com.oplus.systemui.plugins.qs.customize.data.model.GridInfoEntity r2 = new com.oplus.systemui.plugins.qs.customize.data.model.GridInfoEntity
            r5 = 0
            r6 = 4
            r2.<init>(r5, r6, r6)
            kotlinx.coroutines.flow.MutableSharedFlow r5 = r7.changeEvents
            com.oplus.systemui.plugins.qs.customize.data.repo.SepSuperPowerTileConfigRepository$superPowerSaveTileConfigs$2 r6 = new com.oplus.systemui.plugins.qs.customize.data.repo.SepSuperPowerTileConfigRepository$superPowerSaveTileConfigs$2
            r6.<init>(r2, r3)
            kotlinx.coroutines.flow.Flow r5 = kotlinx.coroutines.flow.FlowKt.scan(r5, r8, r6)
            kotlinx.coroutines.flow.Flow r5 = kotlinx.coroutines.flow.FlowKt.distinctUntilChanged(r5)
            kotlinx.coroutines.CoroutineScope r6 = r7.mainScope
            java.lang.Object r8 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r8)
            r0.L$0 = r8
            java.lang.Object r8 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r2)
            r0.L$1 = r8
            r0.L$2 = r7
            r0.label = r4
            java.lang.Object r8 = kotlinx.coroutines.flow.FlowKt.stateIn(r5, r6, r0)
            if (r8 != r1) goto L84
        L83:
            return r1
        L84:
            r1 = r7
        L85:
            kotlinx.coroutines.flow.StateFlow r8 = (kotlinx.coroutines.flow.StateFlow) r8
            java.lang.String r0 = "SepSuperPowerTileConfigRepository-superPowerSaveTileUiConfigs"
            kotlinx.coroutines.flow.StateFlow r8 = com.android.app.tracing.coroutines.flow.FlowExtKt.traceAs(r8, r0)
            r1.superPowerSaveTileUiConfigs = r8
        L8f:
            kotlinx.coroutines.flow.StateFlow r7 = r7.superPowerSaveTileUiConfigs
            if (r7 != 0) goto L94
            return r3
        L94:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.plugins.qs.customize.data.repo.SepSuperPowerTileConfigRepository.superPowerSaveTileConfigs(kotlin.coroutines.Continuation):java.lang.Object");
    }
}

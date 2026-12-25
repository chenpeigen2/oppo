package com.oplus.systemui.plugins.qs.customize.data.repo;

import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import com.android.app.tracing.coroutines.flow.FlowExtKt;
import com.android.systemui.plugins.qs.SepTileSpecRepository;
import com.oplus.systemui.plugins.qs.Dumpable;
import com.oplus.systemui.plugins.qs.customize.SeparateQsTileListLogBuffer;
import com.oplus.systemui.plugins.qs.customize.data.repo.SepUserTileConfigRepository;
import com.oplusos.systemui.common.util.LogUtil;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Function;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.SharedFlowKt;
import kotlinx.coroutines.flow.StateFlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class SepTileConfigRepository implements Dumpable {
    public static final Companion Companion = new Companion();
    private static final String TAG = "SepTileConfigRepository";
    private final CoroutineDispatcher bgDispatcher;
    private final SepEditDBTileRepository dbTileRepository;
    private final SepTileSpecRepository innerTileSpecRepository;
    private final SepUserTileConfigRepository.Factory sepUserTileRepository;
    private final SeparateQsTileListLogBuffer separateQsTileLogger;
    private final Flow specialModeState;
    private final MutableStateFlow superPowerState;
    private final SepSuperPowerTileConfigRepository superPowerTileConfigRepository;
    private final ConcurrentHashMap<Integer, SepUserTileConfigRepository> userTileRepositories = new ConcurrentHashMap<>();
    private final SepWellBeingTileConfigRepository wellBeingTileConfigRepository;
    private final MutableStateFlow willBeingState;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.plugins.qs.customize.data.repo.SepTileConfigRepository$ensureUserTileConfigRepository$1, reason: invalid class name */
    /* loaded from: classes4.dex */
    public final class AnonymousClass1 implements Function {
        public /* synthetic */ int $userId;
        public /* synthetic */ SepTileConfigRepository this$0;

        @Override // java.util.function.Function
        public final Object apply(Object obj) {
            return ((SepUserTileConfigRepository_Factory_Impl) this.this$0.sepUserTileRepository).create(this.$userId, SharedFlowKt.MutableSharedFlow$default(0, 10, null, 5));
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.plugins.qs.customize.data.repo.SepTileConfigRepository$tileConfig$1, reason: invalid class name and case insensitive filesystem */
    final class C21571 extends ContinuationImpl {
        int I$0;
        int label;
        /* synthetic */ Object result;

        public C21571(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SepTileConfigRepository.this.tileConfig(0, this);
        }
    }

    public SepTileConfigRepository(SepUserTileConfigRepository.Factory factory, SepSuperPowerTileConfigRepository sepSuperPowerTileConfigRepository, SepWellBeingTileConfigRepository sepWellBeingTileConfigRepository, SepEditDBTileRepository sepEditDBTileRepository, CoroutineDispatcher coroutineDispatcher, SeparateQsTileListLogBuffer separateQsTileListLogBuffer) {
        this.sepUserTileRepository = factory;
        this.superPowerTileConfigRepository = sepSuperPowerTileConfigRepository;
        this.wellBeingTileConfigRepository = sepWellBeingTileConfigRepository;
        this.dbTileRepository = sepEditDBTileRepository;
        this.bgDispatcher = coroutineDispatcher;
        this.separateQsTileLogger = separateQsTileListLogBuffer;
        Boolean bool = Boolean.FALSE;
        MutableStateFlow mutableStateFlowTraceAs = FlowExtKt.traceAs(StateFlowKt.MutableStateFlow(bool), "SepTileConfigRepository-superPowerState");
        this.superPowerState = mutableStateFlowTraceAs;
        MutableStateFlow mutableStateFlowTraceAs2 = FlowExtKt.traceAs(StateFlowKt.MutableStateFlow(bool), "SepTileConfigRepository-willBeingState");
        this.willBeingState = mutableStateFlowTraceAs2;
        this.specialModeState = FlowExtKt.traceAs(FlowKt.distinctUntilChanged(FlowKt.combine(mutableStateFlowTraceAs, mutableStateFlowTraceAs2, SepTileConfigRepository$specialModeState$3.INSTANCE)), "SepTileConfigRepository-specialModeState");
        SepTileConfigRepository$innerTileSpecRepository$1 sepTileConfigRepository$innerTileSpecRepository$1 = new SepTileConfigRepository$innerTileSpecRepository$1();
        sepTileConfigRepository$innerTileSpecRepository$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.innerTileSpecRepository = sepTileConfigRepository$innerTileSpecRepository$1;
    }

    public static final Object access$removeUserTileConfigRepository(int i, SepTileConfigRepository sepTileConfigRepository, Continuation continuation) {
        LogUtil.i$default(LogUtil.TAG_QS, TAG, ListPopupWindow$$ExternalSyntheticOutline0.m(i, "removeUserTileConfigRepository: "), null, 8);
        sepTileConfigRepository.userTileRepositories.remove(Boxing.boxInt(i));
        Object objWithContext = BuildersKt.withContext(sepTileConfigRepository.bgDispatcher, new SepTileConfigRepository$removeUserTileConfigRepository$2(i, sepTileConfigRepository, null), continuation);
        return objWithContext == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
    }

    @Override // com.oplus.systemui.plugins.qs.Dumpable
    public void dump(PrintWriter printWriter, String[] strArr) {
        printWriter.println("SepTileConfigRepository:");
        Iterator<Map.Entry<Integer, SepUserTileConfigRepository>> it = this.userTileRepositories.entrySet().iterator();
        while (it.hasNext()) {
            it.next().getValue().dump(printWriter, strArr);
        }
    }

    public final SepUserTileConfigRepository ensureUserTileConfigRepository(int i) {
        ConcurrentHashMap<Integer, SepUserTileConfigRepository> concurrentHashMap = this.userTileRepositories;
        Integer numValueOf = Integer.valueOf(i);
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        anonymousClass1.$userId = i;
        VarHandle.storeStoreFence();
        return concurrentHashMap.computeIfAbsent(numValueOf, anonymousClass1);
    }

    public final SepTileSpecRepository getInnerTileSpecRepository() {
        return this.innerTileSpecRepository;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object tileConfig(int r6, kotlin.coroutines.Continuation r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof com.oplus.systemui.plugins.qs.customize.data.repo.SepTileConfigRepository.C21571
            if (r0 == 0) goto L13
            r0 = r7
            com.oplus.systemui.plugins.qs.customize.data.repo.SepTileConfigRepository$tileConfig$1 r0 = (com.oplus.systemui.plugins.qs.customize.data.repo.SepTileConfigRepository.C21571) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.oplus.systemui.plugins.qs.customize.data.repo.SepTileConfigRepository$tileConfig$1 r0 = new com.oplus.systemui.plugins.qs.customize.data.repo.SepTileConfigRepository$tileConfig$1
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L30
            if (r2 != r4) goto L2a
            kotlin.ResultKt.throwOnFailure(r7)
            goto L42
        L2a:
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r5)
            return r3
        L30:
            kotlin.ResultKt.throwOnFailure(r7)
            com.oplus.systemui.plugins.qs.customize.data.repo.SepUserTileConfigRepository r7 = r5.ensureUserTileConfigRepository(r6)
            r0.I$0 = r6
            r0.label = r4
            java.lang.Object r7 = r7.tileConfigs(r0)
            if (r7 != r1) goto L42
            return r1
        L42:
            kotlinx.coroutines.flow.StateFlow r7 = (kotlinx.coroutines.flow.StateFlow) r7
            kotlinx.coroutines.flow.Flow r6 = r5.specialModeState
            com.oplus.systemui.plugins.qs.customize.data.repo.SepTileConfigRepository$tileConfig$$inlined$flatMapLatest$1 r0 = new com.oplus.systemui.plugins.qs.customize.data.repo.SepTileConfigRepository$tileConfig$$inlined$flatMapLatest$1
            r0.<init>(r3, r5, r7)
            kotlinx.coroutines.flow.Flow r5 = kotlinx.coroutines.flow.FlowKt.transformLatest(r6, r0)
            java.lang.String r6 = "SepTileConfigRepository-specialModeState"
            kotlinx.coroutines.flow.Flow r5 = com.android.app.tracing.coroutines.flow.FlowExtKt.traceAs(r5, r6)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.plugins.qs.customize.data.repo.SepTileConfigRepository.tileConfig(int, kotlin.coroutines.Continuation):java.lang.Object");
    }
}

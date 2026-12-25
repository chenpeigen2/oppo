package com.android.systemui.qs.panels.domain.interactor;

import com.android.systemui.lifecycle.ExclusiveActivatable;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.qs.pipeline.domain.interactor.CurrentTilesInteractor;
import com.android.systemui.util.kotlin.FlowKt;
import java.lang.invoke.VarHandle;
import java.util.Set;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class DynamicIconTilesInteractor extends ExclusiveActivatable {
    private static final Companion Companion = new Companion();

    @Deprecated
    public static final String LOG_BUFFER_DELETED_TILES_RESIZED_TAG = "RemovedTiles";
    private final CurrentTilesInteractor currentTilesInteractor;
    private final IconTilesInteractor iconTilesInteractor;
    private final LogBuffer logBuffer;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Factory {
        DynamicIconTilesInteractor create();
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.qs.panels.domain.interactor.DynamicIconTilesInteractor$onActivated$5, reason: invalid class name */
    final class AnonymousClass5 extends SuspendLambda implements Function2 {
        /* synthetic */ Object L$0;
        int label;

        public AnonymousClass5(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass5 anonymousClass5 = DynamicIconTilesInteractor.this.new AnonymousClass5(continuation);
            anonymousClass5.L$0 = obj;
            return anonymousClass5;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass5) create((Set) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Set set = (Set) this.L$0;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            DynamicIconTilesInteractor.access$logChange(DynamicIconTilesInteractor.this, set);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.qs.panels.domain.interactor.DynamicIconTilesInteractor$onActivated$6, reason: invalid class name */
    public final class AnonymousClass6 implements FlowCollector {
        public /* synthetic */ DynamicIconTilesInteractor this$0;

        @Override // kotlinx.coroutines.flow.FlowCollector
        public final Object emit(Object obj, Continuation continuation) {
            this.this$0.iconTilesInteractor.removeLargeTiles((Set) obj);
            return Unit.INSTANCE;
        }
    }

    public DynamicIconTilesInteractor(IconTilesInteractor iconTilesInteractor, CurrentTilesInteractor currentTilesInteractor, LogBuffer logBuffer) {
        this.iconTilesInteractor = iconTilesInteractor;
        this.currentTilesInteractor = currentTilesInteractor;
        this.logBuffer = logBuffer;
    }

    public static final void access$logChange(DynamicIconTilesInteractor dynamicIconTilesInteractor, Set set) {
        LogBuffer logBuffer = dynamicIconTilesInteractor.logBuffer;
        LogLevel logLevel = LogLevel.DEBUG;
        DynamicIconTilesInteractor$$ExternalSyntheticLambda0 dynamicIconTilesInteractor$$ExternalSyntheticLambda0 = new DynamicIconTilesInteractor$$ExternalSyntheticLambda0();
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain(LOG_BUFFER_DELETED_TILES_RESIZED_TAG, logLevel, dynamicIconTilesInteractor$$ExternalSyntheticLambda0, null);
        logMessageObtain.setStr1(set.toString());
        logBuffer.commit(logMessageObtain);
    }

    @Override // com.android.systemui.lifecycle.ExclusiveActivatable
    public Object onActivated(Continuation continuation) {
        Flow flowPairwise = FlowKt.pairwise(this.currentTilesInteractor.getUserAndTiles());
        DynamicIconTilesInteractor$onActivated$$inlined$map$1 dynamicIconTilesInteractor$onActivated$$inlined$map$1 = new DynamicIconTilesInteractor$onActivated$$inlined$map$1(1);
        dynamicIconTilesInteractor$onActivated$$inlined$map$1.$this_unsafeTransform$inlined = flowPairwise;
        VarHandle.storeStoreFence();
        DynamicIconTilesInteractor$onActivated$$inlined$map$1 dynamicIconTilesInteractor$onActivated$$inlined$map$12 = new DynamicIconTilesInteractor$onActivated$$inlined$map$1(0);
        dynamicIconTilesInteractor$onActivated$$inlined$map$12.$this_unsafeTransform$inlined = dynamicIconTilesInteractor$onActivated$$inlined$map$1;
        VarHandle.storeStoreFence();
        DynamicIconTilesInteractor$onActivated$$inlined$map$1 dynamicIconTilesInteractor$onActivated$$inlined$map$13 = new DynamicIconTilesInteractor$onActivated$$inlined$map$1(2);
        dynamicIconTilesInteractor$onActivated$$inlined$map$13.$this_unsafeTransform$inlined = dynamicIconTilesInteractor$onActivated$$inlined$map$12;
        VarHandle.storeStoreFence();
        Flow flowOnEach = kotlinx.coroutines.flow.FlowKt.onEach(dynamicIconTilesInteractor$onActivated$$inlined$map$13, new AnonymousClass5(null));
        AnonymousClass6 anonymousClass6 = new AnonymousClass6();
        anonymousClass6.this$0 = this;
        VarHandle.storeStoreFence();
        Object objCollect = flowOnEach.collect(anonymousClass6, continuation);
        return objCollect == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
    }
}

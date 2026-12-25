package com.oplus.systemui.scenario.host.impl.domain.binder;

import androidx.compose.runtime.snapshots.SnapshotStateList;
import com.oplus.systemui.scenario.host.impl.domain.viewmodel.PrivacyScenarioDialogViewModel;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.Regex$$ExternalSyntheticBUOutline0;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.SharedFlow;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
final class ScenarioDialogViewBinder$HomeScenarioHeader$1$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ SnapshotStateList $localTipsQueue;
    final /* synthetic */ PrivacyScenarioDialogViewModel $viewModel;
    int label;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.scenario.host.impl.domain.binder.ScenarioDialogViewBinder$HomeScenarioHeader$1$1$1, reason: invalid class name */
    public final class AnonymousClass1 implements FlowCollector {
        public /* synthetic */ SnapshotStateList $localTipsQueue;

        @Override // kotlinx.coroutines.flow.FlowCollector
        public final Object emit(Object obj, Continuation continuation) {
            this.$localTipsQueue.add((String) obj);
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScenarioDialogViewBinder$HomeScenarioHeader$1$1(PrivacyScenarioDialogViewModel privacyScenarioDialogViewModel, SnapshotStateList snapshotStateList, Continuation continuation) {
        super(2, continuation);
        this.$viewModel = privacyScenarioDialogViewModel;
        this.$localTipsQueue = snapshotStateList;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new ScenarioDialogViewBinder$HomeScenarioHeader$1$1(this.$viewModel, this.$localTipsQueue, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ScenarioDialogViewBinder$HomeScenarioHeader$1$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            SharedFlow headerTips = this.$viewModel.getHeaderTips();
            SnapshotStateList snapshotStateList = this.$localTipsQueue;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1();
            anonymousClass1.$localTipsQueue = snapshotStateList;
            VarHandle.storeStoreFence();
            this.label = 1;
            if (headerTips.collect(anonymousClass1, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
        }
        Regex$$ExternalSyntheticBUOutline0.m$1();
        return null;
    }
}

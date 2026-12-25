package com.oplus.systemui.statusbar.notification.helper;

import com.android.systemui.statusbar.notification.headsup.HeadsUpManager;
import com.oplus.systemui.notification.base.OplusPanelViewInteractor;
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
import kotlinx.coroutines.flow.StateFlow;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
final class PrivacyHelperImpl$monitorCallback$1$onSystemReady$5 extends SuspendLambda implements Function2 {
    int label;
    final /* synthetic */ PrivacyHelperImpl this$0;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.statusbar.notification.helper.PrivacyHelperImpl$monitorCallback$1$onSystemReady$5$1, reason: invalid class name */
    /* loaded from: classes2.dex */
    public final class AnonymousClass1 implements FlowCollector {
        public /* synthetic */ PrivacyHelperImpl this$0;

        @Override // kotlinx.coroutines.flow.FlowCollector
        public final Object emit(Object obj, Continuation continuation) {
            ((Boolean) obj).getClass();
            PrivacyHelperImpl privacyHelperImpl = this.this$0;
            if (((HeadsUpManager) privacyHelperImpl.headsUpManager.get()).hasNotifications()) {
                privacyHelperImpl.notifyAppEncryptListener();
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PrivacyHelperImpl$monitorCallback$1$onSystemReady$5(PrivacyHelperImpl privacyHelperImpl, Continuation continuation) {
        super(2, continuation);
        this.this$0 = privacyHelperImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new PrivacyHelperImpl$monitorCallback$1$onSystemReady$5(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((PrivacyHelperImpl$monitorCallback$1$onSystemReady$5) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            StateFlow stateFlowIsVisibility = ((OplusPanelViewInteractor) this.this$0.oplusPanelViewInteractor.get()).isVisibility();
            PrivacyHelperImpl privacyHelperImpl = this.this$0;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1();
            anonymousClass1.this$0 = privacyHelperImpl;
            VarHandle.storeStoreFence();
            this.label = 1;
            if (stateFlowIsVisibility.collect(anonymousClass1, this) == coroutine_suspended) {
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

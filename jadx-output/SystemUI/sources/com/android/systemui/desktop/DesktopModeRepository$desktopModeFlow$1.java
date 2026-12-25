package com.android.systemui.desktop;

import com.android.systemui.kairos.BuildScopeKt;
import com.android.wm.shell.desktopmode.api.DesktopMode;
import java.lang.invoke.VarHandle;
import java.util.concurrent.Executor;
import java.util.function.Function;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.Regex$$ExternalSyntheticBUOutline0;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.channels.ProducerScope;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharingStarted;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class DesktopModeRepository$desktopModeFlow$1 implements Function {
    public /* synthetic */ CoroutineScope $backgroundScope;
    public /* synthetic */ Executor $uiBackgroundExecutor;
    public /* synthetic */ DesktopModeRepository this$0;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.desktop.DesktopModeRepository$desktopModeFlow$1$1, reason: invalid class name */
    /* loaded from: classes6.dex */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ DesktopMode $dm;
        final /* synthetic */ Executor $uiBackgroundExecutor;
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;
        final /* synthetic */ DesktopModeRepository this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(DesktopMode desktopMode, Executor executor, DesktopModeRepository desktopModeRepository, Continuation continuation) {
            super(2, continuation);
            this.$dm = desktopMode;
            this.$uiBackgroundExecutor = executor;
            this.this$0 = desktopModeRepository;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$dm, this.$uiBackgroundExecutor, this.this$0, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((ProducerScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            ProducerScope producerScope = (ProducerScope) this.L$0;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                DesktopModeRepository desktopModeRepository = this.this$0;
                DesktopModeRepository$desktopModeFlow$1$1$deskChangeListener$1 desktopModeRepository$desktopModeFlow$1$1$deskChangeListener$1 = new DesktopModeRepository$desktopModeFlow$1$1$deskChangeListener$1();
                desktopModeRepository$desktopModeFlow$1$1$deskChangeListener$1.this$0 = desktopModeRepository;
                desktopModeRepository$desktopModeFlow$1$1$deskChangeListener$1.$$this$callbackFlow = producerScope;
                VarHandle.storeStoreFence();
                this.$dm.addDeskChangeListener(desktopModeRepository$desktopModeFlow$1$1$deskChangeListener$1, this.$uiBackgroundExecutor);
                DesktopMode desktopMode = this.$dm;
                DesktopModeRepository$desktopModeFlow$1$1$$ExternalSyntheticLambda0 desktopModeRepository$desktopModeFlow$1$1$$ExternalSyntheticLambda0 = new DesktopModeRepository$desktopModeFlow$1$1$$ExternalSyntheticLambda0();
                desktopModeRepository$desktopModeFlow$1$1$$ExternalSyntheticLambda0.f$0 = desktopMode;
                desktopModeRepository$desktopModeFlow$1$1$$ExternalSyntheticLambda0.f$1 = desktopModeRepository$desktopModeFlow$1$1$deskChangeListener$1;
                VarHandle.storeStoreFence();
                this.L$0 = SpillingKt.nullOutSpilledVariable(producerScope);
                this.L$1 = SpillingKt.nullOutSpilledVariable(desktopModeRepository$desktopModeFlow$1$1$deskChangeListener$1);
                this.label = 1;
                if (BuildScopeKt.awaitClose(desktopModeRepository$desktopModeFlow$1$1$$ExternalSyntheticLambda0, this) == coroutine_suspended) {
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

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        return FlowKt.stateIn(FlowKt.callbackFlow(new AnonymousClass1((DesktopMode) obj, this.$uiBackgroundExecutor, this.this$0, null)), this.$backgroundScope, SharingStarted.Companion.getEagerly(), this.this$0.displayDesktopState);
    }
}

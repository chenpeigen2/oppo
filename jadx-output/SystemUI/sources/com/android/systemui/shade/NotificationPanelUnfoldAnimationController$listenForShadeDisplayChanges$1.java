package com.android.systemui.shade;

import com.android.systemui.shade.domain.interactor.ShadeDisplaysInteractor;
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
/* loaded from: classes6.dex */
final class NotificationPanelUnfoldAnimationController$listenForShadeDisplayChanges$1 extends SuspendLambda implements Function2 {
    int label;
    final /* synthetic */ NotificationPanelUnfoldAnimationController this$0;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.shade.NotificationPanelUnfoldAnimationController$listenForShadeDisplayChanges$1$1, reason: invalid class name */
    public final class AnonymousClass1 implements FlowCollector {
        public /* synthetic */ NotificationPanelUnfoldAnimationController this$0;

        @Override // kotlinx.coroutines.flow.FlowCollector
        public final Object emit(Object obj, Continuation continuation) {
            this.this$0.getScopedProgressProvider().setReadyToHandleTransition(((Number) obj).intValue() == 0);
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NotificationPanelUnfoldAnimationController$listenForShadeDisplayChanges$1(NotificationPanelUnfoldAnimationController notificationPanelUnfoldAnimationController, Continuation continuation) {
        super(2, continuation);
        this.this$0 = notificationPanelUnfoldAnimationController;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new NotificationPanelUnfoldAnimationController$listenForShadeDisplayChanges$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((NotificationPanelUnfoldAnimationController$listenForShadeDisplayChanges$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            this.this$0.getScopedProgressProvider().setReadyToHandleTransition(((Number) ((ShadeDisplaysInteractor) this.this$0.shadeDisplaysInteractor.get()).getDisplayId().getValue()).intValue() == 0);
            StateFlow displayId = ((ShadeDisplaysInteractor) this.this$0.shadeDisplaysInteractor.get()).getDisplayId();
            NotificationPanelUnfoldAnimationController notificationPanelUnfoldAnimationController = this.this$0;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1();
            anonymousClass1.this$0 = notificationPanelUnfoldAnimationController;
            VarHandle.storeStoreFence();
            this.label = 1;
            if (displayId.collect(anonymousClass1, this) == coroutine_suspended) {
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

package com.android.systemui.screencapture.domain.interactor;

import com.android.systemui.screencapture.common.ScreenCaptureComponent;
import com.android.systemui.screencapture.common.ScreenCaptureReleasable;
import com.android.systemui.screencapture.common.shared.model.ScreenCaptureType;
import java.util.Set;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.flow.FlowCollector;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class ScreenCaptureComponentInteractor$initializeForType$5 implements FlowCollector {
    public /* synthetic */ ScreenCaptureType $type;
    public /* synthetic */ ScreenCaptureComponentInteractor this$0;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.screencapture.domain.interactor.ScreenCaptureComponentInteractor$initializeForType$5$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        int I$0;
        /* synthetic */ Object L$0;
        Object L$1;
        int label;

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(2, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((ScreenCaptureComponent) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            ScreenCaptureComponent screenCaptureComponent = (ScreenCaptureComponent) this.L$0;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                if (screenCaptureComponent != null) {
                    Set<ScreenCaptureReleasable> setScreenCaptureReleasableSet = screenCaptureComponent.screenCaptureReleasableSet();
                    this.L$0 = SpillingKt.nullOutSpilledVariable(screenCaptureComponent);
                    this.L$1 = screenCaptureComponent;
                    this.I$0 = 0;
                    this.label = 1;
                    Object objCoroutineScope = CoroutineScopeKt.coroutineScope(new ScreenCaptureComponentInteractorKt$withLogOnTimeout$2(new ScreenCaptureComponentInteractorKt$releaseAll$3(setScreenCaptureReleasableSet, null), ScreenCaptureComponentInteractorKt.releasablesTimeout, new ScreenCaptureComponentInteractorKt$$ExternalSyntheticLambda0(0), null), this);
                    if (objCoroutineScope != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                        objCoroutineScope = Unit.INSTANCE;
                    }
                    if (objCoroutineScope != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                        objCoroutineScope = Unit.INSTANCE;
                    }
                    if (objCoroutineScope == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                return null;
            }
            if (i != 1) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            screenCaptureComponent = (ScreenCaptureComponent) this.L$1;
            ResultKt.throwOnFailure(obj);
            CoroutineScopeKt.cancel(screenCaptureComponent.coroutineScope(), null);
            return null;
        }
    }

    @Override // kotlinx.coroutines.flow.FlowCollector
    public final Object emit(Object obj, Continuation continuation) {
        Object objUpdate;
        return (!((Boolean) obj).booleanValue() && (objUpdate = this.this$0.repository.update(this.$type, new AnonymousClass1(2, null), continuation)) == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) ? objUpdate : Unit.INSTANCE;
    }
}

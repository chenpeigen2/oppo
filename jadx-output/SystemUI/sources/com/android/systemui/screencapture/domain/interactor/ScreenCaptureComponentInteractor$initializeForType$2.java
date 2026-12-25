package com.android.systemui.screencapture.domain.interactor;

import com.android.systemui.coroutines.TracingKt;
import com.android.systemui.screencapture.common.ScreenCaptureComponent;
import com.android.systemui.screencapture.common.ScreenCaptureStartable;
import com.android.systemui.screencapture.common.shared.model.ScreenCaptureType;
import com.android.systemui.screencapture.common.shared.model.ScreenCaptureUiState;
import com.android.systemui.screencapture.data.repository.ScreenCaptureComponentRepository;
import java.util.Set;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScopeKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
final class ScreenCaptureComponentInteractor$initializeForType$2 extends SuspendLambda implements Function2 {
    final /* synthetic */ ScreenCaptureType $type;
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ ScreenCaptureComponentInteractor this$0;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.screencapture.domain.interactor.ScreenCaptureComponentInteractor$initializeForType$2$1, reason: invalid class name */
    /* loaded from: classes6.dex */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ ScreenCaptureUiState $it;
        final /* synthetic */ ScreenCaptureType $type;
        int I$0;
        int I$1;
        /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        final /* synthetic */ ScreenCaptureComponentInteractor this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(ScreenCaptureComponentInteractor screenCaptureComponentInteractor, ScreenCaptureType screenCaptureType, ScreenCaptureUiState screenCaptureUiState, Continuation continuation) {
            super(2, continuation);
            this.this$0 = screenCaptureComponentInteractor;
            this.$type = screenCaptureType;
            this.$it = screenCaptureUiState;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, this.$type, this.$it, continuation);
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
            if (i != 0) {
                if (i != 1) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ScreenCaptureComponent screenCaptureComponent2 = (ScreenCaptureComponent) this.L$2;
                ResultKt.throwOnFailure(obj);
                return screenCaptureComponent2;
            }
            ResultKt.throwOnFailure(obj);
            if (screenCaptureComponent != null) {
                return screenCaptureComponent;
            }
            ScreenCaptureComponentInteractor screenCaptureComponentInteractor = this.this$0;
            ScreenCaptureType screenCaptureType = this.$type;
            ScreenCaptureUiState screenCaptureUiState = this.$it;
            ScreenCaptureComponent screenCaptureComponentBuild = screenCaptureComponentInteractor.componentBuilder.setScope(CoroutineScopeKt.CoroutineScope(screenCaptureComponentInteractor.dispatcherContext.plus(TracingKt.newTracingContext("ScreenCaptureScope_" + screenCaptureType)))).setParameters(((ScreenCaptureUiState.Visible) screenCaptureUiState).getParameters()).build();
            Set<ScreenCaptureStartable> setScreenCaptureStartableSet = screenCaptureComponentBuild.screenCaptureStartableSet();
            this.L$0 = SpillingKt.nullOutSpilledVariable(screenCaptureComponent);
            this.L$1 = SpillingKt.nullOutSpilledVariable(screenCaptureComponentInteractor);
            this.L$2 = screenCaptureComponentBuild;
            this.L$3 = SpillingKt.nullOutSpilledVariable(screenCaptureComponentBuild);
            this.I$0 = 0;
            this.I$1 = 0;
            this.label = 1;
            Object objCoroutineScope = CoroutineScopeKt.coroutineScope(new ScreenCaptureComponentInteractorKt$withLogOnTimeout$2(new ScreenCaptureComponentInteractorKt$startAll$3(setScreenCaptureStartableSet, null), ScreenCaptureComponentInteractorKt.startablesTimeout, new ScreenCaptureComponentInteractorKt$$ExternalSyntheticLambda0(1), null), this);
            if (objCoroutineScope != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                objCoroutineScope = Unit.INSTANCE;
            }
            if (objCoroutineScope != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                objCoroutineScope = Unit.INSTANCE;
            }
            return objCoroutineScope == coroutine_suspended ? coroutine_suspended : screenCaptureComponentBuild;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScreenCaptureComponentInteractor$initializeForType$2(ScreenCaptureComponentInteractor screenCaptureComponentInteractor, ScreenCaptureType screenCaptureType, Continuation continuation) {
        super(2, continuation);
        this.this$0 = screenCaptureComponentInteractor;
        this.$type = screenCaptureType;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        ScreenCaptureComponentInteractor$initializeForType$2 screenCaptureComponentInteractor$initializeForType$2 = new ScreenCaptureComponentInteractor$initializeForType$2(this.this$0, this.$type, continuation);
        screenCaptureComponentInteractor$initializeForType$2.L$0 = obj;
        return screenCaptureComponentInteractor$initializeForType$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ScreenCaptureComponentInteractor$initializeForType$2) create((ScreenCaptureUiState) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ScreenCaptureUiState screenCaptureUiState = (ScreenCaptureUiState) this.L$0;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            if (screenCaptureUiState instanceof ScreenCaptureUiState.Visible) {
                ScreenCaptureComponentRepository screenCaptureComponentRepository = this.this$0.repository;
                ScreenCaptureType screenCaptureType = this.$type;
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, screenCaptureType, screenCaptureUiState, null);
                this.L$0 = SpillingKt.nullOutSpilledVariable(screenCaptureUiState);
                this.label = 1;
                if (screenCaptureComponentRepository.update(screenCaptureType, anonymousClass1, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
        } else {
            if (i != 1) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }
}

package com.android.systemui.shade.domain.interactor;

import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.compose.animation.scene.TransitionKey;
import com.android.systemui.keyguard.shared.model.KeyguardState;
import com.android.systemui.scene.domain.interactor.SceneInteractor;
import com.android.systemui.scene.shared.model.Scenes;
import com.android.systemui.scene.shared.model.TransitionKeys;
import com.android.systemui.shade.data.repository.ShadeRepository;
import kotlin.Deprecated;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.StateFlow;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ShadeLockscreenInteractorImpl implements ShadeLockscreenInteractor {
    private final CoroutineScope backgroundScope;
    private final CoroutineDispatcher mainDispatcher;
    private final SceneInteractor sceneInteractor;
    private final ShadeInteractor shadeInteractor;
    private final StateFlow udfpsTransitionToFullShadeProgress;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.shade.domain.interactor.ShadeLockscreenInteractorImpl$transitionToExpandedShade$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ long $delay;
        int label;
        final /* synthetic */ ShadeLockscreenInteractorImpl this$0;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.shade.domain.interactor.ShadeLockscreenInteractorImpl$transitionToExpandedShade$1$1, reason: invalid class name and collision with other inner class name */
        final class C04391 extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ ShadeLockscreenInteractorImpl this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C04391(ShadeLockscreenInteractorImpl shadeLockscreenInteractorImpl, Continuation continuation) {
                super(2, continuation);
                this.this$0 = shadeLockscreenInteractorImpl;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new C04391(this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((C04391) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
                this.this$0.shadeInteractor.expandNotificationsShade("ShadeLockscreenInteractorImpl.transitionToExpandedShade", null);
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(long j, ShadeLockscreenInteractorImpl shadeLockscreenInteractorImpl, Continuation continuation) {
            super(2, continuation);
            this.$delay = j;
            this.this$0 = shadeLockscreenInteractorImpl;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass1(this.$delay, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x003f, code lost:
        
            if (kotlinx.coroutines.BuildersKt.withContext(r7, r1, r6) == r0) goto L15;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
            /*
                r6 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r6.label
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L1d
                if (r1 == r3) goto L19
                if (r1 != r2) goto L12
                kotlin.ResultKt.throwOnFailure(r7)
                goto L42
            L12:
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                okio.Path$$ExternalSyntheticBUOutline0.m$1(r6)
                r6 = 0
                return r6
            L19:
                kotlin.ResultKt.throwOnFailure(r7)
                goto L2b
            L1d:
                kotlin.ResultKt.throwOnFailure(r7)
                long r4 = r6.$delay
                r6.label = r3
                java.lang.Object r7 = kotlinx.coroutines.DelayKt.delay(r4, r6)
                if (r7 != r0) goto L2b
                goto L41
            L2b:
                com.android.systemui.shade.domain.interactor.ShadeLockscreenInteractorImpl r7 = r6.this$0
                kotlinx.coroutines.CoroutineDispatcher r7 = com.android.systemui.shade.domain.interactor.ShadeLockscreenInteractorImpl.access$getMainDispatcher$p(r7)
                com.android.systemui.shade.domain.interactor.ShadeLockscreenInteractorImpl$transitionToExpandedShade$1$1 r1 = new com.android.systemui.shade.domain.interactor.ShadeLockscreenInteractorImpl$transitionToExpandedShade$1$1
                com.android.systemui.shade.domain.interactor.ShadeLockscreenInteractorImpl r3 = r6.this$0
                r4 = 0
                r1.<init>(r3, r4)
                r6.label = r2
                java.lang.Object r6 = kotlinx.coroutines.BuildersKt.withContext(r7, r1, r6)
                if (r6 != r0) goto L42
            L41:
                return r0
            L42:
                kotlin.Unit r6 = kotlin.Unit.INSTANCE
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.shade.domain.interactor.ShadeLockscreenInteractorImpl.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public ShadeLockscreenInteractorImpl(CoroutineDispatcher coroutineDispatcher, CoroutineScope coroutineScope, ShadeInteractor shadeInteractor, SceneInteractor sceneInteractor, ShadeRepository shadeRepository) {
        this.mainDispatcher = coroutineDispatcher;
        this.backgroundScope = coroutineScope;
        this.shadeInteractor = shadeInteractor;
        this.sceneInteractor = sceneInteractor;
        this.udfpsTransitionToFullShadeProgress = shadeRepository.getUdfpsTransitionToFullShadeProgress();
    }

    @Override // com.android.systemui.shade.domain.interactor.ShadeLockscreenInteractor
    public final void blockExpansionForCurrentTouch() {
    }

    @Override // com.android.systemui.shade.domain.interactor.ShadeLockscreenInteractor
    public final boolean enableKeyguardClockDragAnim() {
        return false;
    }

    @Override // com.android.systemui.shade.domain.interactor.ShadeLockscreenInteractor
    public final void expandToNotifications() {
        this.shadeInteractor.expandNotificationsShade("ShadeLockscreenInteractorImpl.expandToNotifications", null);
    }

    @Override // com.android.systemui.shade.domain.interactor.ShadeLockscreenInteractor
    public /* bridge */ /* synthetic */ float getEmptyDragAmount() {
        return super.getEmptyDragAmount();
    }

    @Override // com.android.systemui.shade.domain.interactor.ShadeLockscreenInteractor
    public StateFlow getUdfpsTransitionToFullShadeProgress() {
        return this.udfpsTransitionToFullShadeProgress;
    }

    @Override // com.android.systemui.shade.domain.interactor.ShadeLockscreenInteractor
    public final boolean isExpanded() {
        return ((Boolean) this.shadeInteractor.isAnyExpanded().getValue()).booleanValue();
    }

    @Override // com.android.systemui.shade.domain.interactor.ShadeLockscreenInteractor
    public final void resetViewGroupFade() {
    }

    @Override // com.android.systemui.shade.domain.interactor.ShadeLockscreenInteractor
    public final void resetViews(boolean z) {
        ShadeInteractor shadeInteractor = this.shadeInteractor;
        TransitionKey instant = TransitionKeys.INSTANCE.getInstant();
        if (z) {
            instant = null;
        }
        BaseShadeInteractor.collapseQuickSettingsShade$default(shadeInteractor, "ShadeLockscreenInteractorImpl.resetViews", instant, 4);
    }

    @Override // com.android.systemui.shade.domain.interactor.ShadeLockscreenInteractor
    public void setBlockClockDragFlag(boolean z) {
    }

    @Override // com.android.systemui.shade.domain.interactor.ShadeLockscreenInteractor
    public void setEmptyDragAmount(float f) {
    }

    @Override // com.android.systemui.shade.domain.interactor.ShadeLockscreenInteractor
    @Deprecated
    public void setKeyguardStatusBarAlpha(float f) {
    }

    @Override // com.android.systemui.shade.domain.interactor.ShadeLockscreenInteractor
    @Deprecated
    public void setOverStretchAmount(float f) {
    }

    @Override // com.android.systemui.shade.domain.interactor.ShadeLockscreenInteractor
    @Deprecated
    public void setPulsing(boolean z) {
    }

    @Override // com.android.systemui.shade.domain.interactor.ShadeLockscreenInteractor
    public final void showAodUi() {
        SceneInteractor.changeScene$default(this.sceneInteractor, Scenes.Lockscreen, "showAodUi", null, KeyguardState.AOD, false, null, 52);
    }

    @Override // com.android.systemui.shade.domain.interactor.ShadeLockscreenInteractor
    public final void transitionToExpandedShade(long j) {
        CoroutineTracingKt.launchTraced$default(this.backgroundScope, null, null, null, new AnonymousClass1(j, this, null), 7);
    }
}

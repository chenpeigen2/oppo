package com.android.systemui.biometrics;

import android.util.Log;
import com.android.systemui.shade.domain.interactor.ShadeInteractor;
import dagger.Lazy;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.StateFlow;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class AuthDialogPanelInteractionDetector {
    private final CoroutineScope scope;
    private Job shadeExpansionCollectorJob;
    private final Lazy shadeInteractorLazy;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.biometrics.AuthDialogPanelInteractionDetector$enable$1, reason: invalid class name */
    /* loaded from: classes6.dex */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ Runnable $onShadeInteraction;
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.biometrics.AuthDialogPanelInteractionDetector$enable$1$1, reason: invalid class name and collision with other inner class name */
        final class C00831 extends SuspendLambda implements Function2 {
            /* synthetic */ boolean Z$0;
            int label;

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                C00831 c00831 = new C00831(2, continuation);
                c00831.Z$0 = ((Boolean) obj).booleanValue();
                return c00831;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                Boolean bool = (Boolean) obj;
                bool.booleanValue();
                return ((C00831) create(bool, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                boolean z = this.Z$0;
                IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    return Boxing.boxBoolean(z);
                }
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(Runnable runnable, Continuation continuation) {
            super(2, continuation);
            this.$onShadeInteraction = runnable;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return AuthDialogPanelInteractionDetector.this.new AnonymousClass1(this.$onShadeInteraction, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Log.i("AuthDialogPanelInteractionDetector", "Enable detector");
                StateFlow stateFlowIsUserInteracting = ((ShadeInteractor) AuthDialogPanelInteractionDetector.this.shadeInteractorLazy.get()).isUserInteracting();
                C00831 c00831 = new C00831(2, null);
                this.label = 1;
                if (FlowKt.first(stateFlowIsUserInteracting, c00831, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
            }
            Log.i("AuthDialogPanelInteractionDetector", "Detector detected shade interaction");
            this.$onShadeInteraction.run();
            return Unit.INSTANCE;
        }
    }

    public static Unit $r8$lambda$7yp_4R57dRqBmUrqHq3U4d9Fgs4(AuthDialogPanelInteractionDetector authDialogPanelInteractionDetector) {
        authDialogPanelInteractionDetector.shadeExpansionCollectorJob = null;
        return Unit.INSTANCE;
    }

    public AuthDialogPanelInteractionDetector(CoroutineScope coroutineScope, Lazy lazy) {
        this.scope = coroutineScope;
        this.shadeInteractorLazy = lazy;
    }

    public final void disable() {
        Log.i("AuthDialogPanelInteractionDetector", "Disable detector");
        Job job = this.shadeExpansionCollectorJob;
        if (job != null) {
            Job.Key key = Job.Key;
            job.cancel(null);
        }
    }

    public final void enable(Runnable runnable) {
        if (this.shadeExpansionCollectorJob != null) {
            Log.e("AuthDialogPanelInteractionDetector", "Already enabled");
            return;
        }
        if (((Boolean) ((ShadeInteractor) this.shadeInteractorLazy.get()).isUserInteracting().getValue()).booleanValue()) {
            Log.e("AuthDialogPanelInteractionDetector", "isUserInteracting already true, skipping enable");
            return;
        }
        Job jobLaunch$default = BuildersKt.launch$default(this.scope, null, null, new AnonymousClass1(runnable, null), 3);
        this.shadeExpansionCollectorJob = jobLaunch$default;
        if (jobLaunch$default != null) {
            AuthDialogPanelInteractionDetector$$ExternalSyntheticLambda0 authDialogPanelInteractionDetector$$ExternalSyntheticLambda0 = new AuthDialogPanelInteractionDetector$$ExternalSyntheticLambda0();
            authDialogPanelInteractionDetector$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            jobLaunch$default.invokeOnCompletion(authDialogPanelInteractionDetector$$ExternalSyntheticLambda0);
        }
    }
}

package com.android.systemui.keyguard;

import android.util.Log;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.systemui.CoreStartable;
import com.android.systemui.keyguard.domain.interactor.KeyguardTransitionInteractor;
import com.android.systemui.keyguard.shared.model.KeyguardState;
import com.android.systemui.scene.shared.model.Scenes;
import com.android.systemui.utils.GlobalWindowManager;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class ResourceTrimmer implements CoreStartable {
    public static final Companion Companion = new Companion();
    private static final String LOG_TAG = "ResourceTrimmer";
    private final CoroutineScope applicationScope;
    private final CoroutineDispatcher bgDispatcher;
    private final GlobalWindowManager globalWindowManager;
    private final KeyguardTransitionInteractor keyguardTransitionInteractor;
    private final KeyguardUnlockAnimationController keyguardUnlockAnimationController;
    private final OplusKeyguardViewMediatorEx oplusKeyguardViewMediatorEx;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.keyguard.ResourceTrimmer$start$1, reason: invalid class name */
    /* loaded from: classes3.dex */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.keyguard.ResourceTrimmer$start$1$2, reason: invalid class name */
        /* loaded from: classes.dex */
        public final class AnonymousClass2 implements FlowCollector {
            public /* synthetic */ ResourceTrimmer this$0;

            @Override // kotlinx.coroutines.flow.FlowCollector
            public final Object emit(Object obj, Continuation continuation) {
                ((Boolean) obj).getClass();
                ResourceTrimmer.access$onKeyguardGone(this.this$0);
                return Unit.INSTANCE;
            }
        }

        public AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return ResourceTrimmer.this.new AnonymousClass1(continuation);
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
                Flow flowIsFinishedIn = ResourceTrimmer.this.keyguardTransitionInteractor.isFinishedIn(Scenes.Gone, KeyguardState.GONE);
                ResourceTrimmer resourceTrimmer = ResourceTrimmer.this;
                AnonymousClass2 anonymousClass2 = new AnonymousClass2();
                anonymousClass2.this$0 = resourceTrimmer;
                VarHandle.storeStoreFence();
                this.label = 1;
                ResourceTrimmer$start$1$invokeSuspend$$inlined$filter$1$2 resourceTrimmer$start$1$invokeSuspend$$inlined$filter$1$2 = new ResourceTrimmer$start$1$invokeSuspend$$inlined$filter$1$2();
                resourceTrimmer$start$1$invokeSuspend$$inlined$filter$1$2.$this_unsafeFlow = anonymousClass2;
                VarHandle.storeStoreFence();
                Object objCollect = flowIsFinishedIn.collect(resourceTrimmer$start$1$invokeSuspend$$inlined$filter$1$2, this);
                if (objCollect != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    objCollect = Unit.INSTANCE;
                }
                if (objCollect == coroutine_suspended) {
                    return coroutine_suspended;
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

    public ResourceTrimmer(KeyguardTransitionInteractor keyguardTransitionInteractor, GlobalWindowManager globalWindowManager, CoroutineScope coroutineScope, CoroutineDispatcher coroutineDispatcher, KeyguardUnlockAnimationController keyguardUnlockAnimationController, OplusKeyguardViewMediatorEx oplusKeyguardViewMediatorEx) {
        this.keyguardTransitionInteractor = keyguardTransitionInteractor;
        this.globalWindowManager = globalWindowManager;
        this.applicationScope = coroutineScope;
        this.bgDispatcher = coroutineDispatcher;
        this.keyguardUnlockAnimationController = keyguardUnlockAnimationController;
        this.oplusKeyguardViewMediatorEx = oplusKeyguardViewMediatorEx;
    }

    public static final void access$onKeyguardGone(ResourceTrimmer resourceTrimmer) {
        resourceTrimmer.getClass();
        ResourceTrimmer$onKeyguardGone$runnable$1 resourceTrimmer$onKeyguardGone$runnable$1 = ResourceTrimmer$onKeyguardGone$runnable$1.INSTANCE;
        if (resourceTrimmer.oplusKeyguardViewMediatorEx.tryDeferTrimMemoryForOneShot(resourceTrimmer$onKeyguardGone$runnable$1)) {
            Log.i(LOG_TAG, "defer trimMemory to OneShotAnimController");
        } else if (resourceTrimmer.keyguardUnlockAnimationController.getSurfaceBehindEntryAnimator().isRunning()) {
            resourceTrimmer.keyguardUnlockAnimationController.setSurfaceBehindEntryAnimationEndRunnable(resourceTrimmer$onKeyguardGone$runnable$1);
        } else {
            resourceTrimmer$onKeyguardGone$runnable$1.run();
        }
    }

    @Override // com.android.systemui.CoreStartable
    public final void start() {
        Log.d(LOG_TAG, "Resource trimmer registered.");
        CoroutineTracingKt.launchTraced$default(this.applicationScope, null, this.bgDispatcher, null, new AnonymousClass1(null), 5);
    }
}

package com.android.systemui.dreams;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.animation.Interpolator;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.RepeatOnLifecycleKt;
import com.android.app.animation.Interpolators;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.dream.lowlight.util.TruncatedInterpolator;
import com.android.systemui.ambient.statusbar.ui.AmbientStatusBarView;
import com.android.systemui.ambient.statusbar.ui.AmbientStatusBarViewController;
import com.android.systemui.complication.ComplicationHostViewController;
import com.android.systemui.complication.ComplicationLayoutParams;
import com.android.systemui.dreams.ui.viewmodel.DreamViewModel;
import com.android.systemui.lifecycle.RepeatWhenAttachedKt;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.core.Logger;
import com.android.systemui.statusbar.BlurUtils;
import com.android.systemui.statusbar.CrossFadeHelper;
import java.lang.invoke.VarHandle;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.function.Consumer;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DisposableHandle;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class DreamOverlayAnimationsController {
    public static final Companion Companion = new Companion();
    private static final String TAG = "DreamOverlayAnimationsController";
    private final DreamViewModel dreamViewModel;
    private final Logger logger;
    private Animator mAnimator;
    private final BlurUtils mBlurUtils;
    private final ComplicationHostViewController mComplicationHostViewController;
    private Map<Integer, Float> mCurrentAlphaAtPosition = new LinkedHashMap();
    public float mCurrentBlurRadius;
    public final int mDreamBlurRadius;
    public final long mDreamInBlurAnimDurationMs;
    public final long mDreamInComplicationsAnimDurationMs;
    public final int mDreamInTranslationYDistance;
    public final long mDreamInTranslationYDurationMs;
    private DisposableHandle mLifecycleFlowHandle;
    private final DreamOverlayStateController mOverlayStateController;
    private final AmbientStatusBarViewController mStatusBarViewController;
    public View view;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.dreams.DreamOverlayAnimationsController$init$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function3 {
        private /* synthetic */ Object L$0;
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.dreams.DreamOverlayAnimationsController$init$1$1, reason: invalid class name and collision with other inner class name */
        final class C01821 extends SuspendLambda implements Function2 {
            private /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ DreamOverlayAnimationsController this$0;

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            /* renamed from: com.android.systemui.dreams.DreamOverlayAnimationsController$init$1$1$1, reason: invalid class name and collision with other inner class name */
            final class C01831 extends SuspendLambda implements Function2 {
                int label;
                final /* synthetic */ DreamOverlayAnimationsController this$0;

                /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
                /* renamed from: com.android.systemui.dreams.DreamOverlayAnimationsController$init$1$1$1$1, reason: invalid class name and collision with other inner class name */
                public final class C01841 implements FlowCollector {
                    public final /* synthetic */ int $r8$classId;
                    public /* synthetic */ DreamOverlayAnimationsController this$0;

                    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
                    /* renamed from: com.android.systemui.dreams.DreamOverlayAnimationsController$init$1$1$1$1$1, reason: invalid class name and collision with other inner class name */
                    public final class C01851 implements Consumer {
                        public /* synthetic */ float $px;
                        public final /* synthetic */ int $r8$classId;
                        public /* synthetic */ DreamOverlayAnimationsController this$0;

                        public /* synthetic */ C01851(int i) {
                            this.$r8$classId = i;
                        }

                        @Override // java.util.function.Consumer
                        public final void accept(Object obj) {
                            switch (this.$r8$classId) {
                                case 0:
                                    DreamOverlayAnimationsController.access$setElementsTranslationYAtPosition(this.this$0, this.$px, ((Number) obj).intValue());
                                    break;
                                case 1:
                                    DreamOverlayAnimationsController.access$setElementsTranslationXAtPosition(this.this$0, this.$px, ((Number) obj).intValue());
                                    break;
                                default:
                                    DreamOverlayAnimationsController.access$setElementsAlphaAtPosition(this.this$0, this.$px, ((Number) obj).intValue(), true);
                                    break;
                            }
                        }
                    }

                    public /* synthetic */ C01841(int i) {
                        this.$r8$classId = i;
                    }

                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public final Object emit(Object obj, Continuation continuation) {
                        int i = 0;
                        switch (this.$r8$classId) {
                            case 0:
                                float fFloatValue = ((Number) obj).floatValue();
                                DreamOverlayAnimationsController dreamOverlayAnimationsController = this.this$0;
                                C01851 c01851 = new C01851(i);
                                c01851.this$0 = dreamOverlayAnimationsController;
                                c01851.$px = fFloatValue;
                                VarHandle.storeStoreFence();
                                ComplicationLayoutParams.iteratePositions(c01851, 3);
                                break;
                            case 1:
                                float fFloatValue2 = ((Number) obj).floatValue();
                                DreamOverlayAnimationsController dreamOverlayAnimationsController2 = this.this$0;
                                C01851 c018512 = new C01851(1);
                                c018512.this$0 = dreamOverlayAnimationsController2;
                                c018512.$px = fFloatValue2;
                                VarHandle.storeStoreFence();
                                ComplicationLayoutParams.iteratePositions(c018512, 3);
                                break;
                            case 2:
                                float fFloatValue3 = ((Number) obj).floatValue();
                                DreamOverlayAnimationsController dreamOverlayAnimationsController3 = this.this$0;
                                C01851 c018513 = new C01851(2);
                                c018513.this$0 = dreamOverlayAnimationsController3;
                                c018513.$px = fFloatValue3;
                                VarHandle.storeStoreFence();
                                ComplicationLayoutParams.iteratePositions(c018513, 3);
                                break;
                            default:
                                this.this$0.mOverlayStateController.setExitAnimationsRunning(false);
                                break;
                        }
                        return Unit.INSTANCE;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C01831(DreamOverlayAnimationsController dreamOverlayAnimationsController, Continuation continuation) {
                    super(2, continuation);
                    this.this$0 = dreamOverlayAnimationsController;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new C01831(this.this$0, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ((C01831) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        Flow dreamOverlayTranslationY = this.this$0.dreamViewModel.getDreamOverlayTranslationY();
                        DreamOverlayAnimationsController dreamOverlayAnimationsController = this.this$0;
                        C01841 c01841 = new C01841(0);
                        c01841.this$0 = dreamOverlayAnimationsController;
                        VarHandle.storeStoreFence();
                        this.label = 1;
                        if (dreamOverlayTranslationY.collect(c01841, this) == coroutine_suspended) {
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

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            /* renamed from: com.android.systemui.dreams.DreamOverlayAnimationsController$init$1$1$2, reason: invalid class name */
            final class AnonymousClass2 extends SuspendLambda implements Function2 {
                int label;
                final /* synthetic */ DreamOverlayAnimationsController this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass2(DreamOverlayAnimationsController dreamOverlayAnimationsController, Continuation continuation) {
                    super(2, continuation);
                    this.this$0 = dreamOverlayAnimationsController;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new AnonymousClass2(this.this$0, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.label;
                    int i2 = 1;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        Flow dreamOverlayTranslationX = this.this$0.dreamViewModel.getDreamOverlayTranslationX();
                        DreamOverlayAnimationsController dreamOverlayAnimationsController = this.this$0;
                        C01831.C01841 c01841 = new C01831.C01841(i2);
                        c01841.this$0 = dreamOverlayAnimationsController;
                        VarHandle.storeStoreFence();
                        this.label = 1;
                        if (dreamOverlayTranslationX.collect(c01841, this) == coroutine_suspended) {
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

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            /* renamed from: com.android.systemui.dreams.DreamOverlayAnimationsController$init$1$1$3, reason: invalid class name */
            final class AnonymousClass3 extends SuspendLambda implements Function2 {
                int label;
                final /* synthetic */ DreamOverlayAnimationsController this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass3(DreamOverlayAnimationsController dreamOverlayAnimationsController, Continuation continuation) {
                    super(2, continuation);
                    this.this$0 = dreamOverlayAnimationsController;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new AnonymousClass3(this.this$0, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ((AnonymousClass3) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        Flow dreamOverlayAlpha = this.this$0.dreamViewModel.getDreamOverlayAlpha();
                        DreamOverlayAnimationsController dreamOverlayAnimationsController = this.this$0;
                        C01831.C01841 c01841 = new C01831.C01841(2);
                        c01841.this$0 = dreamOverlayAnimationsController;
                        VarHandle.storeStoreFence();
                        this.label = 1;
                        if (dreamOverlayAlpha.collect(c01841, this) == coroutine_suspended) {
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

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            /* renamed from: com.android.systemui.dreams.DreamOverlayAnimationsController$init$1$1$4, reason: invalid class name */
            final class AnonymousClass4 extends SuspendLambda implements Function2 {
                int label;
                final /* synthetic */ DreamOverlayAnimationsController this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass4(DreamOverlayAnimationsController dreamOverlayAnimationsController, Continuation continuation) {
                    super(2, continuation);
                    this.this$0 = dreamOverlayAnimationsController;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new AnonymousClass4(this.this$0, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ((AnonymousClass4) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        Flow transitionEnded = this.this$0.dreamViewModel.getTransitionEnded();
                        DreamOverlayAnimationsController dreamOverlayAnimationsController = this.this$0;
                        C01831.C01841 c01841 = new C01831.C01841(3);
                        c01841.this$0 = dreamOverlayAnimationsController;
                        VarHandle.storeStoreFence();
                        this.label = 1;
                        if (transitionEnded.collect(c01841, this) == coroutine_suspended) {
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

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C01821(DreamOverlayAnimationsController dreamOverlayAnimationsController, Continuation continuation) {
                super(2, continuation);
                this.this$0 = dreamOverlayAnimationsController;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                C01821 c01821 = new C01821(this.this$0, continuation);
                c01821.L$0 = obj;
                return c01821;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((C01821) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
                IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
                CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new C01831(this.this$0, null), 7);
                CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new AnonymousClass2(this.this$0, null), 7);
                CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new AnonymousClass3(this.this$0, null), 7);
                CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new AnonymousClass4(this.this$0, null), 7);
                return Unit.INSTANCE;
            }
        }

        public AnonymousClass1(Continuation continuation) {
            super(3, continuation);
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            AnonymousClass1 anonymousClass1 = DreamOverlayAnimationsController.this.new AnonymousClass1((Continuation) obj3);
            anonymousClass1.L$0 = (LifecycleOwner) obj;
            return anonymousClass1.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            LifecycleOwner lifecycleOwner = (LifecycleOwner) this.L$0;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Lifecycle.State state = Lifecycle.State.CREATED;
                C01821 c01821 = new C01821(DreamOverlayAnimationsController.this, null);
                this.L$0 = SpillingKt.nullOutSpilledVariable(lifecycleOwner);
                this.label = 1;
                if (RepeatOnLifecycleKt.repeatOnLifecycle(lifecycleOwner, state, c01821, this) == coroutine_suspended) {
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

    public DreamOverlayAnimationsController(BlurUtils blurUtils, ComplicationHostViewController complicationHostViewController, AmbientStatusBarViewController ambientStatusBarViewController, DreamOverlayStateController dreamOverlayStateController, int i, DreamViewModel dreamViewModel, long j, long j2, int i2, long j3, LogBuffer logBuffer) {
        this.mBlurUtils = blurUtils;
        this.mComplicationHostViewController = complicationHostViewController;
        this.mStatusBarViewController = ambientStatusBarViewController;
        this.mOverlayStateController = dreamOverlayStateController;
        this.mDreamBlurRadius = i;
        this.dreamViewModel = dreamViewModel;
        this.mDreamInBlurAnimDurationMs = j;
        this.mDreamInComplicationsAnimDurationMs = j2;
        this.mDreamInTranslationYDistance = i2;
        this.mDreamInTranslationYDurationMs = j3;
        this.logger = new Logger(logBuffer, TAG);
    }

    public static final void access$setElementsAlphaAtPosition(DreamOverlayAnimationsController dreamOverlayAnimationsController, float f, int i, boolean z) {
        dreamOverlayAnimationsController.mCurrentAlphaAtPosition.put(Integer.valueOf(i), Float.valueOf(f));
        for (View view : dreamOverlayAnimationsController.mComplicationHostViewController.getViewsAtPosition(i)) {
            if (z) {
                CrossFadeHelper.fadeOut(view, 1.0f - f, false);
            } else {
                CrossFadeHelper.fadeIn(view, f, false);
            }
        }
        if (i == 1) {
            AmbientStatusBarViewController ambientStatusBarViewController = dreamOverlayAnimationsController.mStatusBarViewController;
            ambientStatusBarViewController.updateVisibility$7();
            if (((AmbientStatusBarView) ambientStatusBarViewController.mView).getVisibility() != 0) {
                return;
            }
            View view2 = ambientStatusBarViewController.mView;
            if (z) {
                CrossFadeHelper.fadeOut(view2, 1.0f - f, false);
            } else {
                CrossFadeHelper.fadeIn(view2, f, false);
            }
        }
    }

    public static final void access$setElementsTranslationXAtPosition(DreamOverlayAnimationsController dreamOverlayAnimationsController, float f, int i) {
        Iterator it = dreamOverlayAnimationsController.mComplicationHostViewController.getViewsAtPosition(i).iterator();
        while (it.hasNext()) {
            ((View) it.next()).setTranslationX(f);
        }
    }

    public static final void access$setElementsTranslationYAtPosition(DreamOverlayAnimationsController dreamOverlayAnimationsController, float f, int i) {
        Iterator it = dreamOverlayAnimationsController.mComplicationHostViewController.getViewsAtPosition(i).iterator();
        while (it.hasNext()) {
            ((View) it.next()).setTranslationY(f);
        }
        if (i == 1) {
            dreamOverlayAnimationsController.mStatusBarViewController.setTranslationY(f);
        }
    }

    public static Animator alphaAnimator$default(DreamOverlayAnimationsController dreamOverlayAnimationsController, float f, float f2, long j, int i, Interpolator interpolator, int i2) {
        if ((i2 & 16) != 0) {
            i = 3;
        }
        if ((i2 & 32) != 0) {
            interpolator = Interpolators.LINEAR;
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(f, f2);
        valueAnimatorOfFloat.setDuration(j);
        valueAnimatorOfFloat.setStartDelay(0L);
        valueAnimatorOfFloat.setInterpolator(interpolator);
        DreamOverlayAnimationsController$alphaAnimator$1$1 dreamOverlayAnimationsController$alphaAnimator$1$1 = new DreamOverlayAnimationsController$alphaAnimator$1$1();
        dreamOverlayAnimationsController$alphaAnimator$1$1.$positions = i;
        dreamOverlayAnimationsController$alphaAnimator$1$1.this$0 = dreamOverlayAnimationsController;
        dreamOverlayAnimationsController$alphaAnimator$1$1.$to = f2;
        dreamOverlayAnimationsController$alphaAnimator$1$1.$from = f;
        VarHandle.storeStoreFence();
        valueAnimatorOfFloat.addUpdateListener(dreamOverlayAnimationsController$alphaAnimator$1$1);
        return valueAnimatorOfFloat;
    }

    public static Animator translationYAnimator$default(DreamOverlayAnimationsController dreamOverlayAnimationsController, float f, float f2, long j, Interpolator interpolator, int i) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(f, f2);
        valueAnimatorOfFloat.setDuration(j);
        valueAnimatorOfFloat.setStartDelay(0L);
        valueAnimatorOfFloat.setInterpolator(interpolator);
        DreamOverlayAnimationsController$translationYAnimator$1$1 dreamOverlayAnimationsController$translationYAnimator$1$1 = new DreamOverlayAnimationsController$translationYAnimator$1$1();
        dreamOverlayAnimationsController$translationYAnimator$1$1.this$0 = dreamOverlayAnimationsController;
        VarHandle.storeStoreFence();
        valueAnimatorOfFloat.addUpdateListener(dreamOverlayAnimationsController$translationYAnimator$1$1);
        return valueAnimatorOfFloat;
    }

    public final void cancelAnimations() {
        Animator animator = this.mAnimator;
        if (animator != null) {
            animator.cancel();
        }
        this.mAnimator = null;
        this.mOverlayStateController.setExitAnimationsRunning(false);
    }

    public final void destroy() {
        DisposableHandle disposableHandle = this.mLifecycleFlowHandle;
        if (disposableHandle != null) {
            disposableHandle.dispose();
        }
    }

    public final void init(View view) {
        this.view = view;
        this.mLifecycleFlowHandle = RepeatWhenAttachedKt.repeatWhenAttached$default(view, null, new AnonymousClass1(null), 3);
    }

    public final void startEntryAnimations(boolean z, Function0 function0) {
        cancelAnimations();
        Object objInvoke = function0.invoke();
        AnimatorSet animatorSet = (AnimatorSet) objInvoke;
        Animator[] animatorArr = new Animator[3];
        View view = this.view;
        if (view == null) {
            view = null;
        }
        float f = this.mDreamBlurRadius;
        Interpolator interpolator = Interpolators.EMPHASIZED_DECELERATE;
        int i = 2;
        int i2 = 1;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(f, 0.0f);
        valueAnimatorOfFloat.setDuration(this.mDreamInBlurAnimDurationMs);
        valueAnimatorOfFloat.setStartDelay(0L);
        valueAnimatorOfFloat.setInterpolator(interpolator);
        DreamOverlayAnimationsController$blurAnimator$1$1 dreamOverlayAnimationsController$blurAnimator$1$1 = new DreamOverlayAnimationsController$blurAnimator$1$1();
        dreamOverlayAnimationsController$blurAnimator$1$1.this$0 = this;
        dreamOverlayAnimationsController$blurAnimator$1$1.$view = view;
        VarHandle.storeStoreFence();
        valueAnimatorOfFloat.addUpdateListener(dreamOverlayAnimationsController$blurAnimator$1$1);
        animatorArr[0] = valueAnimatorOfFloat;
        animatorArr[1] = alphaAnimator$default(this, 0.0f, 1.0f, this.mDreamInComplicationsAnimDurationMs, 0, Interpolators.LINEAR, 24);
        animatorArr[2] = translationYAnimator$default(this, this.mDreamInTranslationYDistance * (z ? -1 : 1), 0.0f, this.mDreamInTranslationYDurationMs, interpolator, 24);
        animatorSet.playTogether(animatorArr);
        DreamOverlayAnimationsController$startExitAnimations$lambda$7$$inlined$doOnEnd$1 dreamOverlayAnimationsController$startExitAnimations$lambda$7$$inlined$doOnEnd$1 = new DreamOverlayAnimationsController$startExitAnimations$lambda$7$$inlined$doOnEnd$1(i);
        dreamOverlayAnimationsController$startExitAnimations$lambda$7$$inlined$doOnEnd$1.this$0 = this;
        VarHandle.storeStoreFence();
        animatorSet.addListener(dreamOverlayAnimationsController$startExitAnimations$lambda$7$$inlined$doOnEnd$1);
        DreamOverlayAnimationsController$startExitAnimations$lambda$7$$inlined$doOnEnd$1 dreamOverlayAnimationsController$startExitAnimations$lambda$7$$inlined$doOnEnd$12 = new DreamOverlayAnimationsController$startExitAnimations$lambda$7$$inlined$doOnEnd$1(i2);
        dreamOverlayAnimationsController$startExitAnimations$lambda$7$$inlined$doOnEnd$12.this$0 = this;
        VarHandle.storeStoreFence();
        animatorSet.addListener(dreamOverlayAnimationsController$startExitAnimations$lambda$7$$inlined$doOnEnd$12);
        animatorSet.start();
        Logger.d$default(this.logger, "Dream overlay entry animations started.", null, 2, null);
        this.mAnimator = (Animator) objInvoke;
    }

    public final Animator startExitAnimations(Function0 function0) {
        cancelAnimations();
        Object objInvoke = function0.invoke();
        AnimatorSet animatorSet = (AnimatorSet) objInvoke;
        Interpolator interpolator = Interpolators.EMPHASIZED;
        float f = this.mDreamInTranslationYDurationMs;
        long j = this.mDreamInComplicationsAnimDurationMs;
        Map<Integer, Float> map = this.mCurrentAlphaAtPosition;
        Float fValueOf = Float.valueOf(1.0f);
        animatorSet.playTogether(translationYAnimator$default(this, 0.0f, -this.mDreamInTranslationYDistance, j, new TruncatedInterpolator(interpolator, f, j), 16), alphaAnimator$default(this, map.getOrDefault(2, fValueOf).floatValue(), 0.0f, this.mDreamInComplicationsAnimDurationMs, 2, null, 32), alphaAnimator$default(this, this.mCurrentAlphaAtPosition.getOrDefault(1, fValueOf).floatValue(), 0.0f, this.mDreamInComplicationsAnimDurationMs, 1, null, 32));
        DreamOverlayAnimationsController$startExitAnimations$lambda$7$$inlined$doOnEnd$1 dreamOverlayAnimationsController$startExitAnimations$lambda$7$$inlined$doOnEnd$1 = new DreamOverlayAnimationsController$startExitAnimations$lambda$7$$inlined$doOnEnd$1(0);
        dreamOverlayAnimationsController$startExitAnimations$lambda$7$$inlined$doOnEnd$1.this$0 = this;
        VarHandle.storeStoreFence();
        animatorSet.addListener(dreamOverlayAnimationsController$startExitAnimations$lambda$7$$inlined$doOnEnd$1);
        DreamOverlayAnimationsController$startExitAnimations$lambda$7$$inlined$doOnEnd$1 dreamOverlayAnimationsController$startExitAnimations$lambda$7$$inlined$doOnEnd$12 = new DreamOverlayAnimationsController$startExitAnimations$lambda$7$$inlined$doOnEnd$1(3);
        dreamOverlayAnimationsController$startExitAnimations$lambda$7$$inlined$doOnEnd$12.this$0 = this;
        VarHandle.storeStoreFence();
        animatorSet.addListener(dreamOverlayAnimationsController$startExitAnimations$lambda$7$$inlined$doOnEnd$12);
        animatorSet.start();
        Logger.d$default(this.logger, "Dream overlay exit animations started.", null, 2, null);
        this.mAnimator = (Animator) objInvoke;
        this.mOverlayStateController.setExitAnimationsRunning(true);
        return (AnimatorSet) this.mAnimator;
    }

    public final Animator startExitAnimations() {
        return startExitAnimations(new DreamOverlayAnimationsController$$ExternalSyntheticLambda0(0));
    }
}

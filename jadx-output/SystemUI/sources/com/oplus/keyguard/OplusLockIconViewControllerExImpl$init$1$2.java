package com.oplus.keyguard;

import android.animation.ObjectAnimator;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.RepeatOnLifecycleKt;
import com.android.keyguard.OplusLockIconView;
import com.android.keyguard.OplusLockIconViewEx;
import com.android.systemui.R;
import com.android.systemui.bouncer.domain.interactor.PrimaryBouncerInteractor;
import com.android.systemui.keyguard.shared.model.ClockSize;
import com.android.systemui.statusbar.policy.KeyguardStateControllerImpl;
import com.oplus.systemui.keyguard.anim.OplusPanelKeyguardAnimControllerImpl;
import com.oplus.systemui.keyguard.ui.viewmodel.OplusKeyguardClockViewModel;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.text.Regex$$ExternalSyntheticBUOutline0;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.StateFlow;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
final class OplusLockIconViewControllerExImpl$init$1$2 extends SuspendLambda implements Function3 {
    final /* synthetic */ OplusLockIconView $iconView;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ OplusLockIconViewControllerExImpl this$0;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.keyguard.OplusLockIconViewControllerExImpl$init$1$2$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ OplusLockIconView $iconView;
        private /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ OplusLockIconViewControllerExImpl this$0;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.oplus.keyguard.OplusLockIconViewControllerExImpl$init$1$2$1$1, reason: invalid class name and collision with other inner class name */
        final class C06531 extends SuspendLambda implements Function2 {
            final /* synthetic */ OplusLockIconView $iconView;
            int label;
            final /* synthetic */ OplusLockIconViewControllerExImpl this$0;

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            /* renamed from: com.oplus.keyguard.OplusLockIconViewControllerExImpl$init$1$2$1$1$1, reason: invalid class name and collision with other inner class name */
            /* loaded from: classes.dex */
            public final class C06541 implements FlowCollector {
                public /* synthetic */ OplusLockIconView $iconView;
                public /* synthetic */ OplusLockIconViewControllerExImpl this$0;

                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj, Continuation continuation) {
                    ObjectAnimator objectAnimator;
                    boolean zBooleanValue = ((Boolean) obj).booleanValue();
                    OplusLockIconView oplusLockIconView = this.$iconView;
                    OplusLockIconViewControllerExImpl oplusLockIconViewControllerExImpl = this.this$0;
                    ObjectAnimator objectAnimator2 = oplusLockIconViewControllerExImpl.verticalMoveAnim;
                    if (objectAnimator2 != null && objectAnimator2.isRunning() && (objectAnimator = oplusLockIconViewControllerExImpl.verticalMoveAnim) != null) {
                        objectAnimator.cancel();
                    }
                    if (((KeyguardStateControllerImpl) oplusLockIconViewControllerExImpl.keyguardStateController).mCanDismissLockScreen) {
                        oplusLockIconView.setTranslationY(0.0f);
                        return Unit.INSTANCE;
                    }
                    if (zBooleanValue && oplusLockIconView.getTranslationY() != oplusLockIconViewControllerExImpl.distanceY) {
                        oplusLockIconViewControllerExImpl.startMovingAnimIfScrimChange(oplusLockIconView.getTranslationY(), oplusLockIconViewControllerExImpl.distanceY);
                    } else if (!zBooleanValue && oplusLockIconView.getTranslationY() != 0.0f) {
                        oplusLockIconViewControllerExImpl.startMovingAnimIfScrimChange(oplusLockIconView.getTranslationY(), 0.0f);
                    }
                    return Unit.INSTANCE;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C06531(OplusLockIconViewControllerExImpl oplusLockIconViewControllerExImpl, OplusLockIconView oplusLockIconView, Continuation continuation) {
                super(2, continuation);
                this.this$0 = oplusLockIconViewControllerExImpl;
                this.$iconView = oplusLockIconView;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new C06531(this.this$0, this.$iconView, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((C06531) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    Flow scrimed = ((PrimaryBouncerInteractor) this.this$0.primaryBouncerInteractor.get()).getScrimed();
                    OplusLockIconViewControllerExImpl oplusLockIconViewControllerExImpl = this.this$0;
                    OplusLockIconView oplusLockIconView = this.$iconView;
                    C06541 c06541 = new C06541();
                    c06541.this$0 = oplusLockIconViewControllerExImpl;
                    c06541.$iconView = oplusLockIconView;
                    VarHandle.storeStoreFence();
                    this.label = 1;
                    if (scrimed.collect(c06541, this) == coroutine_suspended) {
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
        /* renamed from: com.oplus.keyguard.OplusLockIconViewControllerExImpl$init$1$2$1$2, reason: invalid class name */
        final class AnonymousClass2 extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ OplusLockIconViewControllerExImpl this$0;

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            /* renamed from: com.oplus.keyguard.OplusLockIconViewControllerExImpl$init$1$2$1$2$1, reason: invalid class name and collision with other inner class name */
            public final class C06551 implements FlowCollector {
                public final /* synthetic */ int $r8$classId;
                public /* synthetic */ OplusLockIconViewControllerExImpl this$0;

                public /* synthetic */ C06551(int i) {
                    this.$r8$classId = i;
                }

                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj, Continuation continuation) {
                    OplusLockIconViewEx ext;
                    OplusLockIconViewEx ext2;
                    switch (this.$r8$classId) {
                        case 0:
                            this.this$0.setIconAlphaForPanelAnim(((Number) obj).floatValue());
                            break;
                        case 1:
                            this.this$0.setIconScaleForPanelAnim(((Number) obj).floatValue());
                            break;
                        case 2:
                            float fFloatValue = ((Number) obj).floatValue();
                            OplusLockIconView oplusLockIconView = this.this$0.lockIconView;
                            if (oplusLockIconView != null && (ext = oplusLockIconView.getExt()) != null) {
                                ext.updateLockIconBackgroundAlpha((int) (fFloatValue * 255.0f));
                            }
                            break;
                        case 3:
                            float fFloatValue2 = ((Number) obj).floatValue();
                            OplusLockIconView oplusLockIconView2 = this.this$0.lockIconView;
                            if (oplusLockIconView2 != null && (ext2 = oplusLockIconView2.getExt()) != null) {
                                ext2.updateLockIconBackgroundAlpha((int) (fFloatValue2 * 255.0f));
                            }
                            break;
                        default:
                            OplusKeyguardClockViewModel.ClockSizeState clockSizeState = (OplusKeyguardClockViewModel.ClockSizeState) obj;
                            OplusLockIconViewControllerExImpl oplusLockIconViewControllerExImpl = this.this$0;
                            ClockSize clockSize = clockSizeState.getClockSize();
                            ClockSize clockSize2 = ClockSize.IMMERSED;
                            if (clockSize == clockSize2 && oplusLockIconViewControllerExImpl.currentClockSize != clockSize2) {
                                oplusLockIconViewControllerExImpl.setWallpaperColor(oplusLockIconViewControllerExImpl.context.getResources().getColor(R.color.oplus_immersive_light_color), "enterImmersive", false);
                            } else if (clockSizeState.getClockSize() != clockSize2 && oplusLockIconViewControllerExImpl.currentClockSize == clockSize2) {
                                oplusLockIconViewControllerExImpl.setWallpaperColor(oplusLockIconViewControllerExImpl.colorFromWallpaper, "exitImmersive", oplusLockIconViewControllerExImpl.isLightModeFromWallpaper);
                            }
                            oplusLockIconViewControllerExImpl.currentClockSize = clockSizeState.getClockSize();
                            break;
                    }
                    return Unit.INSTANCE;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass2(OplusLockIconViewControllerExImpl oplusLockIconViewControllerExImpl, Continuation continuation) {
                super(2, continuation);
                this.this$0 = oplusLockIconViewControllerExImpl;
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
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    Flow lockIconAnimAlpha = ((OplusPanelKeyguardAnimControllerImpl) this.this$0.oplusPanelKeyguardAnimControllerImpl.get()).getLockIconAnimAlpha();
                    OplusLockIconViewControllerExImpl oplusLockIconViewControllerExImpl = this.this$0;
                    C06551 c06551 = new C06551(0);
                    c06551.this$0 = oplusLockIconViewControllerExImpl;
                    VarHandle.storeStoreFence();
                    this.label = 1;
                    if (lockIconAnimAlpha.collect(c06551, this) == coroutine_suspended) {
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
        /* renamed from: com.oplus.keyguard.OplusLockIconViewControllerExImpl$init$1$2$1$3, reason: invalid class name */
        final class AnonymousClass3 extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ OplusLockIconViewControllerExImpl this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass3(OplusLockIconViewControllerExImpl oplusLockIconViewControllerExImpl, Continuation continuation) {
                super(2, continuation);
                this.this$0 = oplusLockIconViewControllerExImpl;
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
                int i2 = 1;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    Flow lockIconAnimScale = ((OplusPanelKeyguardAnimControllerImpl) this.this$0.oplusPanelKeyguardAnimControllerImpl.get()).getLockIconAnimScale();
                    OplusLockIconViewControllerExImpl oplusLockIconViewControllerExImpl = this.this$0;
                    AnonymousClass2.C06551 c06551 = new AnonymousClass2.C06551(i2);
                    c06551.this$0 = oplusLockIconViewControllerExImpl;
                    VarHandle.storeStoreFence();
                    this.label = 1;
                    if (lockIconAnimScale.collect(c06551, this) == coroutine_suspended) {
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
        /* renamed from: com.oplus.keyguard.OplusLockIconViewControllerExImpl$init$1$2$1$4, reason: invalid class name */
        final class AnonymousClass4 extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ OplusLockIconViewControllerExImpl this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass4(OplusLockIconViewControllerExImpl oplusLockIconViewControllerExImpl, Continuation continuation) {
                super(2, continuation);
                this.this$0 = oplusLockIconViewControllerExImpl;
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
                    StateFlow lockscreenAnimFraction = this.this$0.oplusLockscreenShadeTransitionController.getLockscreenAnimFraction();
                    OplusLockIconViewControllerExImpl oplusLockIconViewControllerExImpl = this.this$0;
                    AnonymousClass2.C06551 c06551 = new AnonymousClass2.C06551(2);
                    c06551.this$0 = oplusLockIconViewControllerExImpl;
                    VarHandle.storeStoreFence();
                    this.label = 1;
                    if (lockscreenAnimFraction.collect(c06551, this) == coroutine_suspended) {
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

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.oplus.keyguard.OplusLockIconViewControllerExImpl$init$1$2$1$5, reason: invalid class name */
        final class AnonymousClass5 extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ OplusLockIconViewControllerExImpl this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass5(OplusLockIconViewControllerExImpl oplusLockIconViewControllerExImpl, Continuation continuation) {
                super(2, continuation);
                this.this$0 = oplusLockIconViewControllerExImpl;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass5(this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((AnonymousClass5) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    Flow panelExpansionAmount = ((PrimaryBouncerInteractor) this.this$0.primaryBouncerInteractor.get()).getPanelExpansionAmount();
                    OplusLockIconViewControllerExImpl oplusLockIconViewControllerExImpl = this.this$0;
                    AnonymousClass2.C06551 c06551 = new AnonymousClass2.C06551(3);
                    c06551.this$0 = oplusLockIconViewControllerExImpl;
                    VarHandle.storeStoreFence();
                    this.label = 1;
                    if (panelExpansionAmount.collect(c06551, this) == coroutine_suspended) {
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
        /* renamed from: com.oplus.keyguard.OplusLockIconViewControllerExImpl$init$1$2$1$6, reason: invalid class name */
        final class AnonymousClass6 extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ OplusLockIconViewControllerExImpl this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass6(OplusLockIconViewControllerExImpl oplusLockIconViewControllerExImpl, Continuation continuation) {
                super(2, continuation);
                this.this$0 = oplusLockIconViewControllerExImpl;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass6(this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((AnonymousClass6) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    StateFlow clockSizeStateFlow = ((OplusKeyguardClockViewModel) this.this$0.keyguardClockViewModel.get()).getClockSizeStateFlow();
                    OplusLockIconViewControllerExImpl oplusLockIconViewControllerExImpl = this.this$0;
                    AnonymousClass2.C06551 c06551 = new AnonymousClass2.C06551(4);
                    c06551.this$0 = oplusLockIconViewControllerExImpl;
                    VarHandle.storeStoreFence();
                    this.label = 1;
                    if (clockSizeStateFlow.collect(c06551, this) == coroutine_suspended) {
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

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(OplusLockIconViewControllerExImpl oplusLockIconViewControllerExImpl, OplusLockIconView oplusLockIconView, Continuation continuation) {
            super(2, continuation);
            this.this$0 = oplusLockIconViewControllerExImpl;
            this.$iconView = oplusLockIconView;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, this.$iconView, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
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
            BuildersKt.launch$default(coroutineScope, null, null, new C06531(this.this$0, this.$iconView, null), 3);
            BuildersKt.launch$default(coroutineScope, Dispatchers.getMain().getImmediate(), null, new AnonymousClass2(this.this$0, null), 2);
            BuildersKt.launch$default(coroutineScope, Dispatchers.getMain().getImmediate(), null, new AnonymousClass3(this.this$0, null), 2);
            BuildersKt.launch$default(coroutineScope, Dispatchers.getMain().getImmediate(), null, new AnonymousClass4(this.this$0, null), 2);
            BuildersKt.launch$default(coroutineScope, Dispatchers.getMain().getImmediate(), null, new AnonymousClass5(this.this$0, null), 2);
            BuildersKt.launch$default(coroutineScope, Dispatchers.getMain().getImmediate(), null, new AnonymousClass6(this.this$0, null), 2);
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OplusLockIconViewControllerExImpl$init$1$2(OplusLockIconViewControllerExImpl oplusLockIconViewControllerExImpl, OplusLockIconView oplusLockIconView, Continuation continuation) {
        super(3, continuation);
        this.this$0 = oplusLockIconViewControllerExImpl;
        this.$iconView = oplusLockIconView;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        OplusLockIconViewControllerExImpl$init$1$2 oplusLockIconViewControllerExImpl$init$1$2 = new OplusLockIconViewControllerExImpl$init$1$2(this.this$0, this.$iconView, (Continuation) obj3);
        oplusLockIconViewControllerExImpl$init$1$2.L$0 = (LifecycleOwner) obj;
        return oplusLockIconViewControllerExImpl$init$1$2.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        LifecycleOwner lifecycleOwner = (LifecycleOwner) this.L$0;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Lifecycle.State state = Lifecycle.State.CREATED;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, this.$iconView, null);
            this.L$0 = SpillingKt.nullOutSpilledVariable(lifecycleOwner);
            this.label = 1;
            if (RepeatOnLifecycleKt.repeatOnLifecycle(lifecycleOwner, state, anonymousClass1, this) == coroutine_suspended) {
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

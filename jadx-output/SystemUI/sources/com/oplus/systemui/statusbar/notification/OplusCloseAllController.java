package com.oplus.systemui.statusbar.notification;

import android.content.Context;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.RepeatOnLifecycleKt;
import com.android.systemui.R;
import com.android.systemui.lifecycle.RepeatWhenAttachedKt;
import com.android.systemui.qs.pipeline.data.repository.SuperPowerSaveRepository;
import com.android.systemui.statusbar.SysuiStatusBarStateController;
import com.android.systemui.statusbar.phone.ScrimControllerEx;
import com.android.systemui.statusbar.policy.ConfigurationController;
import com.android.systemui.util.kotlin.DisposableHandles;
import com.oplus.systemui.blur.GaussBlurUtils;
import com.oplus.systemui.notification.base.radius.SmoothRoundEx;
import com.oplus.systemui.notification.blur.ViewBlurManager;
import com.oplus.systemui.notification.color.MaterialColorManager;
import com.oplus.systemui.notification.lockscreen.ILockScreenExtStateController;
import com.oplus.systemui.notification.lockscreen.effect.NotificationEffectRepository;
import com.oplus.systemui.notification.lockscreen.stack.OplusLockscreenShadeTransitionControllerExImpl;
import com.oplus.systemui.notification.row.material.NotificationMaterialColorEx;
import com.oplus.systemui.qs.observer.SuperPowerSaveSettingsObserver;
import com.oplus.systemui.statusbar.notification.view.OplusCloseAllButton;
import com.oplusos.systemui.common.blurability.BlurConfig;
import com.oplusos.systemui.common.blurability.ViewBlurProxy;
import com.oplusos.systemui.common.blurability.drawable.MaskBlurDrawable;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.common.util.ScrimUtil;
import dagger.Lazy;
import java.lang.invoke.VarHandle;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex$$ExternalSyntheticBUOutline0;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.DisposableHandle;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.StateFlow;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class OplusCloseAllController {
    public static final Companion Companion = new Companion();
    private static final String TAG = "OplusCloseAllController";
    private final ConfigurationController configurationController;
    private final OplusCloseAllController$configurationListener$1 configurationListener;
    private final Context context;
    private DisposableHandle disposableHandle;
    private final Lazy lockScreenExtStateController;
    private final kotlin.Lazy materialColorChangeCallback$delegate;
    private final MaterialColorManager materialColorManager;
    private final Lazy notificationEffectRepository;
    private final Lazy notificationKeyguardHelper;
    private final Lazy notificationMaterialColorEx;
    private OplusCloseAllButton oplusCloseAllButton;
    private final Lazy oplusLockscreenShadeTransitionControllerEx;
    private final SysuiStatusBarStateController statusBarStateController;
    private final OplusCloseAllController$statusBarStateListener$1 statusBarStateListener;
    private final SuperPowerSaveRepository superPowerSaveRepository;
    private final ViewBlurManager viewBlurManager;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.statusbar.notification.OplusCloseAllController$bindView$1, reason: invalid class name */
    /* loaded from: classes4.dex */
    public final class AnonymousClass1 implements View.OnClickListener {
        public /* synthetic */ OplusCloseAllController this$0;

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            ILockScreenExtStateController.gotoKeyguardState$default((ILockScreenExtStateController) this.this$0.lockScreenExtStateController.get(), "click-close-button", 0.0f, 12);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.statusbar.notification.OplusCloseAllController$bindView$2, reason: invalid class name */
    /* loaded from: classes4.dex */
    final class AnonymousClass2 extends SuspendLambda implements Function3 {
        private /* synthetic */ Object L$0;
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.oplus.systemui.statusbar.notification.OplusCloseAllController$bindView$2$1, reason: invalid class name */
        final class AnonymousClass1 extends SuspendLambda implements Function2 {
            private /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ OplusCloseAllController this$0;

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            /* renamed from: com.oplus.systemui.statusbar.notification.OplusCloseAllController$bindView$2$1$1, reason: invalid class name and collision with other inner class name */
            final class C09041 extends SuspendLambda implements Function2 {
                int label;
                final /* synthetic */ OplusCloseAllController this$0;

                /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
                /* renamed from: com.oplus.systemui.statusbar.notification.OplusCloseAllController$bindView$2$1$1$1, reason: invalid class name and collision with other inner class name */
                /* loaded from: classes3.dex */
                public final class C09051 implements FlowCollector {
                    public final /* synthetic */ int $r8$classId;
                    public /* synthetic */ OplusCloseAllController this$0;

                    public /* synthetic */ C09051(int i) {
                        this.$r8$classId = i;
                    }

                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public final Object emit(Object obj, Continuation continuation) {
                        switch (this.$r8$classId) {
                            case 0:
                                float fFloatValue = ((Number) obj).floatValue();
                                OplusCloseAllController oplusCloseAllController = this.this$0;
                                OplusCloseAllButton oplusCloseAllButton = oplusCloseAllController.oplusCloseAllButton;
                                if (oplusCloseAllButton != null) {
                                    if (oplusCloseAllButton.getVisibility() != 0 && fFloatValue != 0.0f) {
                                        oplusCloseAllButton.setVisibility(0);
                                    }
                                    oplusCloseAllButton.setAlpha(fFloatValue);
                                    if (fFloatValue == 0.0f || oplusCloseAllController.statusBarStateController.getState() == 0) {
                                        oplusCloseAllButton.setVisibility(4);
                                    }
                                }
                                break;
                            case 1:
                                ((Boolean) obj).getClass();
                                OplusCloseAllController.updatePlatformBlurDrawable$default(this.this$0);
                                break;
                            case 2:
                                ((Boolean) obj).getClass();
                                OplusCloseAllController.updatePlatformBlurDrawable$default(this.this$0);
                                break;
                            case 3:
                                ((Boolean) obj).getClass();
                                OplusCloseAllController.updatePlatformBlurDrawable$default(this.this$0);
                                break;
                            case 4:
                                ((Boolean) obj).booleanValue();
                                this.this$0.updateTextColor();
                                break;
                            default:
                                OplusCloseAllController.updatePlatformBlurDrawable$default(this.this$0);
                                break;
                        }
                        return Unit.INSTANCE;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C09041(OplusCloseAllController oplusCloseAllController, Continuation continuation) {
                    super(2, continuation);
                    this.this$0 = oplusCloseAllController;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new C09041(this.this$0, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ((C09041) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        StateFlow notificationCenterAnimFraction = ((OplusLockscreenShadeTransitionControllerExImpl) this.this$0.oplusLockscreenShadeTransitionControllerEx.get()).getNotificationCenterAnimFraction();
                        OplusCloseAllController oplusCloseAllController = this.this$0;
                        C09051 c09051 = new C09051(0);
                        c09051.this$0 = oplusCloseAllController;
                        VarHandle.storeStoreFence();
                        this.label = 1;
                        if (notificationCenterAnimFraction.collect(c09051, this) == coroutine_suspended) {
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
            /* renamed from: com.oplus.systemui.statusbar.notification.OplusCloseAllController$bindView$2$1$2, reason: invalid class name and collision with other inner class name */
            final class C09062 extends SuspendLambda implements Function2 {
                int label;
                final /* synthetic */ OplusCloseAllController this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C09062(OplusCloseAllController oplusCloseAllController, Continuation continuation) {
                    super(2, continuation);
                    this.this$0 = oplusCloseAllController;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new C09062(this.this$0, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ((C09062) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.label;
                    int i2 = 1;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        StateFlow stateFlowIsStrokeLineEnable = ((NotificationEffectRepository) this.this$0.notificationEffectRepository.get()).isStrokeLineEnable();
                        OplusCloseAllController oplusCloseAllController = this.this$0;
                        C09041.C09051 c09051 = new C09041.C09051(i2);
                        c09051.this$0 = oplusCloseAllController;
                        VarHandle.storeStoreFence();
                        this.label = 1;
                        if (stateFlowIsStrokeLineEnable.collect(c09051, this) == coroutine_suspended) {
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
            /* renamed from: com.oplus.systemui.statusbar.notification.OplusCloseAllController$bindView$2$1$3, reason: invalid class name */
            final class AnonymousClass3 extends SuspendLambda implements Function2 {
                int label;
                final /* synthetic */ OplusCloseAllController this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass3(OplusCloseAllController oplusCloseAllController, Continuation continuation) {
                    super(2, continuation);
                    this.this$0 = oplusCloseAllController;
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
                        StateFlow superPowerSaveMode = this.this$0.superPowerSaveRepository.getSuperPowerSaveMode();
                        OplusCloseAllController oplusCloseAllController = this.this$0;
                        C09041.C09051 c09051 = new C09041.C09051(2);
                        c09051.this$0 = oplusCloseAllController;
                        VarHandle.storeStoreFence();
                        this.label = 1;
                        if (superPowerSaveMode.collect(c09051, this) == coroutine_suspended) {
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
            /* renamed from: com.oplus.systemui.statusbar.notification.OplusCloseAllController$bindView$2$1$4, reason: invalid class name */
            final class AnonymousClass4 extends SuspendLambda implements Function2 {
                int label;
                final /* synthetic */ OplusCloseAllController this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass4(OplusCloseAllController oplusCloseAllController, Continuation continuation) {
                    super(2, continuation);
                    this.this$0 = oplusCloseAllController;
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
                        StateFlow stateFlowIsThirdThemeMode = ScrimControllerEx.Companion.isThirdThemeMode();
                        OplusCloseAllController oplusCloseAllController = this.this$0;
                        C09041.C09051 c09051 = new C09041.C09051(3);
                        c09051.this$0 = oplusCloseAllController;
                        VarHandle.storeStoreFence();
                        this.label = 1;
                        if (stateFlowIsThirdThemeMode.collect(c09051, this) == coroutine_suspended) {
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
            /* renamed from: com.oplus.systemui.statusbar.notification.OplusCloseAllController$bindView$2$1$5, reason: invalid class name */
            final class AnonymousClass5 extends SuspendLambda implements Function2 {
                int label;
                final /* synthetic */ OplusCloseAllController this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass5(OplusCloseAllController oplusCloseAllController, Continuation continuation) {
                    super(2, continuation);
                    this.this$0 = oplusCloseAllController;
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
                        StateFlow stateFlowIsMaterialColor = ((NotificationMaterialColorEx) this.this$0.notificationMaterialColorEx.get()).isMaterialColor();
                        OplusCloseAllController oplusCloseAllController = this.this$0;
                        C09041.C09051 c09051 = new C09041.C09051(4);
                        c09051.this$0 = oplusCloseAllController;
                        VarHandle.storeStoreFence();
                        this.label = 1;
                        if (stateFlowIsMaterialColor.collect(c09051, this) == coroutine_suspended) {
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
            /* renamed from: com.oplus.systemui.statusbar.notification.OplusCloseAllController$bindView$2$1$6, reason: invalid class name */
            final class AnonymousClass6 extends SuspendLambda implements Function2 {
                int label;
                final /* synthetic */ OplusCloseAllController this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass6(OplusCloseAllController oplusCloseAllController, Continuation continuation) {
                    super(2, continuation);
                    this.this$0 = oplusCloseAllController;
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
                        StateFlow blurMode = ((NotificationMaterialColorEx) this.this$0.notificationMaterialColorEx.get()).getBlurMode();
                        OplusCloseAllController oplusCloseAllController = this.this$0;
                        C09041.C09051 c09051 = new C09041.C09051(5);
                        c09051.this$0 = oplusCloseAllController;
                        VarHandle.storeStoreFence();
                        this.label = 1;
                        if (blurMode.collect(c09051, this) == coroutine_suspended) {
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
            public AnonymousClass1(OplusCloseAllController oplusCloseAllController, Continuation continuation) {
                super(2, continuation);
                this.this$0 = oplusCloseAllController;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, continuation);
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
                BuildersKt.launch$default(coroutineScope, null, null, new C09041(this.this$0, null), 3);
                BuildersKt.launch$default(coroutineScope, Dispatchers.getMain(), null, new C09062(this.this$0, null), 2);
                BuildersKt.launch$default(coroutineScope, null, null, new AnonymousClass3(this.this$0, null), 3);
                BuildersKt.launch$default(coroutineScope, null, null, new AnonymousClass4(this.this$0, null), 3);
                BuildersKt.launch$default(coroutineScope, null, null, new AnonymousClass5(this.this$0, null), 3);
                BuildersKt.launch$default(coroutineScope, null, null, new AnonymousClass6(this.this$0, null), 3);
                return Unit.INSTANCE;
            }
        }

        public AnonymousClass2(Continuation continuation) {
            super(3, continuation);
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            AnonymousClass2 anonymousClass2 = OplusCloseAllController.this.new AnonymousClass2((Continuation) obj3);
            anonymousClass2.L$0 = (LifecycleOwner) obj;
            return anonymousClass2.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            LifecycleOwner lifecycleOwner = (LifecycleOwner) this.L$0;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Lifecycle.State state = Lifecycle.State.CREATED;
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(OplusCloseAllController.this, null);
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

    public OplusCloseAllController(Context context, SysuiStatusBarStateController sysuiStatusBarStateController, Lazy lazy, Lazy lazy2, ConfigurationController configurationController, Lazy lazy3, SuperPowerSaveRepository superPowerSaveRepository, ViewBlurManager viewBlurManager, MaterialColorManager materialColorManager, Lazy lazy4, Lazy lazy5) {
        this.context = context;
        this.statusBarStateController = sysuiStatusBarStateController;
        this.lockScreenExtStateController = lazy;
        this.oplusLockscreenShadeTransitionControllerEx = lazy2;
        this.configurationController = configurationController;
        this.notificationEffectRepository = lazy3;
        this.superPowerSaveRepository = superPowerSaveRepository;
        this.viewBlurManager = viewBlurManager;
        this.materialColorManager = materialColorManager;
        this.notificationMaterialColorEx = lazy4;
        this.notificationKeyguardHelper = lazy5;
        OplusCloseAllController$statusBarStateListener$1 oplusCloseAllController$statusBarStateListener$1 = new OplusCloseAllController$statusBarStateListener$1();
        oplusCloseAllController$statusBarStateListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.statusBarStateListener = oplusCloseAllController$statusBarStateListener$1;
        OplusCloseAllController$$ExternalSyntheticLambda0 oplusCloseAllController$$ExternalSyntheticLambda0 = new OplusCloseAllController$$ExternalSyntheticLambda0();
        oplusCloseAllController$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.materialColorChangeCallback$delegate = LazyKt__LazyJVMKt.lazy(oplusCloseAllController$$ExternalSyntheticLambda0);
        OplusCloseAllController$configurationListener$1 oplusCloseAllController$configurationListener$1 = new OplusCloseAllController$configurationListener$1();
        oplusCloseAllController$configurationListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.configurationListener = oplusCloseAllController$configurationListener$1;
    }

    public static final void access$updateFont(OplusCloseAllController oplusCloseAllController) {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
            Log.d("SystemUi--Notification", "OplusCloseAllController-->OplusCloseAllController oplusCloseAllButton updateFont");
        }
        OplusCloseAllButton oplusCloseAllButton = oplusCloseAllController.oplusCloseAllButton;
        if (oplusCloseAllButton != null) {
            oplusCloseAllButton.setTypeface(Typeface.DEFAULT);
        }
    }

    private final int getCloseAllButtonMaterialColor() {
        return this.materialColorManager.getCurrentButtonMaterialColor();
    }

    private final int getMaskColor() {
        if (ScrimUtil.isMiddleOrHighAnimLevel(this.context, false)) {
            return 0;
        }
        return this.context.getColor(R.color.overlay_blur_color);
    }

    private final OplusCloseAllController$materialColorChangeCallback$2$1 getMaterialColorChangeCallback() {
        return (OplusCloseAllController$materialColorChangeCallback$2$1) this.materialColorChangeCallback$delegate.getValue();
    }

    public static void updatePlatformBlurDrawable$default(OplusCloseAllController oplusCloseAllController) {
        Drawable background;
        OplusCloseAllButton oplusCloseAllButton;
        Drawable drawable = oplusCloseAllController.context.getDrawable(R.drawable.close_all_bg);
        oplusCloseAllController.updateTextColor();
        OplusCloseAllButton oplusCloseAllButton2 = oplusCloseAllController.oplusCloseAllButton;
        if (oplusCloseAllButton2 != null) {
            oplusCloseAllButton2.setClipToOutline(true);
        }
        if (!SuperPowerSaveSettingsObserver.Companion.getInstance().isSuperPowerSaveState) {
            ScrimControllerEx.Companion.getClass();
            if (!ScrimControllerEx.isThirdTheme) {
                if (ScrimUtil.isBAnimLevel(false) || ScrimUtil.isBPAnimLevel(false)) {
                    int closeAllButtonMaterialColor = oplusCloseAllController.getCloseAllButtonMaterialColor();
                    if (closeAllButtonMaterialColor != 0) {
                        if (drawable != null) {
                            drawable.setTint(closeAllButtonMaterialColor);
                        }
                    } else if (drawable != null) {
                        drawable.setTintList(null);
                    }
                    OplusCloseAllButton oplusCloseAllButton3 = oplusCloseAllController.oplusCloseAllButton;
                    if (oplusCloseAllButton3 != null) {
                        oplusCloseAllButton3.setBackground(drawable);
                        return;
                    }
                    return;
                }
                OplusCloseAllButton oplusCloseAllButton4 = oplusCloseAllController.oplusCloseAllButton;
                if (oplusCloseAllButton4 == null) {
                    return;
                }
                ViewBlurProxy viewBlurProxyRequireBlurProxyForView = oplusCloseAllController.viewBlurManager.requireBlurProxyForView(oplusCloseAllButton4, ViewBlurManager.CardType.CLOSE_ALL);
                viewBlurProxyRequireBlurProxyForView.setBlurType(ScrimUtil.isBPAnimLevel(false) ? ViewBlurProxy.BlurType.BlurTypeBlendWallpaper.INSTANCE : GaussBlurUtils.isGaussBlurDisabled() ? ViewBlurProxy.BlurType.BlurTypeNon.INSTANCE : ViewBlurProxy.BlurType.BlurTypePlatformStatic.INSTANCE);
                if (Intrinsics.areEqual(viewBlurProxyRequireBlurProxyForView.getBlurType(), ViewBlurProxy.BlurType.BlurTypePlatformStatic.INSTANCE) && (oplusCloseAllButton = oplusCloseAllController.oplusCloseAllButton) != null) {
                    oplusCloseAllButton.setClipToOutline(false);
                }
                BlurConfig blurConfig = viewBlurProxyRequireBlurProxyForView.getBlurConfig();
                blurConfig.setCornerRadius(oplusCloseAllController.context.getResources().getDimensionPixelSize(R.dimen.close_all_icon_height) >> 1);
                blurConfig.setRadiusWeight(null);
                blurConfig.setGradientStrokeCornerParam(SmoothRoundEx.INSTANCE.createDecoratorCornerParams(blurConfig.getCornerRadius()));
                viewBlurProxyRequireBlurProxyForView.applyBlurConfig();
                int maskColor = oplusCloseAllController.getMaskColor();
                Drawable background2 = oplusCloseAllButton4.getBackground();
                MaskBlurDrawable maskBlurDrawable = background2 instanceof MaskBlurDrawable ? (MaskBlurDrawable) background2 : null;
                if (maskBlurDrawable == null) {
                    oplusCloseAllButton4.setBackground(new MaskBlurDrawable(viewBlurProxyRequireBlurProxyForView, drawable, maskColor));
                    return;
                }
                maskBlurDrawable.setDefaultDrawable(drawable);
                maskBlurDrawable.setViewBlurProxy(viewBlurProxyRequireBlurProxyForView);
                maskBlurDrawable.setMaskColor(maskColor);
                return;
            }
        }
        if (drawable != null) {
            drawable.setTintList(null);
        }
        OplusCloseAllButton oplusCloseAllButton5 = oplusCloseAllController.oplusCloseAllButton;
        if (oplusCloseAllButton5 != null) {
            oplusCloseAllButton5.setBackground(drawable);
        }
        OplusCloseAllButton oplusCloseAllButton6 = oplusCloseAllController.oplusCloseAllButton;
        if (oplusCloseAllButton6 == null || (background = oplusCloseAllButton6.getBackground()) == null) {
            return;
        }
        background.invalidateSelf();
    }

    public final DisposableHandle bindView(View view) {
        OplusCloseAllButton oplusCloseAllButton = (OplusCloseAllButton) view.findViewById(R.id.close_all);
        this.oplusCloseAllButton = oplusCloseAllButton;
        if (oplusCloseAllButton != null) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1();
            anonymousClass1.this$0 = this;
            VarHandle.storeStoreFence();
            oplusCloseAllButton.setOnClickListener(anonymousClass1);
        }
        this.statusBarStateController.addCallback(this.statusBarStateListener);
        this.configurationController.addCallback(this.configurationListener);
        if (ScrimUtil.isBAnimLevel(false) || ScrimUtil.isBPAnimLevel(false)) {
            this.materialColorManager.removeMaterialColorCallback(getMaterialColorChangeCallback());
            this.materialColorManager.addMaterialColorCallback(getMaterialColorChangeCallback());
        }
        DisposableHandle disposableHandle = this.disposableHandle;
        if (disposableHandle != null) {
            disposableHandle.dispose();
        }
        OplusCloseAllButton oplusCloseAllButton2 = this.oplusCloseAllButton;
        DisposableHandle disposableHandleRepeatWhenAttached$default = oplusCloseAllButton2 != null ? RepeatWhenAttachedKt.repeatWhenAttached$default(oplusCloseAllButton2, null, new AnonymousClass2(null), 3) : null;
        this.disposableHandle = disposableHandleRepeatWhenAttached$default;
        return disposableHandleRepeatWhenAttached$default == null ? new DisposableHandles() : disposableHandleRepeatWhenAttached$default;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0044  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void updateTextColor() {
        /*
            r2 = this;
            com.oplus.systemui.qs.observer.SuperPowerSaveSettingsObserver$Companion r0 = com.oplus.systemui.qs.observer.SuperPowerSaveSettingsObserver.Companion
            com.oplus.systemui.qs.observer.SuperPowerSaveSettingsObserver r0 = r0.getInstance()
            boolean r0 = r0.isSuperPowerSaveState
            if (r0 != 0) goto L44
            com.android.systemui.statusbar.phone.ScrimControllerEx$Companion r0 = com.android.systemui.statusbar.phone.ScrimControllerEx.Companion
            r0.getClass()
            boolean r0 = com.android.systemui.statusbar.phone.ScrimControllerEx.isThirdTheme
            if (r0 == 0) goto L14
            goto L44
        L14:
            android.content.Context r0 = r2.context
            r1 = 0
            boolean r0 = com.oplusos.systemui.common.util.ScrimUtil.isLowGaussianLevel(r0, r1)
            if (r0 == 0) goto L27
            android.content.Context r0 = r2.context
            r1 = 2131102955(0x7f060ceb, float:1.7818363E38)
            int r0 = r0.getColor(r1)
            goto L4d
        L27:
            dagger.Lazy r0 = r2.notificationMaterialColorEx
            java.lang.Object r0 = r0.get()
            com.oplus.systemui.notification.row.material.NotificationMaterialColorEx r0 = (com.oplus.systemui.notification.row.material.NotificationMaterialColorEx) r0
            kotlinx.coroutines.flow.StateFlow r0 = r0.getCurrentMaterialColor()
            java.lang.Object r0 = r0.getValue()
            com.oplus.systemui.notification.row.material.MaterialColorMode r0 = (com.oplus.systemui.notification.row.material.MaterialColorMode) r0
            com.oplus.systemui.notification.row.material.NotificationColorPalette$Companion r1 = com.oplus.systemui.notification.row.material.NotificationColorPalette.Companion
            com.oplus.systemui.notification.row.material.NotificationColorPalette r0 = r1.from(r0)
            int r0 = r0.getPrimaryColor()
            goto L4d
        L44:
            android.content.Context r0 = r2.context
            r1 = 2131100031(0x7f06017f, float:1.7812432E38)
            int r0 = r0.getColor(r1)
        L4d:
            com.oplus.systemui.statusbar.notification.view.OplusCloseAllButton r2 = r2.oplusCloseAllButton
            if (r2 == 0) goto L54
            r2.setTextColor(r0)
        L54:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.statusbar.notification.OplusCloseAllController.updateTextColor():void");
    }

    public final int viewTop() {
        OplusCloseAllButton oplusCloseAllButton = this.oplusCloseAllButton;
        if (oplusCloseAllButton == null) {
            return 0;
        }
        int[] iArr = new int[2];
        oplusCloseAllButton.getLocationInWindow(iArr);
        int i = iArr[1];
        ViewGroup.LayoutParams layoutParams = oplusCloseAllButton.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        return i - (marginLayoutParams != null ? marginLayoutParams.topMargin : 0);
    }
}

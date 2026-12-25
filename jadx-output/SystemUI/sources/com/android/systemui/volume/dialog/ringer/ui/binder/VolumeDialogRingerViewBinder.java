package com.android.systemui.volume.dialog.ringer.ui.binder;

import android.animation.ArgbEvaluator;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import android.gui.EarlyWakeupInfo;
import android.os.Binder;
import android.view.LayoutInflater;
import android.view.SurfaceControl;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import androidx.constraintlayout.motion.widget.MotionLayout;
import androidx.constraintlayout.motion.widget.MotionScene;
import androidx.dynamicanimation.animation.FloatValueHolder;
import androidx.dynamicanimation.animation.SpringAnimation;
import androidx.dynamicanimation.animation.SpringForce;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.settingslib.volume.shared.model.RingerMode;
import com.android.systemui.R;
import com.android.systemui.controls.management.StructureAdapter$StructureHolder$$ExternalSyntheticOutline0;
import com.android.systemui.volume.dialog.ringer.ui.util.RingerDrawerConstraintsUtilsKt;
import com.android.systemui.volume.dialog.ringer.ui.util.VolumeDialogRingerDrawerTransitionListener;
import com.android.systemui.volume.dialog.ringer.ui.viewmodel.RingerButtonUiModel;
import com.android.systemui.volume.dialog.ringer.ui.viewmodel.RingerButtonViewModel;
import com.android.systemui.volume.dialog.ringer.ui.viewmodel.RingerDrawerState;
import com.android.systemui.volume.dialog.ringer.ui.viewmodel.RingerViewModel;
import com.android.systemui.volume.dialog.ringer.ui.viewmodel.RingerViewModelState;
import com.android.systemui.volume.dialog.ringer.ui.viewmodel.VolumeDialogRingerDrawerViewModel;
import com.android.systemui.volume.dialog.ui.binder.ViewBinder;
import com.android.systemui.volume.dialog.ui.viewmodel.VolumeDialogViewModel;
import com.android.systemui.window.domain.interactor.WindowRootViewBlurInteractor;
import java.lang.invoke.VarHandle;
import java.util.Iterator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.MutablePropertyReference0Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ObservableProperty;
import kotlin.properties.ReadWriteProperty;
import kotlin.reflect.KProperty;
import kotlin.text.Regex$$ExternalSyntheticBUOutline0;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.StateFlow;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class VolumeDialogRingerViewBinder implements ViewBinder {
    public static final /* synthetic */ KProperty[] $$delegatedProperties;
    public static final Companion Companion;
    private static final String TAG = "VolumeDialogRingerViewBinder";
    private final SpringForce colorSpringForce;
    private final VolumeDialogViewModel dialogViewModel;
    private final EarlyWakeupInfo earlyWakeupInfo;
    public boolean isInEarlyWakeUp;
    private final VolumeDialogRingerViewBinder$onAttachStateChangeListener$1 onAttachStateChangeListener;
    private final ArgbEvaluator rgbEvaluator;
    private final SpringForce roundnessSpringForce;
    private final SurfaceControl.Transaction transaction;
    private final VolumeDialogRingerDrawerViewModel viewModel;
    private final WindowRootViewBlurInteractor windowRootViewBlurInteractor;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.volume.dialog.ringer.ui.binder.VolumeDialogRingerViewBinder$animateAndBindDrawerButtons$3, reason: invalid class name */
    final class AnonymousClass3 extends SuspendLambda implements Function2 {
        final /* synthetic */ int $count;
        final /* synthetic */ Runnable $onAnimationEnd;
        final /* synthetic */ Function2 $onProgressChanged;
        final /* synthetic */ int $previousIndex;
        final /* synthetic */ ImageButton $selectedButton;
        final /* synthetic */ RingerButtonUiModel $selectedButtonUiModel;
        final /* synthetic */ MotionLayout $this_animateAndBindDrawerButtons;
        final /* synthetic */ RingerViewModel $uiModel;
        final /* synthetic */ RingerButtonUiModel $unselectedButtonUiModel;
        final /* synthetic */ VolumeDialogRingerDrawerViewModel $viewModel;
        private /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ VolumeDialogRingerViewBinder this$0;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.volume.dialog.ringer.ui.binder.VolumeDialogRingerViewBinder$animateAndBindDrawerButtons$3$1, reason: invalid class name */
        final class AnonymousClass1 extends SuspendLambda implements Function2 {
            final /* synthetic */ int $count;
            final /* synthetic */ Function2 $onProgressChanged;
            final /* synthetic */ ImageButton $selectedButton;
            final /* synthetic */ RingerButtonUiModel $selectedButtonUiModel;
            final /* synthetic */ RingerViewModel $uiModel;
            int label;
            final /* synthetic */ VolumeDialogRingerViewBinder this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(VolumeDialogRingerViewBinder volumeDialogRingerViewBinder, ImageButton imageButton, RingerButtonUiModel ringerButtonUiModel, RingerViewModel ringerViewModel, int i, Function2 function2, Continuation continuation) {
                super(2, continuation);
                this.this$0 = volumeDialogRingerViewBinder;
                this.$selectedButton = imageButton;
                this.$selectedButtonUiModel = ringerButtonUiModel;
                this.$uiModel = ringerViewModel;
                this.$count = i;
                this.$onProgressChanged = function2;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass1(this.this$0, this.$selectedButton, this.$selectedButtonUiModel, this.$uiModel, this.$count, this.$onProgressChanged, continuation);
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
                    VolumeDialogRingerViewBinder volumeDialogRingerViewBinder = this.this$0;
                    ImageButton imageButton = this.$selectedButton;
                    RingerButtonUiModel ringerButtonUiModel = this.$selectedButtonUiModel;
                    Function2 volumeDialogRingerViewBinder$$ExternalSyntheticLambda1 = this.$uiModel.getCurrentButtonIndex() == this.$count - 1 ? this.$onProgressChanged : new VolumeDialogRingerViewBinder$$ExternalSyntheticLambda1(1);
                    this.label = 1;
                    if (VolumeDialogRingerViewBinder.access$animateTo(volumeDialogRingerViewBinder, imageButton, ringerButtonUiModel, volumeDialogRingerViewBinder$$ExternalSyntheticLambda1, this) == coroutine_suspended) {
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
        /* renamed from: com.android.systemui.volume.dialog.ringer.ui.binder.VolumeDialogRingerViewBinder$animateAndBindDrawerButtons$3$2, reason: invalid class name */
        final class AnonymousClass2 extends SuspendLambda implements Function2 {
            final /* synthetic */ int $count;
            final /* synthetic */ Function2 $onProgressChanged;
            final /* synthetic */ int $previousIndex;
            final /* synthetic */ ImageButton $unselectedButton;
            final /* synthetic */ RingerButtonUiModel $unselectedButtonUiModel;
            int label;
            final /* synthetic */ VolumeDialogRingerViewBinder this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass2(VolumeDialogRingerViewBinder volumeDialogRingerViewBinder, ImageButton imageButton, RingerButtonUiModel ringerButtonUiModel, int i, int i2, Function2 function2, Continuation continuation) {
                super(2, continuation);
                this.this$0 = volumeDialogRingerViewBinder;
                this.$unselectedButton = imageButton;
                this.$unselectedButtonUiModel = ringerButtonUiModel;
                this.$previousIndex = i;
                this.$count = i2;
                this.$onProgressChanged = function2;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass2(this.this$0, this.$unselectedButton, this.$unselectedButtonUiModel, this.$previousIndex, this.$count, this.$onProgressChanged, continuation);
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
                    VolumeDialogRingerViewBinder volumeDialogRingerViewBinder = this.this$0;
                    ImageButton imageButton = this.$unselectedButton;
                    RingerButtonUiModel ringerButtonUiModel = this.$unselectedButtonUiModel;
                    Function2 volumeDialogRingerViewBinder$$ExternalSyntheticLambda1 = this.$previousIndex == this.$count - 1 ? this.$onProgressChanged : new VolumeDialogRingerViewBinder$$ExternalSyntheticLambda1(2);
                    this.label = 1;
                    if (VolumeDialogRingerViewBinder.access$animateTo(volumeDialogRingerViewBinder, imageButton, ringerButtonUiModel, volumeDialogRingerViewBinder$$ExternalSyntheticLambda1, this) == coroutine_suspended) {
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
        /* renamed from: com.android.systemui.volume.dialog.ringer.ui.binder.VolumeDialogRingerViewBinder$animateAndBindDrawerButtons$3$3, reason: invalid class name and collision with other inner class name */
        final class C06183 extends SuspendLambda implements Function2 {
            final /* synthetic */ Runnable $onAnimationEnd;
            final /* synthetic */ MotionLayout $this_animateAndBindDrawerButtons;
            final /* synthetic */ RingerViewModel $uiModel;
            final /* synthetic */ VolumeDialogRingerDrawerViewModel $viewModel;
            int label;
            final /* synthetic */ VolumeDialogRingerViewBinder this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C06183(VolumeDialogRingerViewBinder volumeDialogRingerViewBinder, MotionLayout motionLayout, VolumeDialogRingerDrawerViewModel volumeDialogRingerDrawerViewModel, RingerViewModel ringerViewModel, Runnable runnable, Continuation continuation) {
                super(2, continuation);
                this.this$0 = volumeDialogRingerViewBinder;
                this.$this_animateAndBindDrawerButtons = motionLayout;
                this.$viewModel = volumeDialogRingerDrawerViewModel;
                this.$uiModel = ringerViewModel;
                this.$onAnimationEnd = runnable;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new C06183(this.this$0, this.$this_animateAndBindDrawerButtons, this.$viewModel, this.$uiModel, this.$onAnimationEnd, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((C06183) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    this.label = 1;
                    if (DelayKt.delay(300L, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ResultKt.throwOnFailure(obj);
                }
                VolumeDialogRingerViewBinder volumeDialogRingerViewBinder = this.this$0;
                MotionLayout motionLayout = this.$this_animateAndBindDrawerButtons;
                VolumeDialogRingerDrawerViewModel volumeDialogRingerDrawerViewModel = this.$viewModel;
                RingerViewModel ringerViewModel = this.$uiModel;
                Runnable runnable = this.$onAnimationEnd;
                Companion companion = VolumeDialogRingerViewBinder.Companion;
                volumeDialogRingerViewBinder.getClass();
                VolumeDialogRingerViewBinder.bindButtons(motionLayout, volumeDialogRingerDrawerViewModel, ringerViewModel, runnable, true);
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(ImageButton imageButton, RingerButtonUiModel ringerButtonUiModel, int i, MotionLayout motionLayout, int i2, RingerButtonUiModel ringerButtonUiModel2, VolumeDialogRingerViewBinder volumeDialogRingerViewBinder, RingerViewModel ringerViewModel, Function2 function2, VolumeDialogRingerDrawerViewModel volumeDialogRingerDrawerViewModel, Runnable runnable, Continuation continuation) {
            super(2, continuation);
            this.$selectedButton = imageButton;
            this.$selectedButtonUiModel = ringerButtonUiModel;
            this.$previousIndex = i;
            this.$this_animateAndBindDrawerButtons = motionLayout;
            this.$count = i2;
            this.$unselectedButtonUiModel = ringerButtonUiModel2;
            this.this$0 = volumeDialogRingerViewBinder;
            this.$uiModel = ringerViewModel;
            this.$onProgressChanged = function2;
            this.$viewModel = volumeDialogRingerDrawerViewModel;
            this.$onAnimationEnd = runnable;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass3 anonymousClass3 = new AnonymousClass3(this.$selectedButton, this.$selectedButtonUiModel, this.$previousIndex, this.$this_animateAndBindDrawerButtons, this.$count, this.$unselectedButtonUiModel, this.this$0, this.$uiModel, this.$onProgressChanged, this.$viewModel, this.$onAnimationEnd, continuation);
            anonymousClass3.L$0 = obj;
            return anonymousClass3;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass3) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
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
            if (((int) VolumeDialogRingerViewBinderKt.access$backgroundShape(this.$selectedButton).getCornerRadius()) != this.$selectedButtonUiModel.getCornerRadius()) {
                CoroutineTracingKt.launchTraced$default(coroutineScope, "VDRVB#selectedButtonAnimation", null, null, new AnonymousClass1(this.this$0, this.$selectedButton, this.$selectedButtonUiModel, this.$uiModel, this.$count, this.$onProgressChanged, null), 6);
            }
            int i = this.$previousIndex;
            if (i >= 0) {
                ImageButton imageButton = (ImageButton) this.$this_animateAndBindDrawerButtons.getChildAt(this.$count - i);
                if (((int) VolumeDialogRingerViewBinderKt.access$backgroundShape(imageButton).getCornerRadius()) != this.$unselectedButtonUiModel.getCornerRadius()) {
                    CoroutineTracingKt.launchTraced$default(coroutineScope, "VDRVB#unselectedButtonAnimation", null, null, new AnonymousClass2(this.this$0, imageButton, this.$unselectedButtonUiModel, this.$previousIndex, this.$count, this.$onProgressChanged, null), 6);
                }
            }
            return CoroutineTracingKt.launchTraced$default(coroutineScope, "VDRVB#bindButtons", null, null, new C06183(this.this$0, this.$this_animateAndBindDrawerButtons, this.$viewModel, this.$uiModel, this.$onAnimationEnd, null), 6);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.volume.dialog.ringer.ui.binder.VolumeDialogRingerViewBinder$bind$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ View $ringerBackgroundView;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(View view, Continuation continuation) {
            super(2, continuation);
            this.$ringerBackgroundView = view;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return VolumeDialogRingerViewBinder.this.new AnonymousClass1(this.$ringerBackgroundView, continuation);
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
                VolumeDialogViewModel volumeDialogViewModel = VolumeDialogRingerViewBinder.this.dialogViewModel;
                View[] viewArr = {this.$ringerBackgroundView};
                this.label = 1;
                if (volumeDialogViewModel.addTouchableBounds(viewArr, this) == coroutine_suspended) {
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
    /* renamed from: com.android.systemui.volume.dialog.ringer.ui.binder.VolumeDialogRingerViewBinder$bind$2, reason: invalid class name */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        final /* synthetic */ View $ringerBackgroundView;
        final /* synthetic */ View $view;
        final /* synthetic */ View $volumeDialogBackgroundView;
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.volume.dialog.ringer.ui.binder.VolumeDialogRingerViewBinder$bind$2$1, reason: invalid class name */
        public final class AnonymousClass1 implements FlowCollector {
            public /* synthetic */ View $ringerBackgroundView;
            public /* synthetic */ View $view;
            public /* synthetic */ View $volumeDialogBackgroundView;
            public /* synthetic */ VolumeDialogRingerViewBinder this$0;

            @Override // kotlinx.coroutines.flow.FlowCollector
            public final Object emit(Object obj, Continuation continuation) {
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                VolumeDialogRingerViewBinder volumeDialogRingerViewBinder = this.this$0;
                if (this.$view.isAttachedToWindow()) {
                    if (zBooleanValue) {
                        VolumeDialogRingerViewBinder.access$startEarlyWakeup(volumeDialogRingerViewBinder);
                    } else {
                        VolumeDialogRingerViewBinder.access$endEarlyWakeup(volumeDialogRingerViewBinder);
                    }
                }
                View view = this.$volumeDialogBackgroundView;
                Companion companion = VolumeDialogRingerViewBinder.Companion;
                volumeDialogRingerViewBinder.setIsBlurSupported(view, zBooleanValue);
                volumeDialogRingerViewBinder.setIsBlurSupported(this.$ringerBackgroundView, zBooleanValue);
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(View view, View view2, View view3, Continuation continuation) {
            super(2, continuation);
            this.$view = view;
            this.$volumeDialogBackgroundView = view2;
            this.$ringerBackgroundView = view3;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return VolumeDialogRingerViewBinder.this.new AnonymousClass2(this.$view, this.$volumeDialogBackgroundView, this.$ringerBackgroundView, continuation);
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
                StateFlow stateFlowIsBlurCurrentlySupported = VolumeDialogRingerViewBinder.this.windowRootViewBlurInteractor.isBlurCurrentlySupported();
                View view = this.$view;
                VolumeDialogRingerViewBinder volumeDialogRingerViewBinder = VolumeDialogRingerViewBinder.this;
                View view2 = this.$volumeDialogBackgroundView;
                View view3 = this.$ringerBackgroundView;
                AnonymousClass1 anonymousClass1 = new AnonymousClass1();
                anonymousClass1.$view = view;
                anonymousClass1.this$0 = volumeDialogRingerViewBinder;
                anonymousClass1.$volumeDialogBackgroundView = view2;
                anonymousClass1.$ringerBackgroundView = view3;
                VarHandle.storeStoreFence();
                this.label = 1;
                if (stateFlowIsBlurCurrentlySupported.collect(anonymousClass1, this) == coroutine_suspended) {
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
    /* renamed from: com.android.systemui.volume.dialog.ringer.ui.binder.VolumeDialogRingerViewBinder$bind$3, reason: invalid class name and case insensitive filesystem */
    final class C17643 extends SuspendLambda implements Function2 {
        final /* synthetic */ ReadWriteProperty $backgroundAnimationProgress$delegate;
        final /* synthetic */ float[] $bottomCornerRadii;
        final /* synthetic */ float $bottomDefaultRadius;
        final /* synthetic */ MotionLayout $drawerContainer;
        final /* synthetic */ View $ringerBackgroundView;
        final /* synthetic */ VolumeDialogRingerDrawerTransitionListener $ringerDrawerTransitionListener;
        final /* synthetic */ RingerButtonUiModel $selectedButtonUiModel;
        final /* synthetic */ RingerButtonUiModel $unselectedButtonUiModel;
        final /* synthetic */ View $view;
        final /* synthetic */ View $volumeDialogBackgroundView;
        final /* synthetic */ int $volumeDialogBgFullRadius;
        int I$0;
        /* synthetic */ Object L$0;
        Object L$1;
        int label;
        final /* synthetic */ VolumeDialogRingerViewBinder this$0;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.volume.dialog.ringer.ui.binder.VolumeDialogRingerViewBinder$bind$3$2, reason: invalid class name */
        public final class AnonymousClass2 implements Runnable {
            public /* synthetic */ MotionLayout $drawerContainer;
            public /* synthetic */ int $orientation;
            public /* synthetic */ View $ringerBackgroundView;
            public /* synthetic */ VolumeDialogRingerDrawerTransitionListener $ringerDrawerTransitionListener;
            public /* synthetic */ RingerViewModel $uiModel;
            public /* synthetic */ VolumeDialogRingerViewBinder this$0;

            @Override // java.lang.Runnable
            public final void run() throws IllegalAccessException, Resources.NotFoundException, IllegalArgumentException {
                int currentButtonIndex = this.$uiModel.getCurrentButtonIndex();
                int size = this.$uiModel.getAvailableButtons().size() - 1;
                VolumeDialogRingerDrawerTransitionListener volumeDialogRingerDrawerTransitionListener = this.$ringerDrawerTransitionListener;
                if (currentButtonIndex == size) {
                    volumeDialogRingerDrawerTransitionListener.setProgressChangeEnabled(false);
                } else {
                    volumeDialogRingerDrawerTransitionListener.setProgressChangeEnabled(true);
                }
                VolumeDialogRingerViewBinder volumeDialogRingerViewBinder = this.this$0;
                MotionLayout motionLayout = this.$drawerContainer;
                View view = this.$ringerBackgroundView;
                int currentButtonIndex2 = this.$uiModel.getCurrentButtonIndex();
                int i = this.$orientation;
                Companion companion = VolumeDialogRingerViewBinder.Companion;
                volumeDialogRingerViewBinder.getClass();
                motionLayout.setTransition(R.id.close_to_open_transition);
                MotionScene.Transition transition = motionLayout.getTransition(R.id.close_to_open_transition);
                transition.mDefaultInterpolator = -2;
                transition.mDefaultInterpolatorString = null;
                transition.mDefaultInterpolatorID = R.anim.volume_dialog_ringer_close;
                RingerDrawerConstraintsUtilsKt.updateCloseState(motionLayout, currentButtonIndex2, i, view);
                motionLayout.transitionToState(R.id.volume_dialog_ringer_drawer_close);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C17643(View view, MotionLayout motionLayout, VolumeDialogRingerViewBinder volumeDialogRingerViewBinder, View view2, float f, float[] fArr, RingerButtonUiModel ringerButtonUiModel, RingerButtonUiModel ringerButtonUiModel2, VolumeDialogRingerDrawerTransitionListener volumeDialogRingerDrawerTransitionListener, View view3, int i, ReadWriteProperty readWriteProperty, Continuation continuation) {
            super(2, continuation);
            this.$view = view;
            this.$drawerContainer = motionLayout;
            this.this$0 = volumeDialogRingerViewBinder;
            this.$volumeDialogBackgroundView = view2;
            this.$bottomDefaultRadius = f;
            this.$bottomCornerRadii = fArr;
            this.$selectedButtonUiModel = ringerButtonUiModel;
            this.$unselectedButtonUiModel = ringerButtonUiModel2;
            this.$ringerDrawerTransitionListener = volumeDialogRingerDrawerTransitionListener;
            this.$ringerBackgroundView = view3;
            this.$volumeDialogBgFullRadius = i;
            this.$backgroundAnimationProgress$delegate = readWriteProperty;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            C17643 c17643 = new C17643(this.$view, this.$drawerContainer, this.this$0, this.$volumeDialogBackgroundView, this.$bottomDefaultRadius, this.$bottomCornerRadii, this.$selectedButtonUiModel, this.$unselectedButtonUiModel, this.$ringerDrawerTransitionListener, this.$ringerBackgroundView, this.$volumeDialogBgFullRadius, this.$backgroundAnimationProgress$delegate, continuation);
            c17643.L$0 = obj;
            return c17643;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C17643) create((RingerViewModelState) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:34:0x0170, code lost:
        
            if (r0.animateAndBindDrawerButtons(r1, r2, r3, r5, r5, r6, r7, r16) == r9) goto L40;
         */
        /* JADX WARN: Removed duplicated region for block: B:44:0x01b3  */
        /* JADX WARN: Removed duplicated region for block: B:45:0x01b7  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r17) throws java.lang.IllegalAccessException, android.content.res.Resources.NotFoundException, java.lang.IllegalArgumentException {
            /*
                Method dump skipped, instructions count: 571
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.volume.dialog.ringer.ui.binder.VolumeDialogRingerViewBinder.C17643.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.volume.dialog.ringer.ui.binder.VolumeDialogRingerViewBinder$bindDrawerButton$1, reason: invalid class name and case insensitive filesystem */
    public final class ViewOnClickListenerC17651 implements View.OnClickListener {
        public /* synthetic */ RingerButtonViewModel $buttonViewModel;
        public /* synthetic */ boolean $isSelected;
        public /* synthetic */ VolumeDialogRingerDrawerViewModel $viewModel;

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            this.$viewModel.m6915onRingerButtonClicked28s9KyU(this.$buttonViewModel.m6908getRingerModeEBv56Hg(), this.$isSelected);
        }
    }

    static {
        MutablePropertyReference0Impl mutablePropertyReference0Impl = new MutablePropertyReference0Impl(VolumeDialogRingerViewBinder.class, "backgroundAnimationProgress");
        Reflection.factory.getClass();
        $$delegatedProperties = new KProperty[]{mutablePropertyReference0Impl};
        Companion = new Companion();
    }

    public VolumeDialogRingerViewBinder(VolumeDialogRingerDrawerViewModel volumeDialogRingerDrawerViewModel, VolumeDialogViewModel volumeDialogViewModel, WindowRootViewBlurInteractor windowRootViewBlurInteractor) {
        this.viewModel = volumeDialogRingerDrawerViewModel;
        this.dialogViewModel = volumeDialogViewModel;
        this.windowRootViewBlurInteractor = windowRootViewBlurInteractor;
        SpringForce springForce = new SpringForce(1.0f);
        springForce.setStiffness(800.0f);
        springForce.setDampingRatio(0.6f);
        this.roundnessSpringForce = springForce;
        SpringForce springForce2 = new SpringForce(1.0f);
        springForce2.setStiffness(3800.0f);
        springForce2.setDampingRatio(1.0f);
        this.colorSpringForce = springForce2;
        this.rgbEvaluator = new ArgbEvaluator();
        this.transaction = new SurfaceControl.Transaction();
        EarlyWakeupInfo earlyWakeupInfo = new EarlyWakeupInfo();
        earlyWakeupInfo.token = new Binder();
        earlyWakeupInfo.trace = TAG;
        this.earlyWakeupInfo = earlyWakeupInfo;
        VolumeDialogRingerViewBinder$onAttachStateChangeListener$1 volumeDialogRingerViewBinder$onAttachStateChangeListener$1 = new VolumeDialogRingerViewBinder$onAttachStateChangeListener$1();
        volumeDialogRingerViewBinder$onAttachStateChangeListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.onAttachStateChangeListener = volumeDialogRingerViewBinder$onAttachStateChangeListener$1;
    }

    public static final Object access$animateTo(VolumeDialogRingerViewBinder volumeDialogRingerViewBinder, ImageButton imageButton, RingerButtonUiModel ringerButtonUiModel, Function2 function2, SuspendLambda suspendLambda) {
        volumeDialogRingerViewBinder.getClass();
        SpringAnimation spring = new SpringAnimation(new FloatValueHolder(0.0f), 0).setSpring(volumeDialogRingerViewBinder.roundnessSpringForce);
        SpringAnimation spring2 = new SpringAnimation(new FloatValueHolder(0.0f), 0).setSpring(volumeDialogRingerViewBinder.colorSpringForce);
        float cornerRadius = VolumeDialogRingerViewBinderKt.access$backgroundShape(imageButton).getCornerRadius();
        float cornerRadius2 = ringerButtonUiModel.getCornerRadius() - VolumeDialogRingerViewBinderKt.access$backgroundShape(imageButton).getCornerRadius();
        spring.setMinimumVisibleChange(0.05f);
        spring2.setMinimumVisibleChange(0.05f);
        Object objCoroutineScope = CoroutineScopeKt.coroutineScope(new VolumeDialogRingerViewBinder$animateTo$3(spring, spring2, volumeDialogRingerViewBinder, imageButton, ringerButtonUiModel, function2, cornerRadius2, cornerRadius, null), suspendLambda);
        return objCoroutineScope == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCoroutineScope : Unit.INSTANCE;
    }

    public static final void access$applyCorners(VolumeDialogRingerViewBinder volumeDialogRingerViewBinder, View view, int i, int i2, float f) {
        float f2 = i - (f * i2);
        if (volumeDialogRingerViewBinder.viewModel.getShowBlur()) {
            LayerDrawable layerDrawable = (LayerDrawable) view.getBackground();
            layerDrawable.getDrawable(0).setCornerRadius(f2);
            ((GradientDrawable) layerDrawable.getDrawable(1)).setCornerRadius(f2);
        } else {
            ((GradientDrawable) view.getBackground()).setCornerRadius(f2);
        }
        view.getBackground().invalidateSelf();
    }

    public static final void access$endEarlyWakeup(VolumeDialogRingerViewBinder volumeDialogRingerViewBinder) {
        if (volumeDialogRingerViewBinder.isInEarlyWakeUp) {
            volumeDialogRingerViewBinder.transaction.setEarlyWakeupEnd(volumeDialogRingerViewBinder.earlyWakeupInfo);
            volumeDialogRingerViewBinder.transaction.apply();
            volumeDialogRingerViewBinder.isInEarlyWakeUp = false;
        }
    }

    public static final void access$startEarlyWakeup(VolumeDialogRingerViewBinder volumeDialogRingerViewBinder) {
        if (volumeDialogRingerViewBinder.isInEarlyWakeUp) {
            return;
        }
        volumeDialogRingerViewBinder.transaction.setEarlyWakeupStart(volumeDialogRingerViewBinder.earlyWakeupInfo);
        volumeDialogRingerViewBinder.transaction.apply();
        volumeDialogRingerViewBinder.isInEarlyWakeUp = true;
    }

    public static void bindButtons(MotionLayout motionLayout, VolumeDialogRingerDrawerViewModel volumeDialogRingerDrawerViewModel, RingerViewModel ringerViewModel, Runnable runnable, boolean z) {
        int size = ringerViewModel.getAvailableButtons().size();
        List<RingerButtonViewModel> availableButtons = ringerViewModel.getAvailableButtons();
        int size2 = availableButtons.size();
        for (int i = 0; i < size2; i++) {
            RingerButtonViewModel selectedButton = availableButtons.get(i);
            ImageButton imageButton = (ImageButton) motionLayout.getChildAt(size - i);
            boolean z2 = ringerViewModel.getDrawerState() instanceof RingerDrawerState.Open;
            if (i == ringerViewModel.getCurrentButtonIndex()) {
                if (!z2) {
                    selectedButton = ringerViewModel.getSelectedButton();
                }
                bindDrawerButton(imageButton, selectedButton, volumeDialogRingerDrawerViewModel, z2, true, z);
            } else {
                bindDrawerButton(imageButton, selectedButton, volumeDialogRingerDrawerViewModel, z2, false, z);
            }
        }
        if (runnable != null) {
            runnable.run();
        }
    }

    public static void bindDrawerButton(ImageButton imageButton, RingerButtonViewModel ringerButtonViewModel, VolumeDialogRingerDrawerViewModel volumeDialogRingerDrawerViewModel, boolean z, boolean z2, boolean z3) {
        imageButton.setSelected(z2);
        String string = imageButton.getContext().getString(ringerButtonViewModel.getContentDescriptionResId());
        imageButton.setImageResource(ringerButtonViewModel.getImageResId());
        if (z2 && !z) {
            string = imageButton.getContext().getString(R.string.volume_ringer_drawer_closed_content_description, string);
        }
        imageButton.setContentDescription(string);
        if (z2 && !z3) {
            imageButton.setBackgroundResource(R.drawable.volume_drawer_selection_bg);
            imageButton.setColorFilter(imageButton.getContext().getColor(android.R.color.primary_text_default_material_dark));
            imageButton.setBackground(imageButton.getBackground().mutate());
        } else if (!z3) {
            imageButton.setBackgroundResource(R.drawable.volume_ringer_item_bg);
            imageButton.setColorFilter(imageButton.getContext().getColor(android.R.color.primary_text_holo_light));
            imageButton.setBackground(imageButton.getBackground().mutate());
        }
        ViewOnClickListenerC17651 viewOnClickListenerC17651 = new ViewOnClickListenerC17651();
        viewOnClickListenerC17651.$viewModel = volumeDialogRingerDrawerViewModel;
        viewOnClickListenerC17651.$buttonViewModel = ringerButtonViewModel;
        viewOnClickListenerC17651.$isSelected = z2;
        VarHandle.storeStoreFence();
        imageButton.setOnClickListener(viewOnClickListenerC17651);
    }

    public final Object animateAndBindDrawerButtons(MotionLayout motionLayout, VolumeDialogRingerDrawerViewModel volumeDialogRingerDrawerViewModel, RingerViewModel ringerViewModel, RingerButtonUiModel ringerButtonUiModel, RingerButtonUiModel ringerButtonUiModel2, Function2 function2, C17643.AnonymousClass2 anonymousClass2, Continuation continuation) {
        int childCount = (motionLayout.getChildCount() - ringerViewModel.getAvailableButtons().size()) - 1;
        int i = 0;
        if (childCount > 0) {
            motionLayout.removeViews(0, childCount);
        } else if (childCount < 0) {
            LayoutInflater layoutInflaterFrom = LayoutInflater.from(motionLayout.getContext());
            int i2 = -childCount;
            for (int i3 = 0; i3 < i2; i3++) {
                layoutInflaterFrom.inflate(R.layout.volume_ringer_button, (ViewGroup) motionLayout, true);
                motionLayout.getChildAt(motionLayout.getChildCount() - 1).setId(View.generateViewId());
            }
        }
        if (ringerViewModel.getDrawerState() instanceof RingerDrawerState.Closed) {
            int iM6910getCurrentModeEBv56Hg = ((RingerDrawerState.Closed) ringerViewModel.getDrawerState()).m6910getCurrentModeEBv56Hg();
            int iM6911getPreviousModeEBv56Hg = ((RingerDrawerState.Closed) ringerViewModel.getDrawerState()).m6911getPreviousModeEBv56Hg();
            int i4 = RingerMode.$r8$clinit;
            if (iM6910getCurrentModeEBv56Hg != iM6911getPreviousModeEBv56Hg) {
                int size = ringerViewModel.getAvailableButtons().size();
                ImageButton imageButton = (ImageButton) motionLayout.getChildAt(size - ringerViewModel.getCurrentButtonIndex());
                Iterator<RingerButtonViewModel> it = ringerViewModel.getAvailableButtons().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        i = -1;
                        break;
                    }
                    if (it.next().m6908getRingerModeEBv56Hg() == ((RingerDrawerState.Closed) ringerViewModel.getDrawerState()).m6911getPreviousModeEBv56Hg()) {
                        break;
                    }
                    i++;
                }
                Object objCoroutineScope = CoroutineScopeKt.coroutineScope(new AnonymousClass3(imageButton, ringerButtonUiModel, i, motionLayout, size, ringerButtonUiModel2, this, ringerViewModel, function2, volumeDialogRingerDrawerViewModel, anonymousClass2, null), continuation);
                return objCoroutineScope == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCoroutineScope : Unit.INSTANCE;
            }
        }
        bindButtons(motionLayout, volumeDialogRingerDrawerViewModel, ringerViewModel, anonymousClass2, false);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Type inference failed for: r12v1, types: [com.android.systemui.volume.dialog.ringer.ui.binder.VolumeDialogRingerViewBinder$bind$$inlined$observable$1, kotlin.properties.ReadWriteProperty] */
    @Override // com.android.systemui.volume.dialog.ui.binder.ViewBinder
    public void bind(CoroutineScope coroutineScope, View view) {
        View viewRequireViewById = view.requireViewById(R.id.volume_dialog_background);
        final View viewRequireViewById2 = view.requireViewById(R.id.ringer_buttons_background);
        MotionLayout motionLayout = (MotionLayout) view.requireViewById(R.id.volume_ringer_drawer);
        RingerButtonUiModel.Companion companion = RingerButtonUiModel.Companion;
        RingerButtonUiModel unselectedButton = companion.getUnselectedButton(view.getContext());
        RingerButtonUiModel selectedButton = companion.getSelectedButton(view.getContext());
        final int iM = StructureAdapter$StructureHolder$$ExternalSyntheticOutline0.m(R.dimen.volume_dialog_background_square_corner_radius, view);
        final int iM2 = StructureAdapter$StructureHolder$$ExternalSyntheticOutline0.m(R.dimen.volume_dialog_background_corner_radius, view);
        float f = iM2;
        float[] fArr = {0.0f, 0.0f, 0.0f, 0.0f, f, f, f, f};
        ?? r12 = new ObservableProperty(this) { // from class: com.android.systemui.volume.dialog.ringer.ui.binder.VolumeDialogRingerViewBinder$bind$$inlined$observable$1
            public final /* synthetic */ VolumeDialogRingerViewBinder this$0;

            /* JADX WARN: Illegal instructions before constructor call */
            {
                Float fValueOf = Float.valueOf(0.0f);
                this.this$0 = this;
                super(fValueOf);
            }

            @Override // kotlin.properties.ObservableProperty
            public final void afterChange(KProperty kProperty, Object obj, Object obj2) {
                float fFloatValue = ((Number) obj2).floatValue();
                ((Number) obj).floatValue();
                View view2 = viewRequireViewById2;
                int i = iM;
                int i2 = iM2;
                VolumeDialogRingerViewBinder.access$applyCorners(this.this$0, view2, i2, i2 - i, fFloatValue);
            }
        };
        VolumeDialogRingerViewBinder$$ExternalSyntheticLambda0 volumeDialogRingerViewBinder$$ExternalSyntheticLambda0 = new VolumeDialogRingerViewBinder$$ExternalSyntheticLambda0();
        volumeDialogRingerViewBinder$$ExternalSyntheticLambda0.f$0 = r12;
        VarHandle.storeStoreFence();
        VolumeDialogRingerDrawerTransitionListener volumeDialogRingerDrawerTransitionListener = new VolumeDialogRingerDrawerTransitionListener(volumeDialogRingerViewBinder$$ExternalSyntheticLambda0);
        motionLayout.setTransitionListener(volumeDialogRingerDrawerTransitionListener);
        updateBackground(viewRequireViewById);
        updateBackground(viewRequireViewById2);
        CoroutineTracingKt.launchTraced$default(coroutineScope, "VDRVB#addTouchableBounds", null, null, new AnonymousClass1(viewRequireViewById2, null), 6);
        if (this.viewModel.getShowBlur()) {
            CoroutineTracingKt.launchTraced$default(coroutineScope, "VDRVB#isBlurCurrentlySupported", null, null, new AnonymousClass2(view, viewRequireViewById, viewRequireViewById2, null), 6);
            view.addOnAttachStateChangeListener(this.onAttachStateChangeListener);
        }
        CoroutineTracingKt.launchInTraced(FlowKt.mapLatest(this.viewModel.getRingerViewModel(), new C17643(view, motionLayout, this, viewRequireViewById, f, fArr, selectedButton, unselectedButton, volumeDialogRingerDrawerTransitionListener, viewRequireViewById2, iM2, r12, null)), "VDRVB#ringerViewModel", coroutineScope);
    }

    public final void setIsBlurSupported(View view, boolean z) {
        if (this.viewModel.getShowBlur()) {
            LayerDrawable layerDrawable = (LayerDrawable) view.getBackground();
            layerDrawable.getDrawable(0).setBlurRadius(z ? StructureAdapter$StructureHolder$$ExternalSyntheticOutline0.m(R.dimen.volume_dialog_background_surface_blur_radius, view) : 0);
            ((GradientDrawable) layerDrawable.getDrawable(1)).setColor(view.getContext().getColor(z ? R.color.volume_dialog_view_background_blur : R.color.volume_dialog_view_background_blur_fallback));
        }
    }

    public final void updateBackground(View view) {
        if (!this.viewModel.getShowBlur() || !(view.getBackground() instanceof GradientDrawable)) {
            view.setBackground(view.getBackground().mutate());
            return;
        }
        GradientDrawable gradientDrawable = (GradientDrawable) view.getBackground();
        Drawable drawableCreateBackgroundBlurDrawable = view.getViewRootImpl().createBackgroundBlurDrawable();
        drawableCreateBackgroundBlurDrawable.setCornerRadius(StructureAdapter$StructureHolder$$ExternalSyntheticOutline0.m(R.dimen.volume_dialog_background_corner_radius, view));
        drawableCreateBackgroundBlurDrawable.setBlurRadius(0);
        view.setBackgroundDrawable(new LayerDrawable(new Drawable[]{drawableCreateBackgroundBlurDrawable, gradientDrawable}));
        setIsBlurSupported(view, ((Boolean) this.windowRootViewBlurInteractor.isBlurCurrentlySupported().getValue()).booleanValue());
    }
}

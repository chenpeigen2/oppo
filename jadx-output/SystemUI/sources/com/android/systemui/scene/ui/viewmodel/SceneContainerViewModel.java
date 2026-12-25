package com.android.systemui.scene.ui.viewmodel;

import android.content.res.Resources;
import android.os.Build;
import android.view.MotionEvent;
import android.view.WindowInsetsController;
import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.compose.animation.scene.ContentKey;
import com.android.compose.animation.scene.DynamicSizeEdgeDetector;
import com.android.compose.animation.scene.OverlayKey;
import com.android.compose.animation.scene.SceneKey;
import com.android.compose.animation.scene.SwipeSourceDetector;
import com.android.compose.animation.scene.UserAction;
import com.android.compose.animation.scene.UserActionResult;
import com.android.compose.animation.scene.content.state.TransitionState;
import com.android.systemui.ExpandHelper$$ExternalSyntheticOutline0;
import com.android.systemui.R;
import com.android.systemui.accessibility.domain.interactor.AccessibilityInteractor;
import com.android.systemui.classifier.domain.interactor.FalsingInteractor;
import com.android.systemui.desktop.domain.interactor.DesktopInteractor;
import com.android.systemui.deviceentry.domain.interactor.DeviceUnlockedInteractor;
import com.android.systemui.deviceentry.shared.model.DeviceUnlockStatus;
import com.android.systemui.keyguard.domain.interactor.KeyguardInteractor;
import com.android.systemui.keyguard.domain.interactor.KeyguardTransitionInteractor;
import com.android.systemui.keyguard.ui.viewmodel.BurnInMovementState;
import com.android.systemui.keyguard.ui.viewmodel.LightRevealScrimViewModel;
import com.android.systemui.lifecycle.HydratedActivatable;
import com.android.systemui.lifecycle.Hydrator;
import com.android.systemui.power.data.repository.PowerRepositoryImpl;
import com.android.systemui.power.domain.interactor.PowerInteractor;
import com.android.systemui.qs.panels.ui.viewmodel.AnimateQsTilesViewModel;
import com.android.systemui.scene.domain.interactor.OnBootTransitionInteractor;
import com.android.systemui.scene.domain.interactor.SceneInteractor;
import com.android.systemui.scene.shared.logger.SceneLogger;
import com.android.systemui.scene.shared.model.Overlays;
import com.android.systemui.scene.shared.model.Scenes;
import com.android.systemui.scene.ui.composable.Overlay;
import com.android.systemui.scene.ui.viewmodel.DualShadeEducationalTooltipsViewModel;
import com.android.systemui.scene.ui.viewmodel.SceneContainerHapticsViewModel;
import com.android.systemui.scene.ui.viewmodel.SceneTransitionBlurViewModel;
import com.android.systemui.scene.ui.viewmodel.ToBouncerTransitionViewModel;
import com.android.systemui.shade.domain.interactor.ShadeModeInteractor;
import com.android.systemui.statusbar.domain.interactor.RemoteInputInteractor;
import com.android.systemui.statusbar.notification.domain.interactor.NotificationContainerInteractor;
import com.android.systemui.statusbar.ui.SystemBarUtilsState;
import com.android.systemui.wallpapers.ui.viewmodel.WallpaperViewModel;
import dagger.Lazy;
import java.lang.invoke.VarHandle;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt___MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import kotlin.text.Regex$$ExternalSyntheticBUOutline0;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.StateFlow;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class SceneContainerViewModel extends HydratedActivatable {
    public static final /* synthetic */ KProperty[] $$delegatedProperties = {new PropertyReference1Impl(SceneContainerViewModel.class, "isAodOrDozing", "isAodOrDozing()Z", 0), ExpandHelper$$ExternalSyntheticOutline0.m(Reflection.factory, SceneContainerViewModel.class, "statusBarHeightPx", "getStatusBarHeightPx()I", 0), new PropertyReference1Impl(SceneContainerViewModel.class, "swipeSourceDetector", "getSwipeSourceDetector()Lcom/android/compose/animation/scene/SwipeSourceDetector;", 0), new PropertyReference1Impl(SceneContainerViewModel.class, "ribbonColorSaturation", "getRibbonColorSaturation()F", 0), new PropertyReference1Impl(SceneContainerViewModel.class, "accessibilityEnabled", "getAccessibilityEnabled()Z", 0), new PropertyReference1Impl(SceneContainerViewModel.class, "isDesktopStatusBarEnabled", "isDesktopStatusBarEnabled()Z", 0)};
    private final ReadOnlyProperty accessibilityEnabled$delegate;
    private final AccessibilityInteractor accessibilityInteractor;
    private final AnimateQsTilesViewModel.Factory animateQsTilesViewModelFactory;
    private final SceneTransitionBlurViewModel blurViewModel;
    private final BurnInMovementState.Factory burnInMovementFactory;
    private final BurnInMovementState burnInMovementState;
    private final DeviceUnlockedInteractor deviceUnlockedInteractor;
    private final DualShadeEducationalTooltipsViewModel.Factory dualShadeEducationalTooltipsViewModelFactory;
    public final float dualShadeGestureSplitRatio;
    private final DynamicSizeEdgeDetector dynamicSizeEdgeDetector;
    private ContentKey falsingCheckRejectsTransitionToContent;
    private final FalsingInteractor falsingInteractor;
    private final SceneContainerHapticsViewModel hapticsViewModel;
    private final ReadOnlyProperty isAodOrDozing$delegate;
    private final ReadOnlyProperty isDesktopStatusBarEnabled$delegate;
    private Boolean lastNavigationBarVisibleRequest;
    private final LightRevealScrimViewModel lightRevealScrim;
    private final SceneLogger logger;
    private final Function1 motionEventHandlerReceiver;
    private final NotificationContainerInteractor notificationContainerInteractor;
    private final OnBootTransitionInteractor onBootTransitionInteractor;
    private final PowerInteractor powerInteractor;
    private final RemoteInputInteractor remoteInputInteractor;
    private final Resources resources;
    private final ReadOnlyProperty ribbonColorSaturation$delegate;
    private final SceneInteractor sceneInteractor;
    private final ShadeModeInteractor shadeModeInteractor;
    private final ReadOnlyProperty statusBarHeightPx$delegate;
    private final ReadOnlyProperty swipeSourceDetector$delegate;
    private final SystemBarUtilsState systemBarUtilsState;
    private final ToBouncerTransitionViewModel toBouncerTransitionViewModel;
    private final Lazy toastDisplayer;
    private final WallpaperViewModel wallpaperViewModel;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public interface Factory {
        SceneContainerViewModel create(Function1 function1);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface MotionEventHandler {
        void onEmptySpaceMotionEvent(MotionEvent motionEvent);

        void onMotionEvent(MotionEvent motionEvent);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.scene.ui.viewmodel.SceneContainerViewModel$onActivated$2, reason: invalid class name */
    public final class AnonymousClass2 implements MotionEventHandler {
        public /* synthetic */ SceneContainerViewModel this$0;

        @Override // com.android.systemui.scene.ui.viewmodel.SceneContainerViewModel.MotionEventHandler
        public final void onEmptySpaceMotionEvent(MotionEvent motionEvent) {
            this.this$0.onEmptySpaceMotionEvent(motionEvent);
        }

        @Override // com.android.systemui.scene.ui.viewmodel.SceneContainerViewModel.MotionEventHandler
        public final void onMotionEvent(MotionEvent motionEvent) {
            this.this$0.onMotionEvent(motionEvent);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.scene.ui.viewmodel.SceneContainerViewModel$onActivated$3, reason: invalid class name */
    final class AnonymousClass3 extends SuspendLambda implements Function2 {
        private /* synthetic */ Object L$0;
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.scene.ui.viewmodel.SceneContainerViewModel$onActivated$3$1, reason: invalid class name */
        final class AnonymousClass1 extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ SceneContainerViewModel this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(SceneContainerViewModel sceneContainerViewModel, Continuation continuation) {
                super(2, continuation);
                this.this$0 = sceneContainerViewModel;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass1(this.this$0, continuation);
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
                    SceneTransitionBlurViewModel blurViewModel = this.this$0.getBlurViewModel();
                    this.label = 1;
                    if (blurViewModel.activate(this) == coroutine_suspended) {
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
        /* renamed from: com.android.systemui.scene.ui.viewmodel.SceneContainerViewModel$onActivated$3$2, reason: invalid class name */
        final class AnonymousClass2 extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ SceneContainerViewModel this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass2(SceneContainerViewModel sceneContainerViewModel, Continuation continuation) {
                super(2, continuation);
                this.this$0 = sceneContainerViewModel;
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
                    SceneContainerHapticsViewModel hapticsViewModel = this.this$0.getHapticsViewModel();
                    this.label = 1;
                    if (hapticsViewModel.activate(this) == coroutine_suspended) {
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
        /* renamed from: com.android.systemui.scene.ui.viewmodel.SceneContainerViewModel$onActivated$3$3, reason: invalid class name and collision with other inner class name */
        final class C03963 extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ SceneContainerViewModel this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C03963(SceneContainerViewModel sceneContainerViewModel, Continuation continuation) {
                super(2, continuation);
                this.this$0 = sceneContainerViewModel;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new C03963(this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((C03963) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    NotificationContainerInteractor notificationContainerInteractor = this.this$0.notificationContainerInteractor;
                    this.label = 1;
                    if (notificationContainerInteractor.activate(this) == coroutine_suspended) {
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
        /* renamed from: com.android.systemui.scene.ui.viewmodel.SceneContainerViewModel$onActivated$3$4, reason: invalid class name */
        final class AnonymousClass4 extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ SceneContainerViewModel this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass4(SceneContainerViewModel sceneContainerViewModel, Continuation continuation) {
                super(2, continuation);
                this.this$0 = sceneContainerViewModel;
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
                    BurnInMovementState burnInMovementState = this.this$0.getBurnInMovementState();
                    this.label = 1;
                    if (burnInMovementState.activate(this) == coroutine_suspended) {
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

        public AnonymousClass3(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass3 anonymousClass3 = SceneContainerViewModel.this.new AnonymousClass3(continuation);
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
            CoroutineTracingKt.launchTraced$default(coroutineScope, "SceneTransitionBlurViewModel", null, null, new AnonymousClass1(SceneContainerViewModel.this, null), 6);
            CoroutineTracingKt.launchTraced$default(coroutineScope, "SceneContainerHapticsViewModel", null, null, new AnonymousClass2(SceneContainerViewModel.this, null), 6);
            CoroutineTracingKt.launchTraced$default(coroutineScope, "NotificationContainerInteractor", null, null, new C03963(SceneContainerViewModel.this, null), 6);
            return CoroutineTracingKt.launchTraced$default(coroutineScope, "BurnInMovementState", null, null, new AnonymousClass4(SceneContainerViewModel.this, null), 6);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.scene.ui.viewmodel.SceneContainerViewModel$updateNavigationBarVisibility$2, reason: invalid class name and case insensitive filesystem */
    final class C15392 extends SuspendLambda implements Function2 {
        final /* synthetic */ boolean $aodOrDozing;
        final /* synthetic */ boolean $hasAnyEnabledBackHandler;
        final /* synthetic */ boolean $hasBackAction;
        final /* synthetic */ SceneKey $sceneKey;
        final /* synthetic */ WindowInsetsController $windowInsetsController;
        private /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ SceneContainerViewModel this$0;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.scene.ui.viewmodel.SceneContainerViewModel$updateNavigationBarVisibility$2$1, reason: invalid class name */
        final class AnonymousClass1 extends SuspendLambda implements Function2 {
            final /* synthetic */ boolean $aodOrDozing;
            final /* synthetic */ boolean $hasAnyEnabledBackHandler;
            final /* synthetic */ boolean $hasBackAction;
            final /* synthetic */ SceneKey $sceneKey;
            final /* synthetic */ WindowInsetsController $windowInsetsController;
            int label;
            final /* synthetic */ SceneContainerViewModel this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(boolean z, boolean z2, SceneKey sceneKey, boolean z3, SceneContainerViewModel sceneContainerViewModel, WindowInsetsController windowInsetsController, Continuation continuation) {
                super(2, continuation);
                this.$hasBackAction = z;
                this.$hasAnyEnabledBackHandler = z2;
                this.$sceneKey = sceneKey;
                this.$aodOrDozing = z3;
                this.this$0 = sceneContainerViewModel;
                this.$windowInsetsController = windowInsetsController;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass1(this.$hasBackAction, this.$hasAnyEnabledBackHandler, this.$sceneKey, this.$aodOrDozing, this.this$0, this.$windowInsetsController, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
                boolean z = this.$hasBackAction || this.$hasAnyEnabledBackHandler || Intrinsics.areEqual(this.$sceneKey, Scenes.Gone) || Intrinsics.areEqual(this.$sceneKey, Scenes.Communal) || (Intrinsics.areEqual(this.$sceneKey, Scenes.Lockscreen) && !this.$aodOrDozing);
                if (!Intrinsics.areEqual(this.this$0.lastNavigationBarVisibleRequest, Boxing.boxBoolean(z))) {
                    this.this$0.lastNavigationBarVisibleRequest = Boxing.boxBoolean(z);
                    WindowInsetsController windowInsetsController = this.$windowInsetsController;
                    if (z) {
                        windowInsetsController.show(2);
                    } else {
                        windowInsetsController.hide(2);
                    }
                }
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C15392(boolean z, boolean z2, SceneKey sceneKey, boolean z3, SceneContainerViewModel sceneContainerViewModel, WindowInsetsController windowInsetsController, Continuation continuation) {
            super(2, continuation);
            this.$hasBackAction = z;
            this.$hasAnyEnabledBackHandler = z2;
            this.$sceneKey = sceneKey;
            this.$aodOrDozing = z3;
            this.this$0 = sceneContainerViewModel;
            this.$windowInsetsController = windowInsetsController;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            C15392 c15392 = new C15392(this.$hasBackAction, this.$hasAnyEnabledBackHandler, this.$sceneKey, this.$aodOrDozing, this.this$0, this.$windowInsetsController, continuation);
            c15392.L$0 = obj;
            return c15392;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C15392) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                return BuildersKt.launch$default(coroutineScope, null, null, new AnonymousClass1(this.$hasBackAction, this.$hasAnyEnabledBackHandler, this.$sceneKey, this.$aodOrDozing, this.this$0, this.$windowInsetsController, null), 3);
            }
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
    }

    public SceneContainerViewModel(Resources resources, SystemBarUtilsState systemBarUtilsState, SceneInteractor sceneInteractor, DesktopInteractor desktopInteractor, DeviceUnlockedInteractor deviceUnlockedInteractor, FalsingInteractor falsingInteractor, PowerInteractor powerInteractor, OnBootTransitionInteractor onBootTransitionInteractor, ShadeModeInteractor shadeModeInteractor, NotificationContainerInteractor notificationContainerInteractor, RemoteInputInteractor remoteInputInteractor, SceneLogger sceneLogger, SceneContainerHapticsViewModel.Factory factory, LightRevealScrimViewModel lightRevealScrimViewModel, WallpaperViewModel wallpaperViewModel, KeyguardInteractor keyguardInteractor, KeyguardTransitionInteractor keyguardTransitionInteractor, BurnInMovementState.Factory factory2, DualShadeEducationalTooltipsViewModel.Factory factory3, AnimateQsTilesViewModel.Factory factory4, ToBouncerTransitionViewModel.Factory factory5, SceneTransitionBlurViewModel.Factory factory6, Lazy lazy, Function1 function1, AccessibilityInteractor accessibilityInteractor) {
        super(3, null, false);
        this.resources = resources;
        this.systemBarUtilsState = systemBarUtilsState;
        this.sceneInteractor = sceneInteractor;
        this.deviceUnlockedInteractor = deviceUnlockedInteractor;
        this.falsingInteractor = falsingInteractor;
        this.powerInteractor = powerInteractor;
        this.onBootTransitionInteractor = onBootTransitionInteractor;
        this.shadeModeInteractor = shadeModeInteractor;
        this.notificationContainerInteractor = notificationContainerInteractor;
        this.remoteInputInteractor = remoteInputInteractor;
        this.logger = sceneLogger;
        this.lightRevealScrim = lightRevealScrimViewModel;
        this.wallpaperViewModel = wallpaperViewModel;
        this.burnInMovementFactory = factory2;
        this.dualShadeEducationalTooltipsViewModelFactory = factory3;
        this.animateQsTilesViewModelFactory = factory4;
        this.toastDisplayer = lazy;
        this.motionEventHandlerReceiver = function1;
        this.accessibilityInteractor = accessibilityInteractor;
        this.blurViewModel = factory6.create();
        this.toBouncerTransitionViewModel = factory5.create();
        this.hapticsViewModel = factory.create();
        this.burnInMovementState = factory2.create();
        StateFlow startedKeyguardTransitionStep = keyguardTransitionInteractor.getStartedKeyguardTransitionStep();
        SceneContainerViewModel$special$$inlined$map$1 sceneContainerViewModel$special$$inlined$map$1 = new SceneContainerViewModel$special$$inlined$map$1(0);
        sceneContainerViewModel$special$$inlined$map$1.$this_unsafeTransform$inlined = startedKeyguardTransitionStep;
        VarHandle.storeStoreFence();
        Boolean bool = Boolean.FALSE;
        Hydrator.StateDelegateProvider stateDelegateProviderHydratedStateOf = hydratedStateOf((Flow) sceneContainerViewModel$special$$inlined$map$1, (SceneContainerViewModel$special$$inlined$map$1) bool);
        KProperty[] kPropertyArr = $$delegatedProperties;
        this.isAodOrDozing$delegate = stateDelegateProviderHydratedStateOf.provideDelegate(this, kPropertyArr[0]);
        this.dualShadeGestureSplitRatio = resources.getFloat(R.dimen.config_invocationGestureSplitRatio);
        this.statusBarHeightPx$delegate = hydratedStateOf(systemBarUtilsState.getStatusBarHeight(), (Flow) 0).provideDelegate(this, kPropertyArr[1]);
        SceneContainerViewModel$$ExternalSyntheticLambda0 sceneContainerViewModel$$ExternalSyntheticLambda0 = new SceneContainerViewModel$$ExternalSyntheticLambda0();
        sceneContainerViewModel$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        DynamicSizeEdgeDetector dynamicSizeEdgeDetector = new DynamicSizeEdgeDetector(sceneContainerViewModel$$ExternalSyntheticLambda0);
        this.dynamicSizeEdgeDetector = dynamicSizeEdgeDetector;
        StateFlow shadeMode = shadeModeInteractor.getShadeMode();
        SceneContainerViewModel$special$$inlined$map$2 sceneContainerViewModel$special$$inlined$map$2 = new SceneContainerViewModel$special$$inlined$map$2();
        sceneContainerViewModel$special$$inlined$map$2.$this_unsafeTransform$inlined = shadeMode;
        sceneContainerViewModel$special$$inlined$map$2.this$0 = this;
        VarHandle.storeStoreFence();
        this.swipeSourceDetector$delegate = hydratedStateOf((Flow) sceneContainerViewModel$special$$inlined$map$2, (SceneContainerViewModel$special$$inlined$map$2) dynamicSizeEdgeDetector).provideDelegate(this, kPropertyArr[2]);
        Flow dozeAmount = keyguardInteractor.getDozeAmount();
        SceneContainerViewModel$special$$inlined$map$1 sceneContainerViewModel$special$$inlined$map$12 = new SceneContainerViewModel$special$$inlined$map$1(2);
        sceneContainerViewModel$special$$inlined$map$12.$this_unsafeTransform$inlined = dozeAmount;
        VarHandle.storeStoreFence();
        this.ribbonColorSaturation$delegate = hydratedStateOf((Flow) sceneContainerViewModel$special$$inlined$map$12, (SceneContainerViewModel$special$$inlined$map$1) Float.valueOf(1.0f)).provideDelegate(this, kPropertyArr[3]);
        this.accessibilityEnabled$delegate = hydratedStateOf(accessibilityInteractor.isEnabledFiltered(), (Flow) bool).provideDelegate(this, kPropertyArr[4]);
        StateFlow useDesktopStatusBar = desktopInteractor.getUseDesktopStatusBar();
        SceneContainerViewModel$special$$inlined$map$1 sceneContainerViewModel$special$$inlined$map$13 = new SceneContainerViewModel$special$$inlined$map$1(1);
        sceneContainerViewModel$special$$inlined$map$13.$this_unsafeTransform$inlined = useDesktopStatusBar;
        VarHandle.storeStoreFence();
        this.isDesktopStatusBarEnabled$delegate = hydratedStateOf((Flow) sceneContainerViewModel$special$$inlined$map$13, (SceneContainerViewModel$special$$inlined$map$1) bool).provideDelegate(this, kPropertyArr[5]);
    }

    private final boolean getAccessibilityEnabled() {
        return ((Boolean) this.accessibilityEnabled$delegate.getValue(this, $$delegatedProperties[4])).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int getStatusBarHeightPx() {
        return ((Number) this.statusBarHeightPx$delegate.getValue(this, $$delegatedProperties[1])).intValue();
    }

    public final boolean canChangeScene(SceneKey sceneKey) {
        if (Intrinsics.areEqual(sceneKey, Scenes.Gone) && !((DeviceUnlockStatus) this.deviceUnlockedInteractor.getDeviceUnlockStatus().getValue()).isUnlocked) {
            this.logger.logContentChangeRejection(getCurrentScene(), sceneKey, null, "Device not unlocked");
            return false;
        }
        boolean zIsFalsingAllowingContentChange = isFalsingAllowingContentChange(getCurrentScene(), sceneKey);
        if (zIsFalsingAllowingContentChange) {
            this.logger.logSceneChanged(getCurrentScene(), sceneKey, null, "user interaction", false);
        }
        return zIsFalsingAllowingContentChange;
    }

    public final boolean canShowOrReplaceOverlay(OverlayKey overlayKey, OverlayKey overlayKey2) {
        boolean zIsFalsingAllowingContentChange = isFalsingAllowingContentChange(overlayKey2, overlayKey);
        if (zIsFalsingAllowingContentChange) {
            this.logger.logOverlayChangeRequested(overlayKey2, overlayKey, "user interaction");
        }
        return zIsFalsingAllowingContentChange;
    }

    public final Flow filteredUserActions(Flow flow) {
        return this.sceneInteractor.filteredUserActions(flow);
    }

    public final Integer getAccessibilityTitle() {
        Integer numValueOf = Integer.valueOf(R.string.accessibility_desc_quick_settings);
        Integer numValueOf2 = Integer.valueOf(R.string.accessibility_desc_notification_shade);
        if (getAccessibilityEnabled()) {
            Set<OverlayKey> currentOverlays = this.sceneInteractor.getTransitionState().getCurrentOverlays();
            OverlayKey overlayKey = !currentOverlays.isEmpty() ? (OverlayKey) CollectionsKt___CollectionsKt.last(currentOverlays) : null;
            if (Intrinsics.areEqual(overlayKey, Overlays.NotificationsShade)) {
                return numValueOf2;
            }
            if (Intrinsics.areEqual(overlayKey, Overlays.QuickSettingsShade)) {
                return numValueOf;
            }
            if (Intrinsics.areEqual(overlayKey, Overlays.Bouncer)) {
                return null;
            }
            if (Intrinsics.areEqual(getCurrentScene(), Scenes.Shade)) {
                return numValueOf2;
            }
            if (Intrinsics.areEqual(getCurrentScene(), Scenes.QuickSettings)) {
                return numValueOf;
            }
            if (Intrinsics.areEqual(getCurrentScene(), Scenes.Lockscreen)) {
                return Integer.valueOf(R.string.accessibility_desc_lock_screen);
            }
        }
        return null;
    }

    public final ContentKey getActionableContentKey(SceneKey sceneKey, Set<OverlayKey> set, Map<OverlayKey, ? extends Overlay> map) {
        int size = set.size();
        if (size == 0) {
            return sceneKey;
        }
        if (size == 1) {
            return (ContentKey) CollectionsKt___CollectionsKt.first(set);
        }
        Object obj = null;
        for (Object obj2 : MapsKt___MapsKt.asSequence(map)) {
            if (set.contains(((Map.Entry) obj2).getKey())) {
                obj = obj2;
            }
        }
        Map.Entry entry = (Map.Entry) obj;
        OverlayKey overlayKey = entry != null ? (OverlayKey) entry.getKey() : null;
        if (overlayKey != null) {
            return overlayKey;
        }
        Path$$ExternalSyntheticBUOutline0.m$1("Required value was null.");
        return null;
    }

    public final AnimateQsTilesViewModel.Factory getAnimateQsTilesViewModelFactory() {
        return this.animateQsTilesViewModelFactory;
    }

    public final SceneTransitionBlurViewModel getBlurViewModel() {
        return this.blurViewModel;
    }

    public final BurnInMovementState.Factory getBurnInMovementFactory() {
        return this.burnInMovementFactory;
    }

    public final BurnInMovementState getBurnInMovementState() {
        return this.burnInMovementState;
    }

    public final SceneKey getCurrentScene() {
        return this.sceneInteractor.getCurrentSceneAsState();
    }

    public final DualShadeEducationalTooltipsViewModel.Factory getDualShadeEducationalTooltipsViewModelFactory() {
        return this.dualShadeEducationalTooltipsViewModelFactory;
    }

    public final SceneContainerHapticsViewModel getHapticsViewModel() {
        return this.hapticsViewModel;
    }

    public final LightRevealScrimViewModel getLightRevealScrim() {
        return this.lightRevealScrim;
    }

    public final float getRibbonColorSaturation() {
        return ((Number) this.ribbonColorSaturation$delegate.getValue(this, $$delegatedProperties[3])).floatValue();
    }

    public final SwipeSourceDetector getSwipeSourceDetector() {
        return (SwipeSourceDetector) this.swipeSourceDetector$delegate.getValue(this, $$delegatedProperties[2]);
    }

    public final ToBouncerTransitionViewModel getToBouncerTransitionViewModel() {
        return this.toBouncerTransitionViewModel;
    }

    public final WallpaperViewModel getWallpaperViewModel() {
        return this.wallpaperViewModel;
    }

    public final boolean isFalsingAllowingContentChange(ContentKey contentKey, ContentKey contentKey2) {
        if (!Intrinsics.areEqual(this.falsingCheckRejectsTransitionToContent, contentKey2)) {
            this.falsingCheckRejectsTransitionToContent = null;
            return true;
        }
        String strM = Bundler$$ExternalSyntheticOutline0.m(contentKey2.getDebugName(), " rejected: false touch");
        if (Build.IS_ENG || Build.IS_USERDEBUG) {
            ((SceneContainerToastDisplayer) this.toastDisplayer.get()).displayToast(strM);
        }
        this.logger.logContentChangeRejection(contentKey, contentKey2, null, "Falsing: false touch detected");
        this.falsingCheckRejectsTransitionToContent = null;
        return false;
    }

    @Override // com.android.systemui.lifecycle.HydratedActivatable
    public Object onActivated(Continuation continuation) {
        Function1 function1 = this.motionEventHandlerReceiver;
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.this$0 = this;
        VarHandle.storeStoreFence();
        function1.invoke(anonymousClass2);
        Object objCoroutineScope = CoroutineScopeKt.coroutineScope(new AnonymousClass3(null), continuation);
        return objCoroutineScope == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCoroutineScope : Unit.INSTANCE;
    }

    @Override // com.android.systemui.lifecycle.HydratedActivatable
    public Object onDeactivated(Continuation continuation) {
        this.motionEventHandlerReceiver.invoke(null);
        return Unit.INSTANCE;
    }

    public final void onEmptySpaceMotionEvent(MotionEvent motionEvent) {
        if (this.shadeModeInteractor.isDualShade() && ((Boolean) this.isDesktopStatusBarEnabled$delegate.getValue(this, $$delegatedProperties[5])).booleanValue() && motionEvent.getAction() == 4 && !this.sceneInteractor.getTransitionState().getCurrentOverlays().isEmpty() && this.sceneInteractor.getTransitionState().isIdle(null)) {
            Iterator<T> it = this.sceneInteractor.getTransitionState().getCurrentOverlays().iterator();
            while (it.hasNext()) {
                this.sceneInteractor.hideOverlay((OverlayKey) it.next(), "Empty space touch", null);
            }
        }
        if (motionEvent.getAction() == 4 && ((Boolean) ((StateFlow) this.remoteInputInteractor.isRemoteInputActive()).getValue()).booleanValue()) {
            this.remoteInputInteractor.closeRemoteInputs();
        }
    }

    public final void onIdleSceneEnteredComposition(SceneKey sceneKey) {
        this.sceneInteractor.onIdleSceneEnteredComposition(sceneKey);
    }

    public final void onIdleSceneExitedComposition(SceneKey sceneKey) {
        this.sceneInteractor.onIdleSceneExitedComposition(sceneKey);
    }

    public final Object onInitialComposition(Continuation continuation) {
        this.onBootTransitionInteractor.maybeChangeInitialScene();
        return Unit.INSTANCE;
    }

    public final void onMotionEvent(MotionEvent motionEvent) {
        ((PowerRepositoryImpl) this.powerInteractor.repository).userTouch();
        this.falsingInteractor.onTouchEvent(motionEvent);
        boolean z = true;
        if (motionEvent.getActionMasked() == 1 || motionEvent.getActionMasked() == 3) {
            ContentKey contentKey = (ContentKey) this.sceneInteractor.getTransitioningTo().getValue();
            if (!((Boolean) this.sceneInteractor.isTransitionUserInputOngoing().getValue()).booleanValue() || contentKey == null) {
                this.falsingCheckRejectsTransitionToContent = null;
            } else {
                Integer num = contentKey.equals(Overlays.Bouncer) ? 22 : contentKey.equals(Scenes.Communal) ? 20 : contentKey.equals(Scenes.Gone) ? 4 : contentKey.equals(Scenes.Shade) ? 11 : contentKey.equals(Overlays.NotificationsShade) ? 2 : (contentKey.equals(Scenes.QuickSettings) || contentKey.equals(Overlays.QuickSettingsShade) || contentKey.equals(Overlays.QuickActions)) ? 0 : null;
                if (num != null) {
                    boolean zIsFalseTouch = this.falsingInteractor.isFalseTouch(num.intValue());
                    if (Intrinsics.areEqual(getCurrentScene(), Scenes.Lockscreen) && zIsFalseTouch) {
                        z = false;
                    }
                }
                this.falsingCheckRejectsTransitionToContent = z ? null : contentKey;
                this.logger.falsingCheckForContentChange(getCurrentScene(), contentKey, z);
            }
            this.sceneInteractor.handleEvent(SceneInteractor.Event.UserInputEnd.INSTANCE);
        }
    }

    public final Map<UserAction, UserActionResult> resolveSceneFamilies(Map<UserAction, ? extends UserActionResult> map) {
        SceneKey sceneKey;
        LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt__MapsJVMKt.mapCapacity(map.size()));
        Iterator<T> it = map.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            Object key = entry.getKey();
            UserActionResult userActionResult = (UserActionResult) entry.getValue();
            UserActionResult userActionResultInvoke = null;
            if (userActionResult instanceof UserActionResult.ChangeScene) {
                UserActionResult.ChangeScene changeScene = (UserActionResult.ChangeScene) userActionResult;
                StateFlow stateFlowResolveSceneFamilyOrNull = this.sceneInteractor.resolveSceneFamilyOrNull(changeScene.getToScene());
                if (stateFlowResolveSceneFamilyOrNull != null && (sceneKey = (SceneKey) stateFlowResolveSceneFamilyOrNull.getValue()) != null) {
                    userActionResultInvoke = UserActionResult.Companion.invoke(sceneKey, changeScene.getTransitionKey(), changeScene.getRequiresFullDistanceSwipe());
                }
            } else if (!(userActionResult instanceof UserActionResult.ShowOverlay) && !(userActionResult instanceof UserActionResult.HideOverlay) && !(userActionResult instanceof UserActionResult.ReplaceByOverlay)) {
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                return null;
            }
            if (userActionResultInvoke != null) {
                userActionResult = userActionResultInvoke;
            }
            linkedHashMap.put(key, userActionResult);
        }
        return linkedHashMap;
    }

    public final void setTransitionState(Flow flow) {
        this.sceneInteractor.setTransitionState(flow);
    }

    public final void startTransitionImmediately(TransitionState.Transition transition) {
        this.sceneInteractor.startTransitionImmediately(transition);
    }

    public final Object updateNavigationBarVisibility(WindowInsetsController windowInsetsController, boolean z, SceneKey sceneKey, boolean z2, boolean z3, Continuation continuation) {
        Object objCoroutineScope;
        return (windowInsetsController != null && (objCoroutineScope = CoroutineScopeKt.coroutineScope(new C15392(z, z3, sceneKey, z2, this, windowInsetsController, null), continuation)) == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) ? objCoroutineScope : Unit.INSTANCE;
    }
}

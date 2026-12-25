package com.oplus.systemui.keyguard;

import android.annotation.RequiresApi;
import android.content.Context;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.Handler;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.compose.material3.internal.TextFieldImplKt$$ExternalSyntheticOutline0;
import androidx.constraintlayout.widget.ConstraintSet$$ExternalSyntheticOutline0;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.RepeatOnLifecycleKt;
import com.android.internal.widget.LockPatternUtils;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.keyguard.KeyguardUpdateMonitorCallback;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.systemui.DependencyEx;
import com.android.systemui.R;
import com.android.systemui.application.impl.SystemUIApplicationImpl$$ExternalSyntheticOutline0;
import com.android.systemui.camera.CameraGestureHelper;
import com.android.systemui.common.coroutine.ChannelExt;
import com.android.systemui.controls.dagger.ControlsComponent;
import com.android.systemui.keyguard.IKeyguardTipsViewController;
import com.android.systemui.keyguard.KeyguardNotificationCapsuleViewControllerEx;
import com.android.systemui.keyguard.KeyguardService$$ExternalSyntheticOutline0;
import com.android.systemui.keyguard.KeyguardViewMediator;
import com.android.systemui.keyguard.OplusKeyguardBottomAreaControllerEx;
import com.android.systemui.keyguard.helper.ColorChangeCallback;
import com.android.systemui.keyguard.shared.quickaffordance.ExtendAction;
import com.android.systemui.lifecycle.RepeatWhenAttachedKt;
import com.android.systemui.qrcodescanner.controller.QRCodeScannerController;
import com.android.systemui.securelockdevice.domain.interactor.SecureLockDeviceInteractor;
import com.android.systemui.shade.NotificationShadeWindowView;
import com.android.systemui.shade.data.repository.ShadeRepository;
import com.android.systemui.statusbar.phone.CentralSurfacesImpl;
import com.android.systemui.statusbar.policy.ConfigurationController;
import com.android.systemui.statusbar.policy.KeyguardStateController;
import com.android.systemui.statusbar.policy.KeyguardStateControllerImpl;
import com.android.systemui.statusbar.policy.data.repository.UserSetupRepository;
import com.android.systemui.util.concurrency.MessageRouterImpl;
import com.android.systemui.utils.coroutines.flow.FlowConflatedKt;
import com.android.systemui.wallet.controller.QuickAccessWalletController;
import com.oplus.keyguard.CommonConstants;
import com.oplus.keyguard.KeyguardVFXController$$ExternalSyntheticOutline0;
import com.oplus.keyguard.comm.Comm;
import com.oplus.keyguard.folder.OplusBouncerLocationController$clickListener$1$$ExternalSyntheticOutline0;
import com.oplus.keyguard.settings.KeyguardSettingUtil;
import com.oplus.keyguard.settings.proxy.KeyguardSettingStatistic;
import com.oplus.systemui.aod.display.SmoothTransitionController;
import com.oplus.systemui.biometrics.OplusBiometricAuthController;
import com.oplus.systemui.biometrics.finger.KeyguardFpUnlockHelper$bottomAreaExpansionListener$1;
import com.oplus.systemui.common.manager.OplusKeyguardOrientationManager;
import com.oplus.systemui.keyguard.KeyguardAffordanceHelper;
import com.oplus.systemui.keyguard.anim.transition.OplusKgdTransitionAnimationControllerImpl;
import com.oplus.systemui.keyguard.charginganim.ChargingAnimationImpl;
import com.oplus.systemui.keyguard.clockstyle.KeyguardStyleServiceCallbackImpl;
import com.oplus.systemui.keyguard.clockstyle.OplusKeyguardStyleBaseUIControllerImpl;
import com.oplus.systemui.keyguard.data.quickaffordance.utils.OplusAffordanceStatusSync;
import com.oplus.systemui.keyguard.helper.OplusKeyguardBottomAreaColorHelper;
import com.oplus.systemui.keyguard.oneshot.OneShotAnimState;
import com.oplus.systemui.keyguard.oneshot.data.OneShotState;
import com.oplus.systemui.keyguard.ui.view.OplusKeyguardBottomAreaView;
import com.oplus.systemui.keyguard.ui.viewmodel.OplusKeyguardBottomAreaViewModel;
import com.oplus.systemui.keyguard.ui.viewmodel.OplusKeyguardClockViewModel;
import com.oplus.systemui.keyguard.view.OplusLaunchableImageView;
import com.oplus.systemui.keyguard.wallpaper.pictorial.PictorialPreloadView;
import com.oplus.systemui.keyguard.wallpaper.pictorial.slider.KeyguardSliderLayout;
import com.oplus.systemui.keyguard.watcher.PictorialStateWatcher;
import com.oplus.systemui.notification.lockscreen.OplusNotificationCapsuleInteractor;
import com.oplus.systemui.notification.lockscreen.OplusNotificationCapsuleInteractorImpl;
import com.oplus.systemui.utils.Util;
import com.oplusos.keyguard.utils.KgdLogUtil;
import com.oplusos.systemui.common.feature.FeatureOption;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.common.util.SystemUIThreadUtil;
import dagger.Lazy;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function5;
import kotlin.text.Regex$$ExternalSyntheticBUOutline0;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.channels.ProduceKt;
import kotlinx.coroutines.channels.ProducerScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class OplusKeyguardBottomAreaController extends OplusKeyguardBottomAreaControllerEx {
    private final ArrayList<BottomAreaExpansionListener> bottomAreaExpansionListeners = new ArrayList<>();
    private final CopyOnWriteArrayList<OplusKeyguardBottomAreaControllerEx.BottomAreaHeightListener> bottomAreaHeightListeners = new CopyOnWriteArrayList<>();
    private final Lazy cameraGestureHelper;
    private MutableStateFlow canHintEnd;
    private MutableStateFlow canHintStart;
    private MutableStateFlow canLaunchEnd;
    private MutableStateFlow canLaunchStart;
    private final ControlsComponent component;
    private final Configuration configuration;
    private final ConfigurationController configurationController;
    private final OplusKeyguardBottomAreaController$configurationListener$1 configurationListener;
    private final Context context;
    public int densityDpi;
    private final OplusKeyguardBottomAreaControllerEx.BottomAreaHeightListener emptyKeyguardBottomAreaHeightListener;
    private KeyguardAffordanceHelper keyguardAffordanceHelper;
    private final InnerKeyguardAffordanceCallback keyguardAffordanceHelperCallback;
    private final Lazy keyguardBottomAreaColorHelper;
    private final OplusKeyguardBottomAreaView keyguardBottomAreaView;
    private final OplusKeyguardClockViewModel keyguardClockViewModel;
    private final Lazy keyguardIndicationController;
    private final Lazy keyguardInteractor;
    private KeyguardNotificationCapsuleViewControllerEx keyguardNotificationCapsuleViewController;
    private final Lazy keyguardSliderLayout;
    private final OplusKeyguardBottomAreaController$keyguardStateCallback$1 keyguardStateCallback;
    private final Lazy keyguardStateController;
    private final OplusKeyguardBottomAreaController$keyguardStyleServiceCallback$1 keyguardStyleServiceCallback;
    private final KeyguardUpdateMonitor keyguardUpdateMonitor;
    private final Lazy keyguardViewMediator;
    private final Lazy kgdTransitionAnimationController;
    private final LockPatternUtils lockPatternUtils;
    private final Lazy lockscreenShadeTransitionControllerEx;
    private String mCurrentEndSelection;
    private String mCurrentStartSelection;
    private final OplusKeyguardBottomAreaController$mFpVisibilityListener$1 mFpVisibilityListener;
    public boolean mIsLaunchTransitionRunning;
    private ViewGroup mPreviewContainer;
    private final Lazy notificationPanelViewController;
    private final Lazy nswv;
    private final Lazy oneShotAnimStateLazy;
    private final Lazy oplusAffordanceStatusSync;
    private final Lazy oplusBiometricAuthControllerLazy;
    private final OplusKeyguardOrientationManager oplusKeyguardOrientationManager;
    private final Lazy oplusKeyguardStyleBaseUIController;
    private final Lazy oplusKeyguardTipsViewController;
    private final Lazy oplusWallpaperAnimController;
    private final OplusKeyguardBottomAreaController$orientationAnimationListener$1 orientationAnimationListener;
    private final OplusKeyguardBottomAreaController$pictorialStateWatcher$1 pictorialStateWatcher;
    private final QRCodeScannerController qrCodeScannerController;
    private final Lazy quickAffordanceRepository;
    private final ShadeRepository shadeRepository;
    public int smallestWidth;
    private LinearLayout studySpace;
    private ImageView studySpaceImg;
    private final InnerKeyguardUpdateMonitorCallback updateMonitorCallback;
    private final UserSetupRepository userSetupRepo;
    private OplusKeyguardBottomAreaViewModel viewModel;
    private final QuickAccessWalletController walletController;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.keyguard.OplusKeyguardBottomAreaController$1, reason: invalid class name */
    /* loaded from: classes4.dex */
    final class AnonymousClass1 extends SuspendLambda implements Function3 {
        private /* synthetic */ Object L$0;
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.oplus.systemui.keyguard.OplusKeyguardBottomAreaController$1$1, reason: invalid class name and collision with other inner class name */
        final class C07061 extends SuspendLambda implements Function2 {
            private /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ OplusKeyguardBottomAreaController this$0;

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            /* renamed from: com.oplus.systemui.keyguard.OplusKeyguardBottomAreaController$1$1$1, reason: invalid class name and collision with other inner class name */
            final class C07071 extends SuspendLambda implements Function2 {
                int label;
                final /* synthetic */ OplusKeyguardBottomAreaController this$0;

                /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
                /* renamed from: com.oplus.systemui.keyguard.OplusKeyguardBottomAreaController$1$1$1$1, reason: invalid class name and collision with other inner class name */
                /* loaded from: classes.dex */
                public final class C07081 implements FlowCollector {
                    public /* synthetic */ OplusKeyguardBottomAreaController this$0;

                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public final Object emit(Object obj, Continuation continuation) {
                        ((OplusKeyguardStyleBaseUIControllerImpl) this.this$0.oplusKeyguardStyleBaseUIController.get()).setClockSize(((OplusKeyguardClockViewModel.ClockSizeState) obj).getClockSize());
                        return Unit.INSTANCE;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C07071(OplusKeyguardBottomAreaController oplusKeyguardBottomAreaController, Continuation continuation) {
                    super(2, continuation);
                    this.this$0 = oplusKeyguardBottomAreaController;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new C07071(this.this$0, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ((C07071) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        StateFlow clockSizeStateFlow = this.this$0.keyguardClockViewModel.getClockSizeStateFlow();
                        OplusKeyguardBottomAreaController oplusKeyguardBottomAreaController = this.this$0;
                        C07081 c07081 = new C07081();
                        c07081.this$0 = oplusKeyguardBottomAreaController;
                        VarHandle.storeStoreFence();
                        this.label = 1;
                        if (clockSizeStateFlow.collect(c07081, this) == coroutine_suspended) {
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
            public C07061(OplusKeyguardBottomAreaController oplusKeyguardBottomAreaController, Continuation continuation) {
                super(2, continuation);
                this.this$0 = oplusKeyguardBottomAreaController;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                C07061 c07061 = new C07061(this.this$0, continuation);
                c07061.L$0 = obj;
                return c07061;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((C07061) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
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
                BuildersKt.launch$default(coroutineScope, Dispatchers.getMain().getImmediate(), null, new C07071(this.this$0, null), 2);
                return Unit.INSTANCE;
            }
        }

        public AnonymousClass1(Continuation continuation) {
            super(3, continuation);
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            AnonymousClass1 anonymousClass1 = OplusKeyguardBottomAreaController.this.new AnonymousClass1((Continuation) obj3);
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
                C07061 c07061 = new C07061(OplusKeyguardBottomAreaController.this, null);
                this.L$0 = SpillingKt.nullOutSpilledVariable(lifecycleOwner);
                this.label = 1;
                if (RepeatOnLifecycleKt.repeatOnLifecycle(lifecycleOwner, state, c07061, this) == coroutine_suspended) {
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
    /* loaded from: classes4.dex */
    public interface BottomAreaExpansionListener {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes2.dex */
    public final class InnerKeyguardAffordanceCallback implements KeyguardAffordanceHelper.Callback {
        public /* synthetic */ OplusKeyguardBottomAreaController this$0;

        public final void onAnimationToSideStarted(boolean z) {
            boolean zContainsKey;
            MessageRouterImpl messageRouterImpl = (MessageRouterImpl) ((CentralSurfacesImpl) DependencyEx.sDependency.getDependency(CentralSurfacesImpl.class)).mMessageRouter;
            synchronized (messageRouterImpl.mIdMessageCancelers) {
                zContainsKey = messageRouterImpl.mIdMessageCancelers.containsKey(1003);
            }
            if (zContainsKey) {
                KgdLogUtil.i(OplusKeyguardBottomAreaControllerEx.TAG, "launching, return");
                return;
            }
            if (((OplusKgdTransitionAnimationControllerImpl) this.this$0.kgdTransitionAnimationController.get()).isSpruceAnimRunning()) {
                KgdLogUtil.i(OplusKeyguardBottomAreaControllerEx.TAG, "spruce animation playing, return");
                return;
            }
            this.this$0.setMIsLaunchTransitionRunning(true);
            ((MessageRouterImpl) ((CentralSurfacesImpl) DependencyEx.sDependency.getDependency(CentralSurfacesImpl.class)).mMessageRouter).sendMessageDelayed(1003, 5000L);
            OplusKeyguardBottomAreaController oplusKeyguardBottomAreaController = this.this$0;
            if (z) {
                oplusKeyguardBottomAreaController.canLaunchStart.setValue(Boolean.FALSE);
                this.this$0.canLaunchEnd.setValue(Boolean.TRUE);
            } else {
                oplusKeyguardBottomAreaController.canLaunchStart.setValue(Boolean.TRUE);
                this.this$0.canLaunchEnd.setValue(Boolean.FALSE);
            }
            this.this$0.keyguardUpdateMonitor.cancelFaceAuth();
        }

        public final void onSwipingAborted(boolean z) {
            OplusKeyguardBottomAreaController oplusKeyguardBottomAreaController = this.this$0;
            ArrayList arrayList = oplusKeyguardBottomAreaController.bottomAreaExpansionListeners;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ((KeyguardFpUnlockHelper$bottomAreaExpansionListener$1) ((BottomAreaExpansionListener) obj)).onQuickAffordanceExpansionChanged(false);
            }
            if (z) {
                ((CameraGestureHelper) oplusKeyguardBottomAreaController.cameraGestureHelper.get()).unbindCameraPrewarmService();
            }
        }

        @Override // com.oplus.systemui.keyguard.KeyguardAffordanceHelper.Callback
        public void onSwipingSnapBack(String str, boolean z, boolean z2) {
            if (z2) {
                return;
            }
            this.this$0.showKeyguardAffordanceTips("onSwipingSnapBack", str, z, true, true);
        }

        public final void reset() {
            OplusKeyguardBottomAreaController oplusKeyguardBottomAreaController = this.this$0;
            MutableStateFlow mutableStateFlow = oplusKeyguardBottomAreaController.canLaunchStart;
            Boolean bool = Boolean.FALSE;
            mutableStateFlow.setValue(bool);
            oplusKeyguardBottomAreaController.canLaunchEnd.setValue(bool);
            oplusKeyguardBottomAreaController.canHintStart.setValue(bool);
            oplusKeyguardBottomAreaController.canHintEnd.setValue(bool);
            oplusKeyguardBottomAreaController.setMIsLaunchTransitionRunning(false);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes2.dex */
    public final class InnerKeyguardUpdateMonitorCallback extends KeyguardUpdateMonitorCallback {
        public /* synthetic */ OplusKeyguardBottomAreaController this$0;

        @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
        public final void onKeyguardBouncerStateChanged(boolean z) {
            KeyguardAffordanceHelper keyguardAffordanceHelper = this.this$0.getKeyguardAffordanceHelper();
            if (keyguardAffordanceHelper != null) {
                keyguardAffordanceHelper.clearLaunchAnimViewAndCleanSurface(z);
            }
            if (z) {
                CentralSurfacesImpl centralSurfacesImpl = (CentralSurfacesImpl) DependencyEx.sDependency.getDependency(CentralSurfacesImpl.class);
                centralSurfacesImpl.getClass();
                if (LogUtil.getNormalDebug()) {
                    LogUtil.d(LogUtil.TAG_STATUSBAR, "CentralSurfaces", "cancel MSG_LAUNCH_TRANSITION_TIMEOUT");
                }
                ((MessageRouterImpl) centralSurfacesImpl.mMessageRouter).cancelMessages(1003);
            }
        }

        @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
        public final void onKeyguardOccludeChange(boolean z, boolean z2) {
            OplusKeyguardBottomAreaController oplusKeyguardBottomAreaController = this.this$0;
            if (!z2 && z) {
                ImageView imageViewFindStartButton = oplusKeyguardBottomAreaController.findStartButton();
                if (imageViewFindStartButton != null) {
                    imageViewFindStartButton.setVisibility(4);
                }
                ImageView imageViewFindEndButton = oplusKeyguardBottomAreaController.findEndButton();
                if (imageViewFindEndButton != null) {
                    imageViewFindEndButton.setVisibility(4);
                }
                KeyguardAffordanceHelper keyguardAffordanceHelper = oplusKeyguardBottomAreaController.getKeyguardAffordanceHelper();
                if (keyguardAffordanceHelper != null) {
                    keyguardAffordanceHelper.forceResetAffordanceButtonTranslation$vendor__oplus__packages__apps__systemui__oplus_systemui__android_common__Oplus_SystemUI_application_domestic();
                }
            }
        }

        @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
        public final void onKeyguardVisibilityChanged(boolean z) {
            OplusKeyguardBottomAreaController oplusKeyguardBottomAreaController = this.this$0;
            if (z) {
                oplusKeyguardBottomAreaController.updateStudySpaceVisibility();
                oplusKeyguardBottomAreaController.configurationController.addCallback(oplusKeyguardBottomAreaController.configurationListener);
                return;
            }
            OplusKeyguardBottomAreaViewModel oplusKeyguardBottomAreaViewModel = oplusKeyguardBottomAreaController.viewModel;
            if (oplusKeyguardBottomAreaViewModel != null) {
                oplusKeyguardBottomAreaViewModel.updateOrientationAlpha(1.0f);
            }
            if (!((KeyguardViewMediator) oplusKeyguardBottomAreaController.keyguardViewMediator.get()).mOccludeAnimationPlaying) {
                ImageView imageViewFindStartButton = oplusKeyguardBottomAreaController.findStartButton();
                if (imageViewFindStartButton != null) {
                    imageViewFindStartButton.setVisibility(4);
                }
                ImageView imageViewFindEndButton = oplusKeyguardBottomAreaController.findEndButton();
                if (imageViewFindEndButton != null) {
                    imageViewFindEndButton.setVisibility(4);
                }
            }
            oplusKeyguardBottomAreaController.configurationController.removeCallback(oplusKeyguardBottomAreaController.configurationListener);
        }

        @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
        public final void onResolutionChanged() {
        }

        @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
        public final void onUserSwitching(int i) {
            OplusKeyguardBottomAreaController oplusKeyguardBottomAreaController = this.this$0;
            OplusLockIconView$$ExternalSyntheticOutline0.m(i, "onUserSwitching ", OplusKeyguardBottomAreaControllerEx.TAG);
            FeatureOption.INSTANCE.getClass();
            if (FeatureOption.isTablet() || i == 0) {
                return;
            }
            ImageView imageViewFindStartButton = oplusKeyguardBottomAreaController.findStartButton();
            if (imageViewFindStartButton != null) {
                imageViewFindStartButton.setVisibility(4);
            }
            ImageView imageViewFindEndButton = oplusKeyguardBottomAreaController.findEndButton();
            if (imageViewFindEndButton != null) {
                imageViewFindEndButton.setVisibility(4);
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.keyguard.OplusKeyguardBottomAreaController$disableQuickAffordanceFlow$1, reason: invalid class name and case insensitive filesystem */
    final class C20351 extends SuspendLambda implements Function5 {
        /* synthetic */ boolean Z$0;
        /* synthetic */ boolean Z$1;
        /* synthetic */ boolean Z$2;
        /* synthetic */ boolean Z$3;
        int label;

        @Override // kotlin.jvm.functions.Function5
        public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
            boolean zBooleanValue = ((Boolean) obj).booleanValue();
            boolean zBooleanValue2 = ((Boolean) obj2).booleanValue();
            boolean zBooleanValue3 = ((Boolean) obj3).booleanValue();
            boolean zBooleanValue4 = ((Boolean) obj4).booleanValue();
            C20351 c20351 = new C20351(5, (Continuation) obj5);
            c20351.Z$0 = zBooleanValue;
            c20351.Z$1 = zBooleanValue2;
            c20351.Z$2 = zBooleanValue3;
            c20351.Z$3 = zBooleanValue4;
            return c20351.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            boolean z = this.Z$0;
            boolean z2 = this.Z$1;
            boolean z3 = this.Z$2;
            boolean z4 = this.Z$3;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                StringBuilder sb = new StringBuilder("OplusKeyguardBottomAreaController-->");
                StringBuilder sbM = TextFieldImplKt$$ExternalSyntheticOutline0.m("disableQuickAffordanceFlow isSuperPowerMode = ", " isUserSetup = ", " isOplusKeyguardLoad = ", z, z2);
                sbM.append(z3);
                sbM.append(" isSecureLockDeviceEnabled = ");
                sbM.append(z4);
                sb.append(sbM.toString());
                Log.d("SystemUi--Keyguard", sb.toString());
            }
            return (z || !z2 || z3 || z4) ? Boxing.boxBoolean(true) : Boxing.boxBoolean(false);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.keyguard.OplusKeyguardBottomAreaController$getExtendActionFlow$1, reason: invalid class name and case insensitive filesystem */
    final class C20361 extends SuspendLambda implements Function3 {
        /* synthetic */ boolean Z$0;
        /* synthetic */ boolean Z$1;
        int label;

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            boolean zBooleanValue = ((Boolean) obj).booleanValue();
            boolean zBooleanValue2 = ((Boolean) obj2).booleanValue();
            C20361 c20361 = new C20361(3, (Continuation) obj3);
            c20361.Z$0 = zBooleanValue;
            c20361.Z$1 = zBooleanValue2;
            return c20361.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            boolean z = this.Z$0;
            boolean z2 = this.Z$1;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                return z ? ExtendAction.StartApp.INSTANCE : z2 ? ExtendAction.ShowHint.INSTANCE : ExtendAction.Invalid.INSTANCE;
            }
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.keyguard.OplusKeyguardBottomAreaController$getExtendActionFlow$2, reason: invalid class name */
    final class AnonymousClass2 extends SuspendLambda implements Function3 {
        /* synthetic */ boolean Z$0;
        /* synthetic */ boolean Z$1;
        int label;

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            boolean zBooleanValue = ((Boolean) obj).booleanValue();
            boolean zBooleanValue2 = ((Boolean) obj2).booleanValue();
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(3, (Continuation) obj3);
            anonymousClass2.Z$0 = zBooleanValue;
            anonymousClass2.Z$1 = zBooleanValue2;
            return anonymousClass2.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            boolean z = this.Z$0;
            boolean z2 = this.Z$1;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                return z ? ExtendAction.StartApp.INSTANCE : z2 ? ExtendAction.ShowHint.INSTANCE : ExtendAction.Invalid.INSTANCE;
            }
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.keyguard.OplusKeyguardBottomAreaController$reset$2, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes8.dex */
    public final class C20372 {
        public /* synthetic */ boolean $animate;
        public /* synthetic */ OplusKeyguardBottomAreaController this$0;
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.keyguard.OplusKeyguardBottomAreaController$updateCameraFlow$1, reason: invalid class name and case insensitive filesystem */
    final class C20381 extends SuspendLambda implements Function2 {
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        public C20381(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            C20381 c20381 = OplusKeyguardBottomAreaController.this.new C20381(continuation);
            c20381.L$0 = obj;
            return c20381;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C20381) create((ProducerScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            ProducerScope producerScope = (ProducerScope) this.L$0;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                OplusKeyguardBottomAreaController$updateCameraFlow$1$callback$1 oplusKeyguardBottomAreaController$updateCameraFlow$1$callback$1 = new OplusKeyguardBottomAreaController$updateCameraFlow$1$callback$1();
                oplusKeyguardBottomAreaController$updateCameraFlow$1$callback$1.$$this$conflatedCallbackFlow = producerScope;
                VarHandle.storeStoreFence();
                OplusKeyguardBottomAreaController.this.keyguardUpdateMonitor.registerCallback(oplusKeyguardBottomAreaController$updateCameraFlow$1$callback$1);
                ChannelExt.INSTANCE.trySendWithFailureLogging(producerScope, "initUpdateCameraFlow", OplusKeyguardBottomAreaControllerEx.TAG, "updateCameraFlow");
                OplusKeyguardBottomAreaController oplusKeyguardBottomAreaController = OplusKeyguardBottomAreaController.this;
                OplusKeyguardBottomAreaController$updateCameraFlow$1$$ExternalSyntheticLambda0 oplusKeyguardBottomAreaController$updateCameraFlow$1$$ExternalSyntheticLambda0 = new OplusKeyguardBottomAreaController$updateCameraFlow$1$$ExternalSyntheticLambda0(0);
                oplusKeyguardBottomAreaController$updateCameraFlow$1$$ExternalSyntheticLambda0.f$0 = oplusKeyguardBottomAreaController;
                oplusKeyguardBottomAreaController$updateCameraFlow$1$$ExternalSyntheticLambda0.f$1 = oplusKeyguardBottomAreaController$updateCameraFlow$1$callback$1;
                VarHandle.storeStoreFence();
                this.L$0 = SpillingKt.nullOutSpilledVariable(producerScope);
                this.L$1 = SpillingKt.nullOutSpilledVariable(oplusKeyguardBottomAreaController$updateCameraFlow$1$callback$1);
                this.label = 1;
                if (ProduceKt.awaitClose(producerScope, oplusKeyguardBottomAreaController$updateCameraFlow$1$$ExternalSyntheticLambda0, this) == coroutine_suspended) {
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
    /* renamed from: com.oplus.systemui.keyguard.OplusKeyguardBottomAreaController$updateQuickAffordanceFlow$1, reason: invalid class name and case insensitive filesystem */
    final class C20391 extends SuspendLambda implements Function2 {
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        public C20391(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            C20391 c20391 = OplusKeyguardBottomAreaController.this.new C20391(continuation);
            c20391.L$0 = obj;
            return c20391;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C20391) create((ProducerScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            ProducerScope producerScope = (ProducerScope) this.L$0;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                OplusKeyguardBottomAreaController$updateQuickAffordanceFlow$1$callback$1 oplusKeyguardBottomAreaController$updateQuickAffordanceFlow$1$callback$1 = new OplusKeyguardBottomAreaController$updateQuickAffordanceFlow$1$callback$1();
                oplusKeyguardBottomAreaController$updateQuickAffordanceFlow$1$callback$1.$$this$conflatedCallbackFlow = producerScope;
                VarHandle.storeStoreFence();
                OplusKeyguardBottomAreaController.this.keyguardUpdateMonitor.registerCallback(oplusKeyguardBottomAreaController$updateQuickAffordanceFlow$1$callback$1);
                ChannelExt.INSTANCE.trySendWithFailureLogging(producerScope, "initUpdate", OplusKeyguardBottomAreaControllerEx.TAG, "initQuickAffordanceFlow");
                OplusKeyguardBottomAreaController oplusKeyguardBottomAreaController = OplusKeyguardBottomAreaController.this;
                OplusKeyguardBottomAreaController$updateCameraFlow$1$$ExternalSyntheticLambda0 oplusKeyguardBottomAreaController$updateCameraFlow$1$$ExternalSyntheticLambda0 = new OplusKeyguardBottomAreaController$updateCameraFlow$1$$ExternalSyntheticLambda0(2);
                oplusKeyguardBottomAreaController$updateCameraFlow$1$$ExternalSyntheticLambda0.f$0 = oplusKeyguardBottomAreaController;
                oplusKeyguardBottomAreaController$updateCameraFlow$1$$ExternalSyntheticLambda0.f$1 = oplusKeyguardBottomAreaController$updateQuickAffordanceFlow$1$callback$1;
                VarHandle.storeStoreFence();
                this.L$0 = SpillingKt.nullOutSpilledVariable(producerScope);
                this.L$1 = SpillingKt.nullOutSpilledVariable(oplusKeyguardBottomAreaController$updateQuickAffordanceFlow$1$callback$1);
                this.label = 1;
                if (ProduceKt.awaitClose(producerScope, oplusKeyguardBottomAreaController$updateCameraFlow$1$$ExternalSyntheticLambda0, this) == coroutine_suspended) {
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

    /* JADX WARN: Type inference failed for: r2v27, types: [com.oplus.systemui.keyguard.OplusKeyguardBottomAreaController$keyguardStyleServiceCallback$1] */
    public OplusKeyguardBottomAreaController(UserSetupRepository userSetupRepository, KeyguardUpdateMonitor keyguardUpdateMonitor, Context context, ControlsComponent controlsComponent, QuickAccessWalletController quickAccessWalletController, QRCodeScannerController qRCodeScannerController, Lazy lazy, LockPatternUtils lockPatternUtils, Lazy lazy2, ConfigurationController configurationController, Lazy lazy3, Lazy lazy4, Lazy lazy5, Lazy lazy6, Lazy lazy7, Lazy lazy8, ShadeRepository shadeRepository, Lazy lazy9, OplusKeyguardBottomAreaView oplusKeyguardBottomAreaView, Lazy lazy10, Lazy lazy11, Lazy lazy12, Lazy lazy13, Lazy lazy14, OplusKeyguardClockViewModel oplusKeyguardClockViewModel, OplusKeyguardOrientationManager oplusKeyguardOrientationManager, Lazy lazy15, Lazy lazy16, Lazy lazy17, Lazy lazy18) {
        this.userSetupRepo = userSetupRepository;
        this.keyguardUpdateMonitor = keyguardUpdateMonitor;
        this.context = context;
        this.component = controlsComponent;
        this.walletController = quickAccessWalletController;
        this.qrCodeScannerController = qRCodeScannerController;
        this.cameraGestureHelper = lazy;
        this.lockPatternUtils = lockPatternUtils;
        this.keyguardInteractor = lazy2;
        this.configurationController = configurationController;
        this.oplusBiometricAuthControllerLazy = lazy3;
        this.keyguardBottomAreaColorHelper = lazy4;
        this.lockscreenShadeTransitionControllerEx = lazy5;
        this.notificationPanelViewController = lazy6;
        this.keyguardStateController = lazy7;
        this.keyguardViewMediator = lazy8;
        this.shadeRepository = shadeRepository;
        this.keyguardSliderLayout = lazy9;
        this.keyguardBottomAreaView = oplusKeyguardBottomAreaView;
        this.keyguardIndicationController = lazy10;
        this.oplusKeyguardStyleBaseUIController = lazy11;
        this.oplusAffordanceStatusSync = lazy12;
        this.kgdTransitionAnimationController = lazy13;
        this.oplusKeyguardTipsViewController = lazy14;
        this.keyguardClockViewModel = oplusKeyguardClockViewModel;
        this.oplusKeyguardOrientationManager = oplusKeyguardOrientationManager;
        this.oplusWallpaperAnimController = lazy15;
        this.nswv = lazy16;
        this.quickAffordanceRepository = lazy17;
        this.oneShotAnimStateLazy = lazy18;
        this.configuration = new Configuration(context.getResources().getConfiguration());
        InnerKeyguardUpdateMonitorCallback innerKeyguardUpdateMonitorCallback = new InnerKeyguardUpdateMonitorCallback();
        innerKeyguardUpdateMonitorCallback.this$0 = this;
        VarHandle.storeStoreFence();
        this.updateMonitorCallback = innerKeyguardUpdateMonitorCallback;
        OplusKeyguardBottomAreaController$pictorialStateWatcher$1 oplusKeyguardBottomAreaController$pictorialStateWatcher$1 = new OplusKeyguardBottomAreaController$pictorialStateWatcher$1();
        oplusKeyguardBottomAreaController$pictorialStateWatcher$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.pictorialStateWatcher = oplusKeyguardBottomAreaController$pictorialStateWatcher$1;
        OplusKeyguardBottomAreaController$keyguardStateCallback$1 oplusKeyguardBottomAreaController$keyguardStateCallback$1 = new OplusKeyguardBottomAreaController$keyguardStateCallback$1();
        oplusKeyguardBottomAreaController$keyguardStateCallback$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.keyguardStateCallback = oplusKeyguardBottomAreaController$keyguardStateCallback$1;
        this.configurationListener = new OplusKeyguardBottomAreaController$configurationListener$1();
        InnerKeyguardAffordanceCallback innerKeyguardAffordanceCallback = new InnerKeyguardAffordanceCallback();
        innerKeyguardAffordanceCallback.this$0 = this;
        VarHandle.storeStoreFence();
        this.keyguardAffordanceHelperCallback = innerKeyguardAffordanceCallback;
        this.mCurrentStartSelection = "";
        this.mCurrentEndSelection = "";
        Boolean bool = Boolean.FALSE;
        this.canLaunchStart = StateFlowKt.MutableStateFlow(bool);
        this.canLaunchEnd = StateFlowKt.MutableStateFlow(bool);
        this.canHintStart = StateFlowKt.MutableStateFlow(bool);
        this.canHintEnd = StateFlowKt.MutableStateFlow(bool);
        this.keyguardStyleServiceCallback = new KeyguardStyleServiceCallbackImpl() { // from class: com.oplus.systemui.keyguard.OplusKeyguardBottomAreaController$keyguardStyleServiceCallback$1
            @Override // com.oplus.systemui.keyguard.clockstyle.KeyguardStyleServiceCallbackImpl
            public void onUiStateChanged(SmoothTransitionController.SmoothTransitionUiState smoothTransitionUiState, boolean z) {
                Handler mainHandler = SystemUIThreadUtil.getMainHandler();
                OplusKeyguardBottomAreaController oplusKeyguardBottomAreaController = this.this$0;
                OplusKeyguardBottomAreaController$keyguardStyleServiceCallback$1$onUiStateChanged$1 oplusKeyguardBottomAreaController$keyguardStyleServiceCallback$1$onUiStateChanged$1 = new OplusKeyguardBottomAreaController$keyguardStyleServiceCallback$1$onUiStateChanged$1();
                oplusKeyguardBottomAreaController$keyguardStyleServiceCallback$1$onUiStateChanged$1.this$0 = oplusKeyguardBottomAreaController;
                oplusKeyguardBottomAreaController$keyguardStyleServiceCallback$1$onUiStateChanged$1.$uiState = smoothTransitionUiState;
                VarHandle.storeStoreFence();
                mainHandler.post(oplusKeyguardBottomAreaController$keyguardStyleServiceCallback$1$onUiStateChanged$1);
            }
        };
        OplusKeyguardBottomAreaController$orientationAnimationListener$1 oplusKeyguardBottomAreaController$orientationAnimationListener$1 = new OplusKeyguardBottomAreaController$orientationAnimationListener$1();
        oplusKeyguardBottomAreaController$orientationAnimationListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.orientationAnimationListener = oplusKeyguardBottomAreaController$orientationAnimationListener$1;
        this.densityDpi = context.getResources().getConfiguration().densityDpi;
        this.smallestWidth = context.getResources().getConfiguration().smallestScreenWidthDp;
        RepeatWhenAttachedKt.repeatWhenAttached$default(oplusKeyguardBottomAreaView, null, new AnonymousClass1(null), 3);
        this.emptyKeyguardBottomAreaHeightListener = new OplusKeyguardBottomAreaController$emptyKeyguardBottomAreaHeightListener$1();
        OplusKeyguardBottomAreaController$mFpVisibilityListener$1 oplusKeyguardBottomAreaController$mFpVisibilityListener$1 = new OplusKeyguardBottomAreaController$mFpVisibilityListener$1();
        oplusKeyguardBottomAreaController$mFpVisibilityListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mFpVisibilityListener = oplusKeyguardBottomAreaController$mFpVisibilityListener$1;
    }

    public static final void access$notifyBottomAreaHeightListener(OplusKeyguardBottomAreaController oplusKeyguardBottomAreaController) {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            Log.d("SystemUi--Keyguard", "OplusKeyguardBottomAreaController-->".concat("notifyBottomAreaHeightListener type= 1"));
        }
        Iterator<OplusKeyguardBottomAreaControllerEx.BottomAreaHeightListener> it = oplusKeyguardBottomAreaController.bottomAreaHeightListeners.iterator();
        while (it.hasNext()) {
            it.next().onKeyguardBottomAreaHeightChange();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setMIsLaunchTransitionRunning(boolean z) {
        if (z != this.mIsLaunchTransitionRunning) {
            this.mIsLaunchTransitionRunning = z;
            KeyguardAffordanceHelper keyguardAffordanceHelper = this.keyguardAffordanceHelper;
            if (keyguardAffordanceHelper == null || !keyguardAffordanceHelper.isSwipingInProgress) {
                notifyLaunchingAffordanceStateChanged();
            }
        }
    }

    public final void addBottomAreaExpansionListener(BottomAreaExpansionListener bottomAreaExpansionListener) {
        if (this.bottomAreaExpansionListeners.contains(bottomAreaExpansionListener)) {
            return;
        }
        this.bottomAreaExpansionListeners.add(bottomAreaExpansionListener);
    }

    @Override // com.android.systemui.keyguard.OplusKeyguardBottomAreaControllerEx
    public void addBottomAreaHeightListener(OplusKeyguardBottomAreaControllerEx.BottomAreaHeightListener bottomAreaHeightListener) {
        if (this.bottomAreaHeightListeners.contains(bottomAreaHeightListener)) {
            return;
        }
        this.bottomAreaHeightListeners.add(bottomAreaHeightListener);
    }

    @Override // com.android.systemui.keyguard.OplusKeyguardBottomAreaControllerEx
    public void addColorChangeCallback(ColorChangeCallback colorChangeCallback) {
        ((OplusKeyguardBottomAreaColorHelper) this.keyguardBottomAreaColorHelper.get()).addCallback(colorChangeCallback);
    }

    @RequiresApi(28)
    public final void bindKeyguardBottomAreaView(ViewGroup viewGroup, OplusKeyguardBottomAreaViewModel oplusKeyguardBottomAreaViewModel) {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            Log.d("SystemUi--Keyguard", "OplusKeyguardBottomAreaController-->bindKeyguardBottomAreaView");
        }
        this.viewModel = oplusKeyguardBottomAreaViewModel;
        this.keyguardBottomAreaView.setOrientationCallback(this.oplusKeyguardOrientationManager, this.orientationAnimationListener);
        KeyguardAffordanceHelper keyguardAffordanceHelper = this.keyguardAffordanceHelper;
        if (keyguardAffordanceHelper != null) {
            keyguardAffordanceHelper.release();
        }
        this.keyguardAffordanceHelper = new KeyguardAffordanceHelper(this.context, viewGroup, "", "", true, this.keyguardAffordanceHelperCallback, (OplusKeyguardStyleBaseUIControllerImpl) this.oplusKeyguardStyleBaseUIController.get(), this.oplusWallpaperAnimController, this.quickAffordanceRepository, (NotificationShadeWindowView) this.nswv.get(), this.keyguardViewMediator, this.keyguardBottomAreaColorHelper);
        KeyguardSettingUtil.Companion companion = KeyguardSettingUtil.Companion;
        companion.setControlsComponent(this.component);
        companion.setQuickAccessWalletController(this.walletController);
        companion.setQrScannerAvailable(this.context, this.qrCodeScannerController.isCameraAvailable());
        PictorialStateWatcher.getInstance().addCallback((PictorialStateWatcher.Observer) this.pictorialStateWatcher);
        KeyguardStateController keyguardStateController = (KeyguardStateController) this.keyguardStateController.get();
        OplusKeyguardBottomAreaController$keyguardStateCallback$1 oplusKeyguardBottomAreaController$keyguardStateCallback$1 = this.keyguardStateCallback;
        KeyguardStateControllerImpl keyguardStateControllerImpl = (KeyguardStateControllerImpl) keyguardStateController;
        keyguardStateControllerImpl.getClass();
        keyguardStateControllerImpl.addCallback((KeyguardStateController.Callback) oplusKeyguardBottomAreaController$keyguardStateCallback$1);
        ((KeyguardStateController) this.keyguardStateController.get()).getEx().addCallback(this.keyguardStateCallback);
        SmoothTransitionController.Companion.getInstance(this.context).registerSmoothTransitionCallback(this.keyguardStyleServiceCallback, false, true);
        ChargingAnimationImpl.getInstance(this.context);
        View viewFindViewById = this.keyguardBottomAreaView.findViewById(R.id.study_space_button);
        this.studySpace = viewFindViewById instanceof LinearLayout ? (LinearLayout) viewFindViewById : null;
        View viewFindViewById2 = this.keyguardBottomAreaView.findViewById(R.id.study_space_img);
        this.studySpaceImg = viewFindViewById2 instanceof ImageView ? (ImageView) viewFindViewById2 : null;
        LinearLayout linearLayout = this.studySpace;
        if (linearLayout != null) {
            OplusKeyguardBottomAreaController$initStudySpace$1 oplusKeyguardBottomAreaController$initStudySpace$1 = new OplusKeyguardBottomAreaController$initStudySpace$1();
            oplusKeyguardBottomAreaController$initStudySpace$1.this$0 = this;
            VarHandle.storeStoreFence();
            linearLayout.setOnClickListener(oplusKeyguardBottomAreaController$initStudySpace$1);
        }
        this.keyguardUpdateMonitor.registerCallback(this.updateMonitorCallback);
    }

    @Override // com.android.systemui.keyguard.OplusKeyguardBottomAreaControllerEx
    public Flow disableQuickAffordanceFlow() {
        return FlowKt.combine(FlowKt.distinctUntilChanged(FlowConflatedKt.conflatedCallbackFlow(new OplusKeyguardBottomAreaController$superPowerChangeFLow$1(this, null))), this.userSetupRepo.isUserSetUp(), FlowKt.distinctUntilChanged(FlowConflatedKt.conflatedCallbackFlow(new OplusKeyguardBottomAreaController$oplusKeyguardWatcherFlow$1(2, null))), ((SecureLockDeviceInteractor) this.keyguardUpdateMonitor.getSecureLockDeviceInteractor().get()).isSecureLockDeviceEnabled(), new C20351(5, null));
    }

    public final ImageView findEndButton() {
        return ((OplusKeyguardStyleBaseUIControllerImpl) this.oplusKeyguardStyleBaseUIController.get()).getEndButton();
    }

    public final ImageView findStartButton() {
        return ((OplusKeyguardStyleBaseUIControllerImpl) this.oplusKeyguardStyleBaseUIController.get()).getStartButton();
    }

    public final Flow getDragOverrideAlphaFlow(boolean z) {
        StateFlow endDragOverrideAlpha;
        StateFlow startDragOverrideAlpha;
        KeyguardAffordanceHelper keyguardAffordanceHelper = this.keyguardAffordanceHelper;
        return z ? (keyguardAffordanceHelper == null || (startDragOverrideAlpha = keyguardAffordanceHelper.getStartDragOverrideAlpha()) == null) ? FlowKt.flowOf((Object) null) : startDragOverrideAlpha : (keyguardAffordanceHelper == null || (endDragOverrideAlpha = keyguardAffordanceHelper.getEndDragOverrideAlpha()) == null) ? FlowKt.flowOf((Object) null) : endDragOverrideAlpha;
    }

    @Override // com.android.systemui.keyguard.OplusKeyguardBottomAreaControllerEx
    public Flow getExtendActionFlow(boolean z) {
        return z ? FlowKt.distinctUntilChanged(FlowKt.combine(this.canLaunchStart, this.canHintStart, new C20361(3, null))) : FlowKt.distinctUntilChanged(FlowKt.combine(this.canLaunchEnd, this.canHintEnd, new AnonymousClass2(3, null)));
    }

    @Override // com.android.systemui.keyguard.OplusKeyguardBottomAreaControllerEx
    public int getFpType() {
        if (((KeyguardStateController) this.keyguardStateController.get()).getEx().isKeyguardFpSuppressed()) {
            return 1;
        }
        return ((OplusBiometricAuthController) this.oplusBiometricAuthControllerLazy.get()).getFpType();
    }

    @Override // com.android.systemui.keyguard.OplusKeyguardBottomAreaControllerEx
    public View getIconAtPosition(float f, float f2) {
        KeyguardAffordanceHelper keyguardAffordanceHelper = this.keyguardAffordanceHelper;
        if (keyguardAffordanceHelper != null) {
            return keyguardAffordanceHelper.getIconAtPosition(f, f2);
        }
        return null;
    }

    @Override // com.android.systemui.keyguard.OplusKeyguardBottomAreaControllerEx
    public String getInstalledCameraPkgName(Context context) {
        return Util.getInstalledCameraPkgName(context);
    }

    public final KeyguardAffordanceHelper getKeyguardAffordanceHelper() {
        return this.keyguardAffordanceHelper;
    }

    @Override // com.android.systemui.keyguard.OplusKeyguardBottomAreaControllerEx
    public View getSliderLayout() {
        return (View) this.keyguardSliderLayout.get();
    }

    @Override // com.android.systemui.keyguard.OplusKeyguardBottomAreaControllerEx
    public void hideOplusKgdTips(String str) {
        ((IKeyguardTipsViewController) this.oplusKeyguardTipsViewController.get()).hideKgdTips(str);
    }

    @Override // com.android.systemui.keyguard.OplusKeyguardBottomAreaControllerEx
    public final void initOplusAffordanceStatusSync() {
        ((OplusAffordanceStatusSync) this.oplusAffordanceStatusSync.get()).init();
    }

    @Override // com.android.systemui.keyguard.OplusKeyguardBottomAreaControllerEx
    public final boolean isEnterPictorialSlidePage() {
        KeyguardUpdateMonitor keyguardUpdateMonitor;
        KeyguardSliderLayout keyguardSliderLayout = (KeyguardSliderLayout) this.keyguardSliderLayout.get();
        PictorialPreloadView pictorialPreloadView = keyguardSliderLayout.mPictorialPreloadViewOnLeft;
        if (pictorialPreloadView != null && pictorialPreloadView.mStartingPictorialSlidePage) {
            return true;
        }
        PictorialPreloadView pictorialPreloadView2 = keyguardSliderLayout.mPictorialPreloadViewOnRight;
        if (pictorialPreloadView2 != null && pictorialPreloadView2.mStartingPictorialSlidePage) {
            return true;
        }
        if (keyguardSliderLayout.mStatusBarState == 1 && (keyguardUpdateMonitor = keyguardSliderLayout.mUpdateMonitor) != null && keyguardUpdateMonitor.isKeyguardVisible$1()) {
            return keyguardSliderLayout.mSliding || !keyguardSliderLayout.mMainPagerSelected;
        }
        return false;
    }

    @Override // com.android.systemui.keyguard.OplusKeyguardBottomAreaControllerEx
    public final boolean isLaunchingAffordance() {
        KeyguardAffordanceHelper keyguardAffordanceHelper;
        return this.mIsLaunchTransitionRunning || ((keyguardAffordanceHelper = this.keyguardAffordanceHelper) != null && keyguardAffordanceHelper.isSwipingInProgress);
    }

    @Override // com.android.systemui.keyguard.OplusKeyguardBottomAreaControllerEx
    public final boolean needUpdateStudySpace(int i) {
        LinearLayout linearLayout = this.studySpace;
        return (linearLayout == null || linearLayout.getVisibility() != 0 || OplusKeyguardStudySpace.Companion.getInstance().getMCurUsedLeftViewVisibility() == i) ? false : true;
    }

    public final void notifyAffordanceActivationChanged(View view) {
        KeyguardAffordanceHelper keyguardAffordanceHelper = this.keyguardAffordanceHelper;
        if (keyguardAffordanceHelper != null) {
            keyguardAffordanceHelper.onAffordanceActivationChanged(view);
        }
    }

    public final void notifyLaunchingAffordanceStateChanged() {
        Iterator<BottomAreaExpansionListener> it = this.bottomAreaExpansionListeners.iterator();
        while (it.hasNext()) {
            it.next().getClass();
        }
    }

    @Override // com.android.systemui.keyguard.OplusKeyguardBottomAreaControllerEx
    public void onConfigurationChanged(Configuration configuration) {
        boolean z;
        View mPreviewView;
        int i = configuration.smallestScreenWidthDp;
        boolean z2 = true;
        if (i != this.smallestWidth) {
            this.smallestWidth = i;
            z = true;
        } else {
            z = false;
        }
        int i2 = configuration.densityDpi;
        if (i2 != this.densityDpi) {
            this.densityDpi = i2;
        } else {
            z2 = z;
        }
        if (z2) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                Log.d("SystemUi--Keyguard", "OplusKeyguardBottomAreaController-->onConfigurationChanged reset preview");
            }
            resetStart();
            ImageView imageViewFindEndButton = findEndButton();
            ViewGroup viewGroup = this.mPreviewContainer;
            if (viewGroup != null && (imageViewFindEndButton instanceof OplusLaunchableImageView) && (mPreviewView = ((OplusLaunchableImageView) imageViewFindEndButton).getMPreviewView()) != null && viewGroup.indexOfChild(mPreviewView) != -1) {
                viewGroup.removeView(mPreviewView);
            }
            OplusLaunchableImageView oplusLaunchableImageView = imageViewFindEndButton instanceof OplusLaunchableImageView ? (OplusLaunchableImageView) imageViewFindEndButton : null;
            if (oplusLaunchableImageView != null) {
                oplusLaunchableImageView.setMPreviewView(null);
            }
            updateStudySpaceVisibility();
        }
    }

    public final void onKeyguardGone() {
        KeyguardAffordanceHelper keyguardAffordanceHelper = this.keyguardAffordanceHelper;
        if (keyguardAffordanceHelper != null) {
            keyguardAffordanceHelper.isLaunchingQuickAffordanceApp = false;
            keyguardAffordanceHelper.releaseQuickAffordanceSurface(true);
            keyguardAffordanceHelper.forceResetAffordanceButtonTranslation$vendor__oplus__packages__apps__systemui__oplus_systemui__android_common__Oplus_SystemUI_application_domestic();
        }
    }

    @Override // com.android.systemui.keyguard.OplusKeyguardBottomAreaControllerEx
    public void onPreviewLoad(View view, View view2) {
        View mPreviewView;
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        if (this.mIsLaunchTransitionRunning) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                Log.d("SystemUi--Keyguard", "OplusKeyguardBottomAreaController-->onPreviewLoad, isInLaunchTransition return.");
                return;
            }
            return;
        }
        this.mPreviewContainer = (ViewGroup) ((View) this.keyguardBottomAreaView.getParent()).findViewById(R.id.preview_container);
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            Log.d("SystemUi--Keyguard", "OplusKeyguardBottomAreaController-->".concat("onPreviewLoad preView: " + view));
        }
        ViewParent parent = view.getParent();
        if (parent != null) {
            ((ViewGroup) parent).removeView(view);
        }
        boolean z = view2 instanceof OplusLaunchableImageView;
        if (z && (mPreviewView = ((OplusLaunchableImageView) view2).getMPreviewView()) != null && (viewGroup = this.mPreviewContainer) != null && viewGroup.indexOfChild(mPreviewView) != -1 && (viewGroup2 = this.mPreviewContainer) != null) {
            viewGroup2.removeView(mPreviewView);
        }
        ViewGroup viewGroup3 = this.mPreviewContainer;
        if (viewGroup3 != null) {
            viewGroup3.addView(view);
        }
        view.setVisibility(4);
        if (z) {
            ((OplusLaunchableImageView) view2).setMPreviewView(view);
        }
    }

    @Override // com.android.systemui.keyguard.OplusKeyguardBottomAreaControllerEx
    public final void onSliderPageDragStarted() {
        KeyguardAffordanceHelper keyguardAffordanceHelper = this.keyguardAffordanceHelper;
        if (keyguardAffordanceHelper != null) {
            keyguardAffordanceHelper.releaseQuickAffordanceSurface(false);
            keyguardAffordanceHelper.forceResetAffordanceButtonTranslation$vendor__oplus__packages__apps__systemui__oplus_systemui__android_common__Oplus_SystemUI_application_domestic();
        }
    }

    @Override // com.android.systemui.keyguard.OplusKeyguardBottomAreaControllerEx
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            String strActionToString = MotionEvent.actionToString(action);
            float x = motionEvent.getX();
            KeyguardVFXController$$ExternalSyntheticOutline0.m(ConstraintSet$$ExternalSyntheticOutline0.m("onTouchEvent action ", strActionToString, ",x=", x, ",y="), motionEvent.getY(), "OplusKeyguardBottomAreaController-->", "SystemUi--Keyguard");
        }
        if (((OneShotAnimState) this.oneShotAnimStateLazy.get()).getOneShotState() == OneShotState.IDLE) {
            KeyguardAffordanceHelper keyguardAffordanceHelper = this.keyguardAffordanceHelper;
            if (keyguardAffordanceHelper != null) {
                return keyguardAffordanceHelper.onTouchEvent(motionEvent);
            }
        } else if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            OplusBouncerLocationController$clickListener$1$$ExternalSyntheticOutline0.m("onTouchEvent skip affordance, oneShotState=", this.oneShotAnimStateLazy.get(), "OplusKeyguardBottomAreaController-->", "SystemUi--Keyguard");
        }
        return false;
    }

    public final void removeBottomAreaExpansionListener(BottomAreaExpansionListener bottomAreaExpansionListener) {
        this.bottomAreaExpansionListeners.remove(bottomAreaExpansionListener);
    }

    @Override // com.android.systemui.keyguard.OplusKeyguardBottomAreaControllerEx
    public void removeBottomAreaHeightListener(OplusKeyguardBottomAreaControllerEx.BottomAreaHeightListener bottomAreaHeightListener) {
        this.bottomAreaHeightListeners.remove(bottomAreaHeightListener);
    }

    @Override // com.android.systemui.keyguard.OplusKeyguardBottomAreaControllerEx
    public void removeColorChangeCallback(ColorChangeCallback colorChangeCallback) {
        ((OplusKeyguardBottomAreaColorHelper) this.keyguardBottomAreaColorHelper.get()).removeCallback(colorChangeCallback);
    }

    @Override // com.android.systemui.keyguard.OplusKeyguardBottomAreaControllerEx
    public final void reset(boolean z) {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            Log.d("SystemUi--Keyguard", SystemUIApplicationImpl$$ExternalSyntheticOutline0.m("reset called, animate=", ", isOccludeAnimationPlaying=", "OplusKeyguardBottomAreaController-->", z, ((KeyguardViewMediator) this.keyguardViewMediator.get()).mOccludeAnimationPlaying));
        }
        if (((KeyguardViewMediator) this.keyguardViewMediator.get()).mOccludeAnimationPlaying) {
            KeyguardViewMediator keyguardViewMediator = (KeyguardViewMediator) this.keyguardViewMediator.get();
            C20372 c20372 = new C20372();
            c20372.this$0 = this;
            c20372.$animate = z;
            VarHandle.storeStoreFence();
            keyguardViewMediator.mOccludeOneTimeFinishedCallback = c20372;
            return;
        }
        KeyguardAffordanceHelper keyguardAffordanceHelper = this.keyguardAffordanceHelper;
        if (keyguardAffordanceHelper != null) {
            keyguardAffordanceHelper.reset(z, false);
        }
        KeyguardAffordanceHelper keyguardAffordanceHelper2 = this.keyguardAffordanceHelper;
        if (keyguardAffordanceHelper2 != null) {
            keyguardAffordanceHelper2.forceResetAffordanceButtonTranslation$vendor__oplus__packages__apps__systemui__oplus_systemui__android_common__Oplus_SystemUI_application_domestic();
        }
    }

    public final void resetStart() {
        ImageView imageViewFindStartButton = findStartButton();
        ViewGroup viewGroup = this.mPreviewContainer;
        if (viewGroup == null || !(imageViewFindStartButton instanceof OplusLaunchableImageView)) {
            return;
        }
        OplusLaunchableImageView oplusLaunchableImageView = (OplusLaunchableImageView) imageViewFindStartButton;
        View mPreviewView = oplusLaunchableImageView.getMPreviewView();
        if (mPreviewView != null && viewGroup.indexOfChild(mPreviewView) != -1) {
            viewGroup.removeView(mPreviewView);
        }
        View mPreviewView2 = oplusLaunchableImageView.getMPreviewView();
        ImageView imageView = mPreviewView2 instanceof ImageView ? (ImageView) mPreviewView2 : null;
        if (imageView != null) {
            imageView.setImageDrawable(null);
        }
        oplusLaunchableImageView.setMPreviewView(null);
    }

    @Override // com.android.systemui.keyguard.OplusKeyguardBottomAreaControllerEx
    public void setBottomAreaVisibility(int i) {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            KeyguardService$$ExternalSyntheticOutline0.m(i, "setBottomAreaVisibility statusBarState ", "OplusKeyguardBottomAreaController-->", "SystemUi--Keyguard");
        }
        if (i == 1 || i == 2) {
            this.keyguardBottomAreaView.setVisibility(0);
        } else {
            this.keyguardBottomAreaView.setVisibility(8);
        }
    }

    @Override // com.android.systemui.keyguard.OplusKeyguardBottomAreaControllerEx
    public void setCurrentEndSelection(String str) {
        this.mCurrentEndSelection = str;
    }

    @Override // com.android.systemui.keyguard.OplusKeyguardBottomAreaControllerEx
    public void setCurrentStartSelection(String str) {
        this.mCurrentStartSelection = str;
    }

    public final void setKeyguardAffordanceHelper(KeyguardAffordanceHelper keyguardAffordanceHelper) {
        this.keyguardAffordanceHelper = keyguardAffordanceHelper;
    }

    @Override // com.android.systemui.keyguard.OplusKeyguardBottomAreaControllerEx
    public void setKeyguardNotificationCapsuleController(KeyguardNotificationCapsuleViewControllerEx keyguardNotificationCapsuleViewControllerEx) {
        this.keyguardNotificationCapsuleViewController = keyguardNotificationCapsuleViewControllerEx;
    }

    @Override // com.android.systemui.keyguard.OplusKeyguardBottomAreaControllerEx
    public void setKeyguardThemeColoringType(int i) {
        ImageView imageViewFindStartButton = findStartButton();
        ImageView imageViewFindEndButton = findEndButton();
        if (imageViewFindStartButton instanceof OplusLaunchableImageView) {
            ((OplusLaunchableImageView) imageViewFindStartButton).setKeyguardThemeColoringType(i);
        } else {
            Comm.CommDelegate commDelegate = Comm.Companion.get(imageViewFindStartButton);
            if (commDelegate != null) {
                Bundle bundle = new Bundle();
                bundle.putInt(CommonConstants.COLORING_TYPE, i);
                commDelegate.call("setKeyguardThemeColoringType", bundle);
            }
        }
        if (imageViewFindEndButton instanceof OplusLaunchableImageView) {
            ((OplusLaunchableImageView) imageViewFindEndButton).setKeyguardThemeColoringType(i);
            return;
        }
        Comm.CommDelegate commDelegate2 = Comm.Companion.get(imageViewFindEndButton);
        if (commDelegate2 != null) {
            Bundle bundle2 = new Bundle();
            bundle2.putInt(CommonConstants.COLORING_TYPE, i);
            commDelegate2.call("setKeyguardThemeColoringType", bundle2);
        }
    }

    @Override // com.android.systemui.keyguard.OplusKeyguardBottomAreaControllerEx
    public void setStartEndAffordanceId(Pair<String, String> pair) {
        KeyguardAffordanceHelper keyguardAffordanceHelper = this.keyguardAffordanceHelper;
        if (keyguardAffordanceHelper != null) {
            keyguardAffordanceHelper.setStartEndAffordanceId(pair);
        }
    }

    @Override // com.android.systemui.keyguard.OplusKeyguardBottomAreaControllerEx
    public void showKeyguardAffordanceTips(String str, String str2, boolean z, boolean z2, boolean z3) {
        ((IKeyguardTipsViewController) this.oplusKeyguardTipsViewController.get()).showAffordanceTip(str, str2, z);
    }

    @Override // com.android.systemui.keyguard.OplusKeyguardBottomAreaControllerEx
    public final void updateAffordanceAlpha(float f) {
        LinearLayout linearLayout = this.studySpace;
        if (linearLayout != null) {
            linearLayout.setAlpha(f);
        }
    }

    public final Flow updateCameraFlow() {
        return FlowConflatedKt.conflatedCallbackFlow(new C20381(null));
    }

    @Override // com.android.systemui.keyguard.OplusKeyguardBottomAreaControllerEx
    public final void updateNotificationCapsulePosition(int i) {
        OplusLockIconView$$ExternalSyntheticOutline0.m(i, "updateNotificationCapsulePosition ", OplusKeyguardBottomAreaControllerEx.TAG);
        ((OplusNotificationCapsuleInteractorImpl) ((OplusNotificationCapsuleInteractor) DependencyEx.sDependency.getDependency(OplusNotificationCapsuleInteractor.class))).updatePosition(i);
    }

    @Override // com.android.systemui.keyguard.OplusKeyguardBottomAreaControllerEx
    public final void updateOplusKgdTipAlpha(float f) {
        ((IKeyguardTipsViewController) this.oplusKeyguardTipsViewController.get()).updateKgdTipsAlpha(f);
    }

    public final Flow updateQuickAffordanceFlow() {
        return FlowConflatedKt.conflatedCallbackFlow(new C20391(null));
    }

    @Override // com.android.systemui.keyguard.OplusKeyguardBottomAreaControllerEx
    public final void updateStateAfterPluginChanged() {
        KeyguardAffordanceHelper keyguardAffordanceHelper = this.keyguardAffordanceHelper;
        if (keyguardAffordanceHelper != null) {
            keyguardAffordanceHelper.updateIconState();
        }
    }

    @Override // com.android.systemui.keyguard.OplusKeyguardBottomAreaControllerEx
    public final void updateStudySpaceVisibility() {
        OplusKeyguardStudySpace companion = OplusKeyguardStudySpace.Companion.getInstance();
        Context context = this.context;
        LinearLayout linearLayout = this.studySpace;
        ImageView imageView = this.studySpaceImg;
        ImageView imageViewFindStartButton = findStartButton();
        companion.upadteStudySpaceVisible(context, linearLayout, imageView, imageViewFindStartButton != null ? imageViewFindStartButton.getVisibility() : 4, this.lockPatternUtils);
    }

    @Override // com.android.systemui.keyguard.OplusKeyguardBottomAreaControllerEx
    public void uploadAffordanceLaunchInfo(String str) {
        KeyguardSettingStatistic.uploadAffordanceLaunchInfo(this.context, str);
    }
}

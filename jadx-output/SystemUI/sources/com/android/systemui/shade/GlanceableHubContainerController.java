package com.android.systemui.shade;

import android.content.Context;
import android.graphics.Insets;
import android.os.PowerManager;
import android.util.ArraySet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.widget.FrameLayout;
import androidx.compose.ui.platform.ComposeView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleRegistry;
import com.android.internal.annotations.VisibleForTesting;
import com.android.keyguard.UserActivityNotifier;
import com.android.systemui.ambient.touch.TouchMonitor;
import com.android.systemui.ambient.touch.dagger.AmbientTouchComponent;
import com.android.systemui.communal.domain.interactor.CommunalInteractor;
import com.android.systemui.communal.domain.interactor.CommunalSceneInteractor;
import com.android.systemui.communal.domain.interactor.CommunalSettingsInteractor;
import com.android.systemui.communal.shared.model.CommunalSceneDataSourceDelegator;
import com.android.systemui.communal.ui.compose.CommunalContent;
import com.android.systemui.communal.ui.compose.section.AmbientStatusBarSection;
import com.android.systemui.communal.ui.viewmodel.CommunalViewModel;
import com.android.systemui.communal.util.CommunalColors;
import com.android.systemui.communal.util.UserTouchActivityNotifier;
import com.android.systemui.keyguard.domain.interactor.KeyguardInteractor;
import com.android.systemui.keyguard.domain.interactor.KeyguardTransitionInteractor;
import com.android.systemui.keyguard.shared.model.Edge;
import com.android.systemui.keyguard.shared.model.KeyguardState;
import com.android.systemui.lifecycle.RepeatWhenAttachedKt;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.log.core.Logger;
import com.android.systemui.media.controls.ui.controller.KeyguardMediaController;
import com.android.systemui.shade.domain.interactor.ShadeInteractor;
import com.android.systemui.statusbar.lockscreen.LockscreenSmartspaceController;
import com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayoutController;
import com.android.systemui.util.kotlin.BooleanFlowOperators;
import com.android.systemui.util.kotlin.JavaAdapterKt;
import com.android.systemui.util.kotlin.Quad;
import com.oplus.ocs.icdf.utils.a$$ExternalSyntheticBUOutline0;
import java.lang.invoke.VarHandle;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.function.Consumer;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.AdaptedFunctionReference;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class GlanceableHubContainerController implements LifecycleOwner {
    public static final Companion Companion = new Companion();
    private static final String TAG = "GlanceableHubContainer";
    private final AmbientStatusBarSection ambientStatusBarSection;
    private final AmbientTouchComponent.Factory ambientTouchComponentFactory;
    public boolean anyBouncerShowing;
    private final CommunalColors communalColors;
    private View communalContainerView;
    private CommunalWrapper communalContainerWrapper;
    private final CommunalContent communalContent;
    private final CommunalInteractor communalInteractor;
    private final CommunalSceneInteractor communalSceneInteractor;
    private final CommunalSettingsInteractor communalSettingsInteractor;
    private final CommunalViewModel communalViewModel;
    private final CommunalSceneDataSourceDelegator dataSourceDelegator;
    public boolean hubShowing;
    public boolean inEditModeTransition;
    public boolean isDreaming;
    public boolean isTrackingHubTouch;
    private final KeyguardInteractor keyguardInteractor;
    private final KeyguardMediaController keyguardMediaController;
    private final KeyguardTransitionInteractor keyguardTransitionInteractor;
    private LifecycleRegistry lifecycleRegistry = new LifecycleRegistry(this);
    private final LockscreenSmartspaceController lockscreenSmartspaceController;
    private final Logger logger;
    private final NotificationStackScrollLayoutController notificationStackScrollLayoutController;
    public boolean onLockscreen;
    private final PowerManager powerManager;
    public boolean shadeConsumingTouches;
    private final ShadeInteractor shadeInteractor;
    public boolean shadeShowing;
    public boolean shadeShowingAndConsumingTouches;
    public boolean swipeToHubEnabled;
    private final LifecycleObserver touchLifecycleLogger;
    private TouchMonitor touchMonitor;
    public boolean touchTakenByKeyguardGesture;
    private final UserActivityNotifier userActivityNotifier;
    public boolean userNotInteractiveAtShadeFullyExpanded;
    private final UserTouchActivityNotifier userTouchActivityNotifier;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public final class CommunalWrapper extends FrameLayout {
        private final CommunalSettingsInteractor communalSettingsInteractor;
        private final Set<Consumer<Boolean>> consumers;

        public CommunalWrapper(Context context, CommunalSettingsInteractor communalSettingsInteractor) {
            super(context);
            this.communalSettingsInteractor = communalSettingsInteractor;
            this.consumers = new ArraySet();
        }

        public final boolean dispatchTouchEvent(MotionEvent motionEvent, Consumer<Boolean> consumer) {
            if (consumer != null) {
                this.consumers.add(consumer);
            }
            try {
                return dispatchTouchEvent(motionEvent);
            } finally {
                this.consumers.clear();
            }
        }

        @Override // android.view.View
        public WindowInsets onApplyWindowInsets(WindowInsets windowInsets) {
            if (!this.communalSettingsInteractor.isV2FlagEnabled() || getResources().getConfiguration().orientation != 2) {
                return super.onApplyWindowInsets(windowInsets);
            }
            Insets insets = windowInsets.getInsets(WindowInsets.Type.displayCutout());
            if (insets.left > 0 || insets.right > 0) {
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) getLayoutParams();
                layoutParams.setMargins(0, layoutParams.topMargin, 0, layoutParams.bottomMargin);
            }
            return WindowInsets.CONSUMED;
        }

        @Override // android.view.ViewGroup, android.view.ViewParent
        public final void requestDisallowInterceptTouchEvent(boolean z) {
            Iterator<T> it = this.consumers.iterator();
            while (it.hasNext()) {
                ((Consumer) it.next()).accept(Boolean.valueOf(z));
            }
            super.requestDisallowInterceptTouchEvent(z);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.shade.GlanceableHubContainerController$initView$3, reason: invalid class name */
    /* loaded from: classes3.dex */
    public final class AnonymousClass3 implements Consumer {
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ Object this$0;

        public /* synthetic */ AnonymousClass3(int i) {
            this.$r8$classId = i;
        }

        @Override // java.util.function.Consumer
        public final void accept(Object obj) {
            boolean z = true;
            switch (this.$r8$classId) {
                case 0:
                    Boolean bool = (Boolean) obj;
                    ((GlanceableHubContainerController) this.this$0).anyBouncerShowing = bool.booleanValue();
                    GlanceableHubContainerController glanceableHubContainerController = (GlanceableHubContainerController) this.this$0;
                    if (glanceableHubContainerController.hubShowing) {
                        Logger logger = glanceableHubContainerController.logger;
                        LogMessage logMessageObtain = logger.getBuffer().obtain(logger.getTag(), LogLevel.DEBUG, new GlanceableHubContainerController$$ExternalSyntheticLambda0(4), null);
                        logMessageObtain.setBool1(bool.booleanValue());
                        logger.getBuffer().commit(logMessageObtain);
                    }
                    GlanceableHubContainerController.access$updateTouchHandlingState((GlanceableHubContainerController) this.this$0);
                    break;
                case 1:
                    Quad quad = (Quad) obj;
                    boolean zBooleanValue = ((Boolean) quad.first).booleanValue();
                    boolean zBooleanValue2 = ((Boolean) quad.second).booleanValue();
                    boolean zBooleanValue3 = ((Boolean) quad.third).booleanValue();
                    boolean zBooleanValue4 = ((Boolean) quad.fourth).booleanValue();
                    GlanceableHubContainerController glanceableHubContainerController2 = (GlanceableHubContainerController) this.this$0;
                    glanceableHubContainerController2.shadeConsumingTouches = zBooleanValue2;
                    glanceableHubContainerController2.shadeShowing = zBooleanValue4 || !zBooleanValue3;
                    boolean z2 = zBooleanValue && !zBooleanValue2;
                    boolean z3 = !zBooleanValue3 && (glanceableHubContainerController2.userNotInteractiveAtShadeFullyExpanded || z2);
                    glanceableHubContainerController2.userNotInteractiveAtShadeFullyExpanded = z3;
                    if (!z3 && !z2) {
                        z = false;
                    }
                    if (z != glanceableHubContainerController2.shadeShowingAndConsumingTouches && glanceableHubContainerController2.hubShowing) {
                        Logger logger2 = glanceableHubContainerController2.logger;
                        LogMessage logMessageObtain2 = logger2.getBuffer().obtain(logger2.getTag(), LogLevel.DEBUG, new GlanceableHubContainerController$$ExternalSyntheticLambda0(3), null);
                        logMessageObtain2.setBool1(z);
                        logger2.getBuffer().commit(logMessageObtain2);
                    }
                    glanceableHubContainerController2.shadeShowingAndConsumingTouches = z;
                    GlanceableHubContainerController.access$updateTouchHandlingState((GlanceableHubContainerController) this.this$0);
                    break;
                case 2:
                    ((GlanceableHubContainerController) this.this$0).isDreaming = ((Boolean) obj).booleanValue();
                    break;
                case 3:
                    ((GlanceableHubContainerController) this.this$0).swipeToHubEnabled = ((Boolean) obj).booleanValue();
                    break;
                case 4:
                    CommunalWrapper communalWrapper = ((GlanceableHubContainerController) this.this$0).communalContainerWrapper;
                    communalWrapper.getClass();
                    communalWrapper.setTranslationZ(((Boolean) obj).booleanValue() ? 1.0f : 0.0f);
                    break;
                case 5:
                    ((GlanceableHubContainerController) this.this$0).onLockscreen = ((Boolean) obj).booleanValue();
                    break;
                case 6:
                    ((GlanceableHubContainerController) this.this$0).hubShowing = ((Boolean) obj).booleanValue();
                    GlanceableHubContainerController.access$updateTouchHandlingState((GlanceableHubContainerController) this.this$0);
                    break;
                case 7:
                    ((GlanceableHubContainerController) this.this$0).inEditModeTransition = ((Boolean) obj).booleanValue();
                    GlanceableHubContainerController.access$updateTouchHandlingState((GlanceableHubContainerController) this.this$0);
                    break;
                default:
                    if (((Boolean) obj).booleanValue()) {
                        ((Ref$BooleanRef) this.this$0).element = true;
                        break;
                    }
                    break;
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.shade.GlanceableHubContainerController$initView$9, reason: invalid class name */
    /* loaded from: classes6.dex */
    final /* synthetic */ class AnonymousClass9 extends AdaptedFunctionReference implements Function5 {
        public static final AnonymousClass9 INSTANCE = new AnonymousClass9();

        public AnonymousClass9() {
            super(5, Quad.class, "<init>", "<init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V", 4);
        }

        @Override // kotlin.jvm.functions.Function5
        public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
            return new Quad(Boxing.boxBoolean(((Boolean) obj).booleanValue()), Boxing.boxBoolean(((Boolean) obj2).booleanValue()), Boxing.boxBoolean(((Boolean) obj3).booleanValue()), Boxing.boxBoolean(((Boolean) obj4).booleanValue()));
        }
    }

    public GlanceableHubContainerController(CommunalInteractor communalInteractor, CommunalSceneInteractor communalSceneInteractor, CommunalSettingsInteractor communalSettingsInteractor, CommunalViewModel communalViewModel, KeyguardInteractor keyguardInteractor, KeyguardTransitionInteractor keyguardTransitionInteractor, ShadeInteractor shadeInteractor, PowerManager powerManager, CommunalColors communalColors, AmbientTouchComponent.Factory factory, CommunalContent communalContent, CommunalSceneDataSourceDelegator communalSceneDataSourceDelegator, NotificationStackScrollLayoutController notificationStackScrollLayoutController, KeyguardMediaController keyguardMediaController, LockscreenSmartspaceController lockscreenSmartspaceController, UserTouchActivityNotifier userTouchActivityNotifier, AmbientStatusBarSection ambientStatusBarSection, LogBuffer logBuffer, UserActivityNotifier userActivityNotifier) {
        this.communalInteractor = communalInteractor;
        this.communalSceneInteractor = communalSceneInteractor;
        this.communalSettingsInteractor = communalSettingsInteractor;
        this.communalViewModel = communalViewModel;
        this.keyguardInteractor = keyguardInteractor;
        this.keyguardTransitionInteractor = keyguardTransitionInteractor;
        this.shadeInteractor = shadeInteractor;
        this.powerManager = powerManager;
        this.communalColors = communalColors;
        this.ambientTouchComponentFactory = factory;
        this.communalContent = communalContent;
        this.dataSourceDelegator = communalSceneDataSourceDelegator;
        this.notificationStackScrollLayoutController = notificationStackScrollLayoutController;
        this.keyguardMediaController = keyguardMediaController;
        this.lockscreenSmartspaceController = lockscreenSmartspaceController;
        this.userTouchActivityNotifier = userTouchActivityNotifier;
        this.ambientStatusBarSection = ambientStatusBarSection;
        this.userActivityNotifier = userActivityNotifier;
        this.logger = new Logger(logBuffer, TAG);
        GlanceableHubContainerController$touchLifecycleLogger$1 glanceableHubContainerController$touchLifecycleLogger$1 = new GlanceableHubContainerController$touchLifecycleLogger$1();
        glanceableHubContainerController$touchLifecycleLogger$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.touchLifecycleLogger = glanceableHubContainerController$touchLifecycleLogger$1;
    }

    public static final void access$updateTouchHandlingState(GlanceableHubContainerController glanceableHubContainerController) {
        if (!glanceableHubContainerController.hubShowing || glanceableHubContainerController.shadeShowingAndConsumingTouches || glanceableHubContainerController.anyBouncerShowing || glanceableHubContainerController.inEditModeTransition) {
            glanceableHubContainerController.lifecycleRegistry.setCurrentState(Lifecycle.State.STARTED);
        } else {
            glanceableHubContainerController.lifecycleRegistry.setCurrentState(Lifecycle.State.RESUMED);
        }
    }

    public final Flow communalAvailable() {
        return BooleanFlowOperators.anyOf(this.communalInteractor.isCommunalAvailable(), this.communalInteractor.getEditModeOpen());
    }

    public final void disposeView() {
        View view = this.communalContainerView;
        if (view != null) {
            ((ViewGroup) view.getParent()).removeView(view);
            this.lifecycleRegistry.setCurrentState(Lifecycle.State.CREATED);
            this.communalContainerView = null;
        }
        CommunalWrapper communalWrapper = this.communalContainerWrapper;
        if (communalWrapper != null) {
            ((ViewGroup) communalWrapper.getParent()).removeView(communalWrapper);
            this.communalContainerWrapper = null;
        }
        this.lifecycleRegistry.removeObserver(this.touchLifecycleLogger);
        TouchMonitor touchMonitor = this.touchMonitor;
        if (touchMonitor != null) {
            touchMonitor.destroy();
            this.touchMonitor = null;
        }
        Logger.d$default(this.logger, "Hub container disposed", null, 2, null);
    }

    @Override // androidx.lifecycle.LifecycleOwner, androidx.savedstate.SavedStateRegistryOwner, androidx.activity.OnBackPressedDispatcherOwner
    public Lifecycle getLifecycle() {
        return this.lifecycleRegistry;
    }

    public final View initView(Context context) {
        ComposeView composeView = new ComposeView(context, null, 0, 6, null);
        RepeatWhenAttachedKt.repeatWhenAttached$default(composeView, null, new GlanceableHubContainerController$initView$1$1(composeView, this, null), 3);
        return initView$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core(composeView);
    }

    @VisibleForTesting
    public final View initView$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core(View view) {
        if (this.communalContainerView != null) {
            a$$ExternalSyntheticBUOutline0.m("Communal view has already been initialized");
            return null;
        }
        TouchMonitor touchMonitor = this.touchMonitor;
        if (touchMonitor != null) {
            touchMonitor.destroy();
            this.touchMonitor = null;
        }
        TouchMonitor touchMonitor2 = this.ambientTouchComponentFactory.create(this, new HashSet(), TAG, 1).getTouchMonitor();
        touchMonitor2.init();
        this.touchMonitor = touchMonitor2;
        this.lifecycleRegistry.addObserver(this.touchLifecycleLogger);
        this.lifecycleRegistry.setCurrentState(Lifecycle.State.CREATED);
        this.communalContainerView = view;
        KeyguardInteractor keyguardInteractor = this.keyguardInteractor;
        Flow flowAnyOf = BooleanFlowOperators.anyOf(keyguardInteractor.primaryBouncerShowing, keyguardInteractor.getAlternateBouncerShowing());
        AnonymousClass3 anonymousClass3 = new AnonymousClass3(0);
        anonymousClass3.this$0 = this;
        VarHandle.storeStoreFence();
        JavaAdapterKt.collectFlow$default(view, flowAnyOf, anonymousClass3, null, 24);
        Flow flowIsFinishedIn = this.keyguardTransitionInteractor.isFinishedIn(KeyguardState.LOCKSCREEN);
        AnonymousClass3 anonymousClass32 = new AnonymousClass3(5);
        anonymousClass32.this$0 = this;
        VarHandle.storeStoreFence();
        JavaAdapterKt.collectFlow$default(view, flowIsFinishedIn, anonymousClass32, null, 24);
        Flow flowIsCommunalVisible = this.communalInteractor.isCommunalVisible();
        AnonymousClass3 anonymousClass33 = new AnonymousClass3(6);
        anonymousClass33.this$0 = this;
        VarHandle.storeStoreFence();
        JavaAdapterKt.collectFlow$default(view, flowIsCommunalVisible, anonymousClass33, null, 24);
        Flow flowAnyOf2 = BooleanFlowOperators.anyOf(this.communalInteractor.getEditActivityShowing(), this.keyguardTransitionInteractor.isInTransition(Edge.Companion.create(KeyguardState.GONE, KeyguardState.GLANCEABLE_HUB), null));
        AnonymousClass3 anonymousClass34 = new AnonymousClass3(7);
        anonymousClass34.this$0 = this;
        VarHandle.storeStoreFence();
        JavaAdapterKt.collectFlow$default(view, flowAnyOf2, anonymousClass34, null, 24);
        Flow flowCombine = FlowKt.combine(this.shadeInteractor.isAnyFullyExpanded(), this.shadeInteractor.isUserInteracting(), this.shadeInteractor.isShadeFullyCollapsed(), this.shadeInteractor.isQsExpanded(), AnonymousClass9.INSTANCE);
        AnonymousClass3 anonymousClass35 = new AnonymousClass3(1);
        anonymousClass35.this$0 = this;
        VarHandle.storeStoreFence();
        JavaAdapterKt.collectFlow$default(view, flowCombine, anonymousClass35, null, 24);
        StateFlow stateFlowIsDreaming = this.keyguardInteractor.isDreaming();
        AnonymousClass3 anonymousClass36 = new AnonymousClass3(2);
        anonymousClass36.this$0 = this;
        VarHandle.storeStoreFence();
        JavaAdapterKt.collectFlow$default(view, stateFlowIsDreaming, anonymousClass36, null, 24);
        Flow swipeToHubEnabled = this.communalViewModel.getSwipeToHubEnabled();
        AnonymousClass3 anonymousClass37 = new AnonymousClass3(3);
        anonymousClass37.this$0 = this;
        VarHandle.storeStoreFence();
        JavaAdapterKt.collectFlow$default(view, swipeToHubEnabled, anonymousClass37, null, 24);
        CommunalWrapper communalWrapper = new CommunalWrapper(view.getContext(), this.communalSettingsInteractor);
        this.communalContainerWrapper = communalWrapper;
        communalWrapper.addView(this.communalContainerView);
        CommunalWrapper communalWrapper2 = this.communalContainerWrapper;
        if (communalWrapper2 != null) {
            Flow flowIsCommunalSceneTransitioning = this.communalSceneInteractor.isCommunalSceneTransitioning();
            AnonymousClass3 anonymousClass38 = new AnonymousClass3(4);
            anonymousClass38.this$0 = this;
            VarHandle.storeStoreFence();
            JavaAdapterKt.collectFlow$default(communalWrapper2, flowIsCommunalSceneTransitioning, anonymousClass38, null, 24);
        }
        Logger.d$default(this.logger, "Hub container initialized", null, 2, null);
        CommunalWrapper communalWrapper3 = this.communalContainerWrapper;
        communalWrapper3.getClass();
        return communalWrapper3;
    }

    public final boolean onTouchEvent(MotionEvent motionEvent) {
        CommunalWrapper communalWrapper;
        if (this.communalContainerView != null) {
            boolean zIsBelowLastNotification = this.notificationStackScrollLayoutController.mView.isBelowLastNotification(motionEvent.getX(), motionEvent.getY());
            boolean z = !zIsBelowLastNotification;
            boolean zIsWithinMediaViewBounds = this.keyguardMediaController.isWithinMediaViewBounds((int) motionEvent.getX(), (int) motionEvent.getY());
            boolean zIsWithinSmartspaceBounds = this.lockscreenSmartspaceController.isWithinSmartspaceBounds((int) motionEvent.getX(), (int) motionEvent.getY());
            boolean zIsV2FlagEnabled = this.communalSettingsInteractor.isV2FlagEnabled();
            if (!this.hubShowing && (!zIsBelowLastNotification || zIsWithinMediaViewBounds || zIsWithinSmartspaceBounds || !this.swipeToHubEnabled)) {
                Logger logger = this.logger;
                LogMessage logMessageObtain = logger.getBuffer().obtain(logger.getTag(), LogLevel.DEBUG, new GlanceableHubContainerController$$ExternalSyntheticLambda0(0), null);
                logMessageObtain.setBool1(z);
                logMessageObtain.setBool2(zIsWithinMediaViewBounds);
                logMessageObtain.setBool3(zIsWithinSmartspaceBounds);
                logMessageObtain.setBool4(zIsV2FlagEnabled);
                logger.getBuffer().commit(logMessageObtain);
                return false;
            }
            boolean z2 = motionEvent.getActionMasked() == 0;
            boolean z3 = motionEvent.getActionMasked() == 1;
            boolean z4 = motionEvent.getActionMasked() == 2;
            boolean z5 = motionEvent.getActionMasked() == 3;
            boolean z6 = this.anyBouncerShowing || this.shadeConsumingTouches || this.shadeShowing;
            if ((z2 || z4) && !z6) {
                if (z2) {
                    Logger logger2 = this.logger;
                    LogMessage logMessageObtain2 = logger2.getBuffer().obtain(logger2.getTag(), LogLevel.DEBUG, new GlanceableHubContainerController$$ExternalSyntheticLambda0(1), null);
                    logMessageObtain2.setInt1((int) motionEvent.getX());
                    logMessageObtain2.setInt2((int) motionEvent.getY());
                    logMessageObtain2.setBool1(this.hubShowing);
                    logMessageObtain2.setBool2(this.isDreaming);
                    logMessageObtain2.setBool3(this.onLockscreen);
                    logger2.getBuffer().commit(logMessageObtain2);
                }
                this.isTrackingHubTouch = true;
            }
            if (this.isTrackingHubTouch) {
                boolean z7 = this.onLockscreen && (this.shadeConsumingTouches || this.anyBouncerShowing);
                if (z7 != this.touchTakenByKeyguardGesture && z7) {
                    Logger.d$default(this.logger, "Lock screen touch consumed by shade or bouncer, ignoring subsequent touches", null, 2, null);
                }
                this.touchTakenByKeyguardGesture = z7;
                if (z3 || z5) {
                    Logger logger3 = this.logger;
                    LogMessage logMessageObtain3 = logger3.getBuffer().obtain(logger3.getTag(), LogLevel.DEBUG, new GlanceableHubContainerController$$ExternalSyntheticLambda0(2), null);
                    logMessageObtain3.setInt1((int) motionEvent.getX());
                    logMessageObtain3.setInt2((int) motionEvent.getY());
                    logMessageObtain3.setBool1(z3);
                    logMessageObtain3.setBool2(this.shadeConsumingTouches);
                    logMessageObtain3.setBool3(this.anyBouncerShowing);
                    logger3.getBuffer().commit(logMessageObtain3);
                    this.isTrackingHubTouch = false;
                    this.touchTakenByKeyguardGesture = false;
                }
                if (this.inEditModeTransition) {
                    return true;
                }
                Ref$BooleanRef ref$BooleanRef = new Ref$BooleanRef();
                ref$BooleanRef.element = this.hubShowing;
                try {
                    if (!this.touchTakenByKeyguardGesture && (communalWrapper = this.communalContainerWrapper) != null) {
                        AnonymousClass3 anonymousClass3 = new AnonymousClass3(8);
                        anonymousClass3.this$0 = ref$BooleanRef;
                        VarHandle.storeStoreFence();
                        communalWrapper.dispatchTouchEvent(motionEvent, anonymousClass3);
                    }
                    boolean z8 = ref$BooleanRef.element;
                    if (z8) {
                        this.userTouchActivityNotifier.notifyActivity(motionEvent);
                    }
                    return z8;
                } catch (Throwable th) {
                    if (ref$BooleanRef.element) {
                        this.userTouchActivityNotifier.notifyActivity(motionEvent);
                    }
                    throw th;
                }
            }
        }
        return false;
    }
}

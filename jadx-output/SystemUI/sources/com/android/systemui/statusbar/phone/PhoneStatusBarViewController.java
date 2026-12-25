package com.android.systemui.statusbar.phone;

import android.content.res.Resources;
import android.graphics.Rect;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import com.android.systemui.Gefingerpoken;
import com.android.systemui.R;
import com.android.systemui.plugins.DarkIconDispatcher;
import com.android.systemui.shade.BaseShadeControllerImpl;
import com.android.systemui.shade.NotificationPanelViewController;
import com.android.systemui.shade.OplusSeparateNotificationAndQSEx;
import com.android.systemui.shade.ShadeController;
import com.android.systemui.shade.ShadeLogger;
import com.android.systemui.shade.ShadeViewController;
import com.android.systemui.shade.data.repository.ShadeDisplaysRepository;
import com.android.systemui.shade.display.StatusBarTouchShadeDisplayPolicy;
import com.android.systemui.shade.display.domain.interactor.ShadeExpansionTargetDisplayInteractor;
import com.android.systemui.shade.domain.interactor.PanelExpansionInteractor;
import com.android.systemui.shade.domain.interactor.ShadeModeInteractor;
import com.android.systemui.statusbar.data.repository.StatusBarConfigurationController;
import com.android.systemui.statusbar.gesture.StatusBarLongPressGestureDetector;
import com.android.systemui.statusbar.layout.StatusBarContentInsetsProvider;
import com.android.systemui.statusbar.policy.Clock;
import com.android.systemui.statusbar.policy.ConfigurationController;
import com.android.systemui.statusbar.window.StatusBarWindowControllerStore;
import com.android.systemui.statusbar.window.StatusBarWindowStateController;
import com.android.systemui.unfold.util.ScopedUnfoldTransitionProgressProvider;
import com.android.systemui.user.ui.viewmodel.StatusBarUserChipViewModel;
import com.android.systemui.util.ViewController;
import com.android.systemui.util.view.ViewUtil;
import com.android.systemui.util.view.ViewUtilKt;
import dagger.Lazy;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.function.BooleanSupplier;
import javax.inject.Provider;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class PhoneStatusBarViewController extends ViewController {
    private final CentralSurfaces centralSurfaces;
    public Clock clock;
    private final ConfigurationController configurationController;
    private final PhoneStatusBarViewController$configurationListener$1 configurationListener;
    private final DarkIconDispatcher darkIconDispatcher;
    public View endSideContainer;
    private final Lazy lazyShadeDisplaysRepository;
    private final Lazy lazyStatusBarShadeDisplayPolicy;
    private final NotificationPanelViewController notificationPanelViewController;
    private final PanelExpansionInteractor panelExpansionInteractor;
    private final ScopedUnfoldTransitionProgressProvider progressProvider;
    private final Resources resources;
    private final ShadeController shadeController;
    private final ShadeExpansionTargetDisplayInteractor shadeExpansionTargetDisplayInteractor;
    public final float shadeInvocationSplitRatio;
    private final ShadeLogger shadeLogger;
    private final ShadeModeInteractor shadeModeInteractor;
    private final ShadeViewController shadeViewController;
    public View startSideContainer;
    private final StatusBarContentInsetsProvider statusBarContentInsetsProvider;
    private final Provider statusBarLongPressGestureDetector;
    private final StatusBarWindowControllerStore statusBarWindowControllerStore;
    private final StatusBarWindowStateController statusBarWindowStateController;
    private final StatusOverlayHoverListenerFactory statusOverlayHoverListenerFactory;
    private Lazy touchHandlerExLazy;
    private final StatusBarUserChipViewModel userChipViewModel;
    private final ViewUtil viewUtil;
    private final Provider windowRootView;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Factory {
        private final CentralSurfaces centralSurfaces;
        private final DarkIconDispatcher darkIconDispatcher;
        private final Lazy lazyShadeDisplaysRepository;
        private final Lazy lazyStatusBarShadeDisplayPolicy;
        private final NotificationPanelViewController notificationPanelViewController;
        private final PanelExpansionInteractor panelExpansionInteractor;
        private final Optional<ScopedUnfoldTransitionProgressProvider> progressProvider;
        private final Resources resources;
        private final ShadeController shadeController;
        private final ShadeExpansionTargetDisplayInteractor shadeExpansionTargetDisplayInteractor;
        private final ShadeLogger shadeLogger;
        private final ShadeModeInteractor shadeModeInteractor;
        private final ShadeViewController shadeViewController;
        private final StatusBarConfigurationController statusBarConfigurationController;
        private final StatusBarContentInsetsProvider statusBarContentInsetsProvider;
        private final Provider statusBarLongPressGestureDetector;
        private final StatusBarWindowControllerStore statusBarWindowControllerStore;
        private final StatusBarWindowStateController statusBarWindowStateController;
        private final StatusOverlayHoverListenerFactory statusOverlayHoverListenerFactory;
        private final StatusBarUserChipViewModel userChipViewModel;
        private final ViewUtil viewUtil;
        private final Provider windowRootView;

        public Factory(Optional<ScopedUnfoldTransitionProgressProvider> optional, StatusBarUserChipViewModel statusBarUserChipViewModel, Resources resources, CentralSurfaces centralSurfaces, StatusBarWindowStateController statusBarWindowStateController, ShadeController shadeController, ShadeViewController shadeViewController, ShadeModeInteractor shadeModeInteractor, PanelExpansionInteractor panelExpansionInteractor, Provider provider, Provider provider2, ShadeLogger shadeLogger, ViewUtil viewUtil, StatusBarConfigurationController statusBarConfigurationController, StatusOverlayHoverListenerFactory statusOverlayHoverListenerFactory, DarkIconDispatcher darkIconDispatcher, NotificationPanelViewController notificationPanelViewController, StatusBarContentInsetsProvider statusBarContentInsetsProvider, Lazy lazy, ShadeExpansionTargetDisplayInteractor shadeExpansionTargetDisplayInteractor, Lazy lazy2, StatusBarWindowControllerStore statusBarWindowControllerStore) {
            this.progressProvider = optional;
            this.userChipViewModel = statusBarUserChipViewModel;
            this.resources = resources;
            this.centralSurfaces = centralSurfaces;
            this.statusBarWindowStateController = statusBarWindowStateController;
            this.shadeController = shadeController;
            this.shadeViewController = shadeViewController;
            this.shadeModeInteractor = shadeModeInteractor;
            this.panelExpansionInteractor = panelExpansionInteractor;
            this.statusBarLongPressGestureDetector = provider;
            this.windowRootView = provider2;
            this.shadeLogger = shadeLogger;
            this.viewUtil = viewUtil;
            this.statusBarConfigurationController = statusBarConfigurationController;
            this.statusOverlayHoverListenerFactory = statusOverlayHoverListenerFactory;
            this.darkIconDispatcher = darkIconDispatcher;
            this.notificationPanelViewController = notificationPanelViewController;
            this.statusBarContentInsetsProvider = statusBarContentInsetsProvider;
            this.lazyStatusBarShadeDisplayPolicy = lazy;
            this.shadeExpansionTargetDisplayInteractor = shadeExpansionTargetDisplayInteractor;
            this.lazyShadeDisplaysRepository = lazy2;
            this.statusBarWindowControllerStore = statusBarWindowControllerStore;
        }

        public final PhoneStatusBarViewController create(PhoneStatusBarView phoneStatusBarView) {
            return new PhoneStatusBarViewController(phoneStatusBarView, this.progressProvider.orElse(null), this.resources, this.centralSurfaces, this.statusBarWindowStateController, this.shadeController, this.shadeViewController, this.shadeModeInteractor, this.panelExpansionInteractor, this.statusBarLongPressGestureDetector, this.windowRootView, this.shadeLogger, this.userChipViewModel, this.viewUtil, this.statusBarConfigurationController, this.statusOverlayHoverListenerFactory, this.darkIconDispatcher, this.notificationPanelViewController, this.statusBarContentInsetsProvider, this.lazyStatusBarShadeDisplayPolicy, this.shadeExpansionTargetDisplayInteractor, this.lazyShadeDisplaysRepository, this.statusBarWindowControllerStore, 0);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class PhoneStatusBarViewTouchHandler implements Gefingerpoken {
        private final List<MotionEvent> cachedEvents;

        public PhoneStatusBarViewTouchHandler() {
            ViewConfiguration.get(((PhoneStatusBarView) PhoneStatusBarViewController.this.mView).getContext()).getScaledTouchSlop();
            this.cachedEvents = new ArrayList();
        }

        @Override // com.android.systemui.Gefingerpoken
        public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
            int action = motionEvent.getAction();
            PhoneStatusBarViewController phoneStatusBarViewController = PhoneStatusBarViewController.this;
            if (action == 0) {
                phoneStatusBarViewController.dispatchEventToShadeDisplayPolicy(motionEvent);
            }
            boolean zHandleExternalInterceptTouch = phoneStatusBarViewController.shadeViewController.handleExternalInterceptTouch(motionEvent);
            phoneStatusBarViewController.shadeLogger.logMotionEvent(motionEvent, "shadeViewController onInterceptTouchEvent: " + zHandleExternalInterceptTouch);
            return zHandleExternalInterceptTouch;
        }

        /* JADX WARN: Removed duplicated region for block: B:67:0x0187  */
        @Override // com.android.systemui.Gefingerpoken
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public boolean onTouchEvent(android.view.MotionEvent r7) {
            /*
                Method dump skipped, instructions count: 399
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.phone.PhoneStatusBarViewController.PhoneStatusBarViewTouchHandler.onTouchEvent(android.view.MotionEvent):boolean");
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.phone.PhoneStatusBarViewController$onViewAttached$1, reason: invalid class name */
    /* loaded from: classes7.dex */
    public final class AnonymousClass1 implements BooleanSupplier {
        public /* synthetic */ PhoneStatusBarViewController this$0;

        @Override // java.util.function.BooleanSupplier
        public final boolean getAsBoolean() {
            return ((ShadeDisplaysRepository) this.this$0.lazyShadeDisplaysRepository.get()).getCurrentPolicy() instanceof StatusBarTouchShadeDisplayPolicy;
        }
    }

    private PhoneStatusBarViewController(PhoneStatusBarView phoneStatusBarView, ScopedUnfoldTransitionProgressProvider scopedUnfoldTransitionProgressProvider, Resources resources, CentralSurfaces centralSurfaces, StatusBarWindowStateController statusBarWindowStateController, ShadeController shadeController, ShadeViewController shadeViewController, ShadeModeInteractor shadeModeInteractor, PanelExpansionInteractor panelExpansionInteractor, Provider provider, Provider provider2, ShadeLogger shadeLogger, StatusBarUserChipViewModel statusBarUserChipViewModel, ViewUtil viewUtil, ConfigurationController configurationController, StatusOverlayHoverListenerFactory statusOverlayHoverListenerFactory, DarkIconDispatcher darkIconDispatcher, NotificationPanelViewController notificationPanelViewController, StatusBarContentInsetsProvider statusBarContentInsetsProvider, Lazy lazy, ShadeExpansionTargetDisplayInteractor shadeExpansionTargetDisplayInteractor, Lazy lazy2, StatusBarWindowControllerStore statusBarWindowControllerStore) {
        super(phoneStatusBarView);
        this.progressProvider = scopedUnfoldTransitionProgressProvider;
        this.resources = resources;
        this.centralSurfaces = centralSurfaces;
        this.statusBarWindowStateController = statusBarWindowStateController;
        this.shadeController = shadeController;
        this.shadeViewController = shadeViewController;
        this.shadeModeInteractor = shadeModeInteractor;
        this.panelExpansionInteractor = panelExpansionInteractor;
        this.statusBarLongPressGestureDetector = provider;
        this.windowRootView = provider2;
        this.shadeLogger = shadeLogger;
        this.userChipViewModel = statusBarUserChipViewModel;
        this.viewUtil = viewUtil;
        this.configurationController = configurationController;
        this.statusOverlayHoverListenerFactory = statusOverlayHoverListenerFactory;
        this.darkIconDispatcher = darkIconDispatcher;
        this.notificationPanelViewController = notificationPanelViewController;
        this.statusBarContentInsetsProvider = statusBarContentInsetsProvider;
        this.lazyStatusBarShadeDisplayPolicy = lazy;
        this.shadeExpansionTargetDisplayInteractor = shadeExpansionTargetDisplayInteractor;
        this.lazyShadeDisplaysRepository = lazy2;
        this.statusBarWindowControllerStore = statusBarWindowControllerStore;
        this.shadeInvocationSplitRatio = resources.getFloat(R.dimen.config_invocationGestureSplitRatio);
        PhoneStatusBarViewController$configurationListener$1 phoneStatusBarViewController$configurationListener$1 = new PhoneStatusBarViewController$configurationListener$1();
        VarHandle.storeStoreFence();
        this.configurationListener = phoneStatusBarViewController$configurationListener$1;
        phoneStatusBarView.setTouchEventHandler(new PhoneStatusBarViewTouchHandler());
        if (statusBarContentInsetsProvider != null) {
            PhoneStatusBarViewController$1$1 phoneStatusBarViewController$1$1 = new PhoneStatusBarViewController$1$1();
            phoneStatusBarViewController$1$1.$it = statusBarContentInsetsProvider;
            VarHandle.storeStoreFence();
            phoneStatusBarView.setHasCornerCutoutFetcher(phoneStatusBarViewController$1$1);
            phoneStatusBarView.setInsetsFetcher(new PhoneStatusBarViewController$1$2());
        }
    }

    public final void dispatchEventToShadeDisplayPolicy(MotionEvent motionEvent) {
        this.shadeExpansionTargetDisplayInteractor.setExpansionIntentFromStatusBarEvent(motionEvent.getX(), this.shadeInvocationSplitRatio, motionEvent.getDisplayId(), ((PhoneStatusBarView) this.mView).getWidth(), this.resources.getConfiguration().getLayoutDirection() == 1);
    }

    public final Lazy getTouchHandlerExLazy() {
        return this.touchHandlerExLazy;
    }

    public final boolean handleMouseClick(MotionEvent motionEvent, View view) {
        OplusSeparateNotificationAndQSEx separateNotificationAndQS;
        if (motionEvent.getSource() != 8194 || motionEvent.getAction() != 1 || !isClickOnView(motionEvent.getRawX(), motionEvent.getRawY(), view)) {
            return false;
        }
        view.performClick();
        dispatchEventToShadeDisplayPolicy(motionEvent);
        Log.d("PhoneStatusBarViewController", "onTouch: clicked on status bar icons to expand shade.");
        OplusSeparateNotificationAndQSEx separateNotificationAndQS2 = this.centralSurfaces.getSeparateNotificationAndQS();
        if (separateNotificationAndQS2 == null || !separateNotificationAndQS2.enableSeparateNotificationAndQS() || (separateNotificationAndQS = this.centralSurfaces.getSeparateNotificationAndQS()) == null || !separateNotificationAndQS.isInputOnQsArea(motionEvent.getRawX())) {
            ((BaseShadeControllerImpl) this.shadeController).animateExpandShade();
            return true;
        }
        OplusSeparateNotificationAndQSEx separateNotificationAndQS3 = this.centralSurfaces.getSeparateNotificationAndQS();
        if (separateNotificationAndQS3 != null) {
            separateNotificationAndQS3.expandQSPanel();
        }
        OplusSeparateNotificationAndQSEx separateNotificationAndQS4 = this.centralSurfaces.getSeparateNotificationAndQS();
        return separateNotificationAndQS4 != null && separateNotificationAndQS4.isFullyCollapsed();
    }

    public final boolean isClickOnView(float f, float f2, View view) {
        Rect rect = new Rect();
        ViewUtilKt.viewBoundsOnScreen(view, rect);
        return rect.contains((int) f, (int) f2);
    }

    @Override // com.android.systemui.util.ViewController
    public final void onInit() {
    }

    public final void onTouch(MotionEvent motionEvent) {
        if (this.statusBarWindowStateController.windowState == 0) {
            boolean z = motionEvent.getAction() == 1 || motionEvent.getAction() == 3;
            ((CentralSurfacesImpl) this.centralSurfaces).setInteracting(1, !z || this.shadeController.isExpandedVisible());
        }
    }

    @Override // com.android.systemui.util.ViewController
    public final void onViewAttached() {
        Clock clock = (Clock) ((PhoneStatusBarView) this.mView).requireViewById(R.id.clock);
        this.clock = clock;
        DarkIconDispatcher darkIconDispatcher = this.darkIconDispatcher;
        if (clock == null) {
            clock = null;
        }
        darkIconDispatcher.addDarkReceiver(clock);
        if (((PhoneStatusBarView) this.mView).getContext().getDisplayId() != 0) {
            PhoneStatusBarView phoneStatusBarView = (PhoneStatusBarView) this.mView;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1();
            anonymousClass1.this$0 = this;
            VarHandle.storeStoreFence();
            phoneStatusBarView.setIsStatusBarInteractiveSupplier(anonymousClass1);
        }
        this.endSideContainer = ((PhoneStatusBarView) this.mView).requireViewById(R.id.system_icons);
        this.startSideContainer = ((PhoneStatusBarView) this.mView).requireViewById(R.id.status_bar_start_side_content);
        ((PhoneStatusBarView) this.mView).setLongPressGestureDetector((StatusBarLongPressGestureDetector) this.statusBarLongPressGestureDetector.get());
        ScopedUnfoldTransitionProgressProvider scopedUnfoldTransitionProgressProvider = this.progressProvider;
        if (scopedUnfoldTransitionProgressProvider != null) {
            scopedUnfoldTransitionProgressProvider.setReadyToHandleTransition(true);
        }
        this.configurationController.addCallback(this.configurationListener);
    }

    @Override // com.android.systemui.util.ViewController
    public void onViewDetached() {
        DarkIconDispatcher darkIconDispatcher = this.darkIconDispatcher;
        Clock clock = this.clock;
        if (clock == null) {
            clock = null;
        }
        darkIconDispatcher.removeDarkReceiver(clock);
        View view = this.startSideContainer;
        if (view == null) {
            view = null;
        }
        view.setOnHoverListener(null);
        View view2 = this.endSideContainer;
        if (view2 == null) {
            view2 = null;
        }
        view2.setOnHoverListener(null);
        ScopedUnfoldTransitionProgressProvider scopedUnfoldTransitionProgressProvider = this.progressProvider;
        if (scopedUnfoldTransitionProgressProvider != null) {
            scopedUnfoldTransitionProgressProvider.setReadyToHandleTransition(false);
        }
        this.configurationController.removeCallback(this.configurationListener);
    }

    public final boolean sendTouchToView(MotionEvent motionEvent) {
        return ((PhoneStatusBarView) this.mView).dispatchTouchEvent(motionEvent);
    }

    public final void setImportantForAccessibility(int i) {
        ((PhoneStatusBarView) this.mView).setImportantForAccessibility(i);
    }

    public final void setTouchHandlerExLazy(Lazy lazy) {
        this.touchHandlerExLazy = lazy;
    }

    public final boolean touchIsWithinView(float f, float f2) {
        return this.viewUtil.touchIsWithinView(this.mView, f, f2);
    }

    public /* synthetic */ PhoneStatusBarViewController(PhoneStatusBarView phoneStatusBarView, ScopedUnfoldTransitionProgressProvider scopedUnfoldTransitionProgressProvider, Resources resources, CentralSurfaces centralSurfaces, StatusBarWindowStateController statusBarWindowStateController, ShadeController shadeController, ShadeViewController shadeViewController, ShadeModeInteractor shadeModeInteractor, PanelExpansionInteractor panelExpansionInteractor, Provider provider, Provider provider2, ShadeLogger shadeLogger, StatusBarUserChipViewModel statusBarUserChipViewModel, ViewUtil viewUtil, ConfigurationController configurationController, StatusOverlayHoverListenerFactory statusOverlayHoverListenerFactory, DarkIconDispatcher darkIconDispatcher, NotificationPanelViewController notificationPanelViewController, StatusBarContentInsetsProvider statusBarContentInsetsProvider, Lazy lazy, ShadeExpansionTargetDisplayInteractor shadeExpansionTargetDisplayInteractor, Lazy lazy2, StatusBarWindowControllerStore statusBarWindowControllerStore, int i) {
        this(phoneStatusBarView, scopedUnfoldTransitionProgressProvider, resources, centralSurfaces, statusBarWindowStateController, shadeController, shadeViewController, shadeModeInteractor, panelExpansionInteractor, provider, provider2, shadeLogger, statusBarUserChipViewModel, viewUtil, configurationController, statusOverlayHoverListenerFactory, darkIconDispatcher, notificationPanelViewController, statusBarContentInsetsProvider, lazy, shadeExpansionTargetDisplayInteractor, lazy2, statusBarWindowControllerStore);
    }
}

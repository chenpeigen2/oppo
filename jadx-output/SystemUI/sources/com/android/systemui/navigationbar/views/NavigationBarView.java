package com.android.systemui.navigationbar.views;

import android.animation.LayoutTransition;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.animation.TimeInterpolator;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.Region;
import android.graphics.drawable.AnimatedVectorDrawable;
import android.os.Bundle;
import android.os.RemoteException;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.ContextThemeWrapper;
import android.view.Display;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.view.WindowManager;
import android.view.WindowManagerGlobal;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import androidx.activity.result.ActivityResultRegistry$$ExternalSyntheticOutline0;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import com.android.app.animation.Interpolators;
import com.android.internal.annotations.VisibleForTesting;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.settingslib.Utils;
import com.android.systemui.DependencyEx;
import com.android.systemui.ExpandHelper$$ExternalSyntheticOutline0;
import com.android.systemui.Gefingerpoken;
import com.android.systemui.LauncherProxyService;
import com.android.systemui.R;
import com.android.systemui.accessibility.SystemActions$$ExternalSyntheticLambda1;
import com.android.systemui.clipboardoverlay.ClipboardOverlayView$$ExternalSyntheticOutline0;
import com.android.systemui.model.SysUiState;
import com.android.systemui.navigationbar.NavigationBarDependencyEx;
import com.android.systemui.navigationbar.ScreenPinningNotify;
import com.android.systemui.navigationbar.UtilsStaticToolsEx;
import com.android.systemui.navigationbar.gestural.EdgeBackGestureHandler;
import com.android.systemui.navigationbar.gestural.EdgeBackGestureHandler$$ExternalSyntheticLambda2;
import com.android.systemui.navigationbar.views.buttons.ButtonDispatcher;
import com.android.systemui.navigationbar.views.buttons.ContextualButton;
import com.android.systemui.navigationbar.views.buttons.ContextualButtonGroup;
import com.android.systemui.navigationbar.views.buttons.DeadZone;
import com.android.systemui.navigationbar.views.buttons.KeyButtonDrawable;
import com.android.systemui.navigationbar.views.buttons.NearestTouchFrame;
import com.android.systemui.plugins.BcSmartspaceDataPlugin;
import com.android.systemui.recents.Recents;
import com.android.systemui.recordissue.IssueRecordingState;
import com.android.systemui.rotation.RotationPolicyWrapper;
import com.android.systemui.settings.DisplayTracker;
import com.android.systemui.shade.domain.interactor.PanelExpansionInteractor;
import com.android.systemui.shared.recents.ILauncherProxy;
import com.android.systemui.shared.rotation.FloatingRotationButton;
import com.android.systemui.shared.rotation.FloatingRotationButtonView;
import com.android.systemui.shared.rotation.RotationButton;
import com.android.systemui.shared.rotation.RotationButtonController;
import com.android.systemui.shared.rotation.RotationButtonController$$ExternalSyntheticLambda0;
import com.android.systemui.shared.rotation.RotationButtonController$$ExternalSyntheticLambda1;
import com.android.systemui.shared.rotation.RotationButtonController$$ExternalSyntheticLambda2;
import com.android.systemui.shared.statusbar.phone.BarTransitions;
import com.android.systemui.shared.system.QuickStepContract;
import com.android.systemui.shared.system.TaskStackChangeListeners;
import com.android.systemui.statusbar.phone.AutoHideController;
import com.android.systemui.statusbar.phone.CentralSurfaces;
import com.android.systemui.statusbar.phone.LightBarTransitionsController;
import com.android.systemui.utils.windowmanager.WindowManagerUtils;
import com.oplusos.systemui.common.feature.CustomizeFeatureOption;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.navigationbar.OplusBaseNavigationBarView;
import com.oplusos.systemui.util.OpUtils;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.Executor;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public class NavigationBarView extends OplusBaseNavigationBarView {
    public static final /* synthetic */ int $r8$clinit = 0;
    public boolean isKeyguardShowing;
    public AutoHideController mAutoHideController;
    public KeyButtonDrawable mBackIcon;
    public NavigationBarTransitions mBarTransitions;
    public Executor mBgExecutor;
    public final SparseArray mButtonDispatchers;
    public final Configuration mConfiguration;
    public final ContextualButtonGroup mContextualButtonGroup;
    public int mCurrentRotation;
    public View mCurrentView;
    public final int mDarkIconColor;
    public final DeadZone mDeadZone;
    public int mDisabledFlags;
    public DisplayTracker mDisplayTracker;
    public KeyButtonDrawable mDockedIcon;
    public EdgeBackGestureHandler mEdgeBackGestureHandler;
    public boolean mFirstDisabled;
    public final FloatingRotationButton mFloatingRotationButton;
    public KeyButtonDrawable mHomeDefaultIcon;
    public View mHorizontal;
    public boolean mImeDrawsImeNavBar;
    public boolean mInCarMode;
    public boolean mIsDisableSwitchView;
    public boolean mIsVertical;
    public boolean mLauncherProxyEnabled;
    public boolean mLayoutTransitionsEnabled;
    public final Context mLightContext;
    public final int mLightIconColor;
    public int mNavBarMode;
    public int mNavbarFlags;
    public NavigationBarInflaterView mNavigationInflaterView;
    public OnVerticalChangedListener mOnVerticalChangedListener;
    public boolean mOpenWizard;
    public PanelExpansionInteractor mPanelExpansionInteractor;
    public final NavigationBarView$$ExternalSyntheticLambda2 mPipListener;
    public final AnonymousClass1 mQuickStepAccessibilityDelegate;
    public KeyButtonDrawable mRecentIcon;
    public Optional mRecentsOptional;
    public RotationButtonController mRotationButtonController;
    public final AnonymousClass2 mRotationButtonListener;
    public boolean mScreenOn;
    public boolean mScreenPinningActive;
    public final ScreenPinningNotify mScreenPinningNotify;
    public boolean mShowSwipeUpUi;
    public final Configuration mTmpLastConfiguration;
    public Gefingerpoken mTouchHandler;
    public final NavTransitionListener mTransitionListener;
    public UpdateActiveTouchRegionsCallback mUpdateActiveTouchRegionsCallback;
    public View mVertical;
    public boolean mWakeAndUnlocking;
    public ObjectAnimator navBarAnimator;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.navigationbar.views.NavigationBarView$2, reason: invalid class name */
    /* loaded from: classes3.dex */
    public final class AnonymousClass2 implements RotationButton.RotationButtonUpdatesCallback {
        public /* synthetic */ NavigationBarView this$0;
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.navigationbar.views.NavigationBarView$3, reason: invalid class name */
    public final class AnonymousClass3 extends ContextualButton {
        @Override // com.android.systemui.navigationbar.views.buttons.ContextualButton
        public final KeyButtonDrawable getNewDrawable(int i, int i2) {
            KeyButtonDrawable newDrawable = super.getNewDrawable(i, i2);
            newDrawable.setAlpha(137);
            return newDrawable;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public final class NavTransitionListener implements LayoutTransition.TransitionListener {
        public boolean mBackTransitioning;
        public long mDuration;
        public boolean mHomeAppearing;
        public TimeInterpolator mInterpolator;
        public long mStartDelay;
        public /* synthetic */ NavigationBarView this$0;

        @Override // android.animation.LayoutTransition.TransitionListener
        public final void endTransition(LayoutTransition layoutTransition, ViewGroup viewGroup, View view, int i) {
            if (view.getId() == R.id.back) {
                this.mBackTransitioning = false;
            } else if (view.getId() == R.id.home && i == 2) {
                this.mHomeAppearing = false;
            }
        }

        @Override // android.animation.LayoutTransition.TransitionListener
        public final void startTransition(LayoutTransition layoutTransition, ViewGroup viewGroup, View view, int i) {
            if (view.getId() == R.id.back) {
                this.mBackTransitioning = true;
                return;
            }
            if (view.getId() == R.id.home && i == 2) {
                this.mHomeAppearing = true;
                this.mStartDelay = layoutTransition.getStartDelay(i);
                this.mDuration = layoutTransition.getDuration(i);
                this.mInterpolator = layoutTransition.getInterpolator(i);
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public interface OnVerticalChangedListener {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public interface UpdateActiveTouchRegionsCallback {
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [com.android.systemui.navigationbar.views.NavigationBarView$1] */
    public NavigationBarView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mCurrentView = null;
        this.mCurrentRotation = -1;
        this.mDisabledFlags = 0;
        NavTransitionListener navTransitionListener = new NavTransitionListener();
        navTransitionListener.this$0 = this;
        VarHandle.storeStoreFence();
        this.mTransitionListener = navTransitionListener;
        this.mLayoutTransitionsEnabled = true;
        this.mInCarMode = false;
        this.mScreenOn = true;
        this.isKeyguardShowing = false;
        SparseArray sparseArray = new SparseArray();
        this.mButtonDispatchers = sparseArray;
        this.mRecentsOptional = Optional.empty();
        this.mOpenWizard = false;
        this.mIsDisableSwitchView = false;
        this.mFirstDisabled = true;
        this.mScreenPinningActive = false;
        this.mQuickStepAccessibilityDelegate = new View.AccessibilityDelegate() { // from class: com.android.systemui.navigationbar.views.NavigationBarView.1
            public AccessibilityNodeInfo.AccessibilityAction mToggleOverviewAction;

            @Override // android.view.View.AccessibilityDelegate
            public final void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfo accessibilityNodeInfo) {
                super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
                if (this.mToggleOverviewAction == null) {
                    this.mToggleOverviewAction = new AccessibilityNodeInfo.AccessibilityAction(R.id.action_toggle_overview, NavigationBarView.this.getContext().getString(R.string.quick_step_accessibility_toggle_overview));
                }
                accessibilityNodeInfo.addAction(this.mToggleOverviewAction);
            }

            @Override // android.view.View.AccessibilityDelegate
            public final boolean performAccessibilityAction(View view, int i, Bundle bundle) {
                if (i != R.id.action_toggle_overview) {
                    return super.performAccessibilityAction(view, i, bundle);
                }
                NavigationBarView.this.mRecentsOptional.ifPresent(new SystemActions$$ExternalSyntheticLambda1());
                return true;
            }
        };
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.this$0 = this;
        VarHandle.storeStoreFence();
        this.mRotationButtonListener = anonymousClass2;
        NavigationBarView$$ExternalSyntheticLambda2 navigationBarView$$ExternalSyntheticLambda2 = new NavigationBarView$$ExternalSyntheticLambda2();
        navigationBarView$$ExternalSyntheticLambda2.f$0 = this;
        VarHandle.storeStoreFence();
        this.mPipListener = navigationBarView$$ExternalSyntheticLambda2;
        ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(context, Utils.getThemeAttr(R.attr.darkIconTheme, context));
        ContextThemeWrapper contextThemeWrapper2 = new ContextThemeWrapper(context, Utils.getThemeAttr(R.attr.lightIconTheme, context));
        this.mLightContext = contextThemeWrapper2;
        this.mLightIconColor = Utils.getColorAttrDefaultColor(R.attr.singleToneColor, 0, contextThemeWrapper2);
        this.mDarkIconColor = Utils.getColorAttrDefaultColor(R.attr.singleToneColor, 0, contextThemeWrapper);
        this.mIsVertical = false;
        ContextualButtonGroup contextualButtonGroup = new ContextualButtonGroup();
        this.mContextualButtonGroup = contextualButtonGroup;
        AnonymousClass3 anonymousClass3 = new AnonymousClass3(R.id.ime_switcher, android.R.drawable.ic_media_route_connected_dark_00_mtrl, contextThemeWrapper2);
        ContextualButton contextualButton = new ContextualButton(R.id.accessibility_button, R.drawable.ic_sysbar_accessibility_button, contextThemeWrapper2);
        anonymousClass3.setVisibility(4);
        List list = contextualButtonGroup.mButtonData;
        ContextualButtonGroup.ButtonData buttonData = new ContextualButtonGroup.ButtonData();
        buttonData.button = anonymousClass3;
        buttonData.markedVisible = false;
        list.add(buttonData);
        contextualButton.setVisibility(4);
        List list2 = contextualButtonGroup.mButtonData;
        ContextualButtonGroup.ButtonData buttonData2 = new ContextualButtonGroup.ButtonData();
        buttonData2.button = contextualButton;
        buttonData2.markedVisible = false;
        list2.add(buttonData2);
        Context context2 = ((FrameLayout) this).mContext;
        FloatingRotationButton floatingRotationButton = new FloatingRotationButton();
        floatingRotationButton.mIsTaskbarVisible = false;
        floatingRotationButton.mIsTaskbarStashed = false;
        floatingRotationButton.mContext = context2;
        floatingRotationButton.mWindowManager = WindowManagerUtils.getWindowManager(context2);
        ViewGroup viewGroup = (ViewGroup) LayoutInflater.from(context2).inflate(R.layout.rotate_suggestion, (ViewGroup) null);
        floatingRotationButton.mKeyButtonContainer = viewGroup;
        FloatingRotationButtonView floatingRotationButtonView = (FloatingRotationButtonView) viewGroup.findViewById(R.id.rotate_suggestion);
        floatingRotationButton.mKeyButtonView = floatingRotationButtonView;
        floatingRotationButtonView.setVisibility(0);
        floatingRotationButtonView.setContentDescription(context2.getString(R.string.accessibility_rotate_button));
        floatingRotationButtonView.setRipple(R.dimen.key_button_ripple_max_width);
        floatingRotationButtonView.setForeground(context2.getDrawable(R.drawable.rotate_suggestion_stroke));
        floatingRotationButton.updateDimensionResources();
        VarHandle.storeStoreFence();
        this.mFloatingRotationButton = floatingRotationButton;
        Configuration configuration = new Configuration();
        this.mConfiguration = configuration;
        this.mTmpLastConfiguration = new Configuration();
        configuration.updateFrom(context.getResources().getConfiguration());
        this.mScreenPinningNotify = new ScreenPinningNotify(((FrameLayout) this).mContext);
        sparseArray.put(R.id.back, new ButtonDispatcher(R.id.back));
        sparseArray.put(R.id.home, new ButtonDispatcher(R.id.home));
        sparseArray.put(R.id.home_handle, new ButtonDispatcher(R.id.home_handle));
        sparseArray.put(R.id.recent_apps, new ButtonDispatcher(R.id.recent_apps));
        sparseArray.put(R.id.ime_switcher, anonymousClass3);
        sparseArray.put(R.id.accessibility_button, contextualButton);
        sparseArray.put(R.id.menu_container, contextualButtonGroup);
        this.mDeadZone = new DeadZone(this);
    }

    public static void dumpButton(PrintWriter printWriter, String str, ButtonDispatcher buttonDispatcher) {
        printWriter.print("      " + str + IssueRecordingState.TAG_TITLE_DELIMITER);
        if (buttonDispatcher == null) {
            printWriter.print("null");
        } else {
            printWriter.print(visibilityToString(buttonDispatcher.getVisibility()) + " alpha=" + buttonDispatcher.getAlpha());
            if (LogUtil.getNormalDebug()) {
                StringBuilder sbM = ActivityResultRegistry$$ExternalSyntheticOutline0.m("dumpButton ", str, ", isVisibility:");
                sbM.append(visibilityToString(buttonDispatcher.getVisibility()));
                sbM.append(" ,alpha: ");
                sbM.append(buttonDispatcher.getAlpha());
                LogUtil.d(LogUtil.TAG_NAVBAR, "NavBarView", sbM.toString());
            }
        }
        printWriter.println();
    }

    private Display getContextDisplay() {
        return getContext().getDisplay();
    }

    private KeyButtonDrawable getRecentIcon() {
        return getDrawable(OpUtils.sIsClosedSuperFirewall ? R.drawable.ic_aosp_sysbar_recent : R.drawable.ic_sysbar_recent);
    }

    private void setUseFadingAnimations(boolean z) {
        WindowManager.LayoutParams layoutParams = (WindowManager.LayoutParams) ((ViewGroup) getParent()).getLayoutParams();
        if (layoutParams != null) {
            boolean z2 = layoutParams.windowAnimations != 0;
            if (!z2 && z) {
                layoutParams.windowAnimations = R.style.Animation_NavigationBarFadeIn;
            } else if (!z2 || z) {
                return;
            } else {
                layoutParams.windowAnimations = 0;
            }
            WindowManagerUtils.getWindowManager(getContext()).updateViewLayout((View) getParent(), layoutParams);
        }
    }

    public static String visibilityToString(int i) {
        return i != 4 ? i != 8 ? "VISIBLE" : "GONE" : "INVISIBLE";
    }

    public void dump(PrintWriter printWriter) throws Resources.NotFoundException {
        String resourceName;
        Rect rect = new Rect();
        Point point = new Point();
        getContextDisplay().getRealSize(point);
        printWriter.println("NavigationBarView:");
        printWriter.println(String.format("      this: " + CentralSurfaces.viewInfo(this) + " " + visibilityToString(getVisibility()), new Object[0]));
        getWindowVisibleDisplayFrame(rect);
        boolean z = rect.right > point.x || rect.bottom > point.y;
        StringBuilder sb = new StringBuilder("      window: ");
        sb.append(rect.toShortString());
        sb.append(" ");
        sb.append(visibilityToString(getWindowVisibility()));
        sb.append(z ? " OFFSCREEN!" : "");
        printWriter.println(sb.toString());
        int id = getCurrentView().getId();
        if (id != 0) {
            try {
                resourceName = getContext().getResources().getResourceName(id);
            } catch (Resources.NotFoundException unused) {
                resourceName = "(unknown)";
            }
        } else {
            resourceName = "(null)";
        }
        printWriter.println(String.format("      mCurrentView: id=%s (%dx%d) %s %f", resourceName, Integer.valueOf(getCurrentView().getWidth()), Integer.valueOf(getCurrentView().getHeight()), visibilityToString(getCurrentView().getVisibility()), Float.valueOf(getCurrentView().getAlpha())));
        printWriter.println(String.format("      disabled=0x%08x vertical=%s darkIntensity=%.2f", Integer.valueOf(this.mDisabledFlags), this.mIsVertical ? "true" : "false", Float.valueOf(getLightTransitionsController().getCurrentDarkIntensity())));
        printWriter.println("    mScreenOn: " + this.mScreenOn);
        dumpButton(printWriter, "back", getBackButton());
        dumpButton(printWriter, BcSmartspaceDataPlugin.UI_SURFACE_HOME_SCREEN, getHomeButton());
        dumpButton(printWriter, "handle", getHomeHandle());
        dumpButton(printWriter, "rcnt", getRecentsButton());
        dumpButton(printWriter, "a11y", getAccessibilityButton());
        dumpButton(printWriter, "ime", getImeSwitchButton());
        NavigationBarInflaterView navigationBarInflaterView = this.mNavigationInflaterView;
        if (navigationBarInflaterView != null) {
            StringBuilder sbM = OplusLockIconView$$ExternalSyntheticOutline0.m("NavigationBarInflaterView", "  mCurrentLayout: ", printWriter);
            sbM.append(navigationBarInflaterView.mCurrentLayout);
            printWriter.println(sbM.toString());
        }
        NavigationBarTransitions navigationBarTransitions = this.mBarTransitions;
        navigationBarTransitions.getClass();
        printWriter.println("NavigationBarTransitions:");
        printWriter.println("  mMode: " + navigationBarTransitions.getMode());
        StringBuilder sbM2 = OplusLockIconView$$ExternalSyntheticOutline0.m(OplusLockIconView$$ExternalSyntheticOutline0.m(OplusLockIconView$$ExternalSyntheticOutline0.m(OplusLockIconView$$ExternalSyntheticOutline0.m(OplusLockIconView$$ExternalSyntheticOutline0.m(new StringBuilder("  mAlwaysOpaque: "), navigationBarTransitions.mAlwaysOpaque, printWriter, "  mAllowAutoDimWallpaperNotVisible: "), navigationBarTransitions.mAllowAutoDimWallpaperNotVisible, printWriter, "  mWallpaperVisible: "), navigationBarTransitions.mWallpaperVisible, printWriter, "  mLightsOut: "), navigationBarTransitions.mLightsOut, printWriter, "  mAutoDim: "), navigationBarTransitions.mAutoDim, printWriter, "  bg overrideAlpha: ");
        BarTransitions.BarBackgroundDrawable barBackgroundDrawable = navigationBarTransitions.mBarBackground;
        sbM2.append(barBackgroundDrawable.getOverrideAlpha());
        printWriter.println(sbM2.toString());
        printWriter.println("  bg color: " + barBackgroundDrawable.getColor());
        printWriter.println("  bg frame: " + barBackgroundDrawable.getFrame());
        ContextualButtonGroup contextualButtonGroup = this.mContextualButtonGroup;
        View currentView = contextualButtonGroup.getCurrentView();
        StringBuilder sbM3 = OplusLockIconView$$ExternalSyntheticOutline0.m("ContextualButtonGroup", "  getVisibleContextButton(): ", printWriter);
        sbM3.append(contextualButtonGroup.getVisibleContextButton());
        printWriter.println(sbM3.toString());
        StringBuilder sbM4 = OplusLockIconView$$ExternalSyntheticOutline0.m(new StringBuilder("  isVisible(): "), contextualButtonGroup.getVisibility() == 0, printWriter, "  attached(): ");
        sbM4.append(currentView != null && currentView.isAttachedToWindow());
        printWriter.println(sbM4.toString());
        printWriter.println("  mButtonData [ ");
        for (int size = ((ArrayList) contextualButtonGroup.mButtonData).size() - 1; size >= 0; size--) {
            ContextualButtonGroup.ButtonData buttonData = (ContextualButtonGroup.ButtonData) ((ArrayList) contextualButtonGroup.mButtonData).get(size);
            ContextualButton contextualButton = buttonData.button;
            View currentView2 = contextualButton.getCurrentView();
            StringBuilder sbM5 = ListPopupWindow$$ExternalSyntheticOutline0.m(size, "    ", ": markedVisible=");
            sbM5.append(buttonData.markedVisible);
            sbM5.append(" visible=");
            sbM5.append(contextualButton.getVisibility());
            sbM5.append(" attached=");
            sbM5.append(currentView2 != null && currentView2.isAttachedToWindow());
            sbM5.append(" alpha=");
            sbM5.append(contextualButton.getAlpha());
            printWriter.println(sbM5.toString());
        }
        printWriter.println("  ]");
        this.mEdgeBackGestureHandler.dump(printWriter);
        if (LogUtil.getNormalDebug()) {
            LogUtil.d(LogUtil.TAG_NAVBAR, "NavBarView", "NavigationBarView: this:" + String.format(CentralSurfaces.viewInfo(this) + " " + visibilityToString(getVisibility()), new Object[0]) + ", window:" + visibilityToString(getWindowVisibility()) + " ,mCurrentView: " + visibilityToString(getCurrentView().getVisibility()) + " ,currentView.alpha: " + getCurrentView().getAlpha() + " ,mDisabledFlags: " + Integer.toHexString(this.mDisabledFlags) + " ,darkintensity:" + getLightTransitionsController().getCurrentDarkIntensity());
        }
    }

    public ButtonDispatcher getAccessibilityButton() {
        return (ButtonDispatcher) this.mButtonDispatchers.get(R.id.accessibility_button);
    }

    public ButtonDispatcher getBackButton() {
        return (ButtonDispatcher) this.mButtonDispatchers.get(R.id.back);
    }

    public KeyButtonDrawable getBackDrawable() {
        KeyButtonDrawable drawable = getDrawable(OpUtils.sIsClosedSuperFirewall ? R.drawable.ic_aosp_sysbar_back : R.drawable.ic_sysbar_back);
        orientBackButton(drawable);
        return drawable;
    }

    public NavigationBarTransitions getBarTransitions() {
        return this.mBarTransitions;
    }

    public SparseArray<ButtonDispatcher> getButtonDispatchers() {
        return this.mButtonDispatchers;
    }

    public Map<View, Rect> getButtonTouchRegionCache() {
        boolean z = this.mIsVertical;
        NavigationBarInflaterView navigationBarInflaterView = this.mNavigationInflaterView;
        return ((NearestTouchFrame) (z ? navigationBarInflaterView.mVertical : navigationBarInflaterView.mHorizontal).findViewById(R.id.nav_buttons)).getFullTouchableChildRegions();
    }

    public View getCurrentView() {
        return this.mCurrentView;
    }

    public final KeyButtonDrawable getDrawable(int i) {
        return KeyButtonDrawable.create(this.mLightContext, this.mLightIconColor, this.mDarkIconColor, i, true);
    }

    public FloatingRotationButton getFloatingRotationButton() {
        return this.mFloatingRotationButton;
    }

    public ButtonDispatcher getHomeButton() {
        return (ButtonDispatcher) this.mButtonDispatchers.get(R.id.home);
    }

    public KeyButtonDrawable getHomeDrawable() {
        KeyButtonDrawable drawable;
        if (this.mShowSwipeUpUi) {
            drawable = getDrawable(R.drawable.ic_sysbar_home_quick_step);
        } else {
            drawable = getDrawable(OpUtils.sIsClosedSuperFirewall ? R.drawable.ic_aosp_sysbar_home : R.drawable.ic_sysbar_home);
        }
        drawable.setRotation(this.mIsVertical ? 90.0f : 0.0f);
        return drawable;
    }

    public ButtonDispatcher getHomeHandle() {
        return (ButtonDispatcher) this.mButtonDispatchers.get(R.id.home_handle);
    }

    public ButtonDispatcher getImeSwitchButton() {
        return (ButtonDispatcher) this.mButtonDispatchers.get(R.id.ime_switcher);
    }

    public LightBarTransitionsController getLightTransitionsController() {
        return this.mBarTransitions.getLightTransitionsController();
    }

    public int getNavBarHeight() {
        return this.mIsVertical ? getResources().getDimensionPixelSize(android.R.dimen.notification_secondary_text_disabled_alpha) : getResources().getDimensionPixelSize(android.R.dimen.notification_right_icon_headerless_margin);
    }

    public ButtonDispatcher getRecentsButton() {
        return (ButtonDispatcher) this.mButtonDispatchers.get(R.id.recent_apps);
    }

    public RotationButtonController getRotationButtonController() {
        return this.mRotationButtonController;
    }

    public final boolean isOverviewEnabled$1() {
        return (this.mDisabledFlags & 16777216) == 0;
    }

    @VisibleForTesting
    public boolean isRecentsButtonDisabled() {
        return (isOverviewEnabled$1() && getContext().getDisplayId() == this.mDisplayTracker.getDefaultDisplayId()) ? false : true;
    }

    public final void notifyActiveTouchRegions() {
        UpdateActiveTouchRegionsCallback updateActiveTouchRegionsCallback = this.mUpdateActiveTouchRegionsCallback;
        if (updateActiveTouchRegionsCallback != null) {
            NavigationBar navigationBar = ((NavigationBar$$ExternalSyntheticLambda8) updateActiveTouchRegionsCallback).f$0;
            LauncherProxyService launcherProxyService = navigationBar.mLauncherProxyService;
            Region buttonLocations = navigationBar.getButtonLocations(true, true);
            launcherProxyService.mActiveNavBarRegion = buttonLocations;
            ILauncherProxy iLauncherProxy = launcherProxyService.mLauncherProxy;
            if (iLauncherProxy != null) {
                try {
                    iLauncherProxy.onActiveNavBarRegionChanges(buttonLocations);
                } catch (RemoteException e) {
                    Log.e("LauncherProxyService", "Failed to call onActiveNavBarRegionChanges()", e);
                }
            }
        }
    }

    public final void notifyVerticalChangedListener(boolean z) {
        OnVerticalChangedListener onVerticalChangedListener = this.mOnVerticalChangedListener;
        if (onVerticalChangedListener != null) {
            NavigationBar navigationBar = ((NavigationBar$$ExternalSyntheticLambda8) onVerticalChangedListener).f$0;
            if (((Optional) navigationBar.mCentralSurfacesOptionalLazy.get()).isPresent()) {
                navigationBar.mShadeViewController.setQsScrimEnabled(!z);
            }
        }
    }

    @Override // android.view.View
    public final WindowInsets onApplyWindowInsets(WindowInsets windowInsets) {
        int systemWindowInsetLeft = windowInsets.getSystemWindowInsetLeft();
        int systemWindowInsetRight = windowInsets.getSystemWindowInsetRight();
        if (LogUtil.getNormalDebug()) {
            ClipboardOverlayView$$ExternalSyntheticOutline0.m(this.mCurrentRotation, LogUtil.TAG_NAVBAR, "NavBarView", FloatList$$ExternalSyntheticOutline0.m("onApplyWindowInsets: leftInsets = ", systemWindowInsetLeft, systemWindowInsetRight, " rightInsets = ", " mCurrentRotation = "));
        }
        int i = this.mCurrentRotation;
        boolean z = true;
        if (i == 1 || i == 3) {
            systemWindowInsetLeft = 0;
            systemWindowInsetRight = 0;
        }
        setPadding(systemWindowInsetLeft, windowInsets.getSystemWindowInsetTop(), systemWindowInsetRight, windowInsets.getSystemWindowInsetBottom());
        EdgeBackGestureHandler edgeBackGestureHandler = this.mEdgeBackGestureHandler;
        edgeBackGestureHandler.mLeftInset = systemWindowInsetLeft;
        edgeBackGestureHandler.mRightInset = systemWindowInsetRight;
        if (QuickStepContract.isGesturalMode(this.mNavBarMode) && windowInsets.getSystemWindowInsetBottom() != 0) {
            z = false;
        }
        setClipChildren(z);
        setClipToPadding(z);
        return super.onApplyWindowInsets(windowInsets);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.mConfiguration.updateFrom(((FrameLayout) this).mContext.getResources().getConfiguration());
        requestApplyInsets();
        reorient();
        RotationButtonController rotationButtonController = this.mRotationButtonController;
        if (rotationButtonController != null && !rotationButtonController.mListenersRegistered && !rotationButtonController.getContext().getPackageManager().hasSystemFeature("android.hardware.type.pc")) {
            rotationButtonController.mListenersRegistered = true;
            Executor executor = rotationButtonController.mBgExecutor;
            RotationButtonController$$ExternalSyntheticLambda0 rotationButtonController$$ExternalSyntheticLambda0 = new RotationButtonController$$ExternalSyntheticLambda0(3);
            rotationButtonController$$ExternalSyntheticLambda0.f$0 = rotationButtonController;
            VarHandle.storeStoreFence();
            executor.execute(rotationButtonController$$ExternalSyntheticLambda0);
            TaskStackChangeListeners.getInstance().registerTaskStackListener(rotationButtonController.mTaskStackListener);
        }
        updateNavButtonIcons();
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.mTmpLastConfiguration.updateFrom(this.mConfiguration);
        int iUpdateFrom = this.mConfiguration.updateFrom(configuration);
        FloatingRotationButton floatingRotationButton = this.mFloatingRotationButton;
        floatingRotationButton.getClass();
        int i = iUpdateFrom & 4096;
        if (i != 0 || (iUpdateFrom & 1024) != 0) {
            floatingRotationButton.updateDimensionResources();
            if (floatingRotationButton.mIsShowing) {
                RotationButtonController rotationButtonController = floatingRotationButton.mRotationButtonController;
                if (rotationButtonController != null) {
                    floatingRotationButton.updateIcon(rotationButtonController.getLightIconColor(), floatingRotationButton.mRotationButtonController.getDarkIconColor());
                }
                floatingRotationButton.mWindowManager.updateViewLayout(floatingRotationButton.mKeyButtonContainer, floatingRotationButton.adjustViewPositionAndCreateLayoutParams());
                AnimatedVectorDrawable animatedVectorDrawable = floatingRotationButton.mAnimatedDrawable;
                if (animatedVectorDrawable != null) {
                    animatedVectorDrawable.reset();
                    floatingRotationButton.mAnimatedDrawable.start();
                }
            }
        }
        if ((iUpdateFrom & 4) != 0) {
            floatingRotationButton.mKeyButtonView.setContentDescription(floatingRotationButton.mContext.getString(R.string.accessibility_rotate_button));
        }
        Configuration configuration2 = this.mConfiguration;
        if (configuration2 != null) {
            boolean z = (configuration2.uiMode & 15) == 3;
            if (z != this.mInCarMode) {
                this.mInCarMode = z;
            }
        }
        updateIcons(this.mTmpLastConfiguration);
        updateRecentsIcon();
        updateCurrentRotation();
        this.mEdgeBackGestureHandler.onConfigurationChanged(configuration);
        EdgeBackGestureHandler edgeBackGestureHandler = this.mEdgeBackGestureHandler;
        if (edgeBackGestureHandler.mIsEnabled && (i != 0 || (iUpdateFrom & 256) != 0)) {
            EdgeBackGestureHandler$$ExternalSyntheticLambda2 edgeBackGestureHandler$$ExternalSyntheticLambda2 = new EdgeBackGestureHandler$$ExternalSyntheticLambda2(8);
            edgeBackGestureHandler$$ExternalSyntheticLambda2.f$0 = edgeBackGestureHandler;
            VarHandle.storeStoreFence();
            edgeBackGestureHandler.runOnGestureUiThread(edgeBackGestureHandler$$ExternalSyntheticLambda2);
        }
        Configuration configuration3 = this.mTmpLastConfiguration;
        if (configuration3.densityDpi == this.mConfiguration.densityDpi && configuration3.getLayoutDirection() == this.mConfiguration.getLayoutDirection()) {
            return;
        }
        updateNavButtonIcons();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        for (int i = 0; i < this.mButtonDispatchers.size(); i++) {
            ((ButtonDispatcher) this.mButtonDispatchers.valueAt(i)).getClass();
        }
        if (this.mRotationButtonController != null) {
            this.mFloatingRotationButton.hide();
            RotationButtonController rotationButtonController = this.mRotationButtonController;
            if (rotationButtonController.mListenersRegistered) {
                rotationButtonController.mListenersRegistered = false;
                Executor executor = rotationButtonController.mBgExecutor;
                RotationButtonController$$ExternalSyntheticLambda0 rotationButtonController$$ExternalSyntheticLambda0 = new RotationButtonController$$ExternalSyntheticLambda0(0);
                rotationButtonController$$ExternalSyntheticLambda0.f$0 = rotationButtonController;
                VarHandle.storeStoreFence();
                executor.execute(rotationButtonController$$ExternalSyntheticLambda0);
                TaskStackChangeListeners.getInstance().unregisterTaskStackListener(rotationButtonController.mTaskStackListener);
            }
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        DeadZone deadZone = this.mDeadZone;
        if (deadZone.mUseDeadZone && deadZone.mShouldFlash && deadZone.mFlashFrac > 0.0f) {
            int size = (int) deadZone.getSize(SystemClock.uptimeMillis());
            if (!deadZone.mVertical) {
                canvas.clipRect(0, 0, canvas.getWidth(), size);
            } else if (deadZone.mDisplayRotation == 3) {
                canvas.clipRect(canvas.getWidth() - size, 0, canvas.getWidth(), canvas.getHeight());
            } else {
                canvas.clipRect(0, 0, size, canvas.getHeight());
            }
            canvas.drawARGB((int) (deadZone.mFlashFrac * 255.0f), 221, 238, 170);
        }
        super.onDraw(canvas);
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        NavigationBarInflaterView navigationBarInflaterView = (NavigationBarInflaterView) findViewById(R.id.navigation_inflater);
        this.mNavigationInflaterView = navigationBarInflaterView;
        navigationBarInflaterView.setButtonDispatchers(this.mButtonDispatchers);
        this.mHorizontal = findViewById(R.id.horizontal);
        this.mVertical = findViewById(R.id.vertical);
        updateCurrentView();
        updateIcons(Configuration.EMPTY);
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        this.mTouchHandler.onInterceptTouchEvent(motionEvent);
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        notifyActiveTouchRegions();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        boolean z = size > 0 && size2 > size && !QuickStepContract.isGesturalMode(this.mNavBarMode);
        if (z != this.mIsVertical) {
            this.mIsVertical = z;
            reorient();
            notifyVerticalChangedListener(z);
        }
        if (QuickStepContract.isGesturalMode(this.mNavBarMode)) {
            this.mBarTransitions.setBackgroundFrame(new Rect(0, getResources().getDimensionPixelSize(android.R.dimen.notification_phishing_alert_size) - (this.mIsVertical ? getResources().getDimensionPixelSize(android.R.dimen.notification_secondary_text_disabled_alpha) : getResources().getDimensionPixelSize(android.R.dimen.notification_right_icon_headerless_margin)), size, size2));
        } else {
            this.mBarTransitions.setBackgroundFrame(null);
        }
        super.onMeasure(i, i2);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        this.mTouchHandler.onTouchEvent(motionEvent);
        return super.onTouchEvent(motionEvent);
    }

    public final void orientBackButton(KeyButtonDrawable keyButtonDrawable) {
        float f;
        ObjectAnimator objectAnimator;
        boolean z = (this.mNavbarFlags & 1) != 0;
        boolean z2 = this.mConfiguration.getLayoutDirection() == 1;
        float f2 = 0.0f;
        if (z) {
            f = z2 ? 90 : -90;
        } else {
            f = 0.0f;
        }
        if (!QuickStepContract.isGesturalMode(this.mNavBarMode) && (objectAnimator = this.navBarAnimator) != null && objectAnimator.isRunning()) {
            this.navBarAnimator.end();
        }
        if (keyButtonDrawable.getRotation() == f) {
            return;
        }
        if (QuickStepContract.isGesturalMode(this.mNavBarMode)) {
            keyButtonDrawable.setRotation(f);
            return;
        }
        if (!this.mShowSwipeUpUi && !this.mIsVertical && z) {
            f2 = -getResources().getDimension(R.dimen.navbar_back_button_ime_offset);
        }
        ObjectAnimator objectAnimatorOfPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder(keyButtonDrawable, PropertyValuesHolder.ofFloat(KeyButtonDrawable.KEY_DRAWABLE_ROTATE, f), PropertyValuesHolder.ofFloat(KeyButtonDrawable.KEY_DRAWABLE_TRANSLATE_Y, f2));
        this.navBarAnimator = objectAnimatorOfPropertyValuesHolder;
        objectAnimatorOfPropertyValuesHolder.setInterpolator(Interpolators.FAST_OUT_SLOW_IN);
        this.navBarAnimator.setDuration(200L);
        this.navBarAnimator.start();
    }

    public void reorient() {
        updateCurrentView();
        ((NavigationBarFrame) getRootView()).setDeadZone(this.mDeadZone);
        NavigationBarTransitions navigationBarTransitions = this.mBarTransitions;
        navigationBarTransitions.applyModeBackground(-1, navigationBarTransitions.getMode(), false);
        navigationBarTransitions.applyLightsOut(false, true);
        if (!isLayoutDirectionResolved()) {
            resolveLayoutDirection();
        }
        updateNavButtonIcons();
        getHomeButton().setVertical(this.mIsVertical);
    }

    public void resizeView() {
        this.mEdgeBackGestureHandler.onRotationChanged(this.mCurrentRotation);
    }

    public void setAutoHideController(AutoHideController autoHideController) {
        this.mAutoHideController = autoHideController;
    }

    public void setBackgroundExecutor(Executor executor) {
        this.mBgExecutor = executor;
        RotationButtonController rotationButtonController = this.mRotationButtonController;
        if (rotationButtonController != null) {
            rotationButtonController.setBgExecutor(executor);
        }
    }

    public void setBarTransitions(NavigationBarTransitions navigationBarTransitions) {
        this.mBarTransitions = navigationBarTransitions;
    }

    public void setBehavior(int i) {
        RotationButtonController rotationButtonController = this.mRotationButtonController;
        if (rotationButtonController == null || this.mDisplayTracker.getDefaultDisplayId() != 0 || rotationButtonController.mBehavior == i) {
            return;
        }
        rotationButtonController.mBehavior = i;
        if (rotationButtonController.canShowRotationButton() && rotationButtonController.mPendingRotationSuggestion) {
            rotationButtonController.showAndLogRotationSuggestion();
        }
    }

    public void setComponents(Optional<Recents> optional) {
        this.mRecentsOptional = optional;
    }

    public final void setDisabledFlags(int i, SysUiState sysUiState) {
        if (this.mDisabledFlags != i || this.mFirstDisabled) {
            this.mFirstDisabled = false;
            boolean zIsOverviewEnabled$1 = isOverviewEnabled$1();
            this.mDisabledFlags = i;
            if (!zIsOverviewEnabled$1 && isOverviewEnabled$1()) {
                updateIcons(Configuration.EMPTY);
            }
            updateNavButtonIcons();
            updateSlippery();
            updateDisabledSystemUiStateFlags(sysUiState);
        }
    }

    public void setDisplayTracker(DisplayTracker displayTracker) {
        this.mDisplayTracker = displayTracker;
    }

    public void setEdgeBackGestureHandler(EdgeBackGestureHandler edgeBackGestureHandler) {
        this.mEdgeBackGestureHandler = edgeBackGestureHandler;
    }

    public void setInScreenPinning(boolean z) {
        this.mScreenPinningActive = z;
    }

    public void setIsFoldOpenLayout(boolean z) {
        ContextualButtonGroup contextualButtonGroup = this.mContextualButtonGroup;
        if (contextualButtonGroup != null) {
            contextualButtonGroup.setHideWhenNoContent(z);
        }
    }

    @Override // android.view.View
    public void setLayoutDirection(int i) {
        updateIcons(Configuration.EMPTY);
        super.setLayoutDirection(i);
    }

    public void setLayoutTransitionsEnabled(boolean z) {
        this.mLayoutTransitionsEnabled = z;
        updateLayoutTransitionsEnabled();
    }

    public void setNavBarMode(int i, boolean z) {
        this.mNavBarMode = i;
        if (CustomizeFeatureOption.sIsSupportMiniApp) {
            UtilsStaticToolsEx utilsStaticToolsExImpl = ((NavigationBarDependencyEx) DependencyEx.sDependency.getDependency(NavigationBarDependencyEx.class)).getUtilsStaticToolsExImpl();
            Context context = ((FrameLayout) this).mContext;
            if (utilsStaticToolsExImpl.isSubDisplay(context, context.getDisplayId())) {
                this.mNavBarMode = 2;
            }
        }
        this.mImeDrawsImeNavBar = z;
        NavigationBarTransitions navigationBarTransitions = this.mBarTransitions;
        int i2 = this.mNavBarMode;
        navigationBarTransitions.mNavBarMode = i2;
        this.mEdgeBackGestureHandler.onNavigationModeChanged(i2);
        RotationButtonController rotationButtonController = this.mRotationButtonController;
        if (rotationButtonController != null) {
            rotationButtonController.mNavBarMode = this.mNavBarMode;
        }
        updateRotationButton();
    }

    public void setNavBarVirtualKeyHapticFeedbackEnabled(boolean z) {
        Log.w("NavBarView", "setNavBarVirtualKeyHapticFeedbackEnabled: " + z);
        try {
            WindowManagerGlobal.getWindowManagerService().setNavBarVirtualKeyHapticFeedbackEnabled(z);
        } catch (RemoteException e) {
            Log.w("NavBarView", "Failed to enable or disable navigation bar button haptics: ", e);
        }
    }

    public void setNavbarFlags(int i) {
        if (i == this.mNavbarFlags) {
            return;
        }
        this.mNavbarFlags = i;
        updateNavButtonIcons();
    }

    public void setOnVerticalChangedListener(OnVerticalChangedListener onVerticalChangedListener) {
        this.mOnVerticalChangedListener = onVerticalChangedListener;
        notifyVerticalChangedListener(this.mIsVertical);
    }

    public void setRotationPolicyWrapper(RotationPolicyWrapper rotationPolicyWrapper) {
        Context context = this.mLightContext;
        int i = this.mLightIconColor;
        int i2 = this.mDarkIconColor;
        NavigationBarView$$ExternalSyntheticLambda1 navigationBarView$$ExternalSyntheticLambda1 = new NavigationBarView$$ExternalSyntheticLambda1();
        navigationBarView$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        this.mRotationButtonController = new RotationButtonController(rotationPolicyWrapper, context, i, i2, navigationBarView$$ExternalSyntheticLambda1);
    }

    public void setShouldShowSwipeUpUi(boolean z) {
        this.mShowSwipeUpUi = z;
        updateStates();
    }

    public void setSlippery(boolean z) {
        WindowManager.LayoutParams layoutParams;
        ViewGroup viewGroup = (ViewGroup) getParent();
        if (viewGroup == null || (layoutParams = (WindowManager.LayoutParams) viewGroup.getLayoutParams()) == null) {
            return;
        }
        int i = layoutParams.flags;
        if (z == ((i & 536870912) != 0)) {
            return;
        }
        if (z) {
            layoutParams.flags = i | 536870912;
        } else {
            layoutParams.flags = (-536870913) & i;
        }
        ((WindowManager) getContext().getSystemService(WindowManager.class)).updateViewLayout(viewGroup, layoutParams);
    }

    public void setTouchHandler(Gefingerpoken gefingerpoken) {
        this.mTouchHandler = gefingerpoken;
    }

    public void setUpdateActiveTouchRegionsCallback(UpdateActiveTouchRegionsCallback updateActiveTouchRegionsCallback) {
        this.mUpdateActiveTouchRegionsCallback = updateActiveTouchRegionsCallback;
        notifyActiveTouchRegions();
    }

    public void setWakeAndUnlocking(boolean z) {
        setUseFadingAnimations(z);
        this.mWakeAndUnlocking = z;
        updateLayoutTransitionsEnabled();
    }

    public void setWindowVisible(boolean z) {
        RotationButtonController rotationButtonController = this.mRotationButtonController;
        if (rotationButtonController == null || rotationButtonController.mIsNavigationBarShowing == z) {
            return;
        }
        rotationButtonController.mIsNavigationBarShowing = z;
        if (rotationButtonController.canShowRotationButton() && rotationButtonController.mPendingRotationSuggestion) {
            rotationButtonController.showAndLogRotationSuggestion();
        }
    }

    public final void updateCurrentRotation() {
        int displayRotation = this.mConfiguration.windowConfiguration.getDisplayRotation();
        if (this.mCurrentRotation == displayRotation) {
            return;
        }
        this.mCurrentRotation = displayRotation;
        this.mNavigationInflaterView.setAlternativeOrder(displayRotation == 1);
        this.mDeadZone.onConfigurationChanged(this.mCurrentRotation);
        if (LogUtil.getNormalDebug()) {
            ClipboardOverlayView$$ExternalSyntheticOutline0.m(this.mCurrentRotation, LogUtil.TAG_NAVBAR, "NavBarView", new StringBuilder("updateCurrentRotation(): rot="));
        }
        ButtonDispatcher homeHandle = getHomeHandle();
        int i = this.mCurrentRotation;
        homeHandle.setVertical(i == 0 || i == 2);
        EdgeBackGestureHandler edgeBackGestureHandler = this.mEdgeBackGestureHandler;
        if (edgeBackGestureHandler != null) {
            edgeBackGestureHandler.onRotationChanged(this.mCurrentRotation);
        }
    }

    public void updateCurrentView() {
        this.mHorizontal.setVisibility(8);
        this.mVertical.setVisibility(8);
        View view = this.mIsVertical ? this.mVertical : this.mHorizontal;
        this.mCurrentView = view;
        view.setVisibility(0);
        this.mNavigationInflaterView.setVertical(this.mIsVertical);
        this.mNavigationInflaterView.updateButtonDispatchersCurrentView();
        updateLayoutTransitionsEnabled();
        updateCurrentRotation();
    }

    public final void updateDisabledSystemUiStateFlags(SysUiState sysUiState) {
        sysUiState.setFlag(128L, (this.mDisabledFlags & 16777216) != 0).setFlag(256L, (this.mDisabledFlags & 2097152) != 0).setFlag(1024L, (this.mDisabledFlags & 33554432) != 0).commitUpdate();
    }

    public final void updateIcons(Configuration configuration) {
        int i = configuration.orientation;
        Configuration configuration2 = this.mConfiguration;
        boolean z = i != configuration2.orientation;
        boolean z2 = configuration.densityDpi != configuration2.densityDpi;
        boolean z3 = configuration.getLayoutDirection() != this.mConfiguration.getLayoutDirection();
        if (z || z2) {
            this.mDockedIcon = getDrawable(R.drawable.ic_sysbar_docked);
            this.mHomeDefaultIcon = getHomeDrawable();
        }
        if (z2 || z3) {
            this.mRecentIcon = getRecentIcon();
            this.mContextualButtonGroup.updateIcons(this.mLightIconColor, this.mDarkIconColor);
        }
        if (z || z2 || z3) {
            this.mBackIcon = getBackDrawable();
        }
    }

    public final void updateLayoutTransitionsEnabled() {
        boolean z = !this.mWakeAndUnlocking && this.mLayoutTransitionsEnabled;
        LayoutTransition layoutTransition = ((ViewGroup) getCurrentView().findViewById(R.id.nav_buttons)).getLayoutTransition();
        if (layoutTransition != null) {
            if (z) {
                layoutTransition.enableTransitionType(2);
                layoutTransition.enableTransitionType(3);
                layoutTransition.enableTransitionType(0);
                layoutTransition.enableTransitionType(1);
                return;
            }
            layoutTransition.disableTransitionType(2);
            layoutTransition.disableTransitionType(3);
            layoutTransition.disableTransitionType(0);
            layoutTransition.disableTransitionType(1);
        }
    }

    public final void updateMainIcons() {
        this.mHomeDefaultIcon = getHomeDrawable();
        this.mBackIcon = getBackDrawable();
        this.mRecentIcon = getRecentIcon();
        this.mContextualButtonGroup.updateIcons(this.mLightIconColor, this.mDarkIconColor);
        getHomeButton().setImageDrawable(this.mHomeDefaultIcon);
        getBackButton().setImageDrawable(this.mBackIcon);
        getRecentsButton().setImageDrawable(this.mRecentIcon);
    }

    public void updateNavButtonIcons() {
        LayoutTransition layoutTransition;
        boolean z = true;
        boolean z2 = (this.mNavbarFlags & 1) != 0;
        KeyButtonDrawable keyButtonDrawable = this.mBackIcon;
        orientBackButton(keyButtonDrawable);
        KeyButtonDrawable keyButtonDrawable2 = this.mHomeDefaultIcon;
        keyButtonDrawable2.setRotation(this.mIsVertical ? 90.0f : 0.0f);
        getHomeButton().setImageDrawable(keyButtonDrawable2);
        getBackButton().setImageDrawable(keyButtonDrawable);
        updateRecentsIcon();
        int i = this.mNavbarFlags;
        this.mContextualButtonGroup.setButtonVisibility(R.id.ime_switcher, (i & 4) != 0 && (!this.mImeDrawsImeNavBar || (i & 2) == 0));
        NavigationBarTransitions navigationBarTransitions = this.mBarTransitions;
        navigationBarTransitions.applyDarkIntensity(navigationBarTransitions.mLightTransitionsController.getCurrentDarkIntensity());
        boolean z3 = QuickStepContract.isGesturalMode(this.mNavBarMode) || (this.mDisabledFlags & 2097152) != 0;
        boolean zIsRecentsButtonDisabled = isRecentsButtonDisabled();
        boolean z4 = zIsRecentsButtonDisabled && (2097152 & this.mDisabledFlags) != 0;
        boolean z5 = (!z2 && (this.mEdgeBackGestureHandler.isHandlingGestures() || (this.mDisabledFlags & 4194304) != 0)) || (this.mImeDrawsImeNavBar && (this.mNavbarFlags & 2) != 0);
        if (this.mLauncherProxyEnabled) {
            int i2 = this.mNavBarMode;
            zIsRecentsButtonDisabled |= !(i2 == 0);
            if (this.mScreenPinningActive && !QuickStepContract.isGesturalMode(i2)) {
                z5 = false;
                z3 = false;
            }
        } else if (this.mScreenPinningActive) {
            z5 = false;
            zIsRecentsButtonDisabled = false;
        }
        ViewGroup viewGroup = (ViewGroup) getCurrentView().findViewById(R.id.nav_buttons);
        if (viewGroup != null && (layoutTransition = viewGroup.getLayoutTransition()) != null && !layoutTransition.getTransitionListeners().contains(this.mTransitionListener)) {
            layoutTransition.addTransitionListener(this.mTransitionListener);
        }
        getBackButton().setVisibility(z5 ? 4 : 0);
        getHomeButton().setVisibility(z3 ? 4 : 0);
        getRecentsButton().setVisibility((zIsRecentsButtonDisabled || this.isKeyguardShowing) ? 4 : 0);
        getHomeHandle().setVisibility(z4 ? 4 : 0);
        notifyActiveTouchRegions();
        if ((!z5 || !z3 || !zIsRecentsButtonDisabled || QuickStepContract.isGesturalMode(this.mNavBarMode)) && ((!z3 || !zIsRecentsButtonDisabled) && this.mOpenWizard)) {
            z = false;
        }
        this.mIsDisableSwitchView = z;
        if (LogUtil.getNormalDebug()) {
            StringBuilder sb = new StringBuilder("isKeyguardShowing =");
            KeyguardLogger$$ExternalSyntheticOutline0.m(",disableRecent =", ", mDisabledFlags = ", sb, this.isKeyguardShowing, zIsRecentsButtonDisabled);
            sb.append(this.mDisabledFlags);
            sb.append(", mUseCarModeUi = false, mNavbarFlags = ");
            sb.append(this.mNavbarFlags);
            sb.append(", mLauncherProxyEnabled = ");
            sb.append(this.mLauncherProxyEnabled);
            sb.append(", mScreenPinningActive = ");
            sb.append(this.mScreenPinningActive);
            sb.append(", mImeDrawsImeNavBar = ");
            ExpandHelper$$ExternalSyntheticOutline0.m(LogUtil.TAG_NAVBAR, "NavBarView", sb, this.mImeDrawsImeNavBar);
        }
    }

    public final void updateRecentsIcon() {
        this.mDockedIcon.setRotation(0.0f);
        getRecentsButton().setImageDrawable(this.mRecentIcon);
        NavigationBarTransitions navigationBarTransitions = this.mBarTransitions;
        navigationBarTransitions.applyDarkIntensity(navigationBarTransitions.mLightTransitionsController.getCurrentDarkIntensity());
    }

    public final void updateRotationButton() {
        RotationButtonController rotationButtonController = this.mRotationButtonController;
        FloatingRotationButton floatingRotationButton = this.mFloatingRotationButton;
        AnonymousClass2 anonymousClass2 = this.mRotationButtonListener;
        rotationButtonController.mRotationButton = floatingRotationButton;
        floatingRotationButton.setRotationButtonController(rotationButtonController);
        RotationButton rotationButton = rotationButtonController.mRotationButton;
        RotationButtonController$$ExternalSyntheticLambda1 rotationButtonController$$ExternalSyntheticLambda1 = new RotationButtonController$$ExternalSyntheticLambda1();
        rotationButtonController$$ExternalSyntheticLambda1.f$0 = rotationButtonController;
        VarHandle.storeStoreFence();
        ((FloatingRotationButton) rotationButton).setOnClickListener(rotationButtonController$$ExternalSyntheticLambda1);
        RotationButton rotationButton2 = rotationButtonController.mRotationButton;
        RotationButtonController$$ExternalSyntheticLambda2 rotationButtonController$$ExternalSyntheticLambda2 = new RotationButtonController$$ExternalSyntheticLambda2();
        rotationButtonController$$ExternalSyntheticLambda2.f$0 = rotationButtonController;
        VarHandle.storeStoreFence();
        ((FloatingRotationButton) rotationButton2).setOnHoverListener(rotationButtonController$$ExternalSyntheticLambda2);
        ((FloatingRotationButton) rotationButtonController.mRotationButton).setUpdatesCallback(anonymousClass2);
        boolean zIsGesturalMode = QuickStepContract.isGesturalMode(this.mNavBarMode);
        RotationButtonController rotationButtonController2 = this.mRotationButtonController;
        if (zIsGesturalMode) {
            rotationButtonController2.mIconCcwStart0ResId = R.drawable.ic_sysbar_rotate_button_ccw_start_0_oplus_float;
            rotationButtonController2.mIconCcwStart90ResId = R.drawable.ic_sysbar_rotate_button_ccw_start_90_oplus_float;
            rotationButtonController2.mIconCwStart0ResId = R.drawable.ic_sysbar_rotate_button_cw_start_0_oplus_float;
            rotationButtonController2.mIconCwStart90ResId = R.drawable.ic_sysbar_rotate_button_cw_start_90_oplus_float;
            rotationButtonController2.mIconResId = R.drawable.ic_sysbar_rotate_button_ccw_start_90_oplus_float;
            return;
        }
        rotationButtonController2.mIconCcwStart0ResId = R.drawable.ic_sysbar_rotate_button_ccw_start_0_oplus;
        rotationButtonController2.mIconCcwStart90ResId = R.drawable.ic_sysbar_rotate_button_ccw_start_90_oplus;
        rotationButtonController2.mIconCwStart0ResId = R.drawable.ic_sysbar_rotate_button_cw_start_0_oplus;
        rotationButtonController2.mIconCwStart90ResId = R.drawable.ic_sysbar_rotate_button_cw_start_90_oplus;
        rotationButtonController2.mIconResId = R.drawable.ic_sysbar_rotate_button_ccw_start_90_oplus;
    }

    public void updateSlippery() {
        PanelExpansionInteractor panelExpansionInteractor;
        setSlippery((this.mShowSwipeUpUi && isOverviewEnabled$1() && ((panelExpansionInteractor = this.mPanelExpansionInteractor) == null || !panelExpansionInteractor.isFullyExpanded() || this.mPanelExpansionInteractor.isCollapsing())) ? false : true);
    }

    public void updateStates() {
        NavigationBarInflaterView navigationBarInflaterView = this.mNavigationInflaterView;
        if (navigationBarInflaterView != null) {
            navigationBarInflaterView.onLikelyDefaultLayoutChange();
        }
        updateSlippery();
        updateIcons(Configuration.EMPTY);
        updateNavButtonIcons();
        Executor executor = this.mBgExecutor;
        NavigationBarView$$ExternalSyntheticLambda0 navigationBarView$$ExternalSyntheticLambda0 = new NavigationBarView$$ExternalSyntheticLambda0();
        navigationBarView$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        executor.execute(navigationBarView$$ExternalSyntheticLambda0);
        getHomeButton().setAccessibilityDelegate(this.mShowSwipeUpUi ? this.mQuickStepAccessibilityDelegate : null);
    }
}

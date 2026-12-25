package com.android.systemui.accessibility.floatingmenu;

import android.app.Notification;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.app.StatusBarManager;
import android.content.BroadcastReceiver;
import android.content.ComponentCallbacks;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.graphics.PointF;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.UserHandle;
import android.provider.SettingsStringUtil;
import android.util.ArrayMap;
import android.util.ArraySet;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.WindowManager;
import android.view.accessibility.AccessibilityManager;
import android.view.animation.Animation;
import android.view.animation.OvershootInterpolator;
import android.view.animation.TranslateAnimation;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.dynamicanimation.animation.DynamicAnimation;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerViewAccessibilityDelegate;
import com.android.internal.accessibility.AccessibilityShortcutController;
import com.android.internal.annotations.VisibleForTesting;
import com.android.modules.expresslog.Counter;
import com.android.settingslib.bluetooth.HearingAidDeviceManager;
import com.android.settingslib.utils.ThreadUtils;
import com.android.systemui.Prefs;
import com.android.systemui.R;
import com.android.systemui.accessibility.Magnification;
import com.android.systemui.accessibility.MagnificationImpl;
import com.android.systemui.accessibility.floatingmenu.AccessibilityTargetAdapter;
import com.android.systemui.accessibility.floatingmenu.AnnotationLinkSpan;
import com.android.systemui.accessibility.floatingmenu.MenuView;
import com.android.systemui.accessibility.floatingmenu.MoreOptionsPopup;
import com.android.systemui.navigationbar.NavigationModeController;
import com.android.systemui.util.settings.SecureSettings;
import com.android.wm.shell.bubbles.DismissViewUtils;
import com.android.wm.shell.shared.animation.PhysicsAnimator;
import com.android.wm.shell.shared.bubbles.DismissCircleView;
import com.android.wm.shell.shared.bubbles.DismissView;
import com.android.wm.shell.shared.magnetictarget.MagnetizedObject;
import com.oplus.systemui.notification.row.click.NotificationClickEffectControllerImpl;
import java.lang.invoke.VarHandle;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import kotlin.Pair;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class MenuViewLayer extends FrameLayout implements ViewTreeObserver.OnComputeInternalInsetsListener, View.OnClickListener, ComponentCallbacks, MenuView.OnMoveToTuckedListener, AccessibilityTargetAdapter.MoreOptionsClickListener {
    public final AccessibilityManager mAccessibilityManager;

    @VisibleForTesting
    final Runnable mDismissMenuAction;
    public final DismissView mDismissView;
    public final MenuViewLayer$$ExternalSyntheticLambda5 mDockTooltipObserver;
    public final DragToInteractAnimationController mDragToInteractAnimationController;
    public final DragToInteractView mDragToInteractView;
    public Optional mEduTooltipView;
    public final MenuViewLayerController mFloatingMenu;
    public final Handler mHandler;
    public final Rect mImeInsetsRect;
    public boolean mIsDockDemoDocked;
    public boolean mIsNotificationShown;
    public final MenuAnimationController mMenuAnimationController;
    public final MenuListViewTouchHandler mMenuListViewTouchHandler;
    public final MenuView mMenuView;
    public final MenuViewAppearance mMenuViewAppearance;
    public final MenuViewModel mMenuViewModel;
    public final MenuMessageView mMessageView;
    public final MenuViewLayer$$ExternalSyntheticLambda5 mMigrationTooltipObserver;
    public final MenuViewLayer$$ExternalSyntheticLambda9 mNavigationModeChangedListender;
    public final NavigationModeController mNavigationModeController;
    public MenuNotificationActionReceiver mNotificationActionReceiver;
    public final MenuNotificationFactory mNotificationFactory;
    public final NotificationManager mNotificationManager;
    public final MenuViewLayer$$ExternalSyntheticLambda5 mPositionObserver;
    public final SecureSettings mSecureSettings;
    public boolean mShouldLoopDockDemo;
    public boolean mShouldShowDockTooltip;
    public final StatusBarManager mStatusBarManager;
    public final AnonymousClass2 mTuckDemoListener;
    public final WindowManager mWindowManager;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.accessibility.floatingmenu.MenuViewLayer$1, reason: invalid class name */
    /* loaded from: classes4.dex */
    public final class AnonymousClass1 implements Runnable {
        public /* synthetic */ MenuViewLayer this$0;

        @Override // java.lang.Runnable
        public final void run() {
            this.this$0.mAccessibilityManager.enableShortcutsForTargets(false, 1, new ArraySet(this.this$0.mAccessibilityManager.getAccessibilityShortcutTargets(1)), this.this$0.mSecureSettings.getRealUserHandle(-2));
            MenuViewLayerController menuViewLayerController = this.this$0.mFloatingMenu;
            if (menuViewLayerController.mIsShowing) {
                menuViewLayerController.mIsShowing = false;
                menuViewLayerController.mWindowManager.removeView(menuViewLayerController.mMenuViewLayer);
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.accessibility.floatingmenu.MenuViewLayer$2, reason: invalid class name */
    /* loaded from: classes4.dex */
    public final class AnonymousClass2 implements Animation.AnimationListener {
        public /* synthetic */ MenuViewLayer this$0;

        @Override // android.view.animation.Animation.AnimationListener
        public final void onAnimationEnd(Animation animation) {
            Optional optional = this.this$0.mEduTooltipView;
            MenuViewLayer$$ExternalSyntheticLambda11 menuViewLayer$$ExternalSyntheticLambda11 = new MenuViewLayer$$ExternalSyntheticLambda11(3);
            menuViewLayer$$ExternalSyntheticLambda11.f$0 = this;
            VarHandle.storeStoreFence();
            optional.ifPresent(menuViewLayer$$ExternalSyntheticLambda11);
        }

        @Override // android.view.animation.Animation.AnimationListener
        public final void onAnimationRepeat(Animation animation) {
            MenuViewLayer menuViewLayer = this.this$0;
            boolean z = menuViewLayer.mIsDockDemoDocked;
            menuViewLayer.mIsDockDemoDocked = !z;
            if (menuViewLayer.mShouldLoopDockDemo || !z) {
                return;
            }
            menuViewLayer.mMenuView.clearAnimation();
        }

        @Override // android.view.animation.Animation.AnimationListener
        public final void onAnimationStart(Animation animation) {
            this.this$0.mIsDockDemoDocked = false;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.accessibility.floatingmenu.MenuViewLayer$4, reason: invalid class name */
    /* loaded from: classes4.dex */
    public final class AnonymousClass4 implements MagnetizedObject.MagnetListener, MoreOptionsPopup.OnItemClickListener {
        public /* synthetic */ MenuViewLayer this$0;

        @Override // com.android.wm.shell.shared.magnetictarget.MagnetizedObject.MagnetListener
        public void onReleasedInTarget(MagnetizedObject.MagneticTarget magneticTarget, MagnetizedObject magnetizedObject) {
            this.this$0.dispatchAccessibilityAction(magneticTarget.getTargetView().getId());
        }

        @Override // com.android.wm.shell.shared.magnetictarget.MagnetizedObject.MagnetListener
        public void onStuckToTarget(MagnetizedObject.MagneticTarget magneticTarget, MagnetizedObject magnetizedObject) {
            this.this$0.mDragToInteractAnimationController.animateInteractMenu(magneticTarget.getTargetView().getId(), true);
        }

        @Override // com.android.wm.shell.shared.magnetictarget.MagnetizedObject.MagnetListener
        public void onUnstuckFromTarget(MagnetizedObject.MagneticTarget magneticTarget, MagnetizedObject magnetizedObject, float f, float f2, boolean z) {
            this.this$0.mDragToInteractAnimationController.animateInteractMenu(magneticTarget.getTargetView().getId(), false);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class MenuNotificationActionReceiver extends BroadcastReceiver {
        public MenuNotificationActionReceiver() {
        }

        @Override // android.content.BroadcastReceiver
        public final void onReceive(Context context, Intent intent) {
            String action = intent.getAction();
            if ("com.android.systemui.accessibility.floatingmenu.action.UNDO".equals(action)) {
                MenuViewLayer.m5442$$Nest$mdismissNotification(MenuViewLayer.this);
                MenuViewLayer.this.undo();
            } else if ("com.android.systemui.accessibility.floatingmenu.action.DELETE".equals(action)) {
                MenuViewLayer.m5442$$Nest$mdismissNotification(MenuViewLayer.this);
                MenuViewLayer.this.mDismissMenuAction.run();
            }
        }
    }

    /* renamed from: $r8$lambda$_8a3GjMs-PEVxDMzbacNAbGLn-A, reason: not valid java name */
    public static void m5440$r8$lambda$_8a3GjMsPEVxDMzbacNAbGLnA(MenuViewLayer menuViewLayer, boolean z) {
        if (z) {
            Optional optionalOf = Optional.of(new MenuEduTooltipView(((FrameLayout) menuViewLayer).mContext, menuViewLayer.mMenuViewAppearance));
            menuViewLayer.mEduTooltipView = optionalOf;
            MenuViewLayer$$ExternalSyntheticLambda11 menuViewLayer$$ExternalSyntheticLambda11 = new MenuViewLayer$$ExternalSyntheticLambda11(2);
            menuViewLayer$$ExternalSyntheticLambda11.f$0 = menuViewLayer;
            VarHandle.storeStoreFence();
            optionalOf.ifPresent(menuViewLayer$$ExternalSyntheticLambda11);
        }
    }

    public static void $r8$lambda$hJVOPKG3uKij0Zkewl6JRXHaXWw(MenuViewLayer menuViewLayer) {
        if (menuViewLayer.mShouldShowDockTooltip) {
            Optional optional = menuViewLayer.mEduTooltipView;
            MenuViewLayer$$ExternalSyntheticLambda11 menuViewLayer$$ExternalSyntheticLambda11 = new MenuViewLayer$$ExternalSyntheticLambda11(0);
            menuViewLayer$$ExternalSyntheticLambda11.f$0 = menuViewLayer;
            VarHandle.storeStoreFence();
            optional.ifPresent(menuViewLayer$$ExternalSyntheticLambda11);
            Optional optionalOf = Optional.of(new MenuEduTooltipView(((FrameLayout) menuViewLayer).mContext, menuViewLayer.mMenuViewAppearance));
            menuViewLayer.mEduTooltipView = optionalOf;
            int i = 1;
            MenuViewLayer$$ExternalSyntheticLambda11 menuViewLayer$$ExternalSyntheticLambda112 = new MenuViewLayer$$ExternalSyntheticLambda11(i);
            menuViewLayer$$ExternalSyntheticLambda112.f$0 = menuViewLayer;
            VarHandle.storeStoreFence();
            optionalOf.ifPresent(menuViewLayer$$ExternalSyntheticLambda112);
            menuViewLayer.mShouldLoopDockDemo = true;
            MenuAnimationController menuAnimationController = menuViewLayer.mMenuAnimationController;
            menuAnimationController.fadeInNowIfEnabled();
            MenuView menuView = menuAnimationController.mMenuView;
            menuView.clearAnimation();
            TranslateAnimation translateAnimation = new TranslateAnimation(1, 0.0f, 1, menuAnimationController.isOnLeftSide() ? -0.5f : 0.5f, 1, 0.0f, 1, 0.0f);
            translateAnimation.setDuration(600L);
            translateAnimation.setRepeatMode(2);
            translateAnimation.setInterpolator(new OvershootInterpolator());
            translateAnimation.setStartOffset(600L);
            menuView.startAnimation(translateAnimation);
            translateAnimation.setAnimationListener(menuViewLayer.mTuckDemoListener);
            Handler handler = menuViewLayer.mHandler;
            MenuViewLayer$$ExternalSyntheticLambda0 menuViewLayer$$ExternalSyntheticLambda0 = new MenuViewLayer$$ExternalSyntheticLambda0(i);
            menuViewLayer$$ExternalSyntheticLambda0.f$0 = menuViewLayer;
            VarHandle.storeStoreFence();
            handler.postDelayed(menuViewLayer$$ExternalSyntheticLambda0, menuViewLayer.mAccessibilityManager.getRecommendedTimeoutMillis(3000, 2));
        }
        if (!menuViewLayer.mMenuView.mIsMoveToTucked) {
            menuViewLayer.setClipBounds(null);
        }
        MenuView menuView2 = menuViewLayer.mMenuView;
        PointF menuPosition = menuView2.getMenuPosition();
        menuView2.mBoundsInParent.offsetTo((int) menuPosition.x, (int) menuPosition.y);
    }

    /* renamed from: -$$Nest$mdismissNotification, reason: not valid java name */
    public static void m5442$$Nest$mdismissNotification(MenuViewLayer menuViewLayer) {
        if (menuViewLayer.mNotificationActionReceiver != null) {
            menuViewLayer.getContext().unregisterReceiver(menuViewLayer.mNotificationActionReceiver);
            menuViewLayer.mNotificationActionReceiver = null;
        }
        if (menuViewLayer.mIsNotificationShown) {
            menuViewLayer.mNotificationManager.cancel(1009);
            menuViewLayer.mIsNotificationShown = false;
        }
    }

    public MenuViewLayer(Context context, WindowManager windowManager, AccessibilityManager accessibilityManager, MenuViewModel menuViewModel, MenuViewAppearance menuViewAppearance, MenuView menuView, MenuViewLayerController menuViewLayerController, SecureSettings secureSettings, NavigationModeController navigationModeController) {
        super(context);
        this.mHandler = new Handler(Looper.getMainLooper());
        int i = 0;
        MenuViewLayer$$ExternalSyntheticLambda5 menuViewLayer$$ExternalSyntheticLambda5 = new MenuViewLayer$$ExternalSyntheticLambda5(i);
        menuViewLayer$$ExternalSyntheticLambda5.f$0 = this;
        VarHandle.storeStoreFence();
        this.mDockTooltipObserver = menuViewLayer$$ExternalSyntheticLambda5;
        MenuViewLayer$$ExternalSyntheticLambda5 menuViewLayer$$ExternalSyntheticLambda52 = new MenuViewLayer$$ExternalSyntheticLambda5(1);
        menuViewLayer$$ExternalSyntheticLambda52.f$0 = this;
        VarHandle.storeStoreFence();
        this.mMigrationTooltipObserver = menuViewLayer$$ExternalSyntheticLambda52;
        MenuViewLayer$$ExternalSyntheticLambda5 menuViewLayer$$ExternalSyntheticLambda53 = new MenuViewLayer$$ExternalSyntheticLambda5(2);
        menuViewLayer$$ExternalSyntheticLambda53.f$0 = this;
        VarHandle.storeStoreFence();
        this.mPositionObserver = menuViewLayer$$ExternalSyntheticLambda53;
        this.mImeInsetsRect = new Rect();
        this.mEduTooltipView = Optional.empty();
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mDismissMenuAction = anonymousClass1;
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.this$0 = this;
        VarHandle.storeStoreFence();
        this.mTuckDemoListener = anonymousClass2;
        setLayoutDirection(0);
        this.mWindowManager = windowManager;
        this.mAccessibilityManager = accessibilityManager;
        this.mFloatingMenu = menuViewLayerController;
        this.mSecureSettings = secureSettings;
        this.mMenuViewModel = menuViewModel;
        this.mMenuViewAppearance = menuViewAppearance;
        this.mMenuView = menuView;
        RecyclerView targetFeaturesView = menuView.getTargetFeaturesView();
        targetFeaturesView.setAccessibilityDelegateCompat(new RecyclerViewAccessibilityDelegate(targetFeaturesView) { // from class: com.android.systemui.accessibility.floatingmenu.MenuViewLayer.3
            @Override // androidx.recyclerview.widget.RecyclerViewAccessibilityDelegate
            public AccessibilityDelegateCompat getItemDelegate() {
                MenuViewLayer menuViewLayer = MenuViewLayer.this;
                MenuAnimationController menuAnimationController = menuViewLayer.mMenuAnimationController;
                MenuItemAccessibilityDelegate menuItemAccessibilityDelegate = new MenuItemAccessibilityDelegate(this);
                menuItemAccessibilityDelegate.mAnimationController = menuAnimationController;
                menuItemAccessibilityDelegate.mMenuViewLayer = menuViewLayer;
                VarHandle.storeStoreFence();
                return menuItemAccessibilityDelegate;
            }
        });
        MenuAnimationController menuAnimationController = menuView.getMenuAnimationController();
        this.mMenuAnimationController = menuAnimationController;
        MenuViewLayer$$ExternalSyntheticLambda0 menuViewLayer$$ExternalSyntheticLambda0 = new MenuViewLayer$$ExternalSyntheticLambda0(4);
        menuViewLayer$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        menuAnimationController.setSpringAnimationsEndAction(menuViewLayer$$ExternalSyntheticLambda0);
        DismissView dismissView = new DismissView(context);
        this.mDismissView = dismissView;
        DragToInteractView dragToInteractView = new DragToInteractView(context, windowManager);
        this.mDragToInteractView = dragToInteractView;
        dragToInteractView.addCircle(R.id.action_remove_menu);
        dragToInteractView.addCircle(R.id.action_edit);
        DismissViewUtils.setup(dismissView);
        dismissView.getCircle().setId(R.id.action_remove_menu);
        MenuNotificationFactory menuNotificationFactory = new MenuNotificationFactory();
        menuNotificationFactory.mContext = context;
        VarHandle.storeStoreFence();
        this.mNotificationFactory = menuNotificationFactory;
        this.mNotificationManager = (NotificationManager) context.getSystemService(NotificationManager.class);
        this.mStatusBarManager = (StatusBarManager) context.getSystemService(StatusBarManager.class);
        this.mNavigationModeController = navigationModeController;
        MenuViewLayer$$ExternalSyntheticLambda9 menuViewLayer$$ExternalSyntheticLambda9 = new MenuViewLayer$$ExternalSyntheticLambda9();
        menuViewLayer$$ExternalSyntheticLambda9.f$0 = this;
        VarHandle.storeStoreFence();
        this.mNavigationModeChangedListender = menuViewLayer$$ExternalSyntheticLambda9;
        DragToInteractAnimationController dragToInteractAnimationController = new DragToInteractAnimationController();
        dragToInteractAnimationController.mInteractView = dragToInteractView;
        dragToInteractView.setPivotX(dragToInteractView.getWidth() / 2.0f);
        dragToInteractView.setPivotY(dragToInteractView.getHeight() / 2.0f);
        dragToInteractAnimationController.mMenuView = menuView;
        float dimensionPixelSize = menuView.getResources().getDimensionPixelSize(com.android.wm.shell.R.dimen.dismiss_circle_size);
        float dimensionPixelSize2 = menuView.getResources().getDimensionPixelSize(com.android.wm.shell.R.dimen.dismiss_circle_small);
        dragToInteractAnimationController.mMinInteractSize = dimensionPixelSize2;
        dragToInteractAnimationController.mSizePercent = dimensionPixelSize2 / dimensionPixelSize;
        dragToInteractAnimationController.mInteractMap = new ArrayMap();
        ArrayMap<Integer, Pair<DismissCircleView, PhysicsAnimator<DismissCircleView>>> interactMap = dragToInteractView.getInteractMap();
        DragToInteractAnimationController$$ExternalSyntheticLambda0 dragToInteractAnimationController$$ExternalSyntheticLambda0 = new DragToInteractAnimationController$$ExternalSyntheticLambda0(i);
        dragToInteractAnimationController$$ExternalSyntheticLambda0.f$0 = dragToInteractAnimationController;
        VarHandle.storeStoreFence();
        interactMap.forEach(dragToInteractAnimationController$$ExternalSyntheticLambda0);
        VarHandle.storeStoreFence();
        this.mDragToInteractAnimationController = dragToInteractAnimationController;
        AnonymousClass4 anonymousClass4 = new AnonymousClass4();
        anonymousClass4.this$0 = this;
        VarHandle.storeStoreFence();
        dragToInteractAnimationController.setMagnetListener(anonymousClass4);
        MenuListViewTouchHandler menuListViewTouchHandler = new MenuListViewTouchHandler();
        menuListViewTouchHandler.mVelocityTracker = VelocityTracker.obtain();
        menuListViewTouchHandler.mDown = new PointF();
        menuListViewTouchHandler.mMenuTranslationDown = new PointF();
        menuListViewTouchHandler.mIsDragging = false;
        menuListViewTouchHandler.mOnActionDownEnd = Optional.empty();
        menuListViewTouchHandler.mMenuAnimationController = menuAnimationController;
        menuListViewTouchHandler.mDragToInteractAnimationController = dragToInteractAnimationController;
        VarHandle.storeStoreFence();
        this.mMenuListViewTouchHandler = menuListViewTouchHandler;
        menuView.mTargetFeaturesView.addOnItemTouchListener(menuListViewTouchHandler);
        menuView.setMoveToTuckedListener(this);
        MenuMessageView menuMessageView = new MenuMessageView(context);
        menuMessageView.setLayoutDirection(3);
        menuMessageView.setVisibility(8);
        TextView textView = new TextView(context);
        menuMessageView.mTextView = textView;
        Button button = new Button(context);
        menuMessageView.mUndoButton = button;
        menuMessageView.addView(textView, 0, new LinearLayout.LayoutParams(0, -2, 1.0f));
        menuMessageView.addView(button, 1, new LinearLayout.LayoutParams(-2, -2));
        menuMessageView.setClickable(false);
        menuMessageView.setFocusable(false);
        menuMessageView.setAccessibilityLiveRegion(1);
        VarHandle.storeStoreFence();
        this.mMessageView = menuMessageView;
        MenuViewLayer$$ExternalSyntheticLambda10 menuViewLayer$$ExternalSyntheticLambda10 = new MenuViewLayer$$ExternalSyntheticLambda10();
        menuViewLayer$$ExternalSyntheticLambda10.f$0 = this;
        VarHandle.storeStoreFence();
        menuView.setOnTargetFeaturesChangeListener(menuViewLayer$$ExternalSyntheticLambda10);
        addView(menuView, 0);
        addView(dragToInteractView, 1);
        addView(menuMessageView, 2);
        setClipChildren(true);
        setClickable(false);
        setFocusable(false);
        setImportantForAccessibility(2);
        ((AccessibilityTargetAdapter) menuView.getTargetFeaturesView().getAdapter()).setMoreOptionsClickListener(this);
    }

    private CharSequence getMigrationMessage() {
        Intent intent = new Intent("android.settings.ACCESSIBILITY_DETAILS_SETTINGS");
        intent.addFlags(268435456);
        intent.putExtra("android.intent.extra.COMPONENT_NAME", AccessibilityShortcutController.ACCESSIBILITY_BUTTON_COMPONENT_NAME.flattenToShortString());
        MenuViewLayer$$ExternalSyntheticLambda3 menuViewLayer$$ExternalSyntheticLambda3 = new MenuViewLayer$$ExternalSyntheticLambda3();
        menuViewLayer$$ExternalSyntheticLambda3.f$0 = this;
        menuViewLayer$$ExternalSyntheticLambda3.f$1 = intent;
        VarHandle.storeStoreFence();
        return AnnotationLinkSpan.linkify(getContext().getText(R.string.accessibility_floating_button_migration_tooltip), new AnnotationLinkSpan.LinkInfo(menuViewLayer$$ExternalSyntheticLambda3));
    }

    public final void addTooltipView(MenuEduTooltipView menuEduTooltipView, CharSequence charSequence, CharSequence charSequence2) {
        addView(menuEduTooltipView, 3);
        menuEduTooltipView.mMessageView.setText(charSequence);
        menuEduTooltipView.updateLocationAndVisibility();
        menuEduTooltipView.setTag(charSequence2);
        MenuListViewTouchHandler menuListViewTouchHandler = this.mMenuListViewTouchHandler;
        MenuViewLayer$$ExternalSyntheticLambda0 menuViewLayer$$ExternalSyntheticLambda0 = new MenuViewLayer$$ExternalSyntheticLambda0(2);
        menuViewLayer$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        menuListViewTouchHandler.setOnActionDownEndListener(menuViewLayer$$ExternalSyntheticLambda0);
        setOnClickListener(this);
    }

    @VisibleForTesting
    public MoreOptionsPopup createMoreOptionsPopup(String str, MoreOptionsPopup.OnItemClickListener onItemClickListener) {
        return new MoreOptionsPopup(getContext(), str, onItemClickListener);
    }

    public final void dispatchAccessibilityAction(int i) {
        if (i == R.id.action_remove_menu) {
            hideMenuAndShowMessage();
            this.mMenuView.getClass();
            Counter.logIncrement("accessibility.value_fab_shortcut_dismiss");
        } else if (i == R.id.action_edit) {
            gotoEditScreen();
            this.mMenuView.getClass();
            Counter.logIncrement("accessibility.value_fab_shortcut_edit");
        }
        this.mDismissView.hide();
        this.mDragToInteractView.hide();
        this.mDragToInteractAnimationController.animateInteractMenu(i, false);
    }

    @VisibleForTesting
    public DragToInteractAnimationController getDragToInteractAnimationController() {
        return this.mDragToInteractAnimationController;
    }

    public Intent getIntentForEditScreen() {
        List list = new SettingsStringUtil.ColonDelimitedSet.OfStrings(this.mSecureSettings.getStringForUser("accessibility_button_targets", -2)).stream().toList();
        Intent intent = new Intent("android.settings.ACCESSIBILITY_SHORTCUT_SETTINGS");
        Bundle bundle = new Bundle();
        Bundle bundle2 = new Bundle();
        bundle2.putStringArray("targets", (String[]) list.toArray(new String[0]));
        bundle.putBundle(":settings:show_fragment_args", bundle2);
        intent.replaceExtras(bundle);
        intent.setFlags(335544320);
        return intent;
    }

    public final void gotoEditScreen() {
        this.mMenuAnimationController.flingMenuThenSpringToEdge(this.mMenuView.getMenuPosition(), 100.0f, 0.0f);
        Intent intentForEditScreen = getIntentForEditScreen();
        if (getContext().getPackageManager().queryIntentActivities(intentForEditScreen, PackageManager.ResolveInfoFlags.of(65536L)).isEmpty()) {
            return;
        }
        ((FrameLayout) this).mContext.startActivityAsUser(intentForEditScreen, UserHandle.CURRENT);
        this.mStatusBarManager.collapsePanels();
    }

    @VisibleForTesting
    public void hideMenuAndShowMessage() {
        this.mHandler.postDelayed(this.mDismissMenuAction, this.mAccessibilityManager.getRecommendedTimeoutMillis(3000, 6));
        this.mMessageView.setVisibility(0);
        MenuAnimationController menuAnimationController = this.mMenuAnimationController;
        MenuViewLayer$$ExternalSyntheticLambda0 menuViewLayer$$ExternalSyntheticLambda0 = new MenuViewLayer$$ExternalSyntheticLambda0(3);
        menuViewLayer$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        menuAnimationController.startShrinkAnimation(menuViewLayer$$ExternalSyntheticLambda0);
    }

    @VisibleForTesting
    public void hideMenuAndShowNotification() {
        MenuAnimationController menuAnimationController = this.mMenuAnimationController;
        MenuViewLayer$$ExternalSyntheticLambda0 menuViewLayer$$ExternalSyntheticLambda0 = new MenuViewLayer$$ExternalSyntheticLambda0(0);
        menuViewLayer$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        menuAnimationController.startShrinkAnimation(menuViewLayer$$ExternalSyntheticLambda0);
        if (this.mNotificationActionReceiver == null) {
            this.mNotificationActionReceiver = new MenuNotificationActionReceiver();
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("com.android.systemui.accessibility.floatingmenu.action.UNDO");
            intentFilter.addAction("com.android.systemui.accessibility.floatingmenu.action.DELETE");
            getContext().registerReceiver(this.mNotificationActionReceiver, intentFilter, 2);
        }
        if (this.mIsNotificationShown) {
            return;
        }
        NotificationManager notificationManager = this.mNotificationManager;
        MenuNotificationFactory menuNotificationFactory = this.mNotificationFactory;
        CharSequence text = menuNotificationFactory.mContext.getText(R.string.accessibility_floating_button_hidden_notification_title);
        notificationManager.notify(1009, new Notification.Builder(menuNotificationFactory.mContext, "ALR").setContentTitle(text).setContentText(menuNotificationFactory.mContext.getText(R.string.accessibility_floating_button_hidden_notification_text)).setSmallIcon(R.drawable.ic_settings_24dp).setContentIntent(PendingIntent.getBroadcast(menuNotificationFactory.mContext, 0, new Intent("com.android.systemui.accessibility.floatingmenu.action.UNDO"), 67108864)).setDeleteIntent(PendingIntent.getBroadcastAsUser(menuNotificationFactory.mContext, 0, new Intent("com.android.systemui.accessibility.floatingmenu.action.DELETE"), 1409286144, UserHandle.CURRENT)).setColor(menuNotificationFactory.mContext.getResources().getColor(android.R.color.system_notification_accent_color)).setLocalOnly(true).setCategory("sys").build());
        this.mIsNotificationShown = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        MenuView menuView = this.mMenuView;
        menuView.mMenuViewModel.getPercentagePositionData().observeForever(menuView.mPercentagePositionObserver);
        menuView.mMenuViewModel.getFadeEffectInfoData().observeForever(menuView.mFadeEffectInfoObserver);
        menuView.mMenuViewModel.getTargetFeaturesData().observeForever(menuView.mTargetFeaturesObserver);
        menuView.mMenuViewModel.getSizeTypeData().observeForever(menuView.mSizeTypeObserver);
        menuView.mMenuViewModel.getMoveToTuckedData().observeForever(menuView.mMoveToTuckedObserver);
        MenuViewModel menuViewModel = menuView.mMenuViewModel;
        MenuInfoRepository menuInfoRepository = menuViewModel.mInfoRepository;
        MutableLiveData mutableLiveData = menuViewModel.mHearingDeviceStatusData;
        Objects.requireNonNull(mutableLiveData);
        HearingAidDeviceManager hearingAidDeviceManager = menuInfoRepository.mHearingAidDeviceManager;
        if (hearingAidDeviceManager != null) {
            mutableLiveData.setValue(Integer.valueOf(hearingAidDeviceManager.getDevicesConnectionStatus()));
        } else {
            mutableLiveData.setValue(-1);
        }
        mutableLiveData.observeForever(menuView.mHearingDeviceStatusObserver);
        menuView.mMenuViewModel.getHearingDeviceTargetIndexData().observeForever(menuView.mHearingDeviceTargetIndexObserver);
        menuView.setVisibility(0);
        MenuInfoRepository menuInfoRepository2 = menuView.mMenuViewModel.mInfoRepository;
        SecureSettings secureSettings = menuInfoRepository2.mSecureSettings;
        secureSettings.registerContentObserverForUserSync(secureSettings.getUriFor("accessibility_button_targets"), false, menuInfoRepository2.mMenuTargetFeaturesContentObserver, -2);
        secureSettings.registerContentObserverForUserSync(secureSettings.getUriFor(NotificationClickEffectControllerImpl.TALKBACK), false, menuInfoRepository2.mMenuTargetFeaturesContentObserver, -2);
        Map frameworkShortcutFeaturesMap = AccessibilityShortcutController.getFrameworkShortcutFeaturesMap();
        MenuInfoRepository$$ExternalSyntheticLambda3 menuInfoRepository$$ExternalSyntheticLambda3 = new MenuInfoRepository$$ExternalSyntheticLambda3();
        menuInfoRepository$$ExternalSyntheticLambda3.f$0 = menuInfoRepository2;
        VarHandle.storeStoreFence();
        frameworkShortcutFeaturesMap.forEach(menuInfoRepository$$ExternalSyntheticLambda3);
        secureSettings.registerContentObserverForUserSync(secureSettings.getUriFor("accessibility_floating_menu_size"), false, menuInfoRepository2.mMenuSizeContentObserver, -2);
        secureSettings.registerContentObserverForUserSync(secureSettings.getUriFor("accessibility_floating_menu_fade_enabled"), false, menuInfoRepository2.mMenuFadeOutContentObserver, -2);
        secureSettings.registerContentObserverForUserSync(secureSettings.getUriFor("accessibility_floating_menu_opacity"), false, menuInfoRepository2.mMenuFadeOutContentObserver, -2);
        menuInfoRepository2.mContext.registerComponentCallbacks(menuInfoRepository2.mComponentCallbacks);
        menuInfoRepository2.mAccessibilityManager.addAccessibilityServicesStateChangeListener(menuInfoRepository2.mA11yServicesStateChangeListener);
        if (menuInfoRepository2.mHearingAidDeviceManager != null) {
            HearingAidDeviceManager.mConnectionStatusListeners.put(menuInfoRepository2.mHearingDeviceStatusListener, ThreadUtils.getBackgroundExecutor());
        }
        menuInfoRepository2.onTargetFeaturesChanged();
        menuView.getViewTreeObserver().addOnComputeInternalInsetsListener(menuView);
        menuView.getViewTreeObserver().addOnDrawListener(menuView.mSystemGestureExcludeUpdater);
        AccessibilityTargetAdapter accessibilityTargetAdapter = menuView.mAdapter;
        Magnification magnification = accessibilityTargetAdapter.mMagnification;
        ((MagnificationImpl) magnification).mEnabledListeners.add(accessibilityTargetAdapter.mMagnificationEnabledListener);
        MenuViewLayer$$ExternalSyntheticLambda1 menuViewLayer$$ExternalSyntheticLambda1 = new MenuViewLayer$$ExternalSyntheticLambda1();
        menuViewLayer$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        setOnApplyWindowInsetsListener(menuViewLayer$$ExternalSyntheticLambda1);
        getViewTreeObserver().addOnComputeInternalInsetsListener(this);
        this.mMenuViewModel.getDockTooltipVisibilityData().observeForever(this.mDockTooltipObserver);
        this.mMenuViewModel.getMigrationTooltipVisibilityData().observeForever(this.mMigrationTooltipObserver);
        this.mMenuViewModel.getPositionData().observeForever(this.mPositionObserver);
        MenuMessageView menuMessageView = this.mMessageView;
        MenuViewLayer$$ExternalSyntheticLambda2 menuViewLayer$$ExternalSyntheticLambda2 = new MenuViewLayer$$ExternalSyntheticLambda2();
        menuViewLayer$$ExternalSyntheticLambda2.f$0 = this;
        VarHandle.storeStoreFence();
        menuMessageView.setUndoListener(menuViewLayer$$ExternalSyntheticLambda2);
        getContext().registerComponentCallbacks(this);
        this.mNavigationModeController.addListener(this.mNavigationModeChangedListender);
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        Optional optional = this.mEduTooltipView;
        MenuViewLayer$$ExternalSyntheticLambda11 menuViewLayer$$ExternalSyntheticLambda11 = new MenuViewLayer$$ExternalSyntheticLambda11(0);
        menuViewLayer$$ExternalSyntheticLambda11.f$0 = this;
        VarHandle.storeStoreFence();
        optional.ifPresent(menuViewLayer$$ExternalSyntheticLambda11);
    }

    public final void onComputeInternalInsets(ViewTreeObserver.InternalInsetsInfo internalInsetsInfo) {
        internalInsetsInfo.setTouchableInsets(3);
        if (this.mEduTooltipView.isPresent()) {
            int x = (int) getX();
            int y = (int) getY();
            internalInsetsInfo.touchableRegion.union(new Rect(x, y, getWidth() + x, getHeight() + y));
        }
    }

    @Override // android.view.View, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        this.mDragToInteractView.updateResources();
        this.mDismissView.updateResources();
        DragToInteractAnimationController dragToInteractAnimationController = this.mDragToInteractAnimationController;
        MenuView menuView = dragToInteractAnimationController.mMenuView;
        float dimensionPixelSize = menuView.getResources().getDimensionPixelSize(com.android.wm.shell.R.dimen.dismiss_circle_size);
        float dimensionPixelSize2 = menuView.getResources().getDimensionPixelSize(com.android.wm.shell.R.dimen.dismiss_circle_small);
        dragToInteractAnimationController.mMinInteractSize = dimensionPixelSize2;
        dragToInteractAnimationController.mSizePercent = dimensionPixelSize2 / dimensionPixelSize;
        MenuAnimationController menuAnimationController = this.mMenuAnimationController;
        Iterator<DynamicAnimation.ViewProperty> it = menuAnimationController.mPositionAnimations.keySet().iterator();
        while (it.hasNext()) {
            menuAnimationController.cancelAnimation(it.next());
        }
        PointF pointF = menuAnimationController.mAnimationEndPosition;
        MenuView menuView2 = menuAnimationController.mMenuView;
        float f = pointF.x;
        menuView2.setTranslationX(f);
        menuAnimationController.mAnimationEndPosition.x = f;
        float f2 = pointF.y;
        menuView2.setTranslationY(f2);
        menuAnimationController.mAnimationEndPosition.y = f2;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        MenuView menuView = this.mMenuView;
        menuView.setVisibility(8);
        menuView.mBoundsInParent.setEmpty();
        menuView.mMenuViewModel.getPercentagePositionData().removeObserver(menuView.mPercentagePositionObserver);
        menuView.mMenuViewModel.getFadeEffectInfoData().removeObserver(menuView.mFadeEffectInfoObserver);
        menuView.mMenuViewModel.getTargetFeaturesData().removeObserver(menuView.mTargetFeaturesObserver);
        menuView.mMenuViewModel.getSizeTypeData().removeObserver(menuView.mSizeTypeObserver);
        menuView.mMenuViewModel.getMoveToTuckedData().removeObserver(menuView.mMoveToTuckedObserver);
        menuView.mMenuViewModel.getHearingDeviceStatusData().removeObserver(menuView.mHearingDeviceStatusObserver);
        menuView.mMenuViewModel.getHearingDeviceTargetIndexData().removeObserver(menuView.mHearingDeviceTargetIndexObserver);
        MenuInfoRepository menuInfoRepository = menuView.mMenuViewModel.mInfoRepository;
        menuInfoRepository.mContext.getContentResolver().unregisterContentObserver(menuInfoRepository.mMenuTargetFeaturesContentObserver);
        menuInfoRepository.mContext.getContentResolver().unregisterContentObserver(menuInfoRepository.mMenuSizeContentObserver);
        menuInfoRepository.mContext.getContentResolver().unregisterContentObserver(menuInfoRepository.mMenuFadeOutContentObserver);
        menuInfoRepository.mContext.unregisterComponentCallbacks(menuInfoRepository.mComponentCallbacks);
        menuInfoRepository.mAccessibilityManager.removeAccessibilityServicesStateChangeListener(menuInfoRepository.mA11yServicesStateChangeListener);
        if (menuInfoRepository.mHearingAidDeviceManager != null) {
            HearingAidDeviceManager.mConnectionStatusListeners.remove(menuInfoRepository.mHearingDeviceStatusListener);
        }
        menuView.getViewTreeObserver().removeOnComputeInternalInsetsListener(menuView);
        menuView.getViewTreeObserver().removeOnDrawListener(menuView.mSystemGestureExcludeUpdater);
        AccessibilityTargetAdapter accessibilityTargetAdapter = menuView.mAdapter;
        Magnification magnification = accessibilityTargetAdapter.mMagnification;
        ((MagnificationImpl) magnification).mEnabledListeners.remove(accessibilityTargetAdapter.mMagnificationEnabledListener);
        setOnClickListener(null);
        setOnApplyWindowInsetsListener(null);
        getViewTreeObserver().removeOnComputeInternalInsetsListener(this);
        this.mMenuViewModel.getDockTooltipVisibilityData().removeObserver(this.mDockTooltipObserver);
        this.mMenuViewModel.getMigrationTooltipVisibilityData().removeObserver(this.mMigrationTooltipObserver);
        this.mMenuViewModel.getPositionData().removeObserver(this.mPositionObserver);
        this.mHandler.removeCallbacksAndMessages(null);
        getContext().unregisterComponentCallbacks(this);
        this.mNavigationModeController.removeListener(this.mNavigationModeChangedListender);
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        MenuView menuView = this.mMenuView;
        int x = (int) motionEvent.getX();
        int y = (int) motionEvent.getY();
        if (!menuView.mIsMoveToTucked || !menuView.mBoundsInParent.contains(x, y)) {
            return super.onInterceptTouchEvent(motionEvent);
        }
        menuView.mMenuAnimationController.fadeInNowIfEnabled();
        menuView.mMenuAnimationController.moveOutEdgeAndShow();
        menuView.mMenuAnimationController.fadeOutIfEnabled();
        return true;
    }

    @Override // android.content.ComponentCallbacks
    public final void onLowMemory() {
    }

    public final void removeTooltip(MenuEduTooltipView menuEduTooltipView) {
        if (menuEduTooltipView.getTag().equals("migration")) {
            this.mMenuViewModel.mInfoRepository.mSecureSettings.putIntForUser("accessibility_floating_menu_migration_tooltip_prompt", 0, -2);
        }
        if (menuEduTooltipView.getTag().equals("dock")) {
            Prefs.putBoolean(this.mMenuViewModel.mInfoRepository.mCurrentUserContext, "HasSeenAccessibilityFloatingMenuDockTooltip", true);
            this.mMenuView.clearAnimation();
            this.mShouldShowDockTooltip = false;
        }
        removeView(menuEduTooltipView);
        this.mMenuListViewTouchHandler.setOnActionDownEndListener(null);
        this.mEduTooltipView = Optional.empty();
        setClickable(false);
    }

    public final void undo() {
        this.mHandler.removeCallbacksAndMessages(null);
        this.mMessageView.setVisibility(8);
        this.mMenuView.onEdgeChanged();
        this.mMenuView.onPositionChanged(false);
        this.mMenuView.setVisibility(0);
        MenuView menuView = this.mMenuAnimationController.mMenuView;
        menuView.animate().cancel();
        menuView.animate().scaleX(1.0f).scaleY(1.0f).alpha(1.0f).translationY(menuView.getTranslationY()).start();
    }
}

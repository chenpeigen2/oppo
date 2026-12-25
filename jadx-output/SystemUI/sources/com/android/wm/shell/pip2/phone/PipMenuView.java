package com.android.wm.shell.pip2.phone;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.annotation.NonNull;
import android.annotation.Nullable;
import android.app.ActivityManager;
import android.app.PendingIntent;
import android.app.RemoteAction;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.Icon;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.UserHandle;
import android.util.Pair;
import android.util.Property;
import android.util.Size;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import com.android.internal.protolog.ProtoLogImpl_938057023;
import com.android.wm.shell.R;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.common.pip.PipUiEventLogger;
import com.android.wm.shell.common.pip.PipUtils;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import com.android.wm.shell.shared.animation.Interpolators;
import com.android.wm.shell.startingsurface.OplusShellStartingWindowUtils;
import com.oplus.multiapp.OplusMultiAppManager;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public class PipMenuView extends FrameLayout {
    private static final int ANIMATION_HIDE_DURATION_MS = 125;
    private static final int ANIMATION_NONE_DURATION_MS = 0;
    public static final int ANIM_TYPE_DISMISS = 2;
    public static final int ANIM_TYPE_HIDE = 1;
    public static final int ANIM_TYPE_NONE = 0;
    private static final float DISABLED_ACTION_ALPHA = 0.54f;
    private static final int INITIAL_DISMISS_DELAY = 3500;
    private static final float MENU_BACKGROUND_ALPHA = 0.54f;
    private static final long MENU_SHOW_ON_EXPAND_START_DELAY = 30;
    private static final int POST_INTERACTION_DISMISS_DELAY = 2000;
    private static final String TAG = "PipMenuView";
    private AccessibilityManager mAccessibilityManager;
    private final List<RemoteAction> mActions;
    private LinearLayout mActionsGroup;
    private boolean mAllowMenuTimeout;
    private boolean mAllowTouches;
    private Drawable mBackgroundDrawable;
    private int mBetweenActionPaddingLand;
    private RemoteAction mCloseAction;
    private Context mContextForUser;
    private final PhonePipMenuController mController;
    private boolean mDidLastShowMenuResize;
    protected View mDismissButton;
    private int mDismissFadeOutDurationMs;
    private final Runnable mHideMenuRunnable;
    private ShellExecutor mMainExecutor;
    private Handler mMainHandler;
    private ValueAnimator.AnimatorUpdateListener mMenuBgUpdateListener;
    private View mMenuContainer;
    private AnimatorSet mMenuContainerAnimator;
    private int mMenuState;
    private final int mPipForceCloseDelay;
    private final PipUiEventLogger mPipUiEventLogger;
    protected View mSettingsButton;
    protected View mTopEndContainer;
    protected View mViewRoot;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    @Retention(RetentionPolicy.SOURCE)
    public @interface AnimationType {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PipMenuView(Context context, PhonePipMenuController phonePipMenuController, ShellExecutor shellExecutor, Handler handler, PipUiEventLogger pipUiEventLogger) {
        super(context, null, 0);
        int i = 0;
        this.mAllowMenuTimeout = true;
        this.mAllowTouches = true;
        this.mActions = new ArrayList();
        this.mMenuBgUpdateListener = new ValueAnimator.AnimatorUpdateListener() { // from class: com.android.wm.shell.pip2.phone.PipMenuView.1
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                PipMenuView.this.mBackgroundDrawable.setAlpha((int) (((Float) valueAnimator.getAnimatedValue()).floatValue() * 0.54f * 255.0f));
            }
        };
        PipMenuView$$ExternalSyntheticLambda0 pipMenuView$$ExternalSyntheticLambda0 = new PipMenuView$$ExternalSyntheticLambda0(i);
        pipMenuView$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.mHideMenuRunnable = pipMenuView$$ExternalSyntheticLambda0;
        ((FrameLayout) this).mContext = context;
        this.mController = phonePipMenuController;
        this.mMainExecutor = shellExecutor;
        this.mMainHandler = handler;
        this.mPipUiEventLogger = pipUiEventLogger;
        this.mAccessibilityManager = (AccessibilityManager) context.getSystemService(AccessibilityManager.class);
        FrameLayout.inflate(context, R.layout.pip_menu, this);
        this.mPipForceCloseDelay = context.getResources().getInteger(R.integer.config_pipForceCloseDelay);
        Drawable drawable = ((FrameLayout) this).mContext.getDrawable(R.drawable.pip_menu_background);
        this.mBackgroundDrawable = drawable;
        drawable.setAlpha(0);
        View viewFindViewById = findViewById(R.id.background);
        this.mViewRoot = viewFindViewById;
        viewFindViewById.setBackground(this.mBackgroundDrawable);
        View viewFindViewById2 = findViewById(R.id.menu_container);
        this.mMenuContainer = viewFindViewById2;
        viewFindViewById2.setAlpha(0.0f);
        this.mTopEndContainer = findViewById(R.id.top_end_container);
        View viewFindViewById3 = findViewById(R.id.settings);
        this.mSettingsButton = viewFindViewById3;
        viewFindViewById3.setAlpha(0.0f);
        View view = this.mSettingsButton;
        PipMenuView$$ExternalSyntheticLambda1 pipMenuView$$ExternalSyntheticLambda1 = new PipMenuView$$ExternalSyntheticLambda1(i);
        pipMenuView$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        view.setOnClickListener(pipMenuView$$ExternalSyntheticLambda1);
        View viewFindViewById4 = findViewById(R.id.dismiss);
        this.mDismissButton = viewFindViewById4;
        viewFindViewById4.setAlpha(0.0f);
        View view2 = this.mDismissButton;
        PipMenuView$$ExternalSyntheticLambda1 pipMenuView$$ExternalSyntheticLambda12 = new PipMenuView$$ExternalSyntheticLambda1(1);
        pipMenuView$$ExternalSyntheticLambda12.f$0 = this;
        VarHandle.storeStoreFence();
        view2.setOnClickListener(pipMenuView$$ExternalSyntheticLambda12);
        View viewFindViewById5 = findViewById(R.id.expand_button);
        PipMenuView$$ExternalSyntheticLambda1 pipMenuView$$ExternalSyntheticLambda13 = new PipMenuView$$ExternalSyntheticLambda1(2);
        pipMenuView$$ExternalSyntheticLambda13.f$0 = this;
        VarHandle.storeStoreFence();
        viewFindViewById5.setOnClickListener(pipMenuView$$ExternalSyntheticLambda13);
        this.mActionsGroup = (LinearLayout) findViewById(R.id.actions_group);
        this.mBetweenActionPaddingLand = getResources().getDimensionPixelSize(R.dimen.pip_between_action_padding_land);
        this.mDismissFadeOutDurationMs = context.getResources().getInteger(R.integer.config_pipExitAnimationDuration);
        initAccessibility();
        setContextForUser();
    }

    private void cancelDelayedHide() {
        this.mMainExecutor.removeCallbacks(this.mHideMenuRunnable);
    }

    private void dismissPip() {
        if (this.mMenuState != 0) {
            this.mController.onPipDismiss();
            this.mPipUiEventLogger.log(PipUiEventLogger.PipUiEventEnum.PICTURE_IN_PICTURE_TAP_TO_REMOVE);
        }
    }

    private void expandPip() {
        PhonePipMenuController phonePipMenuController = this.mController;
        Objects.requireNonNull(phonePipMenuController);
        PipMenuView$$ExternalSyntheticLambda0 pipMenuView$$ExternalSyntheticLambda0 = new PipMenuView$$ExternalSyntheticLambda0(3);
        pipMenuView$$ExternalSyntheticLambda0.f$0 = phonePipMenuController;
        VarHandle.storeStoreFence();
        hideMenu(pipMenuView$$ExternalSyntheticLambda0, false, true, OplusShellStartingWindowUtils.HIGH_PERFORMANCE_ANIM_LEVEL ? 1 : 0);
        this.mPipUiEventLogger.log(PipUiEventLogger.PipUiEventEnum.PICTURE_IN_PICTURE_EXPAND_TO_FULLSCREEN);
    }

    private long getFadeOutDuration(int i) {
        if (i == 0) {
            return 0L;
        }
        if (i == 1) {
            return 125L;
        }
        if (i == 2) {
            return this.mDismissFadeOutDurationMs;
        }
        Path$$ExternalSyntheticBUOutline0.m$1(ListPopupWindow$$ExternalSyntheticOutline0.m(i, "Invalid animation type "));
        return 0L;
    }

    private void initAccessibility() {
        setAccessibilityDelegate(new View.AccessibilityDelegate() { // from class: com.android.wm.shell.pip2.phone.PipMenuView.2
            @Override // android.view.View.AccessibilityDelegate
            public void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfo accessibilityNodeInfo) {
                super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
                accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(16, PipMenuView.this.getResources().getString(R.string.pip_menu_title)));
            }

            @Override // android.view.View.AccessibilityDelegate
            public boolean performAccessibilityAction(View view, int i, Bundle bundle) {
                if (i == 16 && PipMenuView.this.mMenuState != 1) {
                    PipMenuView.this.mController.showMenu();
                }
                return super.performAccessibilityAction(view, i, bundle);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$0(View view) {
        if (view.getAlpha() != 0.0f) {
            showSettings();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$1(View view) {
        dismissPip();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$2(View view) {
        if (this.mMenuContainer.getAlpha() != 0.0f) {
            expandPip();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onActionViewClicked$7() {
        hideMenu();
        this.mController.onPipDismiss();
        this.mAllowTouches = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$showMenu$3() {
        AnimatorSet animatorSet = this.mMenuContainerAnimator;
        if (animatorSet == null) {
            return;
        }
        animatorSet.setStartDelay(MENU_SHOW_ON_EXPAND_START_DELAY);
        setVisibility(0);
        this.mMenuContainerAnimator.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$updateActionViews$4(View view, MotionEvent motionEvent) {
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$updateActionViews$5(PipMenuActionView pipMenuActionView, Drawable drawable) {
        if (drawable != null) {
            drawable.setTint(-1);
            pipMenuActionView.setImageDrawable(drawable);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$updateActionViews$6(RemoteAction remoteAction, boolean z, View view) throws PendingIntent.CanceledException {
        onActionViewClicked(remoteAction.getActionIntent(), z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void notifyMenuStateChangeFinish(int i) {
        this.mMenuState = i;
        this.mController.onMenuStateChangeFinish(i);
    }

    private void notifyMenuStateChangeStart(int i, boolean z, Runnable runnable) {
        this.mController.onMenuStateChangeStart(i, z, runnable);
    }

    private void onActionViewClicked(@NonNull PendingIntent pendingIntent, boolean z) throws PendingIntent.CanceledException {
        try {
            pendingIntent.send();
        } catch (PendingIntent.CanceledException e) {
            if (ProtoLogImpl_938057023.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[3]) {
                ProtoLogImpl_938057023.w(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, -3826937522772820080L, 0L, "PipMenuView", String.valueOf(e));
            }
        }
        if (z) {
            this.mPipUiEventLogger.log(PipUiEventLogger.PipUiEventEnum.PICTURE_IN_PICTURE_CUSTOM_CLOSE);
            this.mAllowTouches = false;
            ShellExecutor shellExecutor = this.mMainExecutor;
            PipMenuView$$ExternalSyntheticLambda0 pipMenuView$$ExternalSyntheticLambda0 = new PipMenuView$$ExternalSyntheticLambda0(2);
            pipMenuView$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            shellExecutor.executeDelayed(pipMenuView$$ExternalSyntheticLambda0, this.mPipForceCloseDelay);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void repostDelayedHide(int i) {
        int recommendedTimeoutMillis = this.mAccessibilityManager.getRecommendedTimeoutMillis(i, 5);
        this.mMainExecutor.removeCallbacks(this.mHideMenuRunnable);
        this.mMainExecutor.executeDelayed(this.mHideMenuRunnable, recommendedTimeoutMillis);
    }

    private void setContextForUser() {
        int currentUser = ActivityManager.getCurrentUser();
        int userId = ((FrameLayout) this).mContext.getUserId();
        Context context = ((FrameLayout) this).mContext;
        if (userId == currentUser) {
            this.mContextForUser = context;
            return;
        }
        try {
            this.mContextForUser = context.createPackageContextAsUser(context.getPackageName(), 4, new UserHandle(currentUser));
        } catch (PackageManager.NameNotFoundException e) {
            if (ProtoLogImpl_938057023.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[3]) {
                ProtoLogImpl_938057023.w(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, -6314794572421317034L, 20L, "PipMenuView", Long.valueOf(((FrameLayout) this).mContext.getUserId()), Long.valueOf(currentUser), String.valueOf(e));
            }
            this.mContextForUser = ((FrameLayout) this).mContext;
        }
    }

    private void showSettings() {
        Pair<ComponentName, Integer> topPipActivity = PipUtils.getTopPipActivity(((FrameLayout) this).mContext);
        if (topPipActivity.first != null) {
            Intent intent = new Intent("android.settings.PICTURE_IN_PICTURE_SETTINGS", Uri.fromParts("package", ((ComponentName) topPipActivity.first).getPackageName(), null));
            intent.setFlags(268468224);
            int iIntValue = ((Integer) topPipActivity.second).intValue();
            OplusMultiAppManager oplusMultiAppManager = OplusMultiAppManager.getInstance();
            if (oplusMultiAppManager != null && oplusMultiAppManager.isMultiAppUserId(iIntValue)) {
                iIntValue = ActivityManager.getCurrentUser();
            }
            ((FrameLayout) this).mContext.startActivityAsUser(intent, UserHandle.of(iIntValue));
            this.mPipUiEventLogger.log(PipUiEventLogger.PipUiEventEnum.PICTURE_IN_PICTURE_SHOW_SETTINGS);
        }
    }

    private void updateActionViews(int i, Rect rect) {
        ViewGroup viewGroup = (ViewGroup) findViewById(R.id.expand_container);
        ViewGroup viewGroup2 = (ViewGroup) findViewById(R.id.actions_container);
        viewGroup2.setOnTouchListener(new PipMenuView$$ExternalSyntheticLambda5());
        viewGroup.setVisibility(i == 1 ? 0 : 4);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) viewGroup.getLayoutParams();
        if (this.mActions.isEmpty() || i == 0) {
            viewGroup2.setVisibility(4);
            layoutParams.topMargin = 0;
            layoutParams.bottomMargin = 0;
        } else {
            viewGroup2.setVisibility(0);
            if (this.mActionsGroup != null) {
                LayoutInflater layoutInflaterFrom = LayoutInflater.from(((FrameLayout) this).mContext);
                while (this.mActionsGroup.getChildCount() < this.mActions.size()) {
                    this.mActionsGroup.addView((PipMenuActionView) layoutInflaterFrom.inflate(R.layout.pip2_menu_action, (ViewGroup) this.mActionsGroup, false));
                }
                int i2 = 0;
                while (true) {
                    int i3 = 8;
                    if (i2 >= this.mActionsGroup.getChildCount()) {
                        break;
                    }
                    View childAt = this.mActionsGroup.getChildAt(i2);
                    if (i2 < this.mActions.size()) {
                        i3 = 0;
                    }
                    childAt.setVisibility(i3);
                    i2++;
                }
                boolean z = rect != null && rect.width() > rect.height();
                int i4 = 0;
                while (i4 < this.mActions.size()) {
                    RemoteAction remoteAction = this.mActions.get(i4);
                    PipMenuActionView pipMenuActionView = (PipMenuActionView) this.mActionsGroup.getChildAt(i4);
                    RemoteAction remoteAction2 = this.mCloseAction;
                    boolean z2 = remoteAction2 != null && Objects.equals(remoteAction2.getActionIntent(), remoteAction.getActionIntent());
                    int type = remoteAction.getIcon().getType();
                    if (type == 4 || type == 6) {
                        pipMenuActionView.setImageDrawable(null);
                    } else {
                        Icon icon = remoteAction.getIcon();
                        Context context = this.mContextForUser;
                        PipMenuView$$ExternalSyntheticLambda6 pipMenuView$$ExternalSyntheticLambda6 = new PipMenuView$$ExternalSyntheticLambda6();
                        pipMenuView$$ExternalSyntheticLambda6.f$0 = pipMenuActionView;
                        VarHandle.storeStoreFence();
                        icon.loadDrawableAsync(context, pipMenuView$$ExternalSyntheticLambda6, this.mMainHandler);
                    }
                    pipMenuActionView.setCustomCloseBackgroundVisibility(z2 ? 0 : 8);
                    pipMenuActionView.setContentDescription(remoteAction.getContentDescription());
                    if (remoteAction.isEnabled()) {
                        PipMenuView$$ExternalSyntheticLambda7 pipMenuView$$ExternalSyntheticLambda7 = new PipMenuView$$ExternalSyntheticLambda7();
                        pipMenuView$$ExternalSyntheticLambda7.f$0 = this;
                        pipMenuView$$ExternalSyntheticLambda7.f$1 = remoteAction;
                        pipMenuView$$ExternalSyntheticLambda7.f$2 = z2;
                        VarHandle.storeStoreFence();
                        pipMenuActionView.setOnClickListener(pipMenuView$$ExternalSyntheticLambda7);
                    }
                    pipMenuActionView.setEnabled(remoteAction.isEnabled());
                    pipMenuActionView.setAlpha(remoteAction.isEnabled() ? 1.0f : 0.54f);
                    ((LinearLayout.LayoutParams) pipMenuActionView.getLayoutParams()).leftMargin = (!z || i4 <= 0) ? 0 : this.mBetweenActionPaddingLand;
                    i4++;
                }
            }
            layoutParams.topMargin = getResources().getDimensionPixelSize(R.dimen.pip_action_padding);
            layoutParams.bottomMargin = getResources().getDimensionPixelSize(R.dimen.pip_expand_container_edge_margin);
        }
        viewGroup.requestLayout();
    }

    @Override // android.view.View
    public boolean dispatchGenericMotionEvent(MotionEvent motionEvent) {
        if (this.mAllowMenuTimeout) {
            repostDelayedHide(2000);
        }
        return super.dispatchGenericMotionEvent(motionEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (!this.mAllowTouches) {
            return false;
        }
        if (this.mAllowMenuTimeout) {
            repostDelayedHide(2000);
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public void fadeOutMenu() {
        this.mMenuContainer.setAlpha(0.0f);
        this.mSettingsButton.setAlpha(0.0f);
        this.mDismissButton.setAlpha(0.0f);
    }

    public Size getEstimatedMinMenuSize() throws Resources.NotFoundException {
        return new Size(Math.max(2, this.mActions.size()) * getResources().getDimensionPixelSize(R.dimen.pip_action_size), getResources().getDimensionPixelSize(R.dimen.pip_expand_container_edge_margin) + getResources().getDimensionPixelSize(R.dimen.pip_action_padding) + getResources().getDimensionPixelSize(R.dimen.pip_expand_action_size));
    }

    public void hideMenu(final Runnable runnable, final boolean z, boolean z2, int i) {
        if (this.mMenuState != 0) {
            cancelDelayedHide();
            if (z) {
                notifyMenuStateChangeStart(0, z2, null);
            }
            this.mMenuContainerAnimator = new AnimatorSet();
            View view = this.mMenuContainer;
            Property property = View.ALPHA;
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, (Property<View, Float>) property, view.getAlpha(), 0.0f);
            objectAnimatorOfFloat.addUpdateListener(this.mMenuBgUpdateListener);
            View view2 = this.mSettingsButton;
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view2, (Property<View, Float>) property, view2.getAlpha(), 0.0f);
            View view3 = this.mDismissButton;
            this.mMenuContainerAnimator.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2, ObjectAnimator.ofFloat(view3, (Property<View, Float>) property, view3.getAlpha(), 0.0f));
            this.mMenuContainerAnimator.setInterpolator(Interpolators.ALPHA_OUT);
            this.mMenuContainerAnimator.setDuration(getFadeOutDuration(i));
            this.mMenuContainerAnimator.addListener(new AnimatorListenerAdapter() { // from class: com.android.wm.shell.pip2.phone.PipMenuView.4
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    PipMenuView.this.setVisibility(8);
                    if (z) {
                        PipMenuView.this.notifyMenuStateChangeFinish(0);
                    }
                    Runnable runnable2 = runnable;
                    if (runnable2 != null) {
                        runnable2.run();
                    }
                }
            });
            this.mMenuContainerAnimator.start();
        }
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyUp(int i, KeyEvent keyEvent) {
        if (i != 111) {
            return super.onKeyUp(i, keyEvent);
        }
        hideMenu();
        return true;
    }

    public void pokeMenu() {
        cancelDelayedHide();
    }

    public void setActions(Rect rect, @Nullable List<RemoteAction> list, @Nullable RemoteAction remoteAction) {
        this.mActions.clear();
        if (list != null && !list.isEmpty()) {
            this.mActions.addAll(list);
        }
        this.mCloseAction = remoteAction;
        int i = this.mMenuState;
        if (i == 1) {
            updateActionViews(i, rect);
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return true;
    }

    public void showMenu(final int i, Rect rect, final boolean z, boolean z2, boolean z3) {
        this.mAllowMenuTimeout = z;
        this.mDidLastShowMenuResize = z2;
        int i2 = this.mMenuState;
        if (i2 == i) {
            if (z) {
                repostDelayedHide(2000);
                return;
            }
            return;
        }
        int i3 = 1;
        this.mAllowTouches = !(z2 && (i2 == 1 || i == 1));
        cancelDelayedHide();
        AnimatorSet animatorSet = this.mMenuContainerAnimator;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        this.mMenuContainerAnimator = new AnimatorSet();
        View view = this.mMenuContainer;
        Property property = View.ALPHA;
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, (Property<View, Float>) property, view.getAlpha(), 1.0f);
        objectAnimatorOfFloat.addUpdateListener(this.mMenuBgUpdateListener);
        View view2 = this.mSettingsButton;
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view2, (Property<View, Float>) property, view2.getAlpha(), 1.0f);
        View view3 = this.mDismissButton;
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(view3, (Property<View, Float>) property, view3.getAlpha(), 1.0f);
        if (i == 1) {
            this.mMenuContainerAnimator.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2, objectAnimatorOfFloat3);
        }
        this.mMenuContainerAnimator.setInterpolator(Interpolators.ALPHA_IN);
        this.mMenuContainerAnimator.setDuration(125L);
        this.mMenuContainerAnimator.addListener(new AnimatorListenerAdapter() { // from class: com.android.wm.shell.pip2.phone.PipMenuView.3
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
                PipMenuView.this.mAllowTouches = true;
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                PipMenuView.this.mAllowTouches = true;
                PipMenuView.this.notifyMenuStateChangeFinish(i);
                if (z) {
                    PipMenuView.this.repostDelayedHide(PipMenuView.INITIAL_DISMISS_DELAY);
                }
            }
        });
        if (z3) {
            PipMenuView$$ExternalSyntheticLambda0 pipMenuView$$ExternalSyntheticLambda0 = new PipMenuView$$ExternalSyntheticLambda0(i3);
            pipMenuView$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            notifyMenuStateChangeStart(i, z2, pipMenuView$$ExternalSyntheticLambda0);
        } else {
            notifyMenuStateChangeStart(i, z2, null);
            setVisibility(0);
            this.mMenuContainerAnimator.start();
        }
        updateActionViews(i, rect);
    }

    public void hideMenu(Runnable runnable) {
        hideMenu(runnable, true, this.mDidLastShowMenuResize, 1);
    }

    public void hideMenu(boolean z, int i) {
        hideMenu(null, true, z, i);
    }

    public void hideMenu() {
        hideMenu(null);
    }
}

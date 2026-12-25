package com.oplus.systemui.qs.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.Rect;
import android.os.Handler;
import android.os.SystemClock;
import android.os.UserManager;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import android.widget.FrameLayout;
import com.android.systemui.Dependency;
import com.android.systemui.DependencyEx;
import com.android.systemui.ExpandHelper$$ExternalSyntheticOutline0;
import com.android.systemui.animation.view.LaunchableFrameLayout;
import com.android.systemui.plugins.ActivityStarter;
import com.android.systemui.plugins.qs.IQSSpotLightConfig;
import com.android.systemui.settings.UserTracker;
import com.android.systemui.statusbar.policy.KeyguardStateController;
import com.android.systemui.statusbar.policy.KeyguardStateControllerImpl;
import com.android.systemui.user.domain.interactor.UserSwitcherInteractor;
import com.oplus.systemui.qs.base.spotlight.SharedSpotLightEffect;
import com.oplus.systemui.qs.base.util.QsFastClickUtil;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.common.util.ThreadManager;
import com.oplusos.systemui.qs.util.QsStatisticUtil;
import java.lang.invoke.VarHandle;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public class OplusQSMultiUserSwitch extends LaunchableFrameLayout implements View.OnClickListener, IQSSpotLightConfig {
    public static final /* synthetic */ int $r8$clinit = 0;
    public final KeyguardStateController mKeyguardStateController;
    public long mShowUserSwitchDialogRequestTime;
    public AnonymousClass3 mShowUserSwitchDialogRunnable;
    public final int[] mTmpInt2;
    public UserSwitcherInteractor mUserInteractor;
    public final UserManager mUserManager;
    public AnonymousClass2 mUserStateChangedListener;
    public final UserTracker mUserTracker;
    public UserTracker.Callback mUserTrackerCallback;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.qs.widget.OplusQSMultiUserSwitch$2, reason: invalid class name */
    /* loaded from: classes8.dex */
    public final class AnonymousClass2 implements UserSwitcherInteractor.UserCallback {
        public /* synthetic */ OplusQSMultiUserSwitch this$0;

        @Override // com.android.systemui.user.domain.interactor.UserSwitcherInteractor.UserCallback
        public final void onUserStateChanged() {
            AnonymousClass3 anonymousClass3;
            OplusQSMultiUserSwitch oplusQSMultiUserSwitch = this.this$0;
            if (oplusQSMultiUserSwitch.mShowUserSwitchDialogRequestTime == 0) {
                return;
            }
            long jElapsedRealtime = SystemClock.elapsedRealtime() - oplusQSMultiUserSwitch.mShowUserSwitchDialogRequestTime;
            boolean z = jElapsedRealtime <= 1500;
            if (LogUtil.getNormalDebug()) {
                LogUtil.d(LogUtil.TAG_QS, "ColorMultiUserSwitch", "onUserStateChanged: keyguardIsShowing = " + ((KeyguardStateControllerImpl) oplusQSMultiUserSwitch.mKeyguardStateController).mShowing + ", timeDiff = " + jElapsedRealtime);
            }
            if (z && (anonymousClass3 = oplusQSMultiUserSwitch.mShowUserSwitchDialogRunnable) != null && !((KeyguardStateControllerImpl) oplusQSMultiUserSwitch.mKeyguardStateController).mShowing) {
                anonymousClass3.run();
            }
            oplusQSMultiUserSwitch.mShowUserSwitchDialogRequestTime = 0L;
            oplusQSMultiUserSwitch.mShowUserSwitchDialogRunnable = null;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.qs.widget.OplusQSMultiUserSwitch$3, reason: invalid class name */
    /* loaded from: classes8.dex */
    public final class AnonymousClass3 implements Runnable {
        public /* synthetic */ OplusQSMultiUserSwitch this$0;

        @Override // java.lang.Runnable
        public final void run() {
            Handler mainHandler = ThreadManager.getInstance().getMainHandler();
            OplusQSMultiUserSwitch$$ExternalSyntheticLambda0 oplusQSMultiUserSwitch$$ExternalSyntheticLambda0 = new OplusQSMultiUserSwitch$$ExternalSyntheticLambda0(1);
            oplusQSMultiUserSwitch$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            mainHandler.postDelayed(oplusQSMultiUserSwitch$$ExternalSyntheticLambda0, 0L);
        }
    }

    public OplusQSMultiUserSwitch(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mTmpInt2 = new int[2];
        this.mUserTracker = (UserTracker) Dependency.sDependency.getDependencyInner(UserTracker.class);
        this.mUserTrackerCallback = new AnonymousClass1();
        this.mUserStateChangedListener = null;
        this.mShowUserSwitchDialogRequestTime = 0L;
        this.mShowUserSwitchDialogRunnable = null;
        this.mUserManager = UserManager.get(getContext());
        this.mKeyguardStateController = (KeyguardStateController) Dependency.sDependency.getDependencyInner(KeyguardStateController.class);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        SharedSpotLightEffect.draw(this, canvas);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        SharedSpotLightEffect.onTouchEvent(this, motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // com.android.systemui.animation.view.LaunchableFrameLayout, com.android.systemui.animation.LaunchableView
    public /* bridge */ /* synthetic */ Rect getPaddingForLaunchAnimation() {
        return super.getPaddingForLaunchAnimation();
    }

    @Override // com.android.systemui.plugins.qs.IQSSpotLightConfig
    public int getSpotLightType() {
        return 1;
    }

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        AnonymousClass2 anonymousClass2;
        super.onAttachedToWindow();
        this.mUserTracker.addCallback(this.mUserTrackerCallback, ((FrameLayout) this).mContext.getMainExecutor());
        UserSwitcherInteractor userSwitcherInteractor = this.mUserInteractor;
        if (userSwitcherInteractor == null || (anonymousClass2 = this.mUserStateChangedListener) == null) {
            return;
        }
        userSwitcherInteractor.addCallback(anonymousClass2);
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (this.mUserInteractor != null) {
            if (QsFastClickUtil.isFastClick(QsFastClickUtil.TYPE_USERSWITCH)) {
                if (LogUtil.getNormalDebug()) {
                    LogUtil.d(LogUtil.TAG_QS, "ColorMultiUserSwitch", "onClick: fastClick");
                    return;
                }
                return;
            }
            int i = 0;
            View childAt = getChildCount() > 0 ? getChildAt(0) : this;
            childAt.getLocationInWindow(this.mTmpInt2);
            int[] iArr = this.mTmpInt2;
            iArr[0] = (childAt.getWidth() / 2) + iArr[0];
            int[] iArr2 = this.mTmpInt2;
            iArr2[1] = (childAt.getHeight() / 2) + iArr2[1];
            if (LogUtil.getNormalDebug()) {
                ExpandHelper$$ExternalSyntheticOutline0.m(LogUtil.TAG_QS, "ColorMultiUserSwitch", new StringBuilder("MultiUser button clicked keyguard state: "), ((KeyguardStateControllerImpl) this.mKeyguardStateController).mShowing);
            }
            QsStatisticUtil.collectShortcutsCenterEvent(getContext(), "user_click");
            if (!((KeyguardStateControllerImpl) this.mKeyguardStateController).mShowing) {
                UserSwitcherInteractor userSwitcherInteractor = this.mUserInteractor;
                if (userSwitcherInteractor != null) {
                    userSwitcherInteractor.showUserSwitcher(null, null, view);
                    return;
                }
                return;
            }
            ActivityStarter activityStarter = (ActivityStarter) DependencyEx.sDependency.getDependency(ActivityStarter.class);
            OplusQSMultiUserSwitch$$ExternalSyntheticLambda0 oplusQSMultiUserSwitch$$ExternalSyntheticLambda0 = new OplusQSMultiUserSwitch$$ExternalSyntheticLambda0(i);
            oplusQSMultiUserSwitch$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            activityStarter.postQSRunnableDismissingKeyguard(oplusQSMultiUserSwitch$$ExternalSyntheticLambda0);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        AnonymousClass2 anonymousClass2;
        super.onDetachedFromWindow();
        this.mUserTracker.removeCallback(this.mUserTrackerCallback);
        UserSwitcherInteractor userSwitcherInteractor = this.mUserInteractor;
        if (userSwitcherInteractor == null || (anonymousClass2 = this.mUserStateChangedListener) == null) {
            return;
        }
        userSwitcherInteractor.removeCallback(anonymousClass2);
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        setOnClickListener(this);
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName(Button.class.getName());
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(Button.class.getName());
    }

    public void setUserInteractor(UserSwitcherInteractor userSwitcherInteractor) {
        AnonymousClass2 anonymousClass2;
        this.mUserInteractor = userSwitcherInteractor;
        if (userSwitcherInteractor == null || (anonymousClass2 = this.mUserStateChangedListener) == null) {
            return;
        }
        userSwitcherInteractor.addCallback(anonymousClass2);
    }

    @Override // com.android.systemui.plugins.qs.IQSSpotLightConfig
    public void updateSpotLightPath(Path path, Object obj) {
        float fMin = Math.min(r12, r10) / 2.0f;
        path.addRoundRect(0.0f, 0.0f, getWidth(), getHeight(), fMin, fMin, Path.Direction.CW);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.qs.widget.OplusQSMultiUserSwitch$1, reason: invalid class name */
    public final class AnonymousClass1 implements UserTracker.Callback {
        @Override // com.android.systemui.settings.UserTracker.Callback
        public /* bridge */ /* synthetic */ void onBeforeUserSwitching(int i, Runnable runnable) {
            super.onBeforeUserSwitching(i, runnable);
        }

        @Override // com.android.systemui.settings.UserTracker.Callback
        public /* bridge */ /* synthetic */ void onProfilesChanged(List list) {
            super.onProfilesChanged(list);
        }

        @Override // com.android.systemui.settings.UserTracker.Callback
        public /* bridge */ /* synthetic */ void onUserChanging(int i, Context context) {
            super.onUserChanging(i, context);
        }

        @Override // com.android.systemui.settings.UserTracker.Callback
        public /* bridge */ /* synthetic */ void onUserChanging(int i, Context context, Runnable runnable) {
            super.onUserChanging(i, context, runnable);
        }
    }
}

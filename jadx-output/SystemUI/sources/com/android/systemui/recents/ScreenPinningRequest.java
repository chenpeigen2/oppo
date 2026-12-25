package com.android.systemui.recents;

import android.animation.ArgbEvaluator;
import android.animation.ValueAnimator;
import android.app.ActivityManager;
import android.app.ActivityTaskManager;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.Configuration;
import android.graphics.drawable.ColorDrawable;
import android.os.Binder;
import android.os.RemoteException;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.view.accessibility.AccessibilityManager;
import android.view.animation.DecelerateInterpolator;
import android.widget.FrameLayout;
import com.android.systemui.CoreStartable;
import com.android.systemui.DependencyEx;
import com.android.systemui.R;
import com.android.systemui.broadcast.BroadcastDispatcher;
import com.android.systemui.navigationbar.NavigationBarDependencyEx;
import com.android.systemui.navigationbar.NavigationBarViewControlEx;
import com.android.systemui.navigationbar.NavigationModeController;
import com.android.systemui.settings.UserTracker;
import com.android.systemui.statusbar.policy.ConfigurationController;
import com.android.systemui.util.leak.RotationUtils;
import com.heytap.accessory.constant.AFConstants;
import dagger.Lazy;
import java.lang.invoke.VarHandle;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public class ScreenPinningRequest implements View.OnClickListener, NavigationModeController.ModeChangedListener, CoreStartable, ConfigurationController.ConfigurationListener {
    public final AccessibilityManager mAccessibilityService;
    public final BroadcastDispatcher mBroadcastDispatcher;
    public final Context mContext;
    public int mNavBarMode;
    public NavigationBarViewControlEx mNavBarViewControlEx;
    public final Lazy mNavigationBarControllerLazy;
    public RequestWindowView mRequestWindow;
    public final UserTracker.Callback mUserChangedCallback;
    public final UserTracker mUserTracker;
    public final WindowManager mWindowManager;
    public int taskId;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class RequestWindowView extends FrameLayout {
        public final ColorDrawable mColor;
        public ViewGroup mLayout;
        public final AnonymousClass3 mReceiver;
        public final boolean mShowCancel;
        public final AnonymousClass2 mUpdateLayoutRunnable;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.recents.ScreenPinningRequest$RequestWindowView$1, reason: invalid class name */
        /* loaded from: classes6.dex */
        public final class AnonymousClass1 implements ValueAnimator.AnimatorUpdateListener {
            public /* synthetic */ RequestWindowView this$1;

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                this.this$1.mColor.setColor(((Integer) valueAnimator.getAnimatedValue()).intValue());
            }
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.recents.ScreenPinningRequest$RequestWindowView$2, reason: invalid class name */
        /* loaded from: classes6.dex */
        public final class AnonymousClass2 implements Runnable {
            public /* synthetic */ RequestWindowView this$1;

            @Override // java.lang.Runnable
            public final void run() {
                ViewGroup viewGroup = this.this$1.mLayout;
                if (viewGroup == null || viewGroup.getParent() == null) {
                    return;
                }
                RequestWindowView requestWindowView = this.this$1;
                ViewGroup viewGroup2 = requestWindowView.mLayout;
                ScreenPinningRequest screenPinningRequest = ScreenPinningRequest.this;
                int rotation = RequestWindowView.getRotation(((FrameLayout) requestWindowView).mContext);
                screenPinningRequest.getClass();
                viewGroup2.setLayoutParams(new FrameLayout.LayoutParams(-2, -2, rotation == 3 ? 19 : rotation == 1 ? 21 : 81));
            }
        }

        /* JADX WARN: Type inference failed for: r0v2, types: [com.android.systemui.recents.ScreenPinningRequest$RequestWindowView$3] */
        public RequestWindowView(Context context, boolean z) {
            super(context);
            ColorDrawable colorDrawable = new ColorDrawable(0);
            this.mColor = colorDrawable;
            AnonymousClass2 anonymousClass2 = new AnonymousClass2();
            anonymousClass2.this$1 = this;
            VarHandle.storeStoreFence();
            this.mUpdateLayoutRunnable = anonymousClass2;
            this.mReceiver = new BroadcastReceiver() { // from class: com.android.systemui.recents.ScreenPinningRequest.RequestWindowView.3
                @Override // android.content.BroadcastReceiver
                public final void onReceive(Context context2, Intent intent) {
                    if (intent.getAction().equals("android.intent.action.CONFIGURATION_CHANGED")) {
                        RequestWindowView requestWindowView = RequestWindowView.this;
                        requestWindowView.post(requestWindowView.mUpdateLayoutRunnable);
                    } else if (intent.getAction().equals("android.intent.action.SCREEN_OFF")) {
                        ScreenPinningRequest.this.clearPrompt();
                    }
                }
            };
            setClickable(true);
            setOnClickListener(ScreenPinningRequest.this);
            setBackground(colorDrawable);
            this.mShowCancel = z;
        }

        public static int getRotation(Context context) {
            if (context.getResources().getConfiguration().smallestScreenWidthDp >= 600) {
                return 0;
            }
            return RotationUtils.getRotation(context);
        }

        /* JADX WARN: Removed duplicated region for block: B:29:0x00ac  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void inflateView(int r12) {
            /*
                Method dump skipped, instructions count: 587
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.recents.ScreenPinningRequest.RequestWindowView.inflateView(int):void");
        }

        @Override // android.view.ViewGroup, android.view.View
        public final void onAttachedToWindow() {
            DisplayMetrics displayMetrics = new DisplayMetrics();
            ScreenPinningRequest.this.mWindowManager.getDefaultDisplay().getMetrics(displayMetrics);
            float f = displayMetrics.density;
            int rotation = getRotation(((FrameLayout) this).mContext);
            inflateView(rotation);
            int color = ((FrameLayout) this).mContext.getColor(R.color.screen_pinning_request_window_bg);
            if (ActivityManager.isHighEndGfx()) {
                this.mLayout.setAlpha(0.0f);
                ViewGroup viewGroup = this.mLayout;
                if (rotation == 3) {
                    viewGroup.setTranslationX(f * (-96.0f));
                } else if (rotation == 1) {
                    viewGroup.setTranslationX(f * 96.0f);
                } else {
                    viewGroup.setTranslationY(f * 96.0f);
                }
                this.mLayout.animate().alpha(1.0f).translationX(0.0f).translationY(0.0f).setDuration(300L).setInterpolator(new DecelerateInterpolator()).start();
                ValueAnimator valueAnimatorOfObject = ValueAnimator.ofObject(new ArgbEvaluator(), 0, Integer.valueOf(color));
                AnonymousClass1 anonymousClass1 = new AnonymousClass1();
                anonymousClass1.this$1 = this;
                VarHandle.storeStoreFence();
                valueAnimatorOfObject.addUpdateListener(anonymousClass1);
                valueAnimatorOfObject.setDuration(1000L);
                valueAnimatorOfObject.start();
            } else {
                this.mColor.setColor(color);
            }
            IntentFilter intentFilter = new IntentFilter("android.intent.action.CONFIGURATION_CHANGED");
            intentFilter.addAction("android.intent.action.SCREEN_OFF");
            ScreenPinningRequest.this.mBroadcastDispatcher.registerReceiver(this.mReceiver, intentFilter);
            ScreenPinningRequest screenPinningRequest = ScreenPinningRequest.this;
            screenPinningRequest.mUserTracker.addCallback(screenPinningRequest.mUserChangedCallback, ((FrameLayout) this).mContext.getMainExecutor());
        }

        public final void onConfigurationChanged() {
            removeAllViews();
            inflateView(getRotation(((FrameLayout) this).mContext));
        }

        @Override // android.view.ViewGroup, android.view.View
        public final void onDetachedFromWindow() {
            ScreenPinningRequest.this.mBroadcastDispatcher.unregisterReceiver(this.mReceiver);
            ScreenPinningRequest screenPinningRequest = ScreenPinningRequest.this;
            screenPinningRequest.mUserTracker.removeCallback(screenPinningRequest.mUserChangedCallback);
        }
    }

    public ScreenPinningRequest(Context context, NavigationModeController navigationModeController, Lazy lazy, BroadcastDispatcher broadcastDispatcher, UserTracker userTracker, WindowManager windowManager) {
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mUserChangedCallback = anonymousClass1;
        this.mContext = context;
        this.mNavigationBarControllerLazy = lazy;
        this.mAccessibilityService = (AccessibilityManager) context.getSystemService("accessibility");
        this.mWindowManager = windowManager;
        this.mNavBarMode = navigationModeController.addListener(this);
        this.mBroadcastDispatcher = broadcastDispatcher;
        this.mUserTracker = userTracker;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public NavigationBarViewControlEx getNavigationBarViewControlEx() {
        if (this.mNavBarViewControlEx == null) {
            this.mNavBarViewControlEx = ((NavigationBarDependencyEx) DependencyEx.sDependency.getDependency(NavigationBarDependencyEx.class)).getNarBarViewControlEx();
        }
        return this.mNavBarViewControlEx;
    }

    public final void clearPrompt() {
        RequestWindowView requestWindowView = this.mRequestWindow;
        if (requestWindowView != null) {
            this.mWindowManager.removeView(requestWindowView);
            this.mRequestWindow = null;
        }
    }

    public WindowManager.LayoutParams getWindowLayoutParams() {
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams(-1, -1, 2024, 264, -3);
        layoutParams.token = new Binder();
        layoutParams.privateFlags |= 16;
        layoutParams.setTitle("ScreenPinningConfirmation");
        layoutParams.gravity = AFConstants.ACTION_DEVICE_ACCEPTED;
        layoutParams.setFitInsetsTypes(0);
        return layoutParams;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (view.getId() == R.id.screen_pinning_ok_button || this.mRequestWindow == view) {
            try {
                ActivityTaskManager.getService().startSystemLockTaskMode(this.taskId);
            } catch (RemoteException unused) {
            }
        }
        clearPrompt();
    }

    @Override // com.android.systemui.statusbar.policy.ConfigurationController.ConfigurationListener
    public final void onConfigChanged(Configuration configuration) {
        RequestWindowView requestWindowView = this.mRequestWindow;
        if (requestWindowView != null) {
            requestWindowView.onConfigurationChanged();
        }
    }

    @Override // com.android.systemui.navigationbar.NavigationModeController.ModeChangedListener
    public final void onNavigationModeChanged(int i) {
        this.mNavBarMode = i;
    }

    public final void showPrompt(int i, boolean z) {
        try {
            clearPrompt();
        } catch (IllegalArgumentException unused) {
        }
        this.taskId = i;
        RequestWindowView requestWindowView = new RequestWindowView(this.mContext, z);
        this.mRequestWindow = requestWindowView;
        requestWindowView.setSystemUiVisibility(256);
        this.mWindowManager.addView(this.mRequestWindow, getWindowLayoutParams());
    }

    @Override // com.android.systemui.CoreStartable
    public final void start() {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.recents.ScreenPinningRequest$1, reason: invalid class name */
    public final class AnonymousClass1 implements UserTracker.Callback {
        public /* synthetic */ ScreenPinningRequest this$0;

        @Override // com.android.systemui.settings.UserTracker.Callback
        public /* bridge */ /* synthetic */ void onBeforeUserSwitching(int i, Runnable runnable) {
            super.onBeforeUserSwitching(i, runnable);
        }

        @Override // com.android.systemui.settings.UserTracker.Callback
        public /* bridge */ /* synthetic */ void onProfilesChanged(List list) {
            super.onProfilesChanged(list);
        }

        @Override // com.android.systemui.settings.UserTracker.Callback
        public final void onUserChanged(int i, Context context) {
            this.this$0.clearPrompt();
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

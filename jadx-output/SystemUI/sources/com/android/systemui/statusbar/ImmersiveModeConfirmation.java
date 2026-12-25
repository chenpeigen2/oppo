package com.android.systemui.statusbar;

import android.R;
import android.animation.ArgbEvaluator;
import android.animation.ValueAnimator;
import android.app.ActivityManager;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.Resources;
import android.database.ContentObserver;
import android.graphics.Insets;
import android.graphics.Rect;
import android.graphics.Region;
import android.graphics.drawable.ColorDrawable;
import android.hardware.biometrics.IBiometricContextListener;
import android.hardware.fingerprint.IUdfpsRefreshRateRequestCallback;
import android.os.Binder;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.Message;
import android.os.RemoteException;
import android.os.ServiceManager;
import android.os.UserManager;
import android.provider.Settings;
import android.service.vr.IVrManager;
import android.service.vr.IVrStateCallbacks;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.Display;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.WindowInsets;
import android.view.WindowManager;
import android.view.animation.AnimationUtils;
import android.view.animation.Interpolator;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import com.android.systemui.CoreStartable;
import com.android.systemui.communal.widgets.CommunalWidgetHost$$ExternalSyntheticOutline0;
import com.android.systemui.shared.system.TaskStackChangeListener;
import com.android.systemui.shared.system.TaskStackChangeListeners;
import com.android.systemui.statusbar.CommandQueue;
import com.android.systemui.util.settings.SecureSettings;
import com.android.systemui.utils.windowmanager.WindowManagerProvider;
import com.android.systemui.utils.windowmanager.WindowManagerProviderImpl;
import com.oplus.flexibletask.utils.FlexibleUtils;
import java.lang.invoke.VarHandle;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public class ImmersiveModeConfirmation implements CoreStartable, CommandQueue.Callbacks, TaskStackChangeListener {
    public static boolean sConfirmed;
    public final Handler mBackgroundHandler;
    public ClingWindowView mClingWindow;
    public final CommandQueue mCommandQueue;
    public final AnonymousClass3 mConfirm;
    public AnonymousClass1 mContentObserver;
    public final Context mDisplayContext;
    public boolean mNavBarEmpty;
    public final SecureSettings mSecureSettings;
    public final Context mSysUiContext;
    public WindowManager mWindowManager;
    public final WindowManagerProvider mWindowManagerProvider;
    public final H mHandler = new H(Looper.getMainLooper());
    public long mShowDelayMs = 0;
    public final IBinder mWindowToken = new Binder();
    public int mWindowContextRootDisplayAreaId = -1;
    public boolean mVrModeEnabled = false;
    public boolean mCanSystemBarsBeShownByUser = true;
    public int mLockTaskState = 0;
    public final IVrStateCallbacks mVrStateCallbacks = new IVrStateCallbacks.Stub() { // from class: com.android.systemui.statusbar.ImmersiveModeConfirmation.2
        public void onVrStateChanged(boolean z) {
            ImmersiveModeConfirmation immersiveModeConfirmation = ImmersiveModeConfirmation.this;
            immersiveModeConfirmation.mVrModeEnabled = z;
            if (z) {
                immersiveModeConfirmation.mHandler.removeMessages(1);
                ImmersiveModeConfirmation.this.mHandler.sendEmptyMessage(2);
            }
        }
    };

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.ImmersiveModeConfirmation$3, reason: invalid class name */
    /* loaded from: classes3.dex */
    public final class AnonymousClass3 implements Runnable {
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ Object this$0;

        public /* synthetic */ AnonymousClass3(int i) {
            this.$r8$classId = i;
        }

        @Override // java.lang.Runnable
        public final void run() {
            switch (this.$r8$classId) {
                case 0:
                    if (!ImmersiveModeConfirmation.sConfirmed) {
                        ImmersiveModeConfirmation.sConfirmed = true;
                        try {
                            Settings.Secure.putStringForUser(((ImmersiveModeConfirmation) this.this$0).mDisplayContext.getContentResolver(), "immersive_mode_confirmations", "confirmed", -2);
                        } catch (Throwable th) {
                            Log.w("ImmersiveModeConfirm", "Error saving confirmations, sConfirmed=" + ImmersiveModeConfirmation.sConfirmed, th);
                        }
                    }
                    ((ImmersiveModeConfirmation) this.this$0).handleHide$1();
                    break;
                default:
                    ViewGroup viewGroup = ((ClingWindowView) this.this$0).mClingLayout;
                    if (viewGroup != null && viewGroup.getParent() != null) {
                        ClingWindowView clingWindowView = (ClingWindowView) this.this$0;
                        clingWindowView.mClingLayout.setLayoutParams(ImmersiveModeConfirmation.this.getBubbleLayoutParams());
                        break;
                    }
                    break;
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public final class ClingWindowView extends FrameLayout {
        public ViewGroup mClingLayout;
        public final ColorDrawable mColor;
        public ValueAnimator mColorAnim;
        public final Runnable mConfirm;
        public final AnonymousClass2 mInsetsListener;
        public final Interpolator mInterpolator;
        public final AnonymousClass3 mReceiver;
        public final AnonymousClass3 mUpdateLayoutRunnable;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.statusbar.ImmersiveModeConfirmation$ClingWindowView$2, reason: invalid class name */
        public final class AnonymousClass2 implements ViewTreeObserver.OnComputeInternalInsetsListener {
            public int[] mTmpInt2;
            public /* synthetic */ ClingWindowView this$1;

            public final void onComputeInternalInsets(ViewTreeObserver.InternalInsetsInfo internalInsetsInfo) {
                this.this$1.mClingLayout.getLocationInWindow(this.mTmpInt2);
                internalInsetsInfo.setTouchableInsets(3);
                Region region = internalInsetsInfo.touchableRegion;
                int[] iArr = this.mTmpInt2;
                int i = iArr[0];
                region.set(i, iArr[1], this.this$1.mClingLayout.getWidth() + i, this.this$1.mClingLayout.getHeight() + this.mTmpInt2[1]);
            }
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.statusbar.ImmersiveModeConfirmation$ClingWindowView$4, reason: invalid class name */
        public final class AnonymousClass4 implements View.OnClickListener {
            public /* synthetic */ ClingWindowView this$1;

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.this$1.mConfirm.run();
            }
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.statusbar.ImmersiveModeConfirmation$ClingWindowView$5, reason: invalid class name */
        public final class AnonymousClass5 implements Runnable {
            public /* synthetic */ ClingWindowView this$1;
            public /* synthetic */ View val$cling;

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            /* renamed from: com.android.systemui.statusbar.ImmersiveModeConfirmation$ClingWindowView$5$1, reason: invalid class name */
            public final class AnonymousClass1 implements ValueAnimator.AnimatorUpdateListener {
                public /* synthetic */ AnonymousClass5 this$2;

                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    this.this$2.this$1.mColor.setColor(((Integer) valueAnimator.getAnimatedValue()).intValue());
                }
            }

            @Override // java.lang.Runnable
            public final void run() {
                this.val$cling.animate().alpha(1.0f).translationY(0.0f).setDuration(250L).setInterpolator(this.this$1.mInterpolator).withLayer().start();
                this.this$1.mColorAnim = ValueAnimator.ofObject(new ArgbEvaluator(), 0, Integer.MIN_VALUE);
                ValueAnimator valueAnimator = this.this$1.mColorAnim;
                AnonymousClass1 anonymousClass1 = new AnonymousClass1();
                anonymousClass1.this$2 = this;
                VarHandle.storeStoreFence();
                valueAnimator.addUpdateListener(anonymousClass1);
                this.this$1.mColorAnim.setDuration(250L);
                ClingWindowView clingWindowView = this.this$1;
                clingWindowView.mColorAnim.setInterpolator(clingWindowView.mInterpolator);
                this.this$1.mColorAnim.start();
            }
        }

        /* JADX WARN: Type inference failed for: r4v4, types: [com.android.systemui.statusbar.ImmersiveModeConfirmation$ClingWindowView$3] */
        public ClingWindowView(Context context, AnonymousClass3 anonymousClass3) {
            super(context);
            ColorDrawable colorDrawable = new ColorDrawable(0);
            this.mColor = colorDrawable;
            AnonymousClass3 anonymousClass32 = new AnonymousClass3(1);
            anonymousClass32.this$0 = this;
            VarHandle.storeStoreFence();
            this.mUpdateLayoutRunnable = anonymousClass32;
            AnonymousClass2 anonymousClass2 = new AnonymousClass2();
            anonymousClass2.this$1 = this;
            anonymousClass2.mTmpInt2 = new int[2];
            VarHandle.storeStoreFence();
            this.mInsetsListener = anonymousClass2;
            this.mReceiver = new BroadcastReceiver() { // from class: com.android.systemui.statusbar.ImmersiveModeConfirmation.ClingWindowView.3
                @Override // android.content.BroadcastReceiver
                public final void onReceive(Context context2, Intent intent) {
                    if (intent.getAction().equals("android.intent.action.CONFIGURATION_CHANGED")) {
                        ClingWindowView clingWindowView = ClingWindowView.this;
                        clingWindowView.post(clingWindowView.mUpdateLayoutRunnable);
                    }
                }
            };
            this.mConfirm = anonymousClass3;
            setBackground(colorDrawable);
            setImportantForAccessibility(2);
            this.mInterpolator = AnimationUtils.loadInterpolator(((FrameLayout) this).mContext, R.interpolator.linear_out_slow_in);
        }

        @Override // android.view.View
        public final WindowInsets onApplyWindowInsets(WindowInsets windowInsets) {
            int width = getWidth();
            int clingWindowWidth = ImmersiveModeConfirmation.this.getClingWindowWidth();
            Rect boundingRectTop = windowInsets.getDisplayCutout() != null ? windowInsets.getDisplayCutout().getBoundingRectTop() : new Rect();
            int i = clingWindowWidth / 2;
            boolean zIntersects = boundingRectTop.intersects(width - i, 0, i + width, boundingRectTop.bottom);
            if (clingWindowWidth < 0 || (width > 0 && zIntersects)) {
                View viewFindViewById = findViewById(com.android.systemui.R.id.immersive_cling_icon);
                RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) viewFindViewById.getLayoutParams();
                layoutParams.topMargin = boundingRectTop.bottom;
                viewFindViewById.setLayoutParams(layoutParams);
            }
            return new WindowInsets.Builder(windowInsets).setInsets(WindowInsets.Type.systemBars(), Insets.NONE).build();
        }

        @Override // android.view.ViewGroup, android.view.View
        public final void onAttachedToWindow() {
            super.onAttachedToWindow();
            DisplayMetrics displayMetrics = new DisplayMetrics();
            ((FrameLayout) this).mContext.getDisplay().getMetrics(displayMetrics);
            float f = displayMetrics.density;
            getViewTreeObserver().addOnComputeInternalInsetsListener(this.mInsetsListener);
            ViewGroup viewGroup = (ViewGroup) View.inflate(ImmersiveModeConfirmation.this.mSysUiContext, com.android.systemui.R.layout.immersive_mode_cling, null);
            this.mClingLayout = viewGroup;
            Button button = (Button) viewGroup.findViewById(com.android.systemui.R.id.ok);
            AnonymousClass4 anonymousClass4 = new AnonymousClass4();
            anonymousClass4.this$1 = this;
            VarHandle.storeStoreFence();
            button.setOnClickListener(anonymousClass4);
            addView(this.mClingLayout, ImmersiveModeConfirmation.this.getBubbleLayoutParams());
            if (ActivityManager.isHighEndGfx()) {
                ViewGroup viewGroup2 = this.mClingLayout;
                viewGroup2.setAlpha(0.0f);
                viewGroup2.setTranslationY(f * (-96.0f));
                AnonymousClass5 anonymousClass5 = new AnonymousClass5();
                anonymousClass5.this$1 = this;
                anonymousClass5.val$cling = viewGroup2;
                VarHandle.storeStoreFence();
                postOnAnimation(anonymousClass5);
            } else {
                this.mColor.setColor(Integer.MIN_VALUE);
            }
            ((FrameLayout) this).mContext.registerReceiver(this.mReceiver, new IntentFilter("android.intent.action.CONFIGURATION_CHANGED"));
        }

        @Override // android.view.ViewGroup, android.view.View
        public final void onDetachedFromWindow() {
            ((FrameLayout) this).mContext.unregisterReceiver(this.mReceiver);
        }

        @Override // android.view.View
        public final boolean onTouchEvent(MotionEvent motionEvent) {
            return true;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public final class H extends Handler {
        public H(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            int i = message.what;
            ImmersiveModeConfirmation immersiveModeConfirmation = ImmersiveModeConfirmation.this;
            if (i == 1) {
                ImmersiveModeConfirmation.m6698$$Nest$mhandleShow(immersiveModeConfirmation, message.arg1);
            } else {
                if (i != 2) {
                    return;
                }
                immersiveModeConfirmation.handleHide$1();
            }
        }
    }

    /* renamed from: -$$Nest$mhandleShow, reason: not valid java name */
    public static void m6698$$Nest$mhandleShow(ImmersiveModeConfirmation immersiveModeConfirmation, int i) {
        if (immersiveModeConfirmation.mClingWindow != null) {
            if (i == immersiveModeConfirmation.mWindowContextRootDisplayAreaId) {
                return;
            } else {
                immersiveModeConfirmation.handleHide$1();
            }
        }
        immersiveModeConfirmation.mClingWindow = immersiveModeConfirmation.new ClingWindowView(immersiveModeConfirmation.mDisplayContext, immersiveModeConfirmation.mConfirm);
        WindowManager.LayoutParams clingWindowLayoutParams = immersiveModeConfirmation.getClingWindowLayoutParams();
        try {
            WindowManager windowManager = null;
            Bundle bundleM = null;
            if (immersiveModeConfirmation.mWindowManager == null) {
                if (i != -1) {
                    bundleM = CommunalWidgetHost$$ExternalSyntheticOutline0.m(i, "root_display_area_id");
                }
                immersiveModeConfirmation.mWindowContextRootDisplayAreaId = i;
                windowManager = ((WindowManagerProviderImpl) immersiveModeConfirmation.mWindowManagerProvider).getWindowManager(immersiveModeConfirmation.mDisplayContext.createWindowContext(FlexibleUtils.FLEXIBLE_TASK_EXIT_ALL_FOR_THERMAL_EVENT, bundleM));
                immersiveModeConfirmation.mWindowManager = windowManager;
            } else {
                Path$$ExternalSyntheticBUOutline0.m$1("Must not create a new WindowManager while there is an existing one");
            }
            windowManager.addView(immersiveModeConfirmation.mClingWindow, clingWindowLayoutParams);
        } catch (WindowManager.InvalidDisplayException e) {
            Log.w("ImmersiveModeConfirm", "Fail to show the immersive confirmation window because of " + e);
        }
    }

    public ImmersiveModeConfirmation(Context context, CommandQueue commandQueue, SecureSettings secureSettings, Handler handler, WindowManagerProvider windowManagerProvider) {
        AnonymousClass3 anonymousClass3 = new AnonymousClass3(0);
        anonymousClass3.this$0 = this;
        VarHandle.storeStoreFence();
        this.mConfirm = anonymousClass3;
        this.mSysUiContext = context;
        Display display = context.getDisplay();
        this.mDisplayContext = display.getDisplayId() != 0 ? context.createDisplayContext(display) : context;
        this.mCommandQueue = commandQueue;
        this.mSecureSettings = secureSettings;
        this.mBackgroundHandler = handler;
        this.mWindowManagerProvider = windowManagerProvider;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public FrameLayout.LayoutParams getBubbleLayoutParams() {
        return new FrameLayout.LayoutParams(getClingWindowWidth(), -2, 49);
    }

    private WindowManager.LayoutParams getClingWindowLayoutParams() {
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams(-1, -1, FlexibleUtils.FLEXIBLE_TASK_EXIT_ALL_FOR_THERMAL_EVENT, 16777504, -3);
        layoutParams.setFitInsetsTypes(layoutParams.getFitInsetsTypes() & (~WindowInsets.Type.statusBars()));
        layoutParams.layoutInDisplayCutoutMode = 3;
        layoutParams.privateFlags |= 537002000;
        layoutParams.setTitle("ImmersiveModeConfirmation");
        layoutParams.accessibilityTitle = this.mSysUiContext.getString(com.android.systemui.R.string.immersive_cling_title);
        layoutParams.windowAnimations = R.style.Animation.Material.Activity;
        layoutParams.token = getWindowToken();
        return layoutParams;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getClingWindowWidth() {
        return this.mSysUiContext.getResources().getDimensionPixelSize(com.android.systemui.R.dimen.immersive_mode_cling_width);
    }

    @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
    public final void confirmImmersivePrompt() {
        if (this.mClingWindow != null) {
            this.mHandler.post(this.mConfirm);
        }
    }

    @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
    public final void disable(int i, int i2, int i3, boolean z) {
        if (this.mSysUiContext.getDisplayId() != i) {
            return;
        }
        this.mNavBarEmpty = (i2 & 23068672) == 23068672;
    }

    public IBinder getWindowToken() {
        return this.mWindowToken;
    }

    public final void handleHide$1() {
        ClingWindowView clingWindowView = this.mClingWindow;
        if (clingWindowView != null) {
            WindowManager windowManager = this.mWindowManager;
            if (windowManager != null) {
                try {
                    windowManager.removeView(clingWindowView);
                } catch (WindowManager.InvalidDisplayException e) {
                    Log.w("ImmersiveModeConfirm", "Fail to hide the immersive confirmation window because of " + e);
                }
                this.mWindowManager = null;
            }
            this.mClingWindow = null;
        }
    }

    @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
    public final void immersiveModeChanged(int i, boolean z, int i2) {
        H h = this.mHandler;
        h.removeMessages(1);
        if (!z) {
            h.sendEmptyMessage(2);
            return;
        }
        boolean z2 = this.mSecureSettings.getIntForUser("user_setup_complete", 0, -2) != 0;
        if (sConfirmed || !z2 || this.mVrModeEnabled || !this.mCanSystemBarsBeShownByUser || this.mNavBarEmpty || UserManager.isDeviceInDemoMode(this.mDisplayContext) || this.mLockTaskState == 1 || i2 == 2037 || i2 == 2030) {
            return;
        }
        Message messageObtainMessage = h.obtainMessage(1);
        messageObtainMessage.arg1 = i;
        h.sendMessageDelayed(messageObtainMessage, this.mShowDelayMs);
    }

    public final boolean loadSetting() {
        boolean z = sConfirmed;
        sConfirmed = false;
        String stringForUser = null;
        try {
            stringForUser = this.mSecureSettings.getStringForUser("immersive_mode_confirmations", -2);
            sConfirmed = "confirmed".equals(stringForUser);
        } catch (Throwable th) {
            Log.w("ImmersiveModeConfirm", "Error loading confirmations, value=" + stringForUser, th);
        }
        return sConfirmed != z;
    }

    @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
    public final void onDisplayRemoved(int i) {
        if (i != this.mSysUiContext.getDisplayId()) {
            return;
        }
        H h = this.mHandler;
        h.removeMessages(1);
        h.removeMessages(2);
        IVrManager iVrManagerAsInterface = IVrManager.Stub.asInterface(ServiceManager.getService("vrmanager"));
        if (iVrManagerAsInterface != null) {
            try {
                iVrManagerAsInterface.unregisterListener(this.mVrStateCallbacks);
            } catch (RemoteException unused) {
            }
        }
        this.mCommandQueue.removeCallback((CommandQueue.Callbacks) this);
    }

    @Override // com.android.systemui.shared.system.TaskStackChangeListener
    public final void onLockTaskModeChanged(int i) {
        this.mLockTaskState = i;
    }

    @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
    public /* bridge */ /* synthetic */ void setBiometricContextListener(IBiometricContextListener iBiometricContextListener) {
        super.setBiometricContextListener(iBiometricContextListener);
    }

    @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
    public /* bridge */ /* synthetic */ void setQsTiles(String[] strArr) {
        super.setQsTiles(strArr);
    }

    @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
    public /* bridge */ /* synthetic */ void setSplitscreenFocus(boolean z) {
        super.setSplitscreenFocus(z);
    }

    @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
    public /* bridge */ /* synthetic */ void setTopAppHidesStatusBar(boolean z) {
        super.setTopAppHidesStatusBar(z);
    }

    @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
    public /* bridge */ /* synthetic */ void setUdfpsRefreshRateCallback(IUdfpsRefreshRateRequestCallback iUdfpsRefreshRateRequestCallback) {
        super.setUdfpsRefreshRateCallback(iUdfpsRefreshRateRequestCallback);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10, types: [android.database.ContentObserver, com.android.systemui.statusbar.ImmersiveModeConfirmation$1] */
    @Override // com.android.systemui.CoreStartable
    public final void start() {
        this.mCommandQueue.addCallback((CommandQueue.Callbacks) this);
        Resources resources = this.mSysUiContext.getResources();
        this.mShowDelayMs = resources.getInteger(com.android.systemui.R.integer.dock_enter_exit_duration) * 3;
        this.mCanSystemBarsBeShownByUser = !resources.getBoolean(com.android.systemui.R.bool.config_remoteInsetsControllerControlsSystemBars) || resources.getBoolean(com.android.systemui.R.bool.config_remoteInsetsControllerSystemBarsCanBeShownByUserAction);
        IVrManager iVrManagerAsInterface = IVrManager.Stub.asInterface(ServiceManager.getService("vrmanager"));
        if (iVrManagerAsInterface != null) {
            try {
                this.mVrModeEnabled = iVrManagerAsInterface.getVrModeState();
                iVrManagerAsInterface.registerListener(this.mVrStateCallbacks);
                this.mVrStateCallbacks.onVrStateChanged(this.mVrModeEnabled);
            } catch (RemoteException unused) {
            }
        }
        TaskStackChangeListeners.getInstance().registerTaskStackListener(this);
        Handler handler = this.mBackgroundHandler;
        ?? r0 = new ContentObserver(handler) { // from class: com.android.systemui.statusbar.ImmersiveModeConfirmation.1
            @Override // android.database.ContentObserver
            public final void onChange(boolean z) {
                ImmersiveModeConfirmation immersiveModeConfirmation = ImmersiveModeConfirmation.this;
                immersiveModeConfirmation.mSysUiContext.getUserId();
                if (immersiveModeConfirmation.loadSetting() && ImmersiveModeConfirmation.sConfirmed) {
                    immersiveModeConfirmation.mHandler.sendEmptyMessage(2);
                }
            }
        };
        this.mContentObserver = r0;
        SecureSettings secureSettings = this.mSecureSettings;
        secureSettings.registerContentObserverForUserSync("immersive_mode_confirmations", (ContentObserver) r0, -2);
        secureSettings.registerContentObserverForUserSync("user_setup_complete", this.mContentObserver, -2);
        ImmersiveModeConfirmation$$ExternalSyntheticLambda0 immersiveModeConfirmation$$ExternalSyntheticLambda0 = new ImmersiveModeConfirmation$$ExternalSyntheticLambda0();
        immersiveModeConfirmation$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        handler.post(immersiveModeConfirmation$$ExternalSyntheticLambda0);
    }
}

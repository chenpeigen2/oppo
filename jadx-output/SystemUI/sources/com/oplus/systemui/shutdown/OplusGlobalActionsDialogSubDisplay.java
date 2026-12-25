package com.oplus.systemui.shutdown;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.Configuration;
import android.hardware.display.DisplayManager;
import android.os.CancellationSignal;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.UserHandle;
import android.view.ContextThemeWrapper;
import android.view.Display;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.view.ViewRootImpl;
import android.view.WindowManager;
import android.window.OnBackInvokedCallback;
import android.window.WindowOnBackInvokedDispatcher;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.systemui.Dependency;
import com.android.systemui.ExpandHelper$$ExternalSyntheticOutline0;
import com.android.systemui.R;
import com.android.systemui.broadcast.BroadcastDispatcher;
import com.android.systemui.mediaprojection.permission.MediaProjectionPermissionActivity$$ExternalSyntheticOutline0;
import com.android.systemui.navigationbar.TaskbarDelegate$1$$ExternalSyntheticOutline0;
import com.android.systemui.oplusutils.OsBinderCacheUtils;
import com.android.systemui.qs.deprecated.PagedTileLayout$2$$ExternalSyntheticOutline0;
import com.android.systemui.shutdown.GlobalActionsDialogSubDisplayEx;
import com.coui.appcompat.roundRect.COUIRoundDrawable;
import com.oplus.systemui.navigationbar.utils.OplusNavBarUtils;
import com.oplus.systemui.shutdown.ShutdownBiometricPrompt;
import com.oplus.systemui.shutdown.subdisplay.ShutdownWindowView;
import com.oplus.systemui.subdisplay.OplusSubDisplayUtils;
import com.oplusos.systemui.common.util.GlobalActionsUtils;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.navigationbar.devicestate.DeviceStateController;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public class OplusGlobalActionsDialogSubDisplay extends GlobalActionsDialogSubDisplayEx implements ShutdownWindowView.OnCancelListener, ShutdownWindowView.OnEmergencyListener, DeviceStateController.StateChangedListener {
    public CancellationSignal mCancelSignal;
    public final Context mContext;
    public final OplusSubDisplayUtils mOplusSubDisplayUtils;
    public WindowManager.LayoutParams mParams;
    public ShutdownWindowView mShutdownWindowView;
    public final AnonymousClass2 mSubDisplayAuthenticationListener;
    public Context mWindowContext;
    public final H mHandler = new H();
    public boolean mIsAddView = false;
    public boolean mRegistered = false;
    public final AnonymousClass1 mReceiver = new BroadcastReceiver() { // from class: com.oplus.systemui.shutdown.OplusGlobalActionsDialogSubDisplay.1
        @Override // android.content.BroadcastReceiver
        public final void onReceive(Context context, Intent intent) {
            if (intent == null) {
                if (LogUtil.getNormalDebug()) {
                    LogUtil.d(LogUtil.TAG_GLOBALACTIONS, "GlobalActionsDialogSubDisplay", "onReceive intent is null");
                    return;
                }
                return;
            }
            LogUtil.i(LogUtil.TAG_GLOBALACTIONS, "GlobalActionsDialogSubDisplay", "onReceive:" + intent.getAction());
            if (intent.getAction().equals("android.intent.action.SCREEN_OFF") || intent.getAction().equals("android.intent.action.CLOSE_SYSTEM_DIALOGS")) {
                OplusGlobalActionsDialogSubDisplay.this.dismissDialog();
            }
        }
    };

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.shutdown.OplusGlobalActionsDialogSubDisplay$2, reason: invalid class name */
    public final class AnonymousClass2 implements ShutdownWindowView.AuthenticationListener {
        public /* synthetic */ OplusGlobalActionsDialogSubDisplay this$0;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.oplus.systemui.shutdown.OplusGlobalActionsDialogSubDisplay$2$1, reason: invalid class name */
        public final class AnonymousClass1 implements ShutdownBiometricPrompt.AuthenticationCallback {
            public /* synthetic */ AnonymousClass2 this$1;
            public /* synthetic */ Runnable val$action;
            public /* synthetic */ Runnable val$recoverAction;

            @Override // com.oplus.systemui.shutdown.ShutdownBiometricPrompt.AuthenticationCallback
            public final void onAuthenticationError() {
                if (LogUtil.getNormalDebug()) {
                    LogUtil.d("Keyguard", "GlobalActionsDialogSubDisplay", "onAuthenticationError");
                }
                OplusGlobalActionsDialogSubDisplay oplusGlobalActionsDialogSubDisplay = this.this$1.this$0;
                oplusGlobalActionsDialogSubDisplay.mCancelSignal = null;
                Runnable runnable = this.val$recoverAction;
                if (runnable != null) {
                    oplusGlobalActionsDialogSubDisplay.mHandler.post(runnable);
                }
            }

            @Override // com.oplus.systemui.shutdown.ShutdownBiometricPrompt.AuthenticationCallback
            public final void onAuthenticationSucceeded() {
                this.val$action.run();
            }
        }

        @Override // com.oplus.systemui.shutdown.subdisplay.ShutdownWindowView.AuthenticationListener
        public final boolean handleAuthentication(Runnable runnable, Runnable runnable2) {
            OplusGlobalActionsDialogSubDisplay oplusGlobalActionsDialogSubDisplay = this.this$0;
            boolean zIsEnable = ShutdownBiometricPrompt.isEnable(oplusGlobalActionsDialogSubDisplay.mContext);
            if (LogUtil.getNormalDebug()) {
                MediaProjectionPermissionActivity$$ExternalSyntheticOutline0.m("handleAuthentication isEnable = ", "Keyguard", "GlobalActionsDialogSubDisplay", zIsEnable);
            }
            if (!zIsEnable) {
                return false;
            }
            oplusGlobalActionsDialogSubDisplay.mCancelSignal = new CancellationSignal();
            ShutdownBiometricPrompt shutdownBiometricPromptCreate = ShutdownBiometricPrompt.create(oplusGlobalActionsDialogSubDisplay.mContext);
            CancellationSignal cancellationSignal = oplusGlobalActionsDialogSubDisplay.mCancelSignal;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1();
            anonymousClass1.this$1 = this;
            anonymousClass1.val$action = runnable;
            anonymousClass1.val$recoverAction = runnable2;
            VarHandle.storeStoreFence();
            shutdownBiometricPromptCreate.authenticate(false, cancellationSignal, anonymousClass1);
            return true;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.shutdown.OplusGlobalActionsDialogSubDisplay$3, reason: invalid class name */
    public final class AnonymousClass3 implements OnBackInvokedCallback {
        public /* synthetic */ OplusGlobalActionsDialogSubDisplay this$0;

        @Override // android.window.OnBackInvokedCallback
        public final void onBackInvoked() {
            this.this$0.dismissDialog();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class H extends Handler {
        public H() {
            super(Looper.getMainLooper());
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            OplusGlobalActionsDialogSubDisplay oplusGlobalActionsDialogSubDisplay = OplusGlobalActionsDialogSubDisplay.this;
            H h = oplusGlobalActionsDialogSubDisplay.mHandler;
            int i = message.what;
            if (i != 1) {
                if (i != 2) {
                    return;
                }
                OplusGlobalActionsDialogSubDisplay.m10479$$Nest$mremoveViewFromSubDisplay(oplusGlobalActionsDialogSubDisplay);
                return;
            }
            ExpandHelper$$ExternalSyntheticOutline0.m$1(LogUtil.TAG_GLOBALACTIONS, "GlobalActionsDialogSubDisplay", new StringBuilder("isAddView: "), oplusGlobalActionsDialogSubDisplay.mIsAddView);
            if (oplusGlobalActionsDialogSubDisplay.mIsAddView) {
                OplusGlobalActionsDialogSubDisplay.m10479$$Nest$mremoveViewFromSubDisplay(oplusGlobalActionsDialogSubDisplay);
                return;
            }
            OplusGlobalActionsDialogSubDisplay.m10478$$Nest$maddViewToSubDisplay(oplusGlobalActionsDialogSubDisplay);
            h.removeMessages(2);
            h.sendEmptyMessageDelayed(2, 20000L);
        }
    }

    /* renamed from: -$$Nest$maddViewToSubDisplay, reason: not valid java name */
    public static void m10478$$Nest$maddViewToSubDisplay(OplusGlobalActionsDialogSubDisplay oplusGlobalActionsDialogSubDisplay) {
        AnonymousClass1 anonymousClass1 = oplusGlobalActionsDialogSubDisplay.mReceiver;
        LogUtil.i(LogUtil.TAG_GLOBALACTIONS, "GlobalActionsDialogSubDisplay", "addViewToSubDisplay: ");
        oplusGlobalActionsDialogSubDisplay.mWindowContext = oplusGlobalActionsDialogSubDisplay.mContext.createDisplayContext(oplusGlobalActionsDialogSubDisplay.getDisplay()).createWindowContext(2038, null).createContextAsUser(new UserHandle(OsBinderCacheUtils.getCurrentUserId()), 1);
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        oplusGlobalActionsDialogSubDisplay.mParams = layoutParams;
        layoutParams.screenOrientation = 2;
        int i = layoutParams.flags & (-65539);
        layoutParams.flags = i;
        layoutParams.flags = i | oplusGlobalActionsDialogSubDisplay.getLayoutParamsFlag() | 260;
        WindowManager.LayoutParams layoutParams2 = oplusGlobalActionsDialogSubDisplay.mParams;
        layoutParams2.format = -3;
        layoutParams2.gravity = 17;
        layoutParams2.setBlurBehindRadius(GlobalActionsUtils.dp2px(oplusGlobalActionsDialogSubDisplay.mContext, 20.0f));
        WindowManager.LayoutParams layoutParams3 = oplusGlobalActionsDialogSubDisplay.mParams;
        layoutParams3.height = -1;
        layoutParams3.width = -1;
        layoutParams3.type = 2020;
        layoutParams3.layoutInDisplayCutoutMode = 1;
        ShutdownWindowView shutdownWindowView = (ShutdownWindowView) LayoutInflater.from(oplusGlobalActionsDialogSubDisplay.mWindowContext).inflate(R.layout.oplus_shutdown_window_view, (ViewGroup) null);
        oplusGlobalActionsDialogSubDisplay.mShutdownWindowView = shutdownWindowView;
        shutdownWindowView.playEnterAnim();
        oplusGlobalActionsDialogSubDisplay.mShutdownWindowView.setOnCancelListener(oplusGlobalActionsDialogSubDisplay);
        oplusGlobalActionsDialogSubDisplay.mShutdownWindowView.setOnEmergencyListener(oplusGlobalActionsDialogSubDisplay);
        ((WindowManager) oplusGlobalActionsDialogSubDisplay.mWindowContext.getSystemService(WindowManager.class)).addView(oplusGlobalActionsDialogSubDisplay.mShutdownWindowView, oplusGlobalActionsDialogSubDisplay.mParams);
        ViewRootImpl parent = oplusGlobalActionsDialogSubDisplay.mShutdownWindowView.getRootView().getParent();
        if (parent != null) {
            ShutdownWindowView shutdownWindowView2 = oplusGlobalActionsDialogSubDisplay.mShutdownWindowView;
            WindowOnBackInvokedDispatcher onBackInvokedDispatcher = parent.getOnBackInvokedDispatcher();
            AnonymousClass3 anonymousClass3 = new AnonymousClass3();
            anonymousClass3.this$0 = oplusGlobalActionsDialogSubDisplay;
            VarHandle.storeStoreFence();
            OplusNavBarUtils.invokedCallback(shutdownWindowView2, onBackInvokedDispatcher, anonymousClass3);
        }
        COUIRoundDrawable cOUIRoundDrawable = new COUIRoundDrawable();
        cOUIRoundDrawable.setFillColor(oplusGlobalActionsDialogSubDisplay.mWindowContext.getColor(R.color.text_black));
        oplusGlobalActionsDialogSubDisplay.mShutdownWindowView.setBackground(cOUIRoundDrawable);
        oplusGlobalActionsDialogSubDisplay.mShutdownWindowView.setAuthenticationListener(oplusGlobalActionsDialogSubDisplay.mSubDisplayAuthenticationListener);
        oplusGlobalActionsDialogSubDisplay.mIsAddView = true;
        DeviceStateController.getInstance().addCallback(oplusGlobalActionsDialogSubDisplay);
        if (!oplusGlobalActionsDialogSubDisplay.mRegistered) {
            ((BroadcastDispatcher) Dependency.sDependency.getDependencyInner(BroadcastDispatcher.class)).registerReceiver(anonymousClass1, new IntentFilter("android.intent.action.SCREEN_OFF"), null, new UserHandle(OsBinderCacheUtils.getCurrentUserId()));
            ((BroadcastDispatcher) Dependency.sDependency.getDependencyInner(BroadcastDispatcher.class)).registerReceiver(anonymousClass1, new IntentFilter("android.intent.action.CLOSE_SYSTEM_DIALOGS"), null, new UserHandle(OsBinderCacheUtils.getCurrentUserId()));
            oplusGlobalActionsDialogSubDisplay.mRegistered = true;
        }
        LogUtil.i(LogUtil.TAG_GLOBALACTIONS, "GlobalActionsDialogSubDisplay", "addViewToSubDisplay is success");
    }

    /* renamed from: -$$Nest$mremoveViewFromSubDisplay, reason: not valid java name */
    public static void m10479$$Nest$mremoveViewFromSubDisplay(OplusGlobalActionsDialogSubDisplay oplusGlobalActionsDialogSubDisplay) {
        if (oplusGlobalActionsDialogSubDisplay.mShutdownWindowView != null) {
            try {
                ((WindowManager) oplusGlobalActionsDialogSubDisplay.mWindowContext.getSystemService(WindowManager.class)).removeView(oplusGlobalActionsDialogSubDisplay.mShutdownWindowView);
                oplusGlobalActionsDialogSubDisplay.mIsAddView = false;
                DeviceStateController.getInstance().removeCallback(oplusGlobalActionsDialogSubDisplay);
                if (oplusGlobalActionsDialogSubDisplay.mRegistered) {
                    ((BroadcastDispatcher) Dependency.sDependency.getDependencyInner(BroadcastDispatcher.class)).unregisterReceiver(oplusGlobalActionsDialogSubDisplay.mReceiver);
                    oplusGlobalActionsDialogSubDisplay.mRegistered = false;
                }
            } catch (Exception e) {
                LogUtil.e(LogUtil.TAG_GLOBALACTIONS, "GlobalActionsDialogSubDisplay", "removeViewFromSubDisplay: " + e);
            }
        }
    }

    /* JADX WARN: Type inference failed for: r5v3, types: [com.oplus.systemui.shutdown.OplusGlobalActionsDialogSubDisplay$1] */
    public OplusGlobalActionsDialogSubDisplay(Context context, KeyguardUpdateMonitor keyguardUpdateMonitor) {
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.this$0 = this;
        VarHandle.storeStoreFence();
        this.mSubDisplayAuthenticationListener = anonymousClass2;
        ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(context, R.style.Theme_SystemUI_Dialog_GlobalActions);
        Configuration configuration = new Configuration(contextThemeWrapper.getResources().getConfiguration());
        configuration.densityDpi = 296;
        this.mContext = contextThemeWrapper.createContextAsUser(new UserHandle(OsBinderCacheUtils.getCurrentUserId()), 1).createConfigurationContext(configuration);
        this.mOplusSubDisplayUtils = new OplusSubDisplayUtils(context);
    }

    private Display getDisplay() {
        return ((DisplayManager) this.mContext.getSystemService("display")).getDisplay(this.mOplusSubDisplayUtils.getSecondaryDisplayId());
    }

    private int getLayoutParamsFlag() {
        return 17564672;
    }

    @Override // com.android.systemui.shutdown.GlobalActionsDialogSubDisplayEx
    public final void destroy() {
        this.mHandler.removeCallbacksAndMessages(null);
    }

    public final void dismissDialog() {
        H h = this.mHandler;
        h.removeMessages(2);
        h.sendEmptyMessage(2);
    }

    @Override // com.oplusos.systemui.navigationbar.devicestate.DeviceStateController.StateChangedListener
    public final void onStateChanged(int i) {
        PagedTileLayout$2$$ExternalSyntheticOutline0.m(i, "onStateChanged: ", LogUtil.TAG_GLOBALACTIONS, "GlobalActionsDialogSubDisplay");
        if ((i == 2 || i == 3 || i == 0) && this.mIsAddView && this.mOplusSubDisplayUtils.getSupportSubDisplay()) {
            dismissDialog();
        }
    }

    @Override // com.android.systemui.shutdown.GlobalActionsDialogSubDisplayEx
    public final void showDialog() {
        boolean zIsOpenOrHalfOpen = DeviceStateController.getInstance().isOpenOrHalfOpen();
        TaskbarDelegate$1$$ExternalSyntheticOutline0.m("isOpenOrHalfOpen: ", LogUtil.TAG_GLOBALACTIONS, "GlobalActionsDialogSubDisplay", zIsOpenOrHalfOpen);
        if (zIsOpenOrHalfOpen) {
            return;
        }
        H h = this.mHandler;
        h.removeMessages(1);
        h.sendEmptyMessage(1);
    }
}

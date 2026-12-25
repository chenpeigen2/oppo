package com.oplus.systemui.subdisplay.keyguard;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewRootImpl;
import android.view.ViewTreeObserver;
import android.view.WindowManager;
import android.view.WindowManagerGlobal;
import android.view.inspector.WindowInspector;
import android.window.OnBackInvokedCallback;
import android.window.WindowOnBackInvokedDispatcher;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.keyguard.KeyguardViewController;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.systemui.Dependency;
import com.android.systemui.broadcast.BroadcastDispatcher;
import com.android.systemui.statusbar.phone.StatusBarKeyguardViewManager;
import com.android.systemui.statusbar.policy.KeyguardStateController;
import com.android.systemui.util.ViewController;
import com.oplus.anim.EffectiveAnimationView;
import com.oplus.keyguard.security.verify.OplusKeyguardVerifyManagerExImpl;
import com.oplus.systemui.biometrics.OplusBiometricAuthController;
import com.oplus.systemui.navigationbar.utils.OplusNavBarUtils;
import com.oplus.systemui.subdisplay.SubDisplayUiController;
import com.oplus.systemui.subdisplay.security.OplusSubDisplayBouncerController;
import com.oplus.systemui.subdisplay.security.OplusSubDisplayKeyguardContinueView;
import com.oplus.systemui.subdisplay.security.SubBiometricHelper;
import com.oplus.systemui.subdisplay.security.SubBiometricHelper$$ExternalSyntheticLambda0;
import com.oplusos.keyguard.utils.KgdLogUtil;
import java.lang.invoke.VarHandle;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class SubDisplayKeyguardWindowViewController extends ViewController {
    public static final Companion Companion = new Companion();
    public static final String TAG = "SubDisplayKeyguardWindowViewController";
    private final KeyguardStateController keyguardStateController;
    private final OplusKeyguardVerifyManagerExImpl keyguardVerifyManagerExImpl;
    private final KeyguardViewController keyguardViewController;
    public int lastTime;
    public boolean mIsDownInView;
    private final BroadcastReceiver mReceiver;
    public boolean mRegistered;
    private final Lazy mSubKeyguardStateCallback$delegate;
    private final Lazy mUpdateMonitor$delegate;
    private final OplusBiometricAuthController oplusBiometricAuthController;
    private final OplusSubDisplayBouncerController subDisplayBouncerController;
    private final SubDisplayUiController subDisplayUiController;
    private final WindowManager windowManager;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface InteractionEventHandler {
        void dispatchTouchEvent(MotionEvent motionEvent);

        boolean interceptKeyEvent(KeyEvent keyEvent);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.subdisplay.keyguard.SubDisplayKeyguardWindowViewController$onInit$1, reason: invalid class name */
    public final class AnonymousClass1 implements InteractionEventHandler {
        public /* synthetic */ SubDisplayKeyguardWindowViewController this$0;

        @Override // com.oplus.systemui.subdisplay.keyguard.SubDisplayKeyguardWindowViewController.InteractionEventHandler
        public final void dispatchTouchEvent(MotionEvent motionEvent) {
            Integer numValueOf = motionEvent != null ? Integer.valueOf(motionEvent.getAction()) : null;
            if (numValueOf != null && numValueOf.intValue() == 0) {
                this.this$0.mIsDownInView = true;
            }
        }

        @Override // com.oplus.systemui.subdisplay.keyguard.SubDisplayKeyguardWindowViewController.InteractionEventHandler
        public final boolean interceptKeyEvent(KeyEvent keyEvent) {
            return false;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.subdisplay.keyguard.SubDisplayKeyguardWindowViewController$onInit$3, reason: invalid class name */
    public final class AnonymousClass3 implements ViewTreeObserver.OnPreDrawListener {
        public /* synthetic */ SubDisplayKeyguardWindowViewController this$0;

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public final boolean onPreDraw() {
            ((SubDisplayKeyguardWindowView) this.this$0.mView).getViewTreeObserver().removeOnPreDrawListener(this);
            ((SubDisplayKeyguardWindowView) this.this$0.mView).animationEnter().start();
            return true;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.subdisplay.keyguard.SubDisplayKeyguardWindowViewController$onViewAttached$1, reason: invalid class name and case insensitive filesystem */
    public final class C22901 implements OnBackInvokedCallback {
        public /* synthetic */ SubDisplayKeyguardWindowViewController this$0;

        @Override // android.window.OnBackInvokedCallback
        public final void onBackInvoked() {
            SubDisplayUiController.showOrHideBouncer$default(this.this$0.subDisplayUiController, false);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.subdisplay.keyguard.SubDisplayKeyguardWindowViewController$onViewAttached$2, reason: invalid class name */
    public final class AnonymousClass2 implements View.OnClickListener {
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ SubDisplayKeyguardWindowViewController this$0;

        public /* synthetic */ AnonymousClass2(int i) {
            this.$r8$classId = i;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            switch (this.$r8$classId) {
                case 0:
                    SubDisplayUiController.showOrHideBouncer$default(this.this$0.subDisplayUiController, false);
                    break;
                case 1:
                    SubDisplayKeyguardWindowViewController subDisplayKeyguardWindowViewController = this.this$0;
                    SubDisplayKeyguardWindowView subDisplayKeyguardWindowView = (SubDisplayKeyguardWindowView) subDisplayKeyguardWindowViewController.mView;
                    SubDisplayKeyguardWindowViewController$$ExternalSyntheticLambda0 subDisplayKeyguardWindowViewController$$ExternalSyntheticLambda0 = new SubDisplayKeyguardWindowViewController$$ExternalSyntheticLambda0(3);
                    subDisplayKeyguardWindowViewController$$ExternalSyntheticLambda0.f$0 = subDisplayKeyguardWindowViewController;
                    VarHandle.storeStoreFence();
                    subDisplayKeyguardWindowView.tipViewToKeyguardView(subDisplayKeyguardWindowViewController$$ExternalSyntheticLambda0);
                    break;
                default:
                    this.this$0.getMUpdateMonitor().requestFaceAuth("Face auth start because enter into security container");
                    break;
            }
        }
    }

    public SubDisplayKeyguardWindowViewController(SubDisplayKeyguardWindowView subDisplayKeyguardWindowView, SubDisplayUiController subDisplayUiController, OplusKeyguardVerifyManagerExImpl oplusKeyguardVerifyManagerExImpl, KeyguardStateController keyguardStateController, OplusSubDisplayBouncerController oplusSubDisplayBouncerController, WindowManager windowManager, KeyguardViewController keyguardViewController, OplusBiometricAuthController oplusBiometricAuthController) {
        super(subDisplayKeyguardWindowView);
        this.subDisplayUiController = subDisplayUiController;
        this.keyguardVerifyManagerExImpl = oplusKeyguardVerifyManagerExImpl;
        this.keyguardStateController = keyguardStateController;
        this.subDisplayBouncerController = oplusSubDisplayBouncerController;
        this.windowManager = windowManager;
        this.keyguardViewController = keyguardViewController;
        this.oplusBiometricAuthController = oplusBiometricAuthController;
        this.mUpdateMonitor$delegate = LazyKt__LazyJVMKt.lazy(new SubDisplayKeyguardWindowViewController$$ExternalSyntheticLambda1());
        SubDisplayKeyguardWindowViewController$$ExternalSyntheticLambda0 subDisplayKeyguardWindowViewController$$ExternalSyntheticLambda0 = new SubDisplayKeyguardWindowViewController$$ExternalSyntheticLambda0(1);
        subDisplayKeyguardWindowViewController$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.mSubKeyguardStateCallback$delegate = LazyKt__LazyJVMKt.lazy(subDisplayKeyguardWindowViewController$$ExternalSyntheticLambda0);
        this.mReceiver = new BroadcastReceiver() { // from class: com.oplus.systemui.subdisplay.keyguard.SubDisplayKeyguardWindowViewController$mReceiver$1
            @Override // android.content.BroadcastReceiver
            public final void onReceive(Context context, Intent intent) {
                if ("android.intent.action.CLOSE_SYSTEM_DIALOGS".equals(intent != null ? intent.getAction() : null) && this.this$0.mIsDownInView) {
                    KgdLogUtil.i(SubDisplayKeyguardWindowViewController.TAG, "Received ACTION_CLOSE_SYSTEM_DIALOGS");
                    SubDisplayKeyguardWindowViewController subDisplayKeyguardWindowViewController = this.this$0;
                    subDisplayKeyguardWindowViewController.mIsDownInView = false;
                    SubDisplayUiController.showOrHideBouncer$default(subDisplayKeyguardWindowViewController.subDisplayUiController, false);
                }
            }
        };
    }

    private final SubDisplayKeyguardWindowViewController$mSubKeyguardStateCallback$2$1 getMSubKeyguardStateCallback() {
        return (SubDisplayKeyguardWindowViewController$mSubKeyguardStateCallback$2$1) this.mSubKeyguardStateCallback$delegate.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final KeyguardUpdateMonitor getMUpdateMonitor() {
        return (KeyguardUpdateMonitor) this.mUpdateMonitor$delegate.getValue();
    }

    public final void dismiss() {
        KgdLogUtil.i(TAG, "Subdisplay keyguard window dismiss " + isAttachedToWindow());
        if (isAttachedToWindow()) {
            this.mIsDownInView = false;
            OplusSubDisplayBouncerController oplusSubDisplayBouncerController = this.subDisplayBouncerController;
            if (oplusSubDisplayBouncerController != null) {
                oplusSubDisplayBouncerController.clearView();
            }
            WindowManager windowManager = this.windowManager;
            if (windowManager != null) {
                windowManager.removeView(this.mView);
            }
        }
    }

    @Override // com.android.systemui.util.ViewController
    public final void onInit() {
        View passwordDiskActive;
        SubDisplayKeyguardWindowView subDisplayKeyguardWindowView = (SubDisplayKeyguardWindowView) this.mView;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        subDisplayKeyguardWindowView.setMInteractionEventHandler(anonymousClass1);
        SubDisplayKeyguardTipView tipView = ((SubDisplayKeyguardWindowView) this.mView).getTipView();
        if (tipView != null) {
            tipView.subDisplayBouncerController(this.subDisplayBouncerController);
        }
        OplusSubDisplayBouncerController oplusSubDisplayBouncerController = this.subDisplayBouncerController;
        if (oplusSubDisplayBouncerController == null || (passwordDiskActive = oplusSubDisplayBouncerController.setPasswordDiskActive(this.subDisplayUiController)) == null) {
            SubDisplayKeyguardWindowView subDisplayKeyguardWindowView2 = (SubDisplayKeyguardWindowView) this.mView;
            subDisplayKeyguardWindowView2.setActiveView(subDisplayKeyguardWindowView2.getTipView());
        } else if (passwordDiskActive instanceof OplusSubDisplayKeyguardContinueView) {
            ((SubDisplayKeyguardWindowView) this.mView).setActiveView(passwordDiskActive);
        } else if (this.oplusBiometricAuthController.getShouldStrongBiometricLockoutAttemptDeadline() || this.keyguardVerifyManagerExImpl.needVerifyPwdWhenSysRebooted() || this.keyguardVerifyManagerExImpl.isStrongAuthTimeOut(KeyguardUpdateMonitor.getCurrentUser())) {
            SubDisplayKeyguardWindowView subDisplayKeyguardWindowView3 = (SubDisplayKeyguardWindowView) this.mView;
            subDisplayKeyguardWindowView3.setActiveView(subDisplayKeyguardWindowView3.getTipView());
        } else {
            ((SubDisplayKeyguardWindowView) this.mView).setActiveView(passwordDiskActive);
        }
        View activeView = ((SubDisplayKeyguardWindowView) this.mView).getActiveView();
        if (activeView != null) {
            ViewParent parent = activeView.getParent();
            if (parent != null) {
                KgdLogUtil.i(TAG, "onInit#activeView parent is not null");
                if (parent instanceof ViewGroup) {
                    ((ViewGroup) parent).removeView(activeView);
                }
            }
            ((SubDisplayKeyguardWindowView) this.mView).addView(activeView);
        }
        ViewTreeObserver viewTreeObserver = ((SubDisplayKeyguardWindowView) this.mView).getViewTreeObserver();
        AnonymousClass3 anonymousClass3 = new AnonymousClass3();
        anonymousClass3.this$0 = this;
        VarHandle.storeStoreFence();
        viewTreeObserver.addOnPreDrawListener(anonymousClass3);
    }

    @Override // com.android.systemui.util.ViewController
    public final void onViewAttached() {
        ViewParent parent;
        View rootView = ((SubDisplayKeyguardWindowView) this.mView).getRootView();
        ViewRootImpl viewRootImpl = (rootView == null || (parent = rootView.getParent()) == null) ? null : (ViewRootImpl) parent;
        if (viewRootImpl != null) {
            View view = this.mView;
            WindowOnBackInvokedDispatcher onBackInvokedDispatcher = viewRootImpl.getOnBackInvokedDispatcher();
            C22901 c22901 = new C22901();
            c22901.this$0 = this;
            VarHandle.storeStoreFence();
            OplusNavBarUtils.invokedCallback(view, onBackInvokedDispatcher, c22901);
        }
        SubDisplayKeyguardTipView tipView = ((SubDisplayKeyguardWindowView) this.mView).getTipView();
        if (tipView != null) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(0);
            anonymousClass2.this$0 = this;
            VarHandle.storeStoreFence();
            tipView.setOnClickListener(anonymousClass2);
        }
        View inputPasswordButton = ((SubDisplayKeyguardWindowView) this.mView).getInputPasswordButton();
        int i = 1;
        if (inputPasswordButton != null) {
            AnonymousClass2 anonymousClass22 = new AnonymousClass2(i);
            anonymousClass22.this$0 = this;
            VarHandle.storeStoreFence();
            inputPasswordButton.setOnClickListener(anonymousClass22);
        }
        EffectiveAnimationView lockView = ((SubDisplayKeyguardWindowView) this.mView).getLockView();
        if (lockView != null) {
            AnonymousClass2 anonymousClass23 = new AnonymousClass2(2);
            anonymousClass23.this$0 = this;
            VarHandle.storeStoreFence();
            lockView.setOnClickListener(anonymousClass23);
        }
        SubBiometricHelper.getInstance(getContext()).addCallback(getMSubKeyguardStateCallback());
        if (this.mRegistered) {
            return;
        }
        BroadcastDispatcher.registerReceiver$default((BroadcastDispatcher) Dependency.sDependency.getDependencyInner(BroadcastDispatcher.class), this.mReceiver, new IntentFilter("android.intent.action.CLOSE_SYSTEM_DIALOGS"), null, null, 0, 60);
        this.mRegistered = true;
    }

    @Override // com.android.systemui.util.ViewController
    public final void onViewDetached() {
        SubDisplayKeyguardTipView tipView = ((SubDisplayKeyguardWindowView) this.mView).getTipView();
        if (tipView != null) {
            tipView.setOnClickListener(null);
        }
        View inputPasswordButton = ((SubDisplayKeyguardWindowView) this.mView).getInputPasswordButton();
        if (inputPasswordButton != null) {
            inputPasswordButton.setOnClickListener(null);
        }
        EffectiveAnimationView lockView = ((SubDisplayKeyguardWindowView) this.mView).getLockView();
        if (lockView != null) {
            lockView.setOnClickListener(null);
        }
        SubBiometricHelper subBiometricHelper = SubBiometricHelper.getInstance(getContext());
        SubDisplayKeyguardWindowViewController$mSubKeyguardStateCallback$2$1 mSubKeyguardStateCallback = getMSubKeyguardStateCallback();
        CopyOnWriteArrayList copyOnWriteArrayList = subBiometricHelper.mCallbacks;
        SubBiometricHelper$$ExternalSyntheticLambda0 subBiometricHelper$$ExternalSyntheticLambda0 = new SubBiometricHelper$$ExternalSyntheticLambda0();
        subBiometricHelper$$ExternalSyntheticLambda0.f$0 = mSubKeyguardStateCallback;
        VarHandle.storeStoreFence();
        copyOnWriteArrayList.removeIf(subBiometricHelper$$ExternalSyntheticLambda0);
        if (this.mRegistered) {
            ((BroadcastDispatcher) Dependency.sDependency.getDependencyInner(BroadcastDispatcher.class)).unregisterReceiver(this.mReceiver);
            this.mRegistered = false;
        }
    }

    public final void showOrHideWindow(boolean z, boolean z2) {
        OplusLockIconView$$ExternalSyntheticOutline0.m5137m("showOrHideBouncer, isBouncerViewAttached = ", TAG, isAttachedToWindow());
        if (z) {
            WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
            layoutParams.width = -1;
            layoutParams.height = -1;
            layoutParams.type = 2009;
            layoutParams.flags = 131072;
            layoutParams.format = -3;
            layoutParams.setTitle("SubDisplayKeyguardWindowView");
            layoutParams.userActivityTimeout = 10000L;
            new SubKeyguardBgColorUtils(this.mView).setKeyguardBgColor(getContext());
            WindowManager windowManager = this.windowManager;
            if (windowManager != null) {
                windowManager.addView(this.mView, layoutParams);
            }
        } else {
            int i = 0;
            if (isAttachedToWindow()) {
                this.subDisplayUiController.sendMessage(13, null, false);
                if (!this.keyguardStateController.isUnlocked() && !z2) {
                    ((StatusBarKeyguardViewManager) this.keyguardViewController).reset(true);
                }
                if (this.keyguardVerifyManagerExImpl.needVerifyPwdWhenSysRebooted()) {
                    dismiss();
                } else {
                    SubDisplayKeyguardWindowView subDisplayKeyguardWindowView = (SubDisplayKeyguardWindowView) this.mView;
                    SubDisplayKeyguardWindowViewController$$ExternalSyntheticLambda0 subDisplayKeyguardWindowViewController$$ExternalSyntheticLambda0 = new SubDisplayKeyguardWindowViewController$$ExternalSyntheticLambda0(i);
                    subDisplayKeyguardWindowViewController$$ExternalSyntheticLambda0.f$0 = this;
                    VarHandle.storeStoreFence();
                    subDisplayKeyguardWindowView.animationExit(subDisplayKeyguardWindowViewController$$ExternalSyntheticLambda0).start();
                }
            } else if (WindowInspector.getGlobalWindowViews().contains(this.mView)) {
                OplusSubDisplayBouncerController oplusSubDisplayBouncerController = this.subDisplayBouncerController;
                if (oplusSubDisplayBouncerController != null) {
                    oplusSubDisplayBouncerController.clearView();
                }
                WindowManagerGlobal.getInstance().removeView(this.mView, true);
                this.subDisplayUiController.sendMessage(13, null, false);
            }
        }
        this.subDisplayUiController.setSubKeyguardWindowShow(z);
    }
}

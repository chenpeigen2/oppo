package com.oplus.systemui.keyguard.view;

import android.app.Presentation;
import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.provider.Settings;
import android.view.Display;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import com.android.systemui.R;
import com.oplus.systemui.keyguard.presentation.controller.PresentationInputViewController;
import com.oplus.systemui.keyguard.presentation.view.PresentationInputView;
import com.oplus.systemui.keyguard.presentation.view.PresentationLockIconView;
import com.oplus.systemui.keyguard.presentation.wrapper.KeyguardSecurityModelWrapper;
import com.oplusos.keyguard.utils.KeyguardThreadUtil;
import com.oplusos.keyguard.utils.KgdLogUtil;
import dagger.Lazy;
import java.lang.invoke.VarHandle;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.Result;
import kotlin.ResultKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class PcPresentation extends Presentation implements KeyguardSecurityModelWrapper.ISecurityModeChangeCallback {
    public static final Companion Companion = new Companion();
    public static final String LOCK_SCREEN_COVER = "Lock_Cover";
    public static final String LOCK_SCREEN_METHOD = "SyncLockStatus";
    public static final String LOCK_SCREEN_PWD = "Lock_Pwd";
    public static final String LOCK_SCREEN_URL = "content://com.oplus.linker.synergy.provider.lock_screen";
    public static final String SECURITY_HAS_PASSWORD = "1";
    public static final String SECURITY_MODE_DEFAULT = "0";
    public static final String SECURITY_MODE_PASSWORD = "32";
    public static final String SECURITY_MODE_PATTERN = "64";
    public static final String SECURITY_MODE_PIN = "16";
    public static final String SECURITY_MODE_PIN_FOUR = "4";
    public static final String SECURITY_MODE_PIN_SIX = "6";
    public static final String SECURITY_NO_PASSWORD = "0";
    public static final String SECURITY_PC_PRESENTATION_SHOWING = "pc_presentation_showing";
    public static final String TAG = "PcPresentation";
    private FrameLayout bouncerContainerView;
    public final boolean isSupportReverseCast;
    private final Lazy keyguardSecurityModelWrapperLazy;
    private PresentationLockIconView lockIconView;
    private final Context presentContext;
    private final Lazy presentationInputViewControllerFactory;
    private PresentationInputView presentationSecurityView;
    private PresentationInputViewController presentationSecurityViewController;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public PcPresentation(Context context, boolean z, Display display, Lazy lazy, Lazy lazy2) {
        super(context, display, R.style.Theme_SystemUI_KeyguardPcPresentation, 2009);
        this.presentContext = context;
        this.isSupportReverseCast = z;
        this.keyguardSecurityModelWrapperLazy = lazy;
        this.presentationInputViewControllerFactory = lazy2;
        setCancelable(false);
    }

    public static int getLayoutIdFor(KeyguardSecurityModelWrapper.PresentationSecurityMode presentationSecurityMode) {
        switch (presentationSecurityMode.ordinal()) {
            case 0:
            case 7:
            case 8:
                return R.layout.presentation_security_default_view_layout;
            case 1:
                return R.layout.presentation_security_none_view_layout;
            case 2:
                return R.layout.presentation_security_pattern_view_layout;
            case 3:
                return R.layout.presentation_security_password_view_layout;
            case 4:
                return R.layout.presentation_security_pin_view_layout;
            case 5:
                return R.layout.presentation_security_pin_four_view_layout;
            case 6:
                return R.layout.presentation_security_pin_six_view_layout;
            default:
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                return 0;
        }
    }

    private final void setPresentationShowing(boolean z) {
        Object objM10817constructorimpl;
        try {
            KgdLogUtil.i(TAG, "setPresentationShowing: " + z);
            objM10817constructorimpl = Result.m10817constructorimpl(Boolean.valueOf(Settings.Secure.putString(this.presentContext.getContentResolver(), SECURITY_PC_PRESENTATION_SHOWING, String.valueOf(z))));
        } catch (Throwable th) {
            objM10817constructorimpl = Result.m10817constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m10818exceptionOrNullimpl(objM10817constructorimpl) != null) {
            KgdLogUtil.e(TAG, "Set secure setting: pc_presentation_showing=" + z + " failed");
        }
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) throws Resources.NotFoundException {
        WindowManager.LayoutParams attributes;
        WindowManager.LayoutParams attributes2;
        View decorView;
        super.onCreate(bundle);
        setContentView(LayoutInflater.from(getContext()).inflate(R.layout.kgd_pc_presentation, (ViewGroup) null));
        FrameLayout frameLayout = (FrameLayout) findViewById(R.id.presentation_root);
        if (frameLayout != null) {
            ((KeyguardPresentationRoot) frameLayout).setForceDrawable(getDisplay());
        }
        if (this.isSupportReverseCast) {
            this.bouncerContainerView = (FrameLayout) findViewById(R.id.presentation_bouncer_container);
            this.lockIconView = (PresentationLockIconView) findViewById(R.id.presentation_lock_icon_view);
            KeyguardSecurityModelWrapper.PresentationSecurityMode securityMode = ((KeyguardSecurityModelWrapper) this.keyguardSecurityModelWrapperLazy.get()).getSecurityMode();
            Bundle bundle2 = new Bundle();
            switch (securityMode.ordinal()) {
                case 0:
                    bundle2.putString(LOCK_SCREEN_COVER, "1");
                    bundle2.putString(LOCK_SCREEN_PWD, "0");
                    break;
                case 1:
                    bundle2.putString(LOCK_SCREEN_COVER, "0");
                    break;
                case 2:
                    bundle2.putString(LOCK_SCREEN_COVER, "1");
                    bundle2.putString(LOCK_SCREEN_PWD, SECURITY_MODE_PATTERN);
                    break;
                case 3:
                    bundle2.putString(LOCK_SCREEN_COVER, "1");
                    bundle2.putString(LOCK_SCREEN_PWD, SECURITY_MODE_PASSWORD);
                    break;
                case 4:
                    bundle2.putString(LOCK_SCREEN_COVER, "1");
                    bundle2.putString(LOCK_SCREEN_PWD, "16");
                    break;
                case 5:
                    bundle2.putString(LOCK_SCREEN_COVER, "1");
                    bundle2.putString(LOCK_SCREEN_PWD, "4");
                    break;
                case 6:
                    bundle2.putString(LOCK_SCREEN_COVER, "1");
                    bundle2.putString(LOCK_SCREEN_PWD, "6");
                    break;
                case 7:
                case 8:
                    bundle2.putString(LOCK_SCREEN_COVER, "1");
                    bundle2.putString(LOCK_SCREEN_PWD, "0");
                    break;
                default:
                    LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                    return;
            }
            KeyguardThreadUtil.Companion companion = KeyguardThreadUtil.Companion;
            PcPresentation$notifyLockScreenType$1 pcPresentation$notifyLockScreenType$1 = new PcPresentation$notifyLockScreenType$1();
            pcPresentation$notifyLockScreenType$1.this$0 = this;
            pcPresentation$notifyLockScreenType$1.$bundle = bundle2;
            VarHandle.storeStoreFence();
            companion.runOnWorkThread(pcPresentation$notifyLockScreenType$1);
            int layoutIdFor = getLayoutIdFor(securityMode);
            KgdLogUtil.i(TAG, "setUpViews: layoutId=" + getResources().getResourceName(layoutIdFor) + ", securityMode=" + securityMode);
            View viewInflate = LayoutInflater.from(getContext()).inflate(layoutIdFor, (ViewGroup) null);
            PresentationInputView presentationInputView = viewInflate instanceof PresentationInputView ? (PresentationInputView) viewInflate : null;
            this.presentationSecurityView = presentationInputView;
            FrameLayout frameLayout2 = this.bouncerContainerView;
            if (frameLayout2 != null) {
                frameLayout2.addView(presentationInputView);
            }
            PresentationInputViewController presentationInputViewControllerCreate = ((PresentationInputViewController.Factory) this.presentationInputViewControllerFactory.get()).create(this.presentationSecurityView, securityMode, this.lockIconView);
            this.presentationSecurityViewController = presentationInputViewControllerCreate;
            if (presentationInputViewControllerCreate != null) {
                presentationInputViewControllerCreate.init();
            }
        } else {
            this.bouncerContainerView = (FrameLayout) findViewById(R.id.presentation_bouncer_container);
            this.lockIconView = (PresentationLockIconView) findViewById(R.id.presentation_lock_icon_view);
            FrameLayout frameLayout3 = this.bouncerContainerView;
            if (frameLayout3 != null) {
                frameLayout3.setVisibility(8);
            }
            PresentationLockIconView presentationLockIconView = this.lockIconView;
            if (presentationLockIconView != null) {
                presentationLockIconView.setVisibility(8);
            }
            ViewGroup viewGroup = (ViewGroup) findViewById(R.id.presentation_black_cast);
            if (viewGroup != null) {
                viewGroup.setVisibility(0);
            }
        }
        Window window = getWindow();
        if (window != null && (decorView = window.getDecorView()) != null) {
            decorView.setSystemUiVisibility(1792);
        }
        Window window2 = getWindow();
        if (window2 != null && (attributes2 = window2.getAttributes()) != null) {
            attributes2.setFitInsetsTypes(0);
        }
        Window window3 = getWindow();
        if (window3 != null) {
            window3.setNavigationBarContrastEnforced(false);
        }
        Window window4 = getWindow();
        if (window4 != null) {
            window4.setNavigationBarColor(0);
        }
        Window window5 = getWindow();
        if (window5 == null || (attributes = window5.getAttributes()) == null) {
            return;
        }
        attributes.setTitle(TAG);
    }

    public final void onLockout() {
        KgdLogUtil.i(TAG, "onLockout");
        PresentationInputViewController presentationInputViewController = this.presentationSecurityViewController;
        if (presentationInputViewController != null) {
            presentationInputViewController.onLockout();
        }
    }

    @Override // com.oplus.systemui.keyguard.presentation.wrapper.KeyguardSecurityModelWrapper.ISecurityModeChangeCallback
    public void onSecurityModeChanged(KeyguardSecurityModelWrapper.PresentationSecurityMode presentationSecurityMode, KeyguardSecurityModelWrapper.PresentationSecurityMode presentationSecurityMode2) {
        KgdLogUtil.i(TAG, "onSecurityModeChanged: oldSecurityMode=" + presentationSecurityMode + ", newSecurityMode=" + presentationSecurityMode2);
        int layoutIdFor = getLayoutIdFor(presentationSecurityMode);
        int layoutIdFor2 = getLayoutIdFor(presentationSecurityMode2);
        if (layoutIdFor == layoutIdFor2) {
            return;
        }
        FrameLayout frameLayout = this.bouncerContainerView;
        if (frameLayout != null) {
            frameLayout.removeAllViews();
        }
        View viewInflate = LayoutInflater.from(getContext()).inflate(layoutIdFor2, (ViewGroup) null);
        PresentationInputView presentationInputView = viewInflate instanceof PresentationInputView ? (PresentationInputView) viewInflate : null;
        this.presentationSecurityView = presentationInputView;
        FrameLayout frameLayout2 = this.bouncerContainerView;
        if (frameLayout2 != null) {
            frameLayout2.addView(presentationInputView);
        }
        FrameLayout frameLayout3 = this.bouncerContainerView;
        if (frameLayout3 != null) {
            frameLayout3.invalidate();
        }
        PresentationInputViewController presentationInputViewControllerCreate = ((PresentationInputViewController.Factory) this.presentationInputViewControllerFactory.get()).create(this.presentationSecurityView, presentationSecurityMode2, this.lockIconView);
        this.presentationSecurityViewController = presentationInputViewControllerCreate;
        if (presentationInputViewControllerCreate != null) {
            presentationInputViewControllerCreate.init();
        }
    }

    @Override // android.app.Presentation, android.app.Dialog
    public final void onStart() {
        super.onStart();
        setPresentationShowing(true);
        if (this.isSupportReverseCast) {
            KgdLogUtil.i(TAG, "onStart: registerCallback in keyguardSecurityModelWrapper");
            ((KeyguardSecurityModelWrapper) this.keyguardSecurityModelWrapperLazy.get()).registerCallback(this);
        }
    }

    @Override // android.app.Presentation, android.app.Dialog
    public final void onStop() {
        super.onStop();
        setPresentationShowing(false);
        if (this.isSupportReverseCast) {
            KgdLogUtil.i(TAG, "onStop: unRegisterCallback in keyguardSecurityModelWrapper");
            ((KeyguardSecurityModelWrapper) this.keyguardSecurityModelWrapperLazy.get()).unRegisterCallback(this);
        }
    }
}

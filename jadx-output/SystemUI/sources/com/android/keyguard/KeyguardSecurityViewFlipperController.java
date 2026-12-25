package com.android.keyguard;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.asynclayoutinflater.view.AsyncLayoutInflater;
import com.android.internal.annotations.VisibleForTesting;
import com.android.keyguard.EmergencyButtonController;
import com.android.keyguard.KeyguardInputViewController;
import com.android.keyguard.KeyguardSecurityModel;
import com.android.systemui.R;
import com.android.systemui.flags.FeatureFlags;
import com.android.systemui.util.ViewController;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public class KeyguardSecurityViewFlipperController extends ViewController {
    public AsyncLayoutInflater mAsyncLayoutInflater;
    public final List mChildren;
    public final FeatureFlags mFeatureFlags;
    public final KeyguardInputViewController.Factory mKeyguardSecurityViewControllerFactory;
    public final List mOnViewInflatedListeners;
    public final OplusKeyguardSecurityViewFlipperControllerEx mOplusKeyguardSecurityViewFlipperController;
    public final Set mSecurityModeInProgress;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public interface OnViewInflatedCallback {
        void onViewInflated(KeyguardInputViewController keyguardInputViewController);
    }

    public KeyguardSecurityViewFlipperController(KeyguardSecurityViewFlipper keyguardSecurityViewFlipper, LayoutInflater layoutInflater, AsyncLayoutInflater asyncLayoutInflater, KeyguardInputViewController.Factory factory, EmergencyButtonController.Factory factory2, FeatureFlags featureFlags, OplusKeyguardSecurityViewFlipperControllerEx oplusKeyguardSecurityViewFlipperControllerEx) {
        super(keyguardSecurityViewFlipper);
        this.mChildren = new ArrayList();
        this.mAsyncLayoutInflater = null;
        this.mOnViewInflatedListeners = new ArrayList();
        this.mSecurityModeInProgress = new HashSet();
        this.mKeyguardSecurityViewControllerFactory = factory;
        this.mOplusKeyguardSecurityViewFlipperController = oplusKeyguardSecurityViewFlipperControllerEx;
        oplusKeyguardSecurityViewFlipperControllerEx.bind(this);
        this.mAsyncLayoutInflater = oplusKeyguardSecurityViewFlipperControllerEx.makeNewAsyncLayoutInflater();
        this.mFeatureFlags = featureFlags;
    }

    public final void clearViews() {
        ((KeyguardSecurityViewFlipper) this.mView).removeAllViews();
        this.mChildren.clear();
        this.mAsyncLayoutInflater = null;
        this.mOplusKeyguardSecurityViewFlipperController.clear();
    }

    @VisibleForTesting
    public void getSecurityView(KeyguardSecurityModel.SecurityMode securityMode, KeyguardSecurityCallback keyguardSecurityCallback, OnViewInflatedCallback onViewInflatedCallback) {
        if (this.mOplusKeyguardSecurityViewFlipperController.getOrAsyncInflateSecurityView(securityMode, keyguardSecurityCallback, onViewInflatedCallback)) {
            return;
        }
        for (KeyguardInputViewController keyguardInputViewController : this.mChildren) {
            if (keyguardInputViewController.getSecurityMode() == securityMode) {
                onViewInflatedCallback.onViewInflated(keyguardInputViewController);
                return;
            }
        }
        synchronized (this.mOnViewInflatedListeners) {
            this.mOnViewInflatedListeners.add(onViewInflatedCallback);
        }
        if (this.mSecurityModeInProgress.contains(securityMode)) {
            return;
        }
        this.mSecurityModeInProgress.add(securityMode);
        int iOrdinal = securityMode.ordinal();
        int i = iOrdinal != 2 ? iOrdinal != 3 ? iOrdinal != 4 ? iOrdinal != 5 ? iOrdinal != 6 ? iOrdinal != 11 ? 0 : R.layout.keyguard_secure_lock_device_biometric_auth_view : R.layout.keyguard_sim_puk_view : R.layout.keyguard_sim_pin_view : R.layout.keyguard_pin_motion_layout : R.layout.keyguard_password_motion_layout : R.layout.keyguard_pattern_motion_layout;
        if (i != 0) {
            if (this.mAsyncLayoutInflater == null) {
                this.mAsyncLayoutInflater = this.mOplusKeyguardSecurityViewFlipperController.makeNewAsyncLayoutInflater();
            }
            AsyncLayoutInflater asyncLayoutInflater = this.mAsyncLayoutInflater;
            ViewGroup viewGroup = (ViewGroup) this.mView;
            KeyguardSecurityViewFlipperController$$ExternalSyntheticLambda0 keyguardSecurityViewFlipperController$$ExternalSyntheticLambda0 = new KeyguardSecurityViewFlipperController$$ExternalSyntheticLambda0();
            keyguardSecurityViewFlipperController$$ExternalSyntheticLambda0.f$0 = this;
            keyguardSecurityViewFlipperController$$ExternalSyntheticLambda0.f$1 = securityMode;
            keyguardSecurityViewFlipperController$$ExternalSyntheticLambda0.f$2 = keyguardSecurityCallback;
            VarHandle.storeStoreFence();
            asyncLayoutInflater.inflate(i, viewGroup, keyguardSecurityViewFlipperController$$ExternalSyntheticLambda0);
        }
    }

    public KeyguardSecurityViewFlipper getView() {
        return (KeyguardSecurityViewFlipper) this.mView;
    }

    @Override // com.android.systemui.util.ViewController
    public final void onViewAttached() {
    }

    @Override // com.android.systemui.util.ViewController
    public final void onViewDetached() {
    }

    public void setExpansion(float f) {
        ((KeyguardSecurityViewFlipper) this.mView).setTranslationY(f * ((KeyguardSecurityViewFlipper) r1).getHeight());
    }
}

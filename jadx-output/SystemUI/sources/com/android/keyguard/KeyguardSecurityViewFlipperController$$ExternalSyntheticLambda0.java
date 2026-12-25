package com.android.keyguard;

import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import androidx.asynclayoutinflater.view.AsyncLayoutInflater;
import com.android.keyguard.KeyguardSecurityModel;
import com.android.keyguard.KeyguardSecurityViewFlipperController;
import com.android.systemui.R;
import com.android.systemui.flags.Flags;
import java.util.ArrayList;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class KeyguardSecurityViewFlipperController$$ExternalSyntheticLambda0 implements AsyncLayoutInflater.OnInflateFinishedListener {
    public /* synthetic */ KeyguardSecurityViewFlipperController f$0;
    public /* synthetic */ KeyguardSecurityModel.SecurityMode f$1;
    public /* synthetic */ KeyguardSecurityCallback f$2;

    @Override // androidx.asynclayoutinflater.view.AsyncLayoutInflater.OnInflateFinishedListener
    public final void onInflateFinished(View view, int i, ViewGroup viewGroup) {
        ArrayList arrayList;
        KeyguardSecurityViewFlipperController keyguardSecurityViewFlipperController = this.f$0;
        KeyguardSecurityModel.SecurityMode securityMode = this.f$1;
        KeyguardSecurityCallback keyguardSecurityCallback = this.f$2;
        ((KeyguardSecurityViewFlipper) keyguardSecurityViewFlipperController.mView).addView(view);
        keyguardSecurityViewFlipperController.mSecurityModeInProgress.remove(securityMode);
        KeyguardInputViewController keyguardInputViewControllerCreate = keyguardSecurityViewFlipperController.mKeyguardSecurityViewControllerFactory.create((KeyguardInputView) view, securityMode, keyguardSecurityCallback, keyguardSecurityViewFlipperController.mOplusKeyguardSecurityViewFlipperController);
        Log.i("KeyguardSecurityView", "inflating on bg thread finish view = " + view + ", securityMode = " + securityMode);
        keyguardInputViewControllerCreate.init();
        keyguardSecurityViewFlipperController.mChildren.add(keyguardInputViewControllerCreate);
        synchronized (keyguardSecurityViewFlipperController.mOnViewInflatedListeners) {
            arrayList = new ArrayList(keyguardSecurityViewFlipperController.mOnViewInflatedListeners);
            keyguardSecurityViewFlipperController.mOnViewInflatedListeners.clear();
        }
        int size = arrayList.size();
        boolean z = false;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            ((KeyguardSecurityViewFlipperController.OnViewInflatedCallback) obj).onViewInflated(keyguardInputViewControllerCreate);
        }
        if (keyguardSecurityViewFlipperController.mFeatureFlags.isEnabled(Flags.LOCKSCREEN_ENABLE_LANDSCAPE)) {
            if (keyguardSecurityViewFlipperController.getResources().getBoolean(R.bool.update_bouncer_constraints) && keyguardSecurityViewFlipperController.getResources().getConfiguration().orientation == 2) {
                z = true;
            }
            KeyguardInputView securityView = ((KeyguardSecurityViewFlipper) keyguardSecurityViewFlipperController.mView).getSecurityView();
            if (securityView != null) {
                securityView.updateConstraints(z);
            }
        }
    }
}

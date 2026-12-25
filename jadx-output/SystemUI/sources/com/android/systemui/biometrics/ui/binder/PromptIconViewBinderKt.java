package com.android.systemui.biometrics.ui.binder;

import android.content.res.Resources;
import androidx.car.app.model.constraints.ActionsConstraints$$ExternalSyntheticOutline0;
import com.airbnb.lottie.LottieAnimationView;
import com.android.settingslib.widget.LottieColorUtils;
import com.android.systemui.biometrics.BiometricAuthIconAssets;
import com.android.systemui.biometrics.ui.viewmodel.BiometricAuthIconViewModel;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class PromptIconViewBinderKt {
    private static final String TAG = "PromptIconViewBinder";

    public static final void updateAsset(LottieAnimationView lottieAnimationView, String str, int i, boolean z, boolean z2, BiometricAuthIconViewModel.BiometricAuthModalities biometricAuthModalities) throws Resources.NotFoundException {
        String strM;
        try {
            strM = lottieAnimationView.getContext().getResources().getResourceEntryName(i);
        } catch (Resources.NotFoundException unused) {
            strM = ActionsConstraints$$ExternalSyntheticOutline0.m(i, "Asset ", " not found");
        }
        PromptIconViewBinderKt$setFailureListener$1 promptIconViewBinderKt$setFailureListener$1 = new PromptIconViewBinderKt$setFailureListener$1();
        promptIconViewBinderKt$setFailureListener$1.$type = str;
        promptIconViewBinderKt$setFailureListener$1.$activeBiometricAuthType = biometricAuthModalities;
        promptIconViewBinderKt$setFailureListener$1.$asset = i;
        promptIconViewBinderKt$setFailureListener$1.$assetName = strM;
        VarHandle.storeStoreFence();
        lottieAnimationView.setFailureListener(promptIconViewBinderKt$setFailureListener$1);
        lottieAnimationView.pauseAnimation();
        lottieAnimationView.setAnimation(i);
        BiometricAuthIconAssets.INSTANCE.getClass();
        if (BiometricAuthIconAssets.animatingFromSfpsAuthenticating(i)) {
            lottieAnimationView.setMinFrame(158);
        } else {
            lottieAnimationView.setFrame(0);
        }
        if (z) {
            lottieAnimationView.loop(z2);
            lottieAnimationView.playAnimation();
        }
        LottieColorUtils.applyDynamicColors(lottieAnimationView.getContext(), lottieAnimationView);
        LottieColorUtils.applyMaterialColor(lottieAnimationView.getContext(), lottieAnimationView);
    }
}

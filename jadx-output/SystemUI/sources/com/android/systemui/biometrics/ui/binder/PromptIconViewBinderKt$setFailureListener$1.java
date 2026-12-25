package com.android.systemui.biometrics.ui.binder;

import android.util.Log;
import com.airbnb.lottie.LottieListener;
import com.android.systemui.biometrics.ui.viewmodel.BiometricAuthIconViewModel;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class PromptIconViewBinderKt$setFailureListener$1 implements LottieListener {
    public /* synthetic */ BiometricAuthIconViewModel.BiometricAuthModalities $activeBiometricAuthType;
    public /* synthetic */ int $asset;
    public /* synthetic */ String $assetName;
    public /* synthetic */ String $type;

    @Override // com.airbnb.lottie.LottieListener
    public final void onResult(Object obj) {
        Log.d("PromptIconViewBinder", "Collecting " + this.$type + ": activeBiometricAuthType = " + this.$activeBiometricAuthType + ", invalid resource id: " + this.$asset + ", name " + this.$assetName, (Throwable) obj);
    }
}

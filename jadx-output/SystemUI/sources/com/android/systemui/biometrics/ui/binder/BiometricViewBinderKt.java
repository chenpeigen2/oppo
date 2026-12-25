package com.android.systemui.biometrics.ui.binder;

import android.content.Context;
import com.android.systemui.R;
import com.android.systemui.biometrics.shared.model.BiometricModalities;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class BiometricViewBinderKt {
    private static final String TAG = "BiometricViewBinder";

    public static final String access$asDefaultHelpMessage(BiometricModalities biometricModalities, Context context) {
        return biometricModalities.getHasFingerprint() ? context.getString(R.string.fingerprint_dialog_touch_sensor) : "";
    }
}

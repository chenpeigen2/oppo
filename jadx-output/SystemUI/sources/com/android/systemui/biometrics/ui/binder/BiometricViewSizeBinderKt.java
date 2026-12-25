package com.android.systemui.biometrics.ui.binder;

import androidx.constraintlayout.widget.ConstraintSet;
import com.android.systemui.R;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class BiometricViewSizeBinderKt {
    public static final void access$applyMarginConstraint(ConstraintSet constraintSet, int i, int i2, int i3) {
        if (i2 == 0) {
            return;
        }
        constraintSet.clear(R.id.biometric_icon, i3);
        if (i == 1 || i == 2) {
            constraintSet.connect(R.id.biometric_icon, i, 0, i);
        }
        constraintSet.setMargin(R.id.biometric_icon, i, i2);
    }
}

package com.oplus.systemui.biometrics;

import android.animation.Animator;
import android.content.Context;
import android.util.AttributeSet;
import android.widget.TextView;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public class OplusBiometricFailedTextView extends TextView {
    public static final /* synthetic */ int $r8$clinit = 0;
    public Animator mFailedAnimator;

    public OplusBiometricFailedTextView(Context context) {
        this(context, null);
    }

    public OplusBiometricFailedTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public OplusBiometricFailedTextView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }
}

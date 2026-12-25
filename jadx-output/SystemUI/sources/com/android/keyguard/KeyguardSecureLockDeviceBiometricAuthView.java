package com.android.keyguard;

import android.R;
import android.content.Context;
import android.util.AttributeSet;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class KeyguardSecureLockDeviceBiometricAuthView extends KeyguardInputView {
    public /* synthetic */ KeyguardSecureLockDeviceBiometricAuthView(Context context, AttributeSet attributeSet, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? null : attributeSet);
    }

    @Override // com.android.keyguard.KeyguardInputView
    public CharSequence getTitle() {
        return getResources().getString(R.string.mediasize_japanese_oufuku);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public KeyguardSecureLockDeviceBiometricAuthView(Context context) {
        this(context, null, 2, 0 == true ? 1 : 0);
    }

    public KeyguardSecureLockDeviceBiometricAuthView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }
}

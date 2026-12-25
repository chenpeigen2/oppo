package com.oplus.keyguard.security.view;

import android.content.Context;
import android.util.AttributeSet;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public abstract class OplusKeyguardAbsKeyInputView extends OplusKeyguardInputView {
    public static final Companion Companion = new Companion();
    public static final String TAG = "OplusKeyguardAbsKeyInputView";

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    public OplusKeyguardAbsKeyInputView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public abstract void resetPasswordText(boolean z, boolean z2, WrongAnimationType wrongAnimationType);

    public abstract void setPasswordEntryEnabled(boolean z, boolean z2);
}

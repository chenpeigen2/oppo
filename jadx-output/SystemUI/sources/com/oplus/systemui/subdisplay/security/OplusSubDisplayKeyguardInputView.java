package com.oplus.systemui.subdisplay.security;

import android.content.Context;
import android.util.AttributeSet;
import com.oplus.keyguard.security.view.OplusKeyguardInputView;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public abstract class OplusSubDisplayKeyguardInputView extends OplusKeyguardInputView {
    public static final /* synthetic */ int $r8$clinit = 0;

    public OplusSubDisplayKeyguardInputView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public abstract void setPasswordEntryEnabled(boolean z, boolean z2);
}

package com.oplus.systemui.keyguard.presentation.view;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.LinearLayout;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public abstract class PresentationInputView extends LinearLayout {
    public static final /* synthetic */ int $r8$clinit = 0;

    public PresentationInputView(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
    }

    public abstract void resetPasswordText(boolean z);

    public abstract void setPasswordEntryEnabled(boolean z, boolean z2);
}

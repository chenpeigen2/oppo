package com.oplus.systemui.seamless.widget;

import android.content.Context;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class ClockFakeFrame extends StartSideFakeFrame {
    public ClockFakeFrame(Context context) {
        super(context);
    }

    @Override // com.oplus.systemui.seamless.widget.StatusBarFakeFrame, com.android.systemui.plugins.qs.QSFakeStatusElement
    public float getRealStatusElementLocX() {
        if (getScaleX() == 1.0f) {
            return super.getRealStatusElementLocX();
        }
        return getAbsoluteTranslationX(getMView()) + getAbsoluteLeft(getMView());
    }
}

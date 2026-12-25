package com.oplus.systemui.keyguard.wallpaper;

import android.widget.TextView;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class ShadowController {
    public static final ShadowController INSTANCE = new ShadowController();

    public final void setShadowLayer(TextView... textViewArr) {
        for (TextView textView : textViewArr) {
            if (textView != null) {
                textView.setShadowLayer(6.0f, 0.0f, 0.0f, 855638016);
            }
        }
    }
}

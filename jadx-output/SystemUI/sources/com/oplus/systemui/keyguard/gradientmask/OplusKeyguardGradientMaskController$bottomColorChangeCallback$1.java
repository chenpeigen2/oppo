package com.oplus.systemui.keyguard.gradientmask;

import android.graphics.Bitmap;
import com.android.systemui.keyguard.helper.ColorChangeCallback;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class OplusKeyguardGradientMaskController$bottomColorChangeCallback$1 implements ColorChangeCallback {
    public /* synthetic */ OplusKeyguardGradientMaskController this$0;

    @Override // com.android.systemui.keyguard.helper.ColorChangeCallback
    public /* bridge */ /* synthetic */ void onColorBitmapChanged(boolean z, Bitmap bitmap) {
        super.onColorBitmapChanged(z, bitmap);
    }

    @Override // com.android.systemui.keyguard.helper.ColorChangeCallback
    public final void onColorChanged(int i, boolean z) {
        this.this$0.capsuleMaskView.onBottomAreaColorChanged(z);
    }
}

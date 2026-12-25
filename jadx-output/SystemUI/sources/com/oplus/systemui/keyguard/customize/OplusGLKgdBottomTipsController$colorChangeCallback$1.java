package com.oplus.systemui.keyguard.customize;

import android.graphics.Bitmap;
import com.android.systemui.R;
import com.android.systemui.keyguard.helper.ColorChangeCallback;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusGLKgdBottomTipsController$colorChangeCallback$1 implements ColorChangeCallback {
    public /* synthetic */ OplusGLKgdBottomTipsController this$0;

    @Override // com.android.systemui.keyguard.helper.ColorChangeCallback
    public /* bridge */ /* synthetic */ void onColorBitmapChanged(boolean z, Bitmap bitmap) {
        super.onColorBitmapChanged(z, bitmap);
    }

    @Override // com.android.systemui.keyguard.helper.ColorChangeCallback
    public final void onColorChanged(int i, boolean z) {
        OplusGLKgdBottomTipsController oplusGLKgdBottomTipsController = this.this$0;
        oplusGLKgdBottomTipsController.curTextColor = z ? oplusGLKgdBottomTipsController.getResources().getColor(R.color.kgd_bottom_text_dark_color, oplusGLKgdBottomTipsController.context.getTheme()) : oplusGLKgdBottomTipsController.getResources().getColor(R.color.kgd_bottom_text_light_color, oplusGLKgdBottomTipsController.context.getTheme());
        oplusGLKgdBottomTipsController.affordanceTipsView.setTextColor(oplusGLKgdBottomTipsController.curTextColor);
        oplusGLKgdBottomTipsController.affordanceTipsView.setInverseColorTextShadow(z);
    }
}

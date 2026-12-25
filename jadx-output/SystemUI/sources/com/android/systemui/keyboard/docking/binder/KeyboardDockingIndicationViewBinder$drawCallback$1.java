package com.android.systemui.keyboard.docking.binder;

import android.graphics.Paint;
import com.android.systemui.surfaceeffects.view.PaintDrawCallback;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class KeyboardDockingIndicationViewBinder$drawCallback$1 implements PaintDrawCallback {
    public /* synthetic */ KeyboardDockingIndicationViewBinder this$0;

    @Override // com.android.systemui.surfaceeffects.view.PaintDrawCallback
    public final void onDraw(Paint paint) {
        this.this$0.glowEffectView.draw(paint);
    }
}

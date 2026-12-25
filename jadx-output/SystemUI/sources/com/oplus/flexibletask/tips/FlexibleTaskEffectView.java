package com.oplus.flexibletask.tips;

import android.content.Context;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import com.android.launcher3.icons.IconProvider$$ExternalSyntheticOutline0;
import com.effects.lingguang.LingguangEffect;
import com.effects.lingguang.sysfx.SysFXEffect;
import com.effects.lingguang.sysfx.SysFXView;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public class FlexibleTaskEffectView extends View implements SysFXView {
    SysFXEffect mEffect;

    public FlexibleTaskEffectView(Context context) {
        this(context, null, 0);
    }

    @Override // com.effects.lingguang.sysfx.SysFXView
    public void SetEffect(SysFXEffect sysFXEffect) {
        this.mEffect = (LingguangEffect) sysFXEffect;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        try {
            if (this.mEffect == null || canvas == null || !canvas.isHardwareAccelerated()) {
                return;
            }
            this.mEffect.onDraw(canvas);
        } catch (Exception e) {
            IconProvider$$ExternalSyntheticOutline0.m(e, new StringBuilder("onDraw error: "), "FlexibleTaskEffectView");
        }
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        Log.i("FlexibleTaskEffectView", "Size change registered to " + i + ", " + i2);
        SysFXEffect sysFXEffect = this.mEffect;
        if (sysFXEffect != null) {
            sysFXEffect.onSizeChanged(i, i2, i3, i4);
        }
    }

    public void release() {
        this.mEffect = null;
    }

    public FlexibleTaskEffectView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public FlexibleTaskEffectView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }
}

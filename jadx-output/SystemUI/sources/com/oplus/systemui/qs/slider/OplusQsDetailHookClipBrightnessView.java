package com.oplus.systemui.qs.slider;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import com.android.systemui.R;
import com.oplus.systemui.qs.base.seek.ClipBrightnessView;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusQsDetailHookClipBrightnessView extends ClipBrightnessView {
    public OplusQsDetailHookClipBrightnessView(Context context) {
        super(context);
    }

    @Override // com.oplus.systemui.qs.base.seek.ClipBrightnessView
    public void handleDraw(Canvas canvas) {
        Drawable brightnessIcon = getBrightnessIcon();
        if (brightnessIcon != null) {
            canvas.rotate(getDegree(), getWidth() / 2, getHeight() / 2);
            brightnessIcon.setBounds(0, 0, getWidth(), getHeight());
            brightnessIcon.draw(canvas);
        }
    }

    @Override // com.oplus.systemui.qs.base.seek.ClipBrightnessView
    public final void updateIconColor() {
        int currentColor = OplusQsDetailColorUtil.INSTANCE.getCurrentColor(getContext());
        setBrightnessIcon(getContext().getDrawable(R.drawable.oplus_qs_detail_brightness_icon));
        Drawable brightnessIcon = getBrightnessIcon();
        if (brightnessIcon != null) {
            brightnessIcon.setColorFilter(currentColor, PorterDuff.Mode.SRC_IN);
        }
    }

    @Override // com.oplus.systemui.qs.base.seek.ClipBrightnessView
    public final void updateRotation(float f, int i) {
        updateRotation(f);
    }
}

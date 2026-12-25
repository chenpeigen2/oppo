package com.oplus.systemui.qs.slider;

import android.content.Context;
import android.graphics.PorterDuff;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusQsDetailHookVolumeIconView extends OplusQsDetailVolumeIconView {
    public boolean disableTheme;

    public OplusQsDetailHookVolumeIconView(Context context) {
        super(context);
        this.disableTheme = true;
    }

    @Override // com.oplus.systemui.qs.base.seek.OplusQsVolumeIconView
    public boolean getDisableTheme() {
        return this.disableTheme;
    }

    @Override // com.oplus.systemui.qs.slider.OplusQsDetailVolumeIconView, com.oplus.systemui.qs.base.seek.OplusQsVolumeIconView
    public int getUnMuteIconColor() {
        return OplusQsDetailColorUtil.INSTANCE.getCurrentColor(getContext());
    }

    @Override // com.oplus.systemui.qs.slider.OplusQsDetailVolumeIconView, com.oplus.systemui.qs.base.seek.OplusQsVolumeIconView
    public final boolean isAboveThreshold(int i, int i2) {
        return i2 > 0;
    }

    @Override // com.oplus.systemui.qs.base.seek.OplusQsVolumeIconView
    public void setDisableTheme(boolean z) {
        this.disableTheme = z;
    }

    @Override // com.oplus.systemui.qs.base.seek.OplusQsVolumeIconView
    public final void updateIconColor(boolean z, boolean z2) {
        int unMuteIconColor = z2 ? getUnMuteIconColor() : super.getMuteIconColor();
        setAlpha(1.0f);
        if (unMuteIconColor != 0) {
            setColorFilter(unMuteIconColor, PorterDuff.Mode.SRC_IN);
        } else {
            clearColorFilter();
        }
    }
}

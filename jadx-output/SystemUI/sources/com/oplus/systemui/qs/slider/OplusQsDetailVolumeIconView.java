package com.oplus.systemui.qs.slider;

import android.content.Context;
import android.util.AttributeSet;
import com.oplus.systemui.qs.base.seek.OplusQsVolumeIconView;
import com.oplus.systemui.qs.base.util.QsColorUtil;
import com.oplus.systemui.qs.base.util.QsColorfulConfigUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public class OplusQsDetailVolumeIconView extends OplusQsVolumeIconView {
    public float ratio;

    public OplusQsDetailVolumeIconView(Context context) {
        super(context);
        this.ratio = 1.0f;
    }

    @Override // com.oplus.systemui.qs.base.seek.OplusQsVolumeIconView
    public final boolean checkLevelChanged(int i, int i2) {
        return i != i2;
    }

    public final float getRatio() {
        return this.ratio;
    }

    @Override // com.oplus.systemui.qs.base.seek.OplusQsVolumeIconView
    public int getUnMuteIconColor() {
        return (QsColorUtil.INSTANCE.getEnableSeparateNotificationAndQS() && QsColorfulConfigUtil.INSTANCE.getEnableColorfulConfig()) ? QsColorfulConfigUtil.QS_COLORFUL_ICON_ACTIVE_BLUE_COLOR : super.getUnMuteIconColor();
    }

    @Override // com.oplus.systemui.qs.base.seek.OplusQsVolumeIconView
    public boolean isAboveThreshold(int i, int i2) {
        return i >= ((int) (20.0f * this.ratio));
    }

    public final void setRatio(float f) {
        this.ratio = f;
    }

    public OplusQsDetailVolumeIconView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.ratio = 1.0f;
    }

    public OplusQsDetailVolumeIconView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.ratio = 1.0f;
    }
}

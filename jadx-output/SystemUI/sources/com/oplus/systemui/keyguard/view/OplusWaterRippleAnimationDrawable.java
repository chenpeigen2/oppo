package com.oplus.systemui.keyguard.view;

import android.content.Context;
import androidx.recyclerview.widget.ChildHelper$$ExternalSyntheticOutline0;
import com.android.keyguard.base.OplusKeyguardCtrl$$ExternalSyntheticOutline0;
import com.oplus.keyguard.KeyguardVFXController;
import com.oplus.systemui.keyguard.view.OplusAnimationDrawable;
import com.oplusos.keyguard.statistic.KeyguardStatistic;
import com.oplusos.keyguard.utils.KgdLogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusWaterRippleAnimationDrawable extends OplusAnimationDrawable {
    public final float[] mCenter;
    public final Context mContext;
    public final KeyguardVFXController mKeyguardVFXController;

    public OplusWaterRippleAnimationDrawable(Context context, OplusAnimationDrawable.Options options) {
        super(context, options);
        this.mKeyguardVFXController = null;
        this.mCenter = new float[2];
        this.mContext = context;
        this.mKeyguardVFXController = KeyguardVFXController.getInstance(context);
    }

    @Override // com.oplus.systemui.keyguard.view.OplusAnimationDrawable, android.graphics.drawable.AnimationDrawable, android.graphics.drawable.Animatable
    public final void start() {
        int i;
        int i2;
        super.start();
        try {
            i = (int) (60.0f * this.mContext.getResources().getDisplayMetrics().density);
        } catch (Exception unused) {
            KgdLogUtil.i("OplusWaterRippleAnimationDrawable", "use default value");
            i = 180;
        }
        try {
            i2 = (int) (117.0f * this.mContext.getResources().getDisplayMetrics().density);
        } catch (Exception unused2) {
            KgdLogUtil.i("OplusWaterRippleAnimationDrawable", "use default value");
            i2 = 350;
        }
        StringBuilder sb = new StringBuilder(" circle (");
        sb.append(this.mCenter[0]);
        sb.append(",");
        ChildHelper$$ExternalSyntheticOutline0.m(this.mCenter[1], i, ") startR: ", " endR: ", sb);
        OplusKeyguardCtrl$$ExternalSyntheticOutline0.m(i2, "OplusWaterRippleAnimationDrawable", sb);
        this.mKeyguardVFXController.startVFXAnimation(KeyguardVFXController.ANIMATION_URA, 0, 0, null, 321, this.mCenter, i, i2);
        KeyguardStatistic.sendEventData(this.mContext, "counts_unlock_ripple", null);
    }
}

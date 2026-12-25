package com.android.systemui.qs;

import android.content.Context;
import android.graphics.PointF;
import android.view.View;
import androidx.appcompat.graphics.drawable.DrawerArrowDrawable$$ExternalSyntheticOutline0;
import com.android.systemui.qs.OplusQSTransitionAnimatorController;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class OplusQSTileAnimatorUtils {
    public static final OplusQSTileAnimatorUtils INSTANCE = new OplusQSTileAnimatorUtils();
    private static final String TAG = "OplusQSTileAnimatorUtils";

    public static final float getCornerRadius(Context context, float f) {
        return f * context.getResources().getDisplayMetrics().density;
    }

    public static final float lerp(float f, float f2, float f3) {
        return DrawerArrowDrawable$$ExternalSyntheticOutline0.m(f2, f, f3, f);
    }

    public static final float map(float f, PointF pointF, PointF pointF2) {
        if (pointF.x >= pointF.y || pointF2.x >= pointF2.y) {
            LogUtil.e$default(LogUtil.TAG_QS, TAG, "Range must be valid. ", null, 8);
        }
        float f2 = pointF.x;
        if (f <= f2) {
            return pointF2.x;
        }
        float f3 = pointF.y;
        if (f >= f3) {
            return pointF2.y;
        }
        return lerp(pointF2.x, pointF2.y, (f - f2) / (f3 - f2));
    }

    public static final void setSmoothOutlineRoundCorner(View view, OplusQSTransitionAnimatorController.SmoothOutlineProvider smoothOutlineProvider) {
        if (view != null) {
            view.setOutlineProvider(smoothOutlineProvider);
            view.setClipToOutline(true);
            view.invalidateOutline();
        }
    }
}

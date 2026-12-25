package com.oplus.systemui.keyguard.anim;

import android.app.ActivityManager;
import android.content.Context;
import android.content.Intent;
import android.graphics.Outline;
import android.graphics.PointF;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewOutlineProvider;
import androidx.appcompat.graphics.drawable.DrawerArrowDrawable$$ExternalSyntheticOutline0;
import com.oplus.content.OplusIntent;
import com.oplus.graphics.OplusOutline;
import com.oplus.multiapp.OplusMultiAppManager;
import com.oplusos.keyguard.utils.KgdLogUtil;
import java.util.List;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class WidgetAnimatorUtils {
    public static final WidgetAnimatorUtils INSTANCE = new WidgetAnimatorUtils();
    private static OnGoingToSleepListener onGoingToSleepListener;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class SmoothOutlineProvider extends ViewOutlineProvider {
        private final Rect cropRect;
        public final float radius;
        public final float weight;

        public SmoothOutlineProvider(float f, float f2, Rect rect) {
            this.radius = f;
            this.weight = f2;
            this.cropRect = rect;
        }

        @Override // android.view.ViewOutlineProvider
        public void getOutline(View view, Outline outline) {
            int height;
            int width;
            int i;
            int i2;
            int i3;
            if (view != null) {
                width = view.getWidth();
                height = view.getHeight();
            } else {
                height = 0;
                width = 0;
            }
            Rect rect = this.cropRect;
            if (rect != null) {
                int i4 = rect.left;
                int i5 = rect.top;
                width = rect.right;
                i3 = i5;
                i2 = i4;
                i = rect.bottom;
            } else {
                i = height;
                i2 = 0;
                i3 = 0;
            }
            int i6 = width;
            if (outline != null) {
                new OplusOutline(outline).setSmoothRoundRect(i2, i3, i6, i, this.radius, this.weight);
            }
        }
    }

    public static final void cancelCurrentRunningTransitionAnimation(String str) {
        OnGoingToSleepListener onGoingToSleepListener2 = onGoingToSleepListener;
        if (onGoingToSleepListener2 != null) {
            WidgetTransitionAnimatorController$createController$1 widgetTransitionAnimatorController$createController$1 = (WidgetTransitionAnimatorController$createController$1) onGoingToSleepListener2;
            KgdLogUtil.i("WidgetTransitionAnimatorController", "cancel transition animation for sleep");
            if (widgetTransitionAnimatorController$createController$1.isAnimationStarted) {
                widgetTransitionAnimatorController$createController$1.setCanceledReplaceByEnded(true);
                widgetTransitionAnimatorController$createController$1.setCancelAnimator(true);
            }
        }
    }

    public static final float getCornerRadius(Context context, float f) {
        return f * context.getResources().getDisplayMetrics().density;
    }

    public static final boolean hasMultiAppChooser(Intent intent, String str) {
        List multiAppUids;
        return (OplusIntent.getOplusFlags(intent) & 2048) == 0 && ActivityManager.getCurrentUser() == 0 && (multiAppUids = OplusMultiAppManager.getInstance().getMultiAppUids(str)) != null && !multiAppUids.isEmpty() && OplusMultiAppManager.getInstance().getMultiAppAccessMode(str) == 0;
    }

    public static final float map(float f, PointF pointF, PointF pointF2) {
        float f2 = pointF.x;
        float f3 = pointF.y;
        if (f2 < f3) {
            float f4 = pointF2.x;
            float f5 = pointF2.y;
            if (f4 < f5) {
                return f <= f2 ? f4 : f >= f3 ? f5 : DrawerArrowDrawable$$ExternalSyntheticOutline0.m(f5, f4, (f - f2) / (f3 - f2), f4);
            }
        }
        Path$$ExternalSyntheticBUOutline0.m("Range must be valid. ");
        return 0.0f;
    }

    public static final void setGoingToSleepListener(OnGoingToSleepListener onGoingToSleepListener2) {
        onGoingToSleepListener = onGoingToSleepListener2;
    }

    public static final void setSmoothOutlineRoundCorner(View view, Rect rect, float f, float f2, float f3) {
        if (f3 <= 0.0f) {
            f3 = 1.0f;
        }
        if (view != null) {
            view.setOutlineProvider(new SmoothOutlineProvider(f / f3, f2, rect));
            view.setClipToOutline(true);
            view.invalidateOutline();
        }
    }
}

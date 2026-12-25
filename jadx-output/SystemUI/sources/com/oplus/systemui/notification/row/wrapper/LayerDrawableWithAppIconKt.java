package com.oplus.systemui.notification.row.wrapper;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import com.android.systemui.R;
import com.oplus.systemui.notification.utlils.DrawableWithBadge;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public abstract class LayerDrawableWithAppIconKt {
    public static final Drawable createBackgroundWithAppIcon(Context context, Drawable drawable, Drawable drawable2, String str, Integer num) throws Resources.NotFoundException {
        Drawable drawableMutate;
        int iIntValue = num != null ? num.intValue() : context.getResources().getDimensionPixelSize(R.dimen.notification_group_header_icon_size);
        Drawable roundRectDrawable = getRoundRectDrawable(drawable, iIntValue / 2, iIntValue, iIntValue, context, str);
        if (roundRectDrawable == null) {
            return drawable;
        }
        if (drawable2 == null || (drawableMutate = drawable2.mutate()) == null) {
            return roundRectDrawable;
        }
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.notification_header_icon_badge_overflow);
        int dimensionPixelSize2 = context.getResources().getDimensionPixelSize(R.dimen.notification_header_icon_content_size);
        float dimension = dimensionPixelSize2 > 0 ? context.getResources().getDimension(R.dimen.fullscreen_banner_header_icon_radius) / dimensionPixelSize2 : 0.0f;
        DrawableWithBadge drawableWithBadge = new DrawableWithBadge(roundRectDrawable);
        drawableWithBadge.mainPaddingFactor = 0.0f;
        drawableWithBadge.badgeSizeScale = 0.42f;
        drawableWithBadge.intrinsicContentSizePx = iIntValue;
        drawableWithBadge.relayoutIfHasBounds();
        drawableWithBadge.overflowEndPx = dimensionPixelSize < 0 ? 0 : dimensionPixelSize;
        if (dimensionPixelSize < 0) {
            dimensionPixelSize = 0;
        }
        drawableWithBadge.overflowBottomPx = dimensionPixelSize;
        drawableWithBadge.badgeSquareBounds = true;
        drawableWithBadge.relayoutIfHasBounds();
        drawableWithBadge.setBadgeCornerRadiusFraction(dimension);
        drawableWithBadge.setBadge(drawableMutate, null);
        return drawableWithBadge;
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x001d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final android.graphics.drawable.Drawable getRoundRectDrawable(android.graphics.drawable.Drawable r10, int r11, int r12, int r13, android.content.Context r14, java.lang.String r15) {
        /*
            Method dump skipped, instructions count: 257
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.notification.row.wrapper.LayerDrawableWithAppIconKt.getRoundRectDrawable(android.graphics.drawable.Drawable, int, int, int, android.content.Context, java.lang.String):android.graphics.drawable.Drawable");
    }
}

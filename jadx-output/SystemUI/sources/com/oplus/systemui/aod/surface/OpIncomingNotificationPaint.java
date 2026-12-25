package com.oplus.systemui.aod.surface;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.text.StaticLayout;
import android.text.TextPaint;
import com.android.systemui.R;
import com.oplus.systemui.aod.aodclock.util.CommonUtils;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public class OpIncomingNotificationPaint {
    public static final String[] LAST_NOTIFICATION_FIRST = {"com.google.android.gm"};
    public final Context mContext;
    public Drawable mDrawable;
    public StaticLayout mHeaderLayout;
    public final int mHeaderMarginStart;
    public final Point mHeaderPoint;
    public final Rect mIconRect;
    public final int mIconSize;
    public final boolean mIsRTL;
    public int mLayoutHeight;
    public int mMainColor;
    public StaticLayout mMessageLayout;
    public final int mMessageMarginTop;
    public final Point mMessagePoint;
    public final TextPaint mPaint;
    public final int mScreenWidth;
    public StaticLayout mTitleLayout;
    public final int mTitleMarginTop;
    public final Point mTitlePoint;

    public OpIncomingNotificationPaint(Context context) throws Resources.NotFoundException {
        this.mContext = context;
        TextPaint textPaint = new TextPaint();
        this.mPaint = textPaint;
        textPaint.setAntiAlias(true);
        textPaint.setColor(-1);
        textPaint.setTextSize(CommonUtils.dpToPixels(context, 16.0f));
        boolean z = context.getResources().getConfiguration().getLayoutDirection() == 1;
        this.mIsRTL = z;
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.single_notification_horizontal_margin);
        int dimensionPixelSize2 = context.getResources().getDimensionPixelSize(R.dimen.single_notification_icon_size);
        this.mIconSize = dimensionPixelSize2;
        int dimensionPixelSize3 = context.getResources().getDimensionPixelSize(R.dimen.sinlge_notification_header_marginLeft);
        this.mHeaderMarginStart = dimensionPixelSize3;
        this.mTitleMarginTop = context.getResources().getDimensionPixelSize(R.dimen.single_notification_title_margin_top);
        this.mMessageMarginTop = context.getResources().getDimensionPixelSize(R.dimen.single_notification_text1_margin_top);
        int i = context.getResources().getDisplayMetrics().widthPixels;
        this.mScreenWidth = i;
        if (z) {
            int i2 = i - dimensionPixelSize;
            this.mIconRect = new Rect(i2 - dimensionPixelSize2, 0, i2, dimensionPixelSize2);
            this.mHeaderPoint = new Point(dimensionPixelSize, 0);
            this.mTitlePoint = new Point(dimensionPixelSize, 0);
            this.mMessagePoint = new Point(dimensionPixelSize, 0);
            return;
        }
        Rect rect = new Rect(dimensionPixelSize, 0, dimensionPixelSize + dimensionPixelSize2, dimensionPixelSize2);
        this.mIconRect = rect;
        this.mHeaderPoint = new Point(rect.right + dimensionPixelSize3, 0);
        this.mTitlePoint = new Point(dimensionPixelSize, 0);
        this.mMessagePoint = new Point(dimensionPixelSize, 0);
    }
}

package com.coui.appcompat.seekbar;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.RectShape;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import com.android.systemui.R;
import com.coui.appcompat.contextutil.COUIContextUtil;
import com.oplus.zoom.common.zoomparameter.SmallScreenZoomParameter;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public class TextDrawable extends ShapeDrawable {
    public final Context mContext;
    public final int mFontSize;
    public final int mMarginBottom;
    public final int mPaddingEnd;
    public String mText;
    public final int mTextHeight;
    public final Paint mTextPaint;

    public TextDrawable(Context context) {
        super(new RectShape());
        this.mText = "";
        this.mContext = context;
        this.mFontSize = context.getResources().getDimensionPixelOffset(R.dimen.coui_seekbar_popup_text_size_small);
        this.mTextHeight = context.getResources().getDimensionPixelOffset(R.dimen.coui_seekbar_popup_text_height);
        this.mMarginBottom = context.getResources().getDimensionPixelOffset(R.dimen.coui_seekbar_popup_text_margin_bottom);
        this.mPaddingEnd = context.getResources().getDimensionPixelOffset(R.dimen.coui_seekbar_popup_text_padding_end);
        Paint paint = new Paint();
        this.mTextPaint = paint;
        paint.setColor(COUIContextUtil.getAttrColor(context, R.attr.couiColorPrimaryNeutral));
        paint.setAntiAlias(true);
        paint.setStyle(Paint.Style.FILL);
        paint.setTypeface(Typeface.create("sans-serif-medium", 0));
        if (context.getResources().getConfiguration().getLayoutDirection() == 1) {
            paint.setTextAlign(Paint.Align.LEFT);
        } else {
            paint.setTextAlign(Paint.Align.RIGHT);
        }
        paint.setStrokeWidth(0.0f);
        getPaint().setColor(0);
    }

    @Override // android.graphics.drawable.ShapeDrawable, android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        super.draw(canvas);
        Rect bounds = getBounds();
        int iSave = canvas.save();
        canvas.translate(bounds.left, bounds.top);
        this.mTextPaint.setTextSize(this.mFontSize);
        boolean z = ListPopupWindow$$ExternalSyntheticOutline0.m(this.mContext) == 1;
        String str = this.mText;
        int i = this.mPaddingEnd;
        if (z) {
            canvas.drawText(str, i, this.mFontSize, this.mTextPaint);
        } else {
            canvas.drawText(str, 144 - i, this.mFontSize, this.mTextPaint);
        }
        canvas.restoreToCount(iSave);
    }

    @Override // android.graphics.drawable.ShapeDrawable, android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.mTextHeight + this.mMarginBottom;
    }

    @Override // android.graphics.drawable.ShapeDrawable, android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return SmallScreenZoomParameter.SMALL_PORT_SCREEN_PORT_APP_ZOOM_BOTTOM_OFFSET_DP;
    }

    public void setText(String str) {
        this.mText = str;
    }
}

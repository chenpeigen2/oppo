package com.android.wm.shell.common.split;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Point;
import android.util.AttributeSet;
import android.view.RoundedCorner;
import android.view.View;
import com.android.wm.shell.R;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public class DividerRoundedCorner extends View {
    private InvertedRoundedCornerDrawInfo mBottomLeftCorner;
    private InvertedRoundedCornerDrawInfo mBottomRightCorner;
    private final Paint mDividerBarBackground;
    private final int mDividerWidth;
    private boolean mIsLeftRightSplit;
    private int mRadiusResourceId;
    private final Point mStartPos;
    private InvertedRoundedCornerDrawInfo mTopLeftCorner;
    private InvertedRoundedCornerDrawInfo mTopRightCorner;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    class InvertedRoundedCornerDrawInfo {
        private final int mCornerPosition;
        private final Path mPath;
        private final int mRadius;

        public InvertedRoundedCornerDrawInfo(int i) {
            Path path = new Path();
            this.mPath = path;
            this.mCornerPosition = i;
            if (DividerRoundedCorner.this.mRadiusResourceId == 0) {
                RoundedCorner roundedCorner = DividerRoundedCorner.this.getDisplay().getRoundedCorner(i);
                this.mRadius = roundedCorner == null ? 0 : roundedCorner.getRadius();
            } else {
                this.mRadius = ((View) DividerRoundedCorner.this).mContext.getResources().getDimensionPixelSize(DividerRoundedCorner.this.mRadiusResourceId);
            }
            Path path2 = new Path();
            int i2 = this.mRadius;
            Path.Direction direction = Path.Direction.CW;
            path2.addRect(0.0f, 0.0f, i2, i2, direction);
            Path path3 = new Path();
            path3.addCircle(isLeftCorner() ? this.mRadius : 0.0f, isTopCorner() ? this.mRadius : 0.0f, this.mRadius, direction);
            path.op(path2, path3, Path.Op.DIFFERENCE);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void calculateStartPos(Point point) {
            if (DividerRoundedCorner.this.mIsLeftRightSplit) {
                boolean zIsLeftCorner = isLeftCorner();
                DividerRoundedCorner dividerRoundedCorner = DividerRoundedCorner.this;
                point.x = zIsLeftCorner ? (DividerRoundedCorner.this.mDividerWidth / 2) + (dividerRoundedCorner.getWidth() / 2) : ((dividerRoundedCorner.getWidth() / 2) - (DividerRoundedCorner.this.mDividerWidth / 2)) - this.mRadius;
                point.y = isTopCorner() ? 0 : DividerRoundedCorner.this.getHeight() - this.mRadius;
                return;
            }
            point.x = isLeftCorner() ? 0 : DividerRoundedCorner.this.getWidth() - this.mRadius;
            boolean zIsTopCorner = isTopCorner();
            DividerRoundedCorner dividerRoundedCorner2 = DividerRoundedCorner.this;
            point.y = zIsTopCorner ? (DividerRoundedCorner.this.mDividerWidth / 2) + (dividerRoundedCorner2.getHeight() / 2) : ((dividerRoundedCorner2.getHeight() / 2) - (DividerRoundedCorner.this.mDividerWidth / 2)) - this.mRadius;
        }

        private boolean isLeftCorner() {
            int i = this.mCornerPosition;
            return i == 0 || i == 3;
        }

        private boolean isTopCorner() {
            int i = this.mCornerPosition;
            return i == 0 || i == 1;
        }
    }

    public DividerRoundedCorner(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mStartPos = new Point();
        this.mRadiusResourceId = 0;
        this.mDividerWidth = getResources().getDimensionPixelSize(R.dimen.split_divider_bar_width);
        Paint paint = new Paint();
        this.mDividerBarBackground = paint;
        paint.setColor(getResources().getColor(R.color.split_divider_background, null));
        paint.setFlags(1);
        paint.setStyle(Paint.Style.FILL);
    }

    @Override // android.view.View
    public boolean hasOverlappingRendering() {
        return false;
    }

    @Override // android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.mTopLeftCorner = new InvertedRoundedCornerDrawInfo(0);
        this.mTopRightCorner = new InvertedRoundedCornerDrawInfo(1);
        this.mBottomLeftCorner = new InvertedRoundedCornerDrawInfo(3);
        this.mBottomRightCorner = new InvertedRoundedCornerDrawInfo(2);
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        canvas.save();
        this.mTopLeftCorner.calculateStartPos(this.mStartPos);
        Point point = this.mStartPos;
        canvas.translate(point.x, point.y);
        canvas.drawPath(this.mTopLeftCorner.mPath, this.mDividerBarBackground);
        Point point2 = this.mStartPos;
        canvas.translate(-point2.x, -point2.y);
        this.mTopRightCorner.calculateStartPos(this.mStartPos);
        Point point3 = this.mStartPos;
        canvas.translate(point3.x, point3.y);
        canvas.drawPath(this.mTopRightCorner.mPath, this.mDividerBarBackground);
        Point point4 = this.mStartPos;
        canvas.translate(-point4.x, -point4.y);
        this.mBottomLeftCorner.calculateStartPos(this.mStartPos);
        Point point5 = this.mStartPos;
        canvas.translate(point5.x, point5.y);
        canvas.drawPath(this.mBottomLeftCorner.mPath, this.mDividerBarBackground);
        Point point6 = this.mStartPos;
        canvas.translate(-point6.x, -point6.y);
        this.mBottomRightCorner.calculateStartPos(this.mStartPos);
        Point point7 = this.mStartPos;
        canvas.translate(point7.x, point7.y);
        canvas.drawPath(this.mBottomRightCorner.mPath, this.mDividerBarBackground);
        canvas.restore();
    }

    public void setIsLeftRightSplit(boolean z) {
        this.mIsLeftRightSplit = z;
    }

    public void setRadiusResource(int i) {
        this.mRadiusResourceId = i;
    }

    public void setRoundCornerColor(int i, boolean z) {
        this.mDividerBarBackground.setColor(i);
        if (z) {
            invalidate();
        }
    }
}

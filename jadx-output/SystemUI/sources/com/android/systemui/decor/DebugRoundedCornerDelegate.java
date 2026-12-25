package com.android.systemui.decor;

import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.util.Size;
import androidx.compose.runtime.collection.MutableVectorKt$$ExternalSyntheticOutline0;
import com.android.systemui.biometrics.BiometricMessageDeferral$$ExternalSyntheticOutline0;
import java.io.PrintWriter;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class DebugRoundedCornerDelegate implements RoundedCornerResDelegate {
    private Drawable bottomLeftRoundedDrawable;
    private Drawable bottomRightRoundedDrawable;
    private Drawable bottomRoundedDrawable;
    private Drawable cutoutDrawable;
    public boolean hasBottom;
    public boolean hasTop;
    private Paint paint;
    private Drawable topLeftRoundedDrawable;
    private Drawable topRightRoundedDrawable;
    private Drawable topRoundedDrawable;
    private final String uniqueId;
    private Size topRoundedSize = new Size(0, 0);
    private Size bottomRoundedSize = new Size(0, 0);
    public float physicalPixelDisplaySizeRatio = 1.0f;
    public int color = -65536;

    public DebugRoundedCornerDelegate() {
        Paint paint = new Paint();
        paint.setColor(-65536);
        paint.setStyle(Paint.Style.FILL);
        this.paint = paint;
    }

    public final void applyNewDebugCorners(DebugRoundedCornerModel debugRoundedCornerModel, DebugRoundedCornerModel debugRoundedCornerModel2) {
        if (debugRoundedCornerModel != null) {
            this.hasTop = true;
            this.topRoundedDrawable = debugRoundedCornerModel.toPathDrawable(this.paint);
            this.topRoundedSize = debugRoundedCornerModel.size();
        }
        if (debugRoundedCornerModel2 != null) {
            this.hasBottom = true;
            this.bottomRoundedDrawable = debugRoundedCornerModel2.toPathDrawable(this.paint);
            this.bottomRoundedSize = debugRoundedCornerModel2.size();
        }
    }

    public final void dump(PrintWriter printWriter) {
        printWriter.println("DebugRoundedCornerDelegate state:");
        printWriter.println("  hasTop=" + getHasTop());
        printWriter.println("  hasBottom=" + getHasBottom());
        printWriter.println(MutableVectorKt$$ExternalSyntheticOutline0.m("  topRoundedSize(w,h)=(", getTopRoundedSize().getWidth(), getTopRoundedSize().getHeight(), ",", ")"));
        printWriter.println(MutableVectorKt$$ExternalSyntheticOutline0.m("  bottomRoundedSize(w,h)=(", getBottomRoundedSize().getWidth(), getBottomRoundedSize().getHeight(), ",", ")"));
        BiometricMessageDeferral$$ExternalSyntheticOutline0.m("  physicalPixelDisplaySizeRatio=", getPhysicalPixelDisplaySizeRatio(), printWriter);
    }

    @Override // com.android.systemui.decor.RoundedCornerResDelegate
    public Drawable getBottomLeftRoundedDrawable() {
        return this.bottomLeftRoundedDrawable;
    }

    @Override // com.android.systemui.decor.RoundedCornerResDelegate
    public Drawable getBottomRightRoundedDrawable() {
        return this.bottomRightRoundedDrawable;
    }

    @Override // com.android.systemui.decor.RoundedCornerResDelegate
    public Drawable getBottomRoundedDrawable() {
        return this.bottomRoundedDrawable;
    }

    @Override // com.android.systemui.decor.RoundedCornerResDelegate
    public Size getBottomRoundedSize() {
        return this.bottomRoundedSize;
    }

    public final int getColor() {
        return this.color;
    }

    @Override // com.android.systemui.decor.RoundedCornerResDelegate
    public Drawable getCutoutDrawable() {
        return this.cutoutDrawable;
    }

    @Override // com.android.systemui.decor.RoundedCornerResDelegate
    public boolean getHasBottom() {
        return this.hasBottom;
    }

    @Override // com.android.systemui.decor.RoundedCornerResDelegate
    public boolean getHasTop() {
        return this.hasTop;
    }

    public final Paint getPaint() {
        return this.paint;
    }

    @Override // com.android.systemui.decor.RoundedCornerResDelegate
    public float getPhysicalPixelDisplaySizeRatio() {
        return this.physicalPixelDisplaySizeRatio;
    }

    @Override // com.android.systemui.decor.RoundedCornerResDelegate
    public Drawable getTopLeftRoundedDrawable() {
        return this.topLeftRoundedDrawable;
    }

    @Override // com.android.systemui.decor.RoundedCornerResDelegate
    public Drawable getTopRightRoundedDrawable() {
        return this.topRightRoundedDrawable;
    }

    @Override // com.android.systemui.decor.RoundedCornerResDelegate
    public Drawable getTopRoundedDrawable() {
        return this.topRoundedDrawable;
    }

    @Override // com.android.systemui.decor.RoundedCornerResDelegate
    public Size getTopRoundedSize() {
        return this.topRoundedSize;
    }

    @Override // com.android.systemui.decor.RoundedCornerResDelegate
    public String getUniqueId() {
        return this.uniqueId;
    }

    public final void removeDebugState() {
        this.hasTop = false;
        this.topRoundedDrawable = null;
        this.topRoundedSize = new Size(0, 0);
        this.hasBottom = false;
        this.bottomRoundedDrawable = null;
        this.bottomRoundedSize = new Size(0, 0);
    }

    public final void setColor(int i) {
        if (this.color == i) {
            return;
        }
        this.color = i;
        this.paint.setColor(i);
    }

    public final void setPaint(Paint paint) {
        this.paint = paint;
    }

    @Override // com.android.systemui.decor.RoundedCornerResDelegate
    public void setPhysicalPixelDisplaySizeRatio(float f) {
        if (this.physicalPixelDisplaySizeRatio == f) {
            return;
        }
        this.physicalPixelDisplaySizeRatio = f;
        Drawable topRoundedDrawable = getTopRoundedDrawable();
        if (topRoundedDrawable != null) {
            this.topRoundedSize = new Size(topRoundedDrawable.getIntrinsicWidth(), topRoundedDrawable.getIntrinsicHeight());
        }
        Drawable bottomRoundedDrawable = getBottomRoundedDrawable();
        if (bottomRoundedDrawable != null) {
            this.bottomRoundedSize = new Size(bottomRoundedDrawable.getIntrinsicWidth(), bottomRoundedDrawable.getIntrinsicHeight());
        }
        if (getPhysicalPixelDisplaySizeRatio() == 1.0f) {
            return;
        }
        if (getTopRoundedSize().getWidth() != 0) {
            this.topRoundedSize = new Size((int) ((getPhysicalPixelDisplaySizeRatio() * getTopRoundedSize().getWidth()) + 0.5f), (int) ((getPhysicalPixelDisplaySizeRatio() * getTopRoundedSize().getHeight()) + 0.5f));
        }
        if (getBottomRoundedSize().getWidth() != 0) {
            this.bottomRoundedSize = new Size((int) ((getPhysicalPixelDisplaySizeRatio() * getBottomRoundedSize().getWidth()) + 0.5f), (int) ((getPhysicalPixelDisplaySizeRatio() * getBottomRoundedSize().getHeight()) + 0.5f));
        }
    }

    @Override // com.android.systemui.decor.RoundedCornerResDelegate
    public void updateDisplayUniqueId(String str, Integer num) {
    }
}

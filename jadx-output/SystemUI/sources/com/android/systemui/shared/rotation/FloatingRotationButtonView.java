package com.android.systemui.shared.rotation;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.widget.ImageView;
import com.android.systemui.shared.navigationbar.KeyButtonRipple;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public class FloatingRotationButtonView extends ImageView {
    public int mDiameter;
    public final Configuration mLastConfiguration;
    public final Paint mOvalBgPaint;
    public KeyButtonRipple mRipple;

    public FloatingRotationButtonView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.mOvalBgPaint = new Paint(3);
        this.mLastConfiguration = getResources().getConfiguration();
        setClickable(true);
        setWillNotDraw(false);
        forceHasOverlappingRendering(false);
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        float fMin = Math.min(getWidth(), getHeight());
        canvas.drawOval(0.0f, 0.0f, fMin, fMin, this.mOvalBgPaint);
        super.draw(canvas);
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        KeyButtonRipple keyButtonRipple;
        int iUpdateFrom = this.mLastConfiguration.updateFrom(configuration);
        if (((iUpdateFrom & 1024) == 0 && (iUpdateFrom & 4096) == 0) || (keyButtonRipple = this.mRipple) == null) {
            return;
        }
        keyButtonRipple.mMaxWidth = keyButtonRipple.mTargetView.getContext().getResources().getDimensionPixelSize(keyButtonRipple.mMaxWidthResource);
        keyButtonRipple.invalidateSelf();
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        int i3 = this.mDiameter;
        setMeasuredDimension(i3, i3);
    }

    @Override // android.view.View
    public final void onWindowVisibilityChanged(int i) {
        super.onWindowVisibilityChanged(i);
        if (i != 0) {
            jumpDrawablesToCurrentState();
        }
    }

    public void setDarkIntensity(float f) {
        this.mRipple.setDarkIntensity(f);
    }

    public void setDiameter(int i) {
        this.mDiameter = i;
    }

    public void setRipple(int i) {
        KeyButtonRipple keyButtonRipple = new KeyButtonRipple(getContext(), i, this);
        this.mRipple = keyButtonRipple;
        setBackground(keyButtonRipple);
    }

    public FloatingRotationButtonView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }
}

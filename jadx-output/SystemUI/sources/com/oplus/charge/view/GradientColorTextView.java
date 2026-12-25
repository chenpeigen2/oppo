package com.oplus.charge.view;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Shader;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.widget.TextView;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public class GradientColorTextView extends TextView {
    public boolean mIsGradientColor;

    public GradientColorTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mIsGradientColor = false;
    }

    @Override // android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        int i = this.mIsGradientColor ? -7667804 : -1;
        TextPaint paint = getPaint();
        paint.setShader(new LinearGradient(0.0f, getTextSize(), paint.measureText(getText().toString()), 0.0f, i, -1, Shader.TileMode.CLAMP));
        super.onDraw(canvas);
    }

    public void setGradientColor(boolean z) {
        this.mIsGradientColor = z;
    }
}

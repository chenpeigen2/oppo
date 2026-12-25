package com.android.systemui.shared.shadow;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.TextView;
import com.android.systemui.shared.R$styleable;
import com.android.systemui.shared.shadow.DoubleShadowTextHelper;
import java.lang.invoke.VarHandle;
import kotlin.Unit;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public class DoubleShadowTextView extends TextView {
    public DoubleShadowTextHelper.ShadowInfo mAmbientShadowInfo;
    public DoubleShadowTextHelper.ShadowInfo mKeyShadowInfo;

    public static Unit $r8$lambda$yC14j5wcj7kwjbyrqQmbREx4iTg(DoubleShadowTextView doubleShadowTextView, Canvas canvas) {
        super.onDraw(canvas);
        return Unit.INSTANCE;
    }

    public /* synthetic */ DoubleShadowTextView(Context context, AttributeSet attributeSet, int i, int i2, int i3) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i, 0);
    }

    @Override // android.widget.TextView, android.view.View
    public void onDraw(Canvas canvas) {
        DoubleShadowTextHelper doubleShadowTextHelper = DoubleShadowTextHelper.INSTANCE;
        DoubleShadowTextHelper.ShadowInfo shadowInfo = this.mKeyShadowInfo;
        if (shadowInfo == null) {
            shadowInfo = null;
        }
        DoubleShadowTextHelper.ShadowInfo shadowInfo2 = this.mAmbientShadowInfo;
        DoubleShadowTextHelper.ShadowInfo shadowInfo3 = shadowInfo2 != null ? shadowInfo2 : null;
        DoubleShadowTextView$$ExternalSyntheticLambda0 doubleShadowTextView$$ExternalSyntheticLambda0 = new DoubleShadowTextView$$ExternalSyntheticLambda0();
        doubleShadowTextView$$ExternalSyntheticLambda0.f$0 = this;
        doubleShadowTextView$$ExternalSyntheticLambda0.f$1 = canvas;
        VarHandle.storeStoreFence();
        doubleShadowTextHelper.applyShadows(shadowInfo, shadowInfo3, this, canvas, doubleShadowTextView$$ExternalSyntheticLambda0);
    }

    @Override // android.widget.TextView
    public void setTextAppearance(int i) {
        super.setTextAppearance(i);
        updateShadowDrawables(getContext().obtainStyledAttributes(i, R$styleable.DoubleShadowTextView));
    }

    public final void updateShadowDrawables(TypedArray typedArray) {
        try {
            this.mKeyShadowInfo = new DoubleShadowTextHelper.ShadowInfo(typedArray.getDimension(7, 0.0f), typedArray.getDimension(8, 0.0f), typedArray.getDimension(9, 0.0f), typedArray.getFloat(6, 0.0f));
            this.mAmbientShadowInfo = new DoubleShadowTextHelper.ShadowInfo(typedArray.getDimension(1, 0.0f), typedArray.getDimension(2, 0.0f), typedArray.getDimension(3, 0.0f), typedArray.getFloat(0, 0.0f));
            int dimensionPixelSize = typedArray.getDimensionPixelSize(5, 0);
            int dimensionPixelSize2 = typedArray.getDimensionPixelSize(4, 0);
            typedArray.recycle();
            Drawable[] drawableArr = new Drawable[4];
            drawableArr[0] = null;
            drawableArr[1] = null;
            drawableArr[2] = null;
            drawableArr[3] = null;
            Drawable[] compoundDrawablesRelative = getCompoundDrawablesRelative();
            int length = compoundDrawablesRelative.length;
            for (int i = 0; i < length; i++) {
                Drawable drawable = compoundDrawablesRelative[i];
                if (drawable != null) {
                    DoubleShadowTextHelper.ShadowInfo shadowInfo = this.mKeyShadowInfo;
                    if (shadowInfo == null) {
                        shadowInfo = null;
                    }
                    DoubleShadowTextHelper.ShadowInfo shadowInfo2 = this.mAmbientShadowInfo;
                    if (shadowInfo2 == null) {
                        shadowInfo2 = null;
                    }
                    drawableArr[i] = new DoubleShadowIconDrawable(shadowInfo, shadowInfo2, drawable, dimensionPixelSize, dimensionPixelSize2);
                }
            }
            setCompoundDrawablesRelative(drawableArr[0], drawableArr[1], drawableArr[2], drawableArr[3]);
        } catch (Throwable th) {
            typedArray.recycle();
            throw th;
        }
    }

    public DoubleShadowTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 12, 0);
    }

    public DoubleShadowTextView(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 8, 0);
    }

    public DoubleShadowTextView(Context context) {
        this(context, null, 0, 14, 0);
    }

    public DoubleShadowTextView(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        updateShadowDrawables(context.obtainStyledAttributes(attributeSet, R$styleable.DoubleShadowTextView, i, i2));
    }
}

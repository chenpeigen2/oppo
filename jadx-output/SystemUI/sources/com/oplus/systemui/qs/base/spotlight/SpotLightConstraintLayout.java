package com.oplus.systemui.qs.base.spotlight;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Path;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.android.systemui.plugins.qs.IQSSpotLightConfig;
import com.oplus.systemui.qs.base.R$styleable;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public class SpotLightConstraintLayout extends ConstraintLayout implements IQSSpotLightConfig {
    public final boolean spotLightAutoTouch;
    public final boolean spotLightClip;

    public SpotLightConstraintLayout(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.spotLightAutoTouch = true;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.SpotLightConstraintLayout, i, i2);
        try {
            this.spotLightClip = typedArrayObtainStyledAttributes.getBoolean(1, true);
            this.spotLightAutoTouch = typedArrayObtainStyledAttributes.getBoolean(0, true);
            AutoCloseableKt.closeFinally(typedArrayObtainStyledAttributes, null);
        } finally {
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) throws NumberFormatException {
        super.dispatchDraw(canvas);
        SharedSpotLightEffect.draw(this, canvas);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (this.spotLightAutoTouch) {
            SharedSpotLightEffect.onTouchEvent(this, motionEvent);
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public float getSpotLightRadius() {
        return Math.min(getWidth(), getHeight()) / 2.0f;
    }

    @Override // com.android.systemui.plugins.qs.IQSSpotLightConfig
    public int getSpotLightType() {
        return 1;
    }

    @Override // com.android.systemui.plugins.qs.IQSSpotLightConfig
    public void updateSpotLightPath(Path path, Object obj) {
        if (this.spotLightClip) {
            path.addRoundRect(0.0f, 0.0f, getWidth(), getHeight(), getSpotLightRadius(), getSpotLightRadius(), Path.Direction.CW);
        }
    }

    public SpotLightConstraintLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, null);
    }

    public SpotLightConstraintLayout(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0, 8, null);
    }

    public /* synthetic */ SpotLightConstraintLayout(Context context, AttributeSet attributeSet, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? 0 : i, (i3 & 8) != 0 ? 0 : i2);
    }

    public SpotLightConstraintLayout(Context context) {
        this(context, null, 0, 0, 14, null);
    }
}

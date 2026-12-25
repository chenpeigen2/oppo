package com.android.keyguard;

import android.R;
import android.content.Context;
import android.graphics.drawable.AnimatedVectorDrawable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.android.systemui.bouncer.shared.constants.PinBouncerConstants;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public class PinShapeHintingView extends LinearLayout implements PinShapeInput {
    public final int mDotDiameter;
    public final int mPinLength;
    public final PinShapeAdapter mPinShapeAdapter;
    public int mPosition;

    public PinShapeHintingView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        getContext().getColor(R.color.primary_text_inverse_when_activated_material);
        this.mPosition = 0;
        this.mPinShapeAdapter = new PinShapeAdapter(context);
        this.mPinLength = 6;
        this.mDotDiameter = context.getResources().getDimensionPixelSize(com.android.systemui.R.dimen.password_shape_size);
        for (int i = 0; i < this.mPinLength; i++) {
            ImageView imageView = new ImageView(context, attributeSet);
            int i2 = this.mDotDiameter;
            imageView.setLayoutParams(new LinearLayout.LayoutParams(i2, i2));
            imageView.setImageResource(PinBouncerConstants.pinDotAvd);
            if (imageView.getDrawable() != null) {
                imageView.getDrawable().setTint(getPinHintDotColor());
            }
            addView(imageView);
        }
    }

    private int getPinHintDotColor() {
        Context context = ((LinearLayout) this).mContext;
        PinBouncerConstants.Color color = PinBouncerConstants.Color.INSTANCE;
        return context.getColor(R.color.primary_text_holo_light);
    }

    private int getPinShapeColor() {
        Context context = ((LinearLayout) this).mContext;
        PinBouncerConstants.Color color = PinBouncerConstants.Color.INSTANCE;
        return context.getColor(R.color.primary_text_holo_light);
    }

    public static void setAnimatedDrawable(ImageView imageView, int i, int i2) {
        imageView.setImageResource(i);
        if (imageView.getDrawable() != null) {
            imageView.getDrawable().setTint(i2);
        }
        if (imageView.getDrawable() instanceof AnimatedVectorDrawable) {
            ((AnimatedVectorDrawable) imageView.getDrawable()).start();
        }
    }

    @Override // com.android.keyguard.PinShapeInput
    public final void append() {
        int i = this.mPosition;
        if (i == 6) {
            return;
        }
        setAnimatedDrawable((ImageView) getChildAt(i), this.mPinShapeAdapter.getShape(this.mPosition), getPinShapeColor());
        this.mPosition++;
    }

    @Override // com.android.keyguard.PinShapeInput
    public final void delete() {
        int i = this.mPosition;
        if (i == 0) {
            return;
        }
        int i2 = i - 1;
        this.mPosition = i2;
        setAnimatedDrawable((ImageView) getChildAt(i2), PinBouncerConstants.pinDeleteAvd, getPinHintDotColor());
    }

    @Override // com.android.keyguard.PinShapeInput
    public View getView() {
        return this;
    }

    @Override // com.android.keyguard.PinShapeInput
    public final void reset() {
        int i = this.mPosition;
        for (int i2 = 0; i2 < i; i2++) {
            delete();
        }
        this.mPosition = 0;
    }

    @Override // com.android.keyguard.PinShapeInput
    public void setDrawColor(int i) {
    }
}

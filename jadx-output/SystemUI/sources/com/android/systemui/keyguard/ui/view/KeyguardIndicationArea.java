package com.android.systemui.keyguard.ui.view;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.MathUtils;
import android.view.animation.Interpolator;
import android.widget.LinearLayout;
import com.android.systemui.R;
import com.android.systemui.statusbar.phone.KeyguardIndicationTextView;
import com.coui.appcompat.animation.COUIEaseInterpolator;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class KeyguardIndicationArea extends LinearLayout {
    public static final Companion Companion = new Companion();
    private ValueAnimator alphaAnimator;
    private final AttributeSet attrs;
    public float extraAlpha;
    public float innerAlpha;
    private final Interpolator interpolator;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public KeyguardIndicationArea(Context context, AttributeSet attributeSet) throws Resources.NotFoundException {
        super(context, attributeSet);
        this.attrs = attributeSet;
        this.interpolator = new COUIEaseInterpolator();
        this.extraAlpha = 1.0f;
        this.innerAlpha = 1.0f;
        setId(R.id.keyguard_indication_area);
        setOrientation(1);
        KeyguardIndicationTextView keyguardIndicationTextView = new KeyguardIndicationTextView(getContext(), attributeSet);
        keyguardIndicationTextView.setId(R.id.keyguard_indication_text);
        keyguardIndicationTextView.setGravity(17);
        keyguardIndicationTextView.setAccessibilityLiveRegion(1);
        keyguardIndicationTextView.setTextAppearance(R.style.TextAppearance_Keyguard_BottomArea);
        int dimensionPixelSize = getContext().getResources().getDimensionPixelSize(R.dimen.keyguard_indication_text_padding);
        keyguardIndicationTextView.setPaddingRelative(dimensionPixelSize, 0, dimensionPixelSize, 0);
        addView(keyguardIndicationTextView, new LinearLayout.LayoutParams(-1, -2));
        KeyguardIndicationTextView keyguardIndicationTextView2 = new KeyguardIndicationTextView(getContext(), attributeSet);
        keyguardIndicationTextView2.setId(R.id.keyguard_indication_text_bottom);
        keyguardIndicationTextView2.setGravity(17);
        keyguardIndicationTextView2.setAccessibilityLiveRegion(1);
        keyguardIndicationTextView2.setTextAppearance(R.style.TextAppearance_Keyguard_BottomArea);
        keyguardIndicationTextView2.setEllipsize(TextUtils.TruncateAt.END);
        keyguardIndicationTextView2.setAlpha(0.8f);
        keyguardIndicationTextView2.setMinHeight(getContext().getResources().getDimensionPixelSize(R.dimen.keyguard_indication_text_min_height));
        keyguardIndicationTextView2.setMaxLines(2);
        keyguardIndicationTextView2.setVisibility(8);
        int dimensionPixelSize2 = getContext().getResources().getDimensionPixelSize(R.dimen.keyguard_indication_text_padding);
        keyguardIndicationTextView2.setPaddingRelative(dimensionPixelSize2, 0, dimensionPixelSize2, 0);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.gravity = 1;
        addView(keyguardIndicationTextView2, layoutParams);
    }

    private final float getBlendAlpha() {
        return this.innerAlpha * this.extraAlpha;
    }

    private final void setInnerAlpha(float f) {
        this.innerAlpha = MathUtils.constrain(f, 0.0f, 1.0f);
        setAlpha(this.extraAlpha);
    }

    @Override // android.view.View
    public void setAlpha(float f) {
        this.extraAlpha = f;
        super.setAlpha(getBlendAlpha());
        if (f == 0.0f) {
            setImportantForAccessibility(4);
        } else {
            setImportantForAccessibility(0);
        }
    }
}

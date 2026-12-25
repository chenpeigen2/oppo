package com.oplus.systemui.volume;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import com.oplus.anim.EffectiveAnimationView;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class OplusEffectiveAnimationView extends EffectiveAnimationView {
    private View.OnClickListener mOnClickListener;

    public OplusEffectiveAnimationView(Context context) {
        super(context);
    }

    @Override // android.view.View
    public final boolean performClick() {
        View.OnClickListener onClickListener = this.mOnClickListener;
        if (onClickListener == null) {
            return true;
        }
        onClickListener.onClick(this);
        return true;
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener onClickListener) {
        this.mOnClickListener = onClickListener;
    }

    public OplusEffectiveAnimationView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public OplusEffectiveAnimationView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }
}

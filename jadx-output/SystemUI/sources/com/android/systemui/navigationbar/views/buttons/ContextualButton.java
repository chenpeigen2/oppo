package com.android.systemui.navigationbar.views.buttons;

import android.content.Context;
import android.graphics.drawable.AnimatedVectorDrawable;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public class ContextualButton extends ButtonDispatcher {
    public final int mIconResId;
    public final Context mLightContext;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public interface ContextButtonListener {
    }

    public ContextualButton(int i, int i2, Context context) {
        super(i);
        this.mLightContext = context;
        this.mIconResId = i2;
    }

    public KeyButtonDrawable getNewDrawable(int i, int i2) {
        return KeyButtonDrawable.create(this.mLightContext, i, i2, this.mIconResId, false);
    }

    public void setListener(ContextButtonListener contextButtonListener) {
    }

    @Override // com.android.systemui.navigationbar.views.buttons.ButtonDispatcher
    public void setVisibility(int i) {
        super.setVisibility(i);
        KeyButtonDrawable imageDrawable = getImageDrawable();
        if (i == 0 || imageDrawable == null || !imageDrawable.mState.mSupportsAnimation) {
            return;
        }
        AnimatedVectorDrawable animatedVectorDrawable = imageDrawable.mAnimatedDrawable;
        if (animatedVectorDrawable != null) {
            animatedVectorDrawable.clearAnimationCallbacks();
        }
        AnimatedVectorDrawable animatedVectorDrawable2 = imageDrawable.mAnimatedDrawable;
        if (animatedVectorDrawable2 != null) {
            animatedVectorDrawable2.reset();
        }
    }
}

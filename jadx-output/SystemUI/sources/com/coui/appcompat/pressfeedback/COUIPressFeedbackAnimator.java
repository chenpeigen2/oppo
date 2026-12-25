package com.coui.appcompat.pressfeedback;

import android.content.Context;
import com.coui.appcompat.animation.touchanimation.COUIIComposeMotionUnit;
import com.coui.appcompat.animation.touchanimation.COUITouchMotionAnimator;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public class COUIPressFeedbackAnimator extends COUITouchMotionAnimator {
    public COUIPressFeedbackAnimator(Context context) {
        super(context);
    }

    public COUIPressFeedbackUnit getPressFeedbackUnit() {
        for (COUIIComposeMotionUnit cOUIIComposeMotionUnit : this.mAnimationLists) {
            if (cOUIIComposeMotionUnit instanceof COUIPressFeedbackUnit) {
                return (COUIPressFeedbackUnit) cOUIIComposeMotionUnit;
            }
        }
        return null;
    }

    public final COUITouchMotionAnimator setPressFeedbackEnable(boolean z) {
        if (!z) {
            COUIPressFeedbackUnit pressFeedbackUnit = getPressFeedbackUnit();
            if (pressFeedbackUnit != null) {
                this.mAnimationLists.remove(pressFeedbackUnit);
                pressFeedbackUnit.unbind();
            }
        } else if (getPressFeedbackUnit() == null) {
            addUnit(new COUIPressFeedbackUnit(this.mCtx));
            return this;
        }
        return this;
    }
}

package com.coui.appcompat.pressfeedback;

import android.content.Context;
import com.coui.appcompat.animation.dynamicanimation.COUISpringAnimation;
import com.coui.appcompat.animation.touchanimation.COUIPressAnimatorUnit;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public class COUIPressFeedbackUnit extends COUIPressAnimatorUnit {
    public COUIPressFeedbackUnit(Context context) {
        super(context);
    }

    public COUISpringAnimation getSpringAnimation() {
        return this.mScaleProgressSpring;
    }
}

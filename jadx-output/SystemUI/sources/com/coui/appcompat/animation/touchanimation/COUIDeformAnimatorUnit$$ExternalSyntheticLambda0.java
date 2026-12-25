package com.coui.appcompat.animation.touchanimation;

import com.coui.appcompat.animation.touchanimation.COUIITouchMotionUnit;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final /* synthetic */ class COUIDeformAnimatorUnit$$ExternalSyntheticLambda0 implements COUIITouchMotionUnit.SetPropertyCall {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ COUIDeformAnimatorUnit f$0;

    public /* synthetic */ COUIDeformAnimatorUnit$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // com.coui.appcompat.animation.touchanimation.COUIITouchMotionUnit.SetPropertyCall
    public final void set(Object obj, float f) {
        int i = this.$r8$classId;
        COUIDeformAnimatorUnit cOUIDeformAnimatorUnit = this.f$0;
        switch (i) {
            case 0:
                cOUIDeformAnimatorUnit.setScaleX(f);
                break;
            default:
                cOUIDeformAnimatorUnit.setScaleY(f);
                break;
        }
    }
}

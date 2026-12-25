package com.coui.appcompat.animation.touchanimation.param.olivelink;

import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import com.coui.appcompat.animation.touchanimation.param.DragDirection;
import com.coui.appcompat.animation.touchanimation.param.ICommonParams;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class CommonParams implements ICommonParams {
    public static final Companion Companion = new Companion();
    public float iolDeadZone;
    public float iolDeformMinimumVisibleChange;
    private DragDirection iolDragDirection;
    public int iolK1;
    public int iolK2;
    public float iolMaxScale;
    public float iolPivotX;
    public float iolPivotY;
    public float iolPressHandUpMinimumVisibleChange;
    public float iolPressMinimumVisibleChange;
    public float iolRubberMinimumVisibleChange;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    public CommonParams(float f, DragDirection dragDirection, float f2, float f3, float f4, int i, int i2, float f5, float f6, float f7, float f8) {
        this.iolDeadZone = f;
        this.iolDragDirection = dragDirection;
        this.iolPivotX = f2;
        this.iolPivotY = f3;
        this.iolMaxScale = f4;
        this.iolK1 = i;
        this.iolK2 = i2;
        this.iolPressMinimumVisibleChange = f5;
        this.iolPressHandUpMinimumVisibleChange = f6;
        this.iolDeformMinimumVisibleChange = f7;
        this.iolRubberMinimumVisibleChange = f8;
    }

    public static /* synthetic */ void getIolDeadZone$annotations() {
    }

    public static /* synthetic */ void getIolDeformMinimumVisibleChange$annotations() {
    }

    public static /* synthetic */ void getIolDragDirection$annotations() {
    }

    public static /* synthetic */ void getIolK1$annotations() {
    }

    public static /* synthetic */ void getIolK2$annotations() {
    }

    public static /* synthetic */ void getIolMaxScale$annotations() {
    }

    public static /* synthetic */ void getIolPivotX$annotations() {
    }

    public static /* synthetic */ void getIolPivotY$annotations() {
    }

    public static /* synthetic */ void getIolPressHandUpMinimumVisibleChange$annotations() {
    }

    public static /* synthetic */ void getIolPressMinimumVisibleChange$annotations() {
    }

    public static /* synthetic */ void getIolRubberMinimumVisibleChange$annotations() {
    }

    public final DragDirection component2() {
        return this.iolDragDirection;
    }

    public final CommonParams copy(float f, DragDirection dragDirection, float f2, float f3, float f4, int i, int i2, float f5, float f6, float f7, float f8) {
        return new CommonParams(f, dragDirection, f2, f3, f4, i, i2, f5, f6, f7, f8);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CommonParams)) {
            return false;
        }
        CommonParams commonParams = (CommonParams) obj;
        return Float.compare(this.iolDeadZone, commonParams.iolDeadZone) == 0 && this.iolDragDirection == commonParams.iolDragDirection && Float.compare(this.iolPivotX, commonParams.iolPivotX) == 0 && Float.compare(this.iolPivotY, commonParams.iolPivotY) == 0 && Float.compare(this.iolMaxScale, commonParams.iolMaxScale) == 0 && this.iolK1 == commonParams.iolK1 && this.iolK2 == commonParams.iolK2 && Float.compare(this.iolPressMinimumVisibleChange, commonParams.iolPressMinimumVisibleChange) == 0 && Float.compare(this.iolPressHandUpMinimumVisibleChange, commonParams.iolPressHandUpMinimumVisibleChange) == 0 && Float.compare(this.iolDeformMinimumVisibleChange, commonParams.iolDeformMinimumVisibleChange) == 0 && Float.compare(this.iolRubberMinimumVisibleChange, commonParams.iolRubberMinimumVisibleChange) == 0;
    }

    @Override // com.coui.appcompat.animation.touchanimation.param.ICommonParams
    public float getDeadZone() {
        return this.iolDeadZone;
    }

    @Override // com.coui.appcompat.animation.touchanimation.param.ICommonParams
    public float getDeadZoneX() {
        return ICommonParams.DefaultImpls.getDeadZoneX(this);
    }

    @Override // com.coui.appcompat.animation.touchanimation.param.ICommonParams
    public float getDeadZoneY() {
        return ICommonParams.DefaultImpls.getDeadZoneY(this);
    }

    @Override // com.coui.appcompat.animation.touchanimation.param.ICommonParams
    public float getDeformMinimumVisibleChange() {
        return this.iolDeformMinimumVisibleChange;
    }

    @Override // com.coui.appcompat.animation.touchanimation.param.ICommonParams
    public DragDirection getDragDirection() {
        return this.iolDragDirection;
    }

    @Override // com.coui.appcompat.animation.touchanimation.param.ICommonParams
    public float getHandUpMaxVelocity() {
        return ICommonParams.DefaultImpls.getHandUpMaxVelocity(this);
    }

    public final float getIolDeadZone() {
        return this.iolDeadZone;
    }

    public final float getIolDeformMinimumVisibleChange() {
        return this.iolDeformMinimumVisibleChange;
    }

    public final DragDirection getIolDragDirection() {
        return this.iolDragDirection;
    }

    public final int getIolK1() {
        return this.iolK1;
    }

    public final int getIolK2() {
        return this.iolK2;
    }

    public final float getIolMaxScale() {
        return this.iolMaxScale;
    }

    public final float getIolPivotX() {
        return this.iolPivotX;
    }

    public final float getIolPivotY() {
        return this.iolPivotY;
    }

    public final float getIolPressHandUpMinimumVisibleChange() {
        return this.iolPressHandUpMinimumVisibleChange;
    }

    public final float getIolPressMinimumVisibleChange() {
        return this.iolPressMinimumVisibleChange;
    }

    public final float getIolRubberMinimumVisibleChange() {
        return this.iolRubberMinimumVisibleChange;
    }

    @Override // com.coui.appcompat.animation.touchanimation.param.ICommonParams
    public int getK1() {
        return this.iolK1;
    }

    @Override // com.coui.appcompat.animation.touchanimation.param.ICommonParams
    public int getK2() {
        return this.iolK2;
    }

    @Override // com.coui.appcompat.animation.touchanimation.param.ICommonParams
    public float getMaxScale() {
        return this.iolMaxScale;
    }

    @Override // com.coui.appcompat.animation.touchanimation.param.ICommonParams
    public float getMinimumVisibleChange() {
        return this.iolDeformMinimumVisibleChange;
    }

    @Override // com.coui.appcompat.animation.touchanimation.param.ICommonParams
    public float getPivotX() {
        return this.iolPivotX;
    }

    @Override // com.coui.appcompat.animation.touchanimation.param.ICommonParams
    public float getPivotY() {
        return this.iolPivotY;
    }

    @Override // com.coui.appcompat.animation.touchanimation.param.ICommonParams
    public float getPressHandUpMinimumVisibleChange() {
        return this.iolPressHandUpMinimumVisibleChange;
    }

    @Override // com.coui.appcompat.animation.touchanimation.param.ICommonParams
    public float getPressMinimumVisibleChange() {
        return this.iolPressMinimumVisibleChange;
    }

    @Override // com.coui.appcompat.animation.touchanimation.param.ICommonParams
    public float getRubberMinimumVisibleChange() {
        return this.iolRubberMinimumVisibleChange;
    }

    public final int hashCode() {
        return Float.hashCode(this.iolRubberMinimumVisibleChange) + ChangeSize$$ExternalSyntheticOutline0.m(this.iolDeformMinimumVisibleChange, ChangeSize$$ExternalSyntheticOutline0.m(this.iolPressHandUpMinimumVisibleChange, ChangeSize$$ExternalSyntheticOutline0.m(this.iolPressMinimumVisibleChange, MonoSpline$$ExternalSyntheticOutline0.m(this.iolK2, MonoSpline$$ExternalSyntheticOutline0.m(this.iolK1, ChangeSize$$ExternalSyntheticOutline0.m(this.iolMaxScale, ChangeSize$$ExternalSyntheticOutline0.m(this.iolPivotY, ChangeSize$$ExternalSyntheticOutline0.m(this.iolPivotX, (this.iolDragDirection.hashCode() + (Float.hashCode(this.iolDeadZone) * 31)) * 31, 31), 31), 31), 31), 31), 31), 31), 31);
    }

    @Override // com.coui.appcompat.animation.touchanimation.param.ICommonParams
    public void setDeadZone(float f) {
        this.iolDeadZone = f;
    }

    @Override // com.coui.appcompat.animation.touchanimation.param.ICommonParams
    public void setDeadZoneX(float f) {
        ICommonParams.DefaultImpls.setDeadZoneX(this, f);
    }

    @Override // com.coui.appcompat.animation.touchanimation.param.ICommonParams
    public void setDeadZoneY(float f) {
        ICommonParams.DefaultImpls.setDeadZoneY(this, f);
    }

    @Override // com.coui.appcompat.animation.touchanimation.param.ICommonParams
    public void setDragDirection(DragDirection dragDirection) {
        this.iolDragDirection = dragDirection;
    }

    @Override // com.coui.appcompat.animation.touchanimation.param.ICommonParams
    public void setHandUpMaxVelocity(float f) {
        ICommonParams.DefaultImpls.setHandUpMaxVelocity(this, f);
    }

    public final void setIolDeadZone(float f) {
        this.iolDeadZone = f;
    }

    public final void setIolDeformMinimumVisibleChange(float f) {
        this.iolDeformMinimumVisibleChange = f;
    }

    public final void setIolDragDirection(DragDirection dragDirection) {
        this.iolDragDirection = dragDirection;
    }

    public final void setIolK1(int i) {
        this.iolK1 = i;
    }

    public final void setIolK2(int i) {
        this.iolK2 = i;
    }

    public final void setIolMaxScale(float f) {
        this.iolMaxScale = f;
    }

    public final void setIolPivotX(float f) {
        this.iolPivotX = f;
    }

    public final void setIolPivotY(float f) {
        this.iolPivotY = f;
    }

    public final void setIolPressHandUpMinimumVisibleChange(float f) {
        this.iolPressHandUpMinimumVisibleChange = f;
    }

    public final void setIolPressMinimumVisibleChange(float f) {
        this.iolPressMinimumVisibleChange = f;
    }

    public final void setIolRubberMinimumVisibleChange(float f) {
        this.iolRubberMinimumVisibleChange = f;
    }

    @Override // com.coui.appcompat.animation.touchanimation.param.ICommonParams
    public void setPivotX(float f) {
        this.iolPivotX = f;
    }

    @Override // com.coui.appcompat.animation.touchanimation.param.ICommonParams
    public void setPivotY(float f) {
        this.iolPivotY = f;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("CommonParams(iolDeadZone=");
        sb.append(this.iolDeadZone);
        sb.append(", iolDragDirection=");
        sb.append(this.iolDragDirection);
        sb.append(", iolPivotX=");
        sb.append(this.iolPivotX);
        sb.append(", iolPivotY=");
        sb.append(this.iolPivotY);
        sb.append(", iolMaxScale=");
        sb.append(this.iolMaxScale);
        sb.append(", iolK1=");
        sb.append(this.iolK1);
        sb.append(", iolK2=");
        sb.append(this.iolK2);
        sb.append(", iolPressMinimumVisibleChange=");
        sb.append(this.iolPressMinimumVisibleChange);
        sb.append(", iolPressHandUpMinimumVisibleChange=");
        sb.append(this.iolPressHandUpMinimumVisibleChange);
        sb.append(", iolDeformMinimumVisibleChange=");
        sb.append(this.iolDeformMinimumVisibleChange);
        sb.append(", iolRubberMinimumVisibleChange=");
        return ChangeSize$$ExternalSyntheticOutline0.m(sb, this.iolRubberMinimumVisibleChange, ')');
    }
}

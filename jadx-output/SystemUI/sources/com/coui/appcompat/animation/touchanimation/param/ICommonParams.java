package com.coui.appcompat.animation.touchanimation.param;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface ICommonParams {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    public abstract class DefaultImpls {
        public static float getDeadZoneX(ICommonParams iCommonParams) {
            return iCommonParams.getDeadZone();
        }

        public static float getDeadZoneY(ICommonParams iCommonParams) {
            return iCommonParams.getDeadZone();
        }

        public static float getHandUpMaxVelocity(ICommonParams iCommonParams) {
            return 0.0f;
        }

        public static float getMinimumVisibleChange(ICommonParams iCommonParams) {
            return iCommonParams.getDeformMinimumVisibleChange();
        }

        public static void setDeadZoneX(ICommonParams iCommonParams, float f) {
            iCommonParams.setDeadZone(f);
        }

        public static void setDeadZoneY(ICommonParams iCommonParams, float f) {
            iCommonParams.setDeadZone(f);
        }

        public static void setHandUpMaxVelocity(ICommonParams iCommonParams, float f) {
        }
    }

    float getDeadZone();

    float getDeadZoneX();

    float getDeadZoneY();

    float getDeformMinimumVisibleChange();

    DragDirection getDragDirection();

    float getHandUpMaxVelocity();

    int getK1();

    int getK2();

    float getMaxScale();

    float getMinimumVisibleChange();

    float getPivotX();

    float getPivotY();

    float getPressHandUpMinimumVisibleChange();

    float getPressMinimumVisibleChange();

    float getRubberMinimumVisibleChange();

    void setDeadZone(float f);

    void setDeadZoneX(float f);

    void setDeadZoneY(float f);

    void setDragDirection(DragDirection dragDirection);

    void setHandUpMaxVelocity(float f);

    void setPivotX(float f);

    void setPivotY(float f);
}

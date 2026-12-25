package com.oplus.systemui.notification.lockscreen.olivelink;

import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import com.oplus.systemui.notification.lockscreen.olivelink.CapsuleInternalAnimParams;
import com.oplusos.systemui.common.olivelink.Scalar;
import com.oplusos.systemui.common.olivelink.Spring;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class CapsuleInternalAnimParams$CapsuleInternalTransformParams$CommonTransformationParams extends CapsuleInternalAnimParams.OLiveLinkGroup {
    public static final CapsuleInternalAnimParams$CapsuleInternalTransformParams$CommonTransformationParams INSTANCE;
    private static final Spring newContentAlpha;
    private static final Spring newContentBlur;
    private static final Scalar newContentDelay;
    private static final Scalar newContentEndScale;
    private static final Scalar newContentMaxBlur;
    private static final Spring newContentScale;
    private static final Scalar newContentStartScale;
    private static final Spring oldContentAlpha;
    private static final Spring oldContentBlur;
    private static final Scalar oldContentEndScale;
    private static final Scalar oldContentMaxBlur;
    private static final Spring oldContentScale;
    private static final Scalar oldContentStartScale;

    static {
        CapsuleInternalAnimParams$CapsuleInternalTransformParams$CommonTransformationParams capsuleInternalAnimParams$CapsuleInternalTransformParams$CommonTransformationParams = new CapsuleInternalAnimParams$CapsuleInternalTransformParams$CommonTransformationParams("CapsuleInternal", "02.卡内动画_整体变换");
        INSTANCE = capsuleInternalAnimParams$CapsuleInternalTransformParams$CommonTransformationParams;
        oldContentScale = CapsuleInternalAnimParams.OLiveLinkGroup.safeSpring$default(capsuleInternalAnimParams$CapsuleInternalTransformParams$CommonTransformationParams, capsuleInternalAnimParams$CapsuleInternalTransformParams$CommonTransformationParams.getGroupName() + ":旧卡内容整体_scale_插值器", 0.0f, 0.5f);
        oldContentAlpha = CapsuleInternalAnimParams.OLiveLinkGroup.safeSpring$default(capsuleInternalAnimParams$CapsuleInternalTransformParams$CommonTransformationParams, capsuleInternalAnimParams$CapsuleInternalTransformParams$CommonTransformationParams.getGroupName() + ":旧卡内容整体_alpha_插值器", 0.0f, 0.35f);
        oldContentBlur = CapsuleInternalAnimParams.OLiveLinkGroup.safeSpring$default(capsuleInternalAnimParams$CapsuleInternalTransformParams$CommonTransformationParams, capsuleInternalAnimParams$CapsuleInternalTransformParams$CommonTransformationParams.getGroupName() + ":旧卡内容整体_blur_插值器", 0.0f, 0.55f);
        String strM = Bundler$$ExternalSyntheticOutline0.m(capsuleInternalAnimParams$CapsuleInternalTransformParams$CommonTransformationParams.getGroupName(), ":旧卡内容整体_scale起始值");
        Float fValueOf = Float.valueOf(1.0f);
        oldContentStartScale = capsuleInternalAnimParams$CapsuleInternalTransformParams$CommonTransformationParams.safeScalar(strM, fValueOf);
        oldContentEndScale = capsuleInternalAnimParams$CapsuleInternalTransformParams$CommonTransformationParams.safeScalar(Bundler$$ExternalSyntheticOutline0.m(capsuleInternalAnimParams$CapsuleInternalTransformParams$CommonTransformationParams.getGroupName(), ":旧卡内容整体_scale结束值"), Float.valueOf(0.6f));
        String strM2 = Bundler$$ExternalSyntheticOutline0.m(capsuleInternalAnimParams$CapsuleInternalTransformParams$CommonTransformationParams.getGroupName(), ":旧卡内容整体_最大模糊");
        Float fValueOf2 = Float.valueOf(40.0f);
        oldContentMaxBlur = capsuleInternalAnimParams$CapsuleInternalTransformParams$CommonTransformationParams.safeScalar(strM2, fValueOf2);
        newContentScale = CapsuleInternalAnimParams.OLiveLinkGroup.safeSpring$default(capsuleInternalAnimParams$CapsuleInternalTransformParams$CommonTransformationParams, capsuleInternalAnimParams$CapsuleInternalTransformParams$CommonTransformationParams.getGroupName() + ":新卡内容整体_scale_插值器", 0.0f, 0.3f);
        newContentAlpha = CapsuleInternalAnimParams.OLiveLinkGroup.safeSpring$default(capsuleInternalAnimParams$CapsuleInternalTransformParams$CommonTransformationParams, capsuleInternalAnimParams$CapsuleInternalTransformParams$CommonTransformationParams.getGroupName() + ":新卡内容整体_alpha_插值器", 0.0f, 0.35f);
        newContentBlur = CapsuleInternalAnimParams.OLiveLinkGroup.safeSpring$default(capsuleInternalAnimParams$CapsuleInternalTransformParams$CommonTransformationParams, capsuleInternalAnimParams$CapsuleInternalTransformParams$CommonTransformationParams.getGroupName() + ":新卡内容整体_blur_插值器", 0.0f, 0.25f);
        newContentStartScale = capsuleInternalAnimParams$CapsuleInternalTransformParams$CommonTransformationParams.safeScalar(Bundler$$ExternalSyntheticOutline0.m(capsuleInternalAnimParams$CapsuleInternalTransformParams$CommonTransformationParams.getGroupName(), ":新卡内容整体_scale起始值"), Float.valueOf(1.2f));
        newContentEndScale = capsuleInternalAnimParams$CapsuleInternalTransformParams$CommonTransformationParams.safeScalar(capsuleInternalAnimParams$CapsuleInternalTransformParams$CommonTransformationParams.getGroupName() + ":新卡内容整体_scale结束值", fValueOf);
        newContentMaxBlur = capsuleInternalAnimParams$CapsuleInternalTransformParams$CommonTransformationParams.safeScalar(capsuleInternalAnimParams$CapsuleInternalTransformParams$CommonTransformationParams.getGroupName() + ":新卡内容整体_最大模糊", fValueOf2);
        newContentDelay = capsuleInternalAnimParams$CapsuleInternalTransformParams$CommonTransformationParams.safeScalar(Bundler$$ExternalSyntheticOutline0.m(capsuleInternalAnimParams$CapsuleInternalTransformParams$CommonTransformationParams.getGroupName(), ":新卡内容整体_延时ms"), 50L);
    }

    public final Spring getNewContentAlpha() {
        return newContentAlpha;
    }

    public final Spring getNewContentBlur() {
        return newContentBlur;
    }

    public final Scalar getNewContentDelay() {
        return newContentDelay;
    }

    public final Scalar getNewContentEndScale() {
        return newContentEndScale;
    }

    public final Scalar getNewContentMaxBlur() {
        return newContentMaxBlur;
    }

    public final Spring getNewContentScale() {
        return newContentScale;
    }

    public final Scalar getNewContentStartScale() {
        return newContentStartScale;
    }

    public final Spring getOldContentAlpha() {
        return oldContentAlpha;
    }

    public final Spring getOldContentBlur() {
        return oldContentBlur;
    }

    public final Scalar getOldContentEndScale() {
        return oldContentEndScale;
    }

    public final Scalar getOldContentMaxBlur() {
        return oldContentMaxBlur;
    }

    public final Spring getOldContentScale() {
        return oldContentScale;
    }

    public final Scalar getOldContentStartScale() {
        return oldContentStartScale;
    }
}

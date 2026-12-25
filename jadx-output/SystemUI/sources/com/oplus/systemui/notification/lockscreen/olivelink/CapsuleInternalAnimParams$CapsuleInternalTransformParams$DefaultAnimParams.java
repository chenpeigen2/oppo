package com.oplus.systemui.notification.lockscreen.olivelink;

import com.oplus.systemui.notification.lockscreen.olivelink.CapsuleInternalAnimParams;
import com.oplusos.systemui.common.olivelink.Spring;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class CapsuleInternalAnimParams$CapsuleInternalTransformParams$DefaultAnimParams extends CapsuleInternalAnimParams.OLiveLinkGroup {
    public static final CapsuleInternalAnimParams$CapsuleInternalTransformParams$DefaultAnimParams INSTANCE;
    private static final Spring newTextAlpha;
    private static final Spring newTextBlur;
    private static final Spring newTitleAlpha;
    private static final Spring newTitleBlur;
    private static final Spring oldTextAlpha;
    private static final Spring oldTextBlur;
    private static final Spring oldTitleAlpha;
    private static final Spring oldTitleBlur;
    private static final Spring topRightBadgeAlpha;
    private static final Spring topRightBadgeScale;

    static {
        CapsuleInternalAnimParams$CapsuleInternalTransformParams$DefaultAnimParams capsuleInternalAnimParams$CapsuleInternalTransformParams$DefaultAnimParams = new CapsuleInternalAnimParams$CapsuleInternalTransformParams$DefaultAnimParams("CapsuleInternal", "04.卡内动画_默认文字角标参数");
        INSTANCE = capsuleInternalAnimParams$CapsuleInternalTransformParams$DefaultAnimParams;
        oldTitleAlpha = CapsuleInternalAnimParams.OLiveLinkGroup.safeSpring$default(capsuleInternalAnimParams$CapsuleInternalTransformParams$DefaultAnimParams, capsuleInternalAnimParams$CapsuleInternalTransformParams$DefaultAnimParams.getGroupName() + ":旧卡标题_alpha_插值器", 0.2f, 0.8f);
        oldTitleBlur = CapsuleInternalAnimParams.OLiveLinkGroup.safeSpring$default(capsuleInternalAnimParams$CapsuleInternalTransformParams$DefaultAnimParams, capsuleInternalAnimParams$CapsuleInternalTransformParams$DefaultAnimParams.getGroupName() + ":旧卡标题_blur_插值器", 0.2f, 0.8f);
        newTitleAlpha = CapsuleInternalAnimParams.OLiveLinkGroup.safeSpring$default(capsuleInternalAnimParams$CapsuleInternalTransformParams$DefaultAnimParams, capsuleInternalAnimParams$CapsuleInternalTransformParams$DefaultAnimParams.getGroupName() + ":新卡标题_alpha_插值器", 0.4f, 0.4f);
        newTitleBlur = CapsuleInternalAnimParams.OLiveLinkGroup.safeSpring$default(capsuleInternalAnimParams$CapsuleInternalTransformParams$DefaultAnimParams, capsuleInternalAnimParams$CapsuleInternalTransformParams$DefaultAnimParams.getGroupName() + ":新卡标题_blur_插值器", 0.4f, 0.4f);
        oldTextAlpha = CapsuleInternalAnimParams.OLiveLinkGroup.safeSpring$default(capsuleInternalAnimParams$CapsuleInternalTransformParams$DefaultAnimParams, capsuleInternalAnimParams$CapsuleInternalTransformParams$DefaultAnimParams.getGroupName() + ":旧卡内容_alpha_插值器", 0.2f, 0.8f);
        oldTextBlur = CapsuleInternalAnimParams.OLiveLinkGroup.safeSpring$default(capsuleInternalAnimParams$CapsuleInternalTransformParams$DefaultAnimParams, capsuleInternalAnimParams$CapsuleInternalTransformParams$DefaultAnimParams.getGroupName() + ":旧卡内容_blur_插值器", 0.2f, 0.8f);
        newTextAlpha = CapsuleInternalAnimParams.OLiveLinkGroup.safeSpring$default(capsuleInternalAnimParams$CapsuleInternalTransformParams$DefaultAnimParams, capsuleInternalAnimParams$CapsuleInternalTransformParams$DefaultAnimParams.getGroupName() + ":新卡内容_alpha_插值器", 0.4f, 0.4f);
        newTextBlur = CapsuleInternalAnimParams.OLiveLinkGroup.safeSpring$default(capsuleInternalAnimParams$CapsuleInternalTransformParams$DefaultAnimParams, capsuleInternalAnimParams$CapsuleInternalTransformParams$DefaultAnimParams.getGroupName() + ":新卡内容_blur_插值器", 0.4f, 0.4f);
        topRightBadgeScale = CapsuleInternalAnimParams.OLiveLinkGroup.safeSpring$default(capsuleInternalAnimParams$CapsuleInternalTransformParams$DefaultAnimParams, capsuleInternalAnimParams$CapsuleInternalTransformParams$DefaultAnimParams.getGroupName() + ":角标_scale_插值器", 0.45f, 0.48f);
        topRightBadgeAlpha = CapsuleInternalAnimParams.OLiveLinkGroup.safeSpring$default(capsuleInternalAnimParams$CapsuleInternalTransformParams$DefaultAnimParams, capsuleInternalAnimParams$CapsuleInternalTransformParams$DefaultAnimParams.getGroupName() + ":角标_alpha_插值器", 0.0f, 0.2f);
    }

    public final Spring getNewTextAlpha() {
        return newTextAlpha;
    }

    public final Spring getNewTextBlur() {
        return newTextBlur;
    }

    public final Spring getNewTitleAlpha() {
        return newTitleAlpha;
    }

    public final Spring getNewTitleBlur() {
        return newTitleBlur;
    }

    public final Spring getOldTextAlpha() {
        return oldTextAlpha;
    }

    public final Spring getOldTextBlur() {
        return oldTextBlur;
    }

    public final Spring getOldTitleAlpha() {
        return oldTitleAlpha;
    }

    public final Spring getOldTitleBlur() {
        return oldTitleBlur;
    }

    public final Spring getTopRightBadgeAlpha() {
        return topRightBadgeAlpha;
    }

    public final Spring getTopRightBadgeScale() {
        return topRightBadgeScale;
    }
}

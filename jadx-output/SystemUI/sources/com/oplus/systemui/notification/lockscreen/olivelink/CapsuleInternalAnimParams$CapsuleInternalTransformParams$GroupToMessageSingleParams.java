package com.oplus.systemui.notification.lockscreen.olivelink;

import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import com.oplus.systemui.notification.lockscreen.olivelink.CapsuleInternalAnimParams;
import com.oplusos.systemui.common.olivelink.Scalar;
import com.oplusos.systemui.common.olivelink.Spring;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class CapsuleInternalAnimParams$CapsuleInternalTransformParams$GroupToMessageSingleParams extends CapsuleInternalAnimParams.OLiveLinkGroup {
    public static final CapsuleInternalAnimParams$CapsuleInternalTransformParams$GroupToMessageSingleParams INSTANCE;
    private static final Spring bottomRightBadgeScale;
    private static final Spring bottomRightBadgeTranslation;
    private static final Scalar contactIconEndScale;
    private static final Spring contactIconScale;
    private static final Scalar contactIconStartScale;
    private static final Spring newTextAlpha;
    private static final Spring newTextBlur;
    private static final Spring newTitleAlpha;
    private static final Spring newTitleBlur;
    private static final Spring oldTextAlpha;
    private static final Spring oldTextBlur;
    private static final Spring oldTitleAlpha;
    private static final Spring oldTitleBlur;

    static {
        CapsuleInternalAnimParams$CapsuleInternalTransformParams$GroupToMessageSingleParams capsuleInternalAnimParams$CapsuleInternalTransformParams$GroupToMessageSingleParams = new CapsuleInternalAnimParams$CapsuleInternalTransformParams$GroupToMessageSingleParams("CapsuleInternal", "03.卡内动画_组通知切联系人单卡");
        INSTANCE = capsuleInternalAnimParams$CapsuleInternalTransformParams$GroupToMessageSingleParams;
        contactIconScale = CapsuleInternalAnimParams.OLiveLinkGroup.safeSpring$default(capsuleInternalAnimParams$CapsuleInternalTransformParams$GroupToMessageSingleParams, capsuleInternalAnimParams$CapsuleInternalTransformParams$GroupToMessageSingleParams.getGroupName() + ":联系人头像_scale_插值器", 0.4f, 0.4f);
        contactIconStartScale = capsuleInternalAnimParams$CapsuleInternalTransformParams$GroupToMessageSingleParams.safeScalar(Bundler$$ExternalSyntheticOutline0.m(capsuleInternalAnimParams$CapsuleInternalTransformParams$GroupToMessageSingleParams.getGroupName(), ":联系人头像_scale起始值"), Float.valueOf(0.2f));
        contactIconEndScale = capsuleInternalAnimParams$CapsuleInternalTransformParams$GroupToMessageSingleParams.safeScalar(Bundler$$ExternalSyntheticOutline0.m(capsuleInternalAnimParams$CapsuleInternalTransformParams$GroupToMessageSingleParams.getGroupName(), ":联系人头像_scale结束值"), Float.valueOf(1.0f));
        oldTitleAlpha = CapsuleInternalAnimParams.OLiveLinkGroup.safeSpring$default(capsuleInternalAnimParams$CapsuleInternalTransformParams$GroupToMessageSingleParams, capsuleInternalAnimParams$CapsuleInternalTransformParams$GroupToMessageSingleParams.getGroupName() + ":旧卡标题_alpha_插值器", 0.4f, 0.5f);
        oldTitleBlur = CapsuleInternalAnimParams.OLiveLinkGroup.safeSpring$default(capsuleInternalAnimParams$CapsuleInternalTransformParams$GroupToMessageSingleParams, capsuleInternalAnimParams$CapsuleInternalTransformParams$GroupToMessageSingleParams.getGroupName() + ":旧卡标题_blur_插值器", 0.4f, 0.5f);
        newTitleAlpha = CapsuleInternalAnimParams.OLiveLinkGroup.safeSpring$default(capsuleInternalAnimParams$CapsuleInternalTransformParams$GroupToMessageSingleParams, capsuleInternalAnimParams$CapsuleInternalTransformParams$GroupToMessageSingleParams.getGroupName() + ":新卡标题_alpha_插值器", 0.4f, 0.8f);
        newTitleBlur = CapsuleInternalAnimParams.OLiveLinkGroup.safeSpring$default(capsuleInternalAnimParams$CapsuleInternalTransformParams$GroupToMessageSingleParams, capsuleInternalAnimParams$CapsuleInternalTransformParams$GroupToMessageSingleParams.getGroupName() + ":新卡标题_blur_插值器", 0.4f, 0.8f);
        oldTextAlpha = CapsuleInternalAnimParams.OLiveLinkGroup.safeSpring$default(capsuleInternalAnimParams$CapsuleInternalTransformParams$GroupToMessageSingleParams, capsuleInternalAnimParams$CapsuleInternalTransformParams$GroupToMessageSingleParams.getGroupName() + ":旧卡内容_alpha_插值器", 0.4f, 0.5f);
        oldTextBlur = CapsuleInternalAnimParams.OLiveLinkGroup.safeSpring$default(capsuleInternalAnimParams$CapsuleInternalTransformParams$GroupToMessageSingleParams, capsuleInternalAnimParams$CapsuleInternalTransformParams$GroupToMessageSingleParams.getGroupName() + ":旧卡内容_blur_插值器", 0.4f, 0.5f);
        newTextAlpha = CapsuleInternalAnimParams.OLiveLinkGroup.safeSpring$default(capsuleInternalAnimParams$CapsuleInternalTransformParams$GroupToMessageSingleParams, capsuleInternalAnimParams$CapsuleInternalTransformParams$GroupToMessageSingleParams.getGroupName() + ":新卡内容_alpha_插值器", 0.4f, 0.8f);
        newTextBlur = CapsuleInternalAnimParams.OLiveLinkGroup.safeSpring$default(capsuleInternalAnimParams$CapsuleInternalTransformParams$GroupToMessageSingleParams, capsuleInternalAnimParams$CapsuleInternalTransformParams$GroupToMessageSingleParams.getGroupName() + ":新卡内容_blur_插值器", 0.4f, 0.8f);
        bottomRightBadgeScale = CapsuleInternalAnimParams.OLiveLinkGroup.safeSpring$default(capsuleInternalAnimParams$CapsuleInternalTransformParams$GroupToMessageSingleParams, capsuleInternalAnimParams$CapsuleInternalTransformParams$GroupToMessageSingleParams.getGroupName() + ":右下角应用图标_scale_插值器", 0.4f, 0.4f);
        bottomRightBadgeTranslation = CapsuleInternalAnimParams.OLiveLinkGroup.safeSpring$default(capsuleInternalAnimParams$CapsuleInternalTransformParams$GroupToMessageSingleParams, capsuleInternalAnimParams$CapsuleInternalTransformParams$GroupToMessageSingleParams.getGroupName() + ":右下角应用图标_translation_插值器", 0.4f, 0.4f);
    }

    public final Spring getBottomRightBadgeScale() {
        return bottomRightBadgeScale;
    }

    public final Spring getBottomRightBadgeTranslation() {
        return bottomRightBadgeTranslation;
    }

    public final Scalar getContactIconEndScale() {
        return contactIconEndScale;
    }

    public final Spring getContactIconScale() {
        return contactIconScale;
    }

    public final Scalar getContactIconStartScale() {
        return contactIconStartScale;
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
}

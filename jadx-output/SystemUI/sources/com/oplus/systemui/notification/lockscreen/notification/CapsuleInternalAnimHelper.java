package com.oplus.systemui.notification.lockscreen.notification;

import android.content.Context;
import com.android.systemui.media.controls.domain.pipeline.MediaTimeoutListener$PlaybackStateListener$$ExternalSyntheticOutline0;
import com.android.wm.shell.windowdecor.common.ThemeUtilsKt;
import com.coui.appcompat.animation.COUISpringInterpolator;
import com.oplus.systemui.aod.display.SmoothTransitionController;
import com.oplus.systemui.notification.lockscreen.capsule.modle.datahandler.CapsuleDataPinHandler;
import com.oplus.systemui.notification.lockscreen.notification.CapsuleNotificationContainerView;
import com.oplus.systemui.notification.lockscreen.olivelink.CapsuleInternalAnimParams;
import com.oplus.systemui.notification.lockscreen.olivelink.CapsuleInternalAnimParams$CapsuleInternalTransformParams$Common;
import com.oplus.systemui.notification.lockscreen.olivelink.CapsuleInternalAnimParams$CapsuleInternalTransformParams$CommonTransformationParams;
import com.oplus.systemui.notification.lockscreen.olivelink.CapsuleInternalAnimParams$CapsuleInternalTransformParams$DefaultAnimParams;
import com.oplus.systemui.notification.lockscreen.olivelink.CapsuleInternalAnimParams$CapsuleInternalTransformParams$GroupToMessageSingleParams;
import com.oplusos.systemui.common.util.LogUtil;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class CapsuleInternalAnimHelper {
    public static final CapsuleInternalAnimHelper INSTANCE = new CapsuleInternalAnimHelper();
    private static final String TAG = "CapsuleInternalAnimHelper";

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class AnimationAction {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ AnimationAction[] $VALUES;
        public static final AnimationAction BOTTOM_RIGHT_BADGE;
        public static final AnimationAction CONTACT_ICON;
        public static final AnimationAction NEW_CONTENT;
        public static final AnimationAction NEW_TEXT;
        public static final AnimationAction NEW_TITLE;
        public static final AnimationAction OLD_CONTENT;
        public static final AnimationAction OLD_TEXT;
        public static final AnimationAction OLD_TITLE;
        public static final AnimationAction TOP_RIGHT_BADGE;

        static {
            AnimationAction animationAction = new AnimationAction("OLD_CONTENT", 0);
            OLD_CONTENT = animationAction;
            AnimationAction animationAction2 = new AnimationAction("NEW_CONTENT", 1);
            NEW_CONTENT = animationAction2;
            AnimationAction animationAction3 = new AnimationAction("OLD_TITLE", 2);
            OLD_TITLE = animationAction3;
            AnimationAction animationAction4 = new AnimationAction("OLD_TEXT", 3);
            OLD_TEXT = animationAction4;
            AnimationAction animationAction5 = new AnimationAction("NEW_TITLE", 4);
            NEW_TITLE = animationAction5;
            AnimationAction animationAction6 = new AnimationAction("NEW_TEXT", 5);
            NEW_TEXT = animationAction6;
            AnimationAction animationAction7 = new AnimationAction("CONTACT_ICON", 6);
            CONTACT_ICON = animationAction7;
            AnimationAction animationAction8 = new AnimationAction("BOTTOM_RIGHT_BADGE", 7);
            BOTTOM_RIGHT_BADGE = animationAction8;
            AnimationAction animationAction9 = new AnimationAction("TOP_RIGHT_BADGE", 8);
            TOP_RIGHT_BADGE = animationAction9;
            AnimationAction[] animationActionArr = {animationAction, animationAction2, animationAction3, animationAction4, animationAction5, animationAction6, animationAction7, animationAction8, animationAction9};
            $VALUES = animationActionArr;
            $ENTRIES = EnumEntriesKt.enumEntries(animationActionArr);
        }

        public static EnumEntries getEntries() {
            return $ENTRIES;
        }

        public static AnimationAction valueOf(String str) {
            return (AnimationAction) Enum.valueOf(AnimationAction.class, str);
        }

        public static AnimationAction[] values() {
            return (AnimationAction[]) $VALUES.clone();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class CapsuleAnimScene {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ CapsuleAnimScene[] $VALUES;
        public static final CapsuleAnimScene AGGREGATE_TO_AGGREGATE;
        public static final CapsuleAnimScene COMMON_TRANSFORMATION;
        public static final CapsuleAnimScene GROUP_TO_GROUP;
        public static final CapsuleAnimScene GROUP_TO_MESSAGE_SINGLE;
        public static final CapsuleAnimScene GROUP_TO_SINGLE;

        static {
            CapsuleAnimScene capsuleAnimScene = new CapsuleAnimScene("GROUP_TO_SINGLE", 0);
            GROUP_TO_SINGLE = capsuleAnimScene;
            CapsuleAnimScene capsuleAnimScene2 = new CapsuleAnimScene("GROUP_TO_MESSAGE_SINGLE", 1);
            GROUP_TO_MESSAGE_SINGLE = capsuleAnimScene2;
            CapsuleAnimScene capsuleAnimScene3 = new CapsuleAnimScene("GROUP_TO_GROUP", 2);
            GROUP_TO_GROUP = capsuleAnimScene3;
            CapsuleAnimScene capsuleAnimScene4 = new CapsuleAnimScene("AGGREGATE_TO_AGGREGATE", 3);
            AGGREGATE_TO_AGGREGATE = capsuleAnimScene4;
            CapsuleAnimScene capsuleAnimScene5 = new CapsuleAnimScene("COMMON_TRANSFORMATION", 4);
            COMMON_TRANSFORMATION = capsuleAnimScene5;
            CapsuleAnimScene[] capsuleAnimSceneArr = {capsuleAnimScene, capsuleAnimScene2, capsuleAnimScene3, capsuleAnimScene4, capsuleAnimScene5};
            $VALUES = capsuleAnimSceneArr;
            $ENTRIES = EnumEntriesKt.enumEntries(capsuleAnimSceneArr);
        }

        public static EnumEntries getEntries() {
            return $ENTRIES;
        }

        public static CapsuleAnimScene valueOf(String str) {
            return (CapsuleAnimScene) Enum.valueOf(CapsuleAnimScene.class, str);
        }

        public static CapsuleAnimScene[] values() {
            return (CapsuleAnimScene[]) $VALUES.clone();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class CommonTransformationAnimHelper {
        public static final CommonTransformationAnimHelper INSTANCE = new CommonTransformationAnimHelper();

        public final CapsuleNotificationContainerView.BaseCustomTransformation create(AnimationAction animationAction, int i) {
            int iOrdinal = animationAction.ordinal();
            if (iOrdinal == 0) {
                CapsuleInternalAnimParams capsuleInternalAnimParams = CapsuleInternalAnimParams.INSTANCE;
                CapsuleInternalAnimParams$CapsuleInternalTransformParams$CommonTransformationParams capsuleInternalAnimParams$CapsuleInternalTransformParams$CommonTransformationParams = CapsuleInternalAnimParams$CapsuleInternalTransformParams$CommonTransformationParams.INSTANCE;
                COUISpringInterpolator springInterpolation = capsuleInternalAnimParams.toSpringInterpolation(capsuleInternalAnimParams$CapsuleInternalTransformParams$CommonTransformationParams.getOldContentScale());
                COUISpringInterpolator springInterpolation2 = capsuleInternalAnimParams.toSpringInterpolation(capsuleInternalAnimParams$CapsuleInternalTransformParams$CommonTransformationParams.getOldContentAlpha());
                COUISpringInterpolator springInterpolation3 = capsuleInternalAnimParams.toSpringInterpolation(capsuleInternalAnimParams$CapsuleInternalTransformParams$CommonTransformationParams.getOldContentBlur());
                float fFloatValue = capsuleInternalAnimParams$CapsuleInternalTransformParams$CommonTransformationParams.getOldContentStartScale().get().floatValue();
                return new CapsuleNotificationContainerView.ScaleAndFadeTransformation(springInterpolation2, springInterpolation, i, springInterpolation3, Float.valueOf(fFloatValue), capsuleInternalAnimParams$CapsuleInternalTransformParams$CommonTransformationParams.getOldContentEndScale().get().floatValue(), capsuleInternalAnimParams$CapsuleInternalTransformParams$CommonTransformationParams.getOldContentMaxBlur().get().floatValue(), 8);
            }
            if (iOrdinal != 1) {
                return null;
            }
            CapsuleInternalAnimParams capsuleInternalAnimParams2 = CapsuleInternalAnimParams.INSTANCE;
            CapsuleInternalAnimParams$CapsuleInternalTransformParams$CommonTransformationParams capsuleInternalAnimParams$CapsuleInternalTransformParams$CommonTransformationParams2 = CapsuleInternalAnimParams$CapsuleInternalTransformParams$CommonTransformationParams.INSTANCE;
            COUISpringInterpolator springInterpolation4 = capsuleInternalAnimParams2.toSpringInterpolation(capsuleInternalAnimParams$CapsuleInternalTransformParams$CommonTransformationParams2.getNewContentScale());
            COUISpringInterpolator springInterpolation5 = capsuleInternalAnimParams2.toSpringInterpolation(capsuleInternalAnimParams$CapsuleInternalTransformParams$CommonTransformationParams2.getNewContentAlpha());
            COUISpringInterpolator springInterpolation6 = capsuleInternalAnimParams2.toSpringInterpolation(capsuleInternalAnimParams$CapsuleInternalTransformParams$CommonTransformationParams2.getNewContentBlur());
            long jLongValue = capsuleInternalAnimParams$CapsuleInternalTransformParams$CommonTransformationParams2.getNewContentDelay().get().longValue();
            float fFloatValue2 = capsuleInternalAnimParams$CapsuleInternalTransformParams$CommonTransformationParams2.getNewContentStartScale().get().floatValue();
            return new CapsuleNotificationContainerView.ScaleAndFadeTransformation(springInterpolation5, springInterpolation4, i, jLongValue, springInterpolation6, Float.valueOf(fFloatValue2), capsuleInternalAnimParams$CapsuleInternalTransformParams$CommonTransformationParams2.getNewContentEndScale().get().floatValue(), capsuleInternalAnimParams$CapsuleInternalTransformParams$CommonTransformationParams2.getNewContentMaxBlur().get().floatValue());
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class DefaultAnimHelper {
        public static final DefaultAnimHelper INSTANCE = new DefaultAnimHelper();

        public final CapsuleNotificationContainerView.BaseCustomTransformation create(AnimationAction animationAction, int i) {
            int iOrdinal = animationAction.ordinal();
            if (iOrdinal == 2) {
                CapsuleInternalAnimParams capsuleInternalAnimParams = CapsuleInternalAnimParams.INSTANCE;
                CapsuleInternalAnimParams$CapsuleInternalTransformParams$DefaultAnimParams capsuleInternalAnimParams$CapsuleInternalTransformParams$DefaultAnimParams = CapsuleInternalAnimParams$CapsuleInternalTransformParams$DefaultAnimParams.INSTANCE;
                return new CapsuleNotificationContainerView.ScaleAndFadeTransformation(capsuleInternalAnimParams.toSpringInterpolation(capsuleInternalAnimParams$CapsuleInternalTransformParams$DefaultAnimParams.getOldTitleAlpha()), (COUISpringInterpolator) null, i, capsuleInternalAnimParams.toSpringInterpolation(capsuleInternalAnimParams$CapsuleInternalTransformParams$DefaultAnimParams.getOldTitleBlur()), (Float) null, 0.0f, 0.0f, 234);
            }
            if (iOrdinal == 3) {
                CapsuleInternalAnimParams capsuleInternalAnimParams2 = CapsuleInternalAnimParams.INSTANCE;
                CapsuleInternalAnimParams$CapsuleInternalTransformParams$DefaultAnimParams capsuleInternalAnimParams$CapsuleInternalTransformParams$DefaultAnimParams2 = CapsuleInternalAnimParams$CapsuleInternalTransformParams$DefaultAnimParams.INSTANCE;
                return new CapsuleNotificationContainerView.ScaleAndFadeTransformation(capsuleInternalAnimParams2.toSpringInterpolation(capsuleInternalAnimParams$CapsuleInternalTransformParams$DefaultAnimParams2.getOldTextAlpha()), (COUISpringInterpolator) null, i, capsuleInternalAnimParams2.toSpringInterpolation(capsuleInternalAnimParams$CapsuleInternalTransformParams$DefaultAnimParams2.getOldTextBlur()), (Float) null, 0.0f, 0.0f, 234);
            }
            if (iOrdinal == 4) {
                CapsuleInternalAnimParams capsuleInternalAnimParams3 = CapsuleInternalAnimParams.INSTANCE;
                CapsuleInternalAnimParams$CapsuleInternalTransformParams$DefaultAnimParams capsuleInternalAnimParams$CapsuleInternalTransformParams$DefaultAnimParams3 = CapsuleInternalAnimParams$CapsuleInternalTransformParams$DefaultAnimParams.INSTANCE;
                return new CapsuleNotificationContainerView.ScaleAndFadeTransformation(capsuleInternalAnimParams3.toSpringInterpolation(capsuleInternalAnimParams$CapsuleInternalTransformParams$DefaultAnimParams3.getNewTitleAlpha()), (COUISpringInterpolator) null, i, capsuleInternalAnimParams3.toSpringInterpolation(capsuleInternalAnimParams$CapsuleInternalTransformParams$DefaultAnimParams3.getNewTitleBlur()), (Float) null, 0.0f, 0.0f, 234);
            }
            if (iOrdinal != 5) {
                if (iOrdinal != 8) {
                    return null;
                }
                return createBadge(i);
            }
            CapsuleInternalAnimParams capsuleInternalAnimParams4 = CapsuleInternalAnimParams.INSTANCE;
            CapsuleInternalAnimParams$CapsuleInternalTransformParams$DefaultAnimParams capsuleInternalAnimParams$CapsuleInternalTransformParams$DefaultAnimParams4 = CapsuleInternalAnimParams$CapsuleInternalTransformParams$DefaultAnimParams.INSTANCE;
            return new CapsuleNotificationContainerView.ScaleAndFadeTransformation(capsuleInternalAnimParams4.toSpringInterpolation(capsuleInternalAnimParams$CapsuleInternalTransformParams$DefaultAnimParams4.getNewTextAlpha()), (COUISpringInterpolator) null, i, capsuleInternalAnimParams4.toSpringInterpolation(capsuleInternalAnimParams$CapsuleInternalTransformParams$DefaultAnimParams4.getNewTextBlur()), (Float) null, 0.0f, 0.0f, 234);
        }

        public final CapsuleNotificationContainerView.ScaleAndFadeTransformation createBadge(int i) {
            CapsuleInternalAnimParams capsuleInternalAnimParams = CapsuleInternalAnimParams.INSTANCE;
            CapsuleInternalAnimParams$CapsuleInternalTransformParams$DefaultAnimParams capsuleInternalAnimParams$CapsuleInternalTransformParams$DefaultAnimParams = CapsuleInternalAnimParams$CapsuleInternalTransformParams$DefaultAnimParams.INSTANCE;
            return new CapsuleNotificationContainerView.ScaleAndFadeTransformation(capsuleInternalAnimParams.toSpringInterpolation(capsuleInternalAnimParams$CapsuleInternalTransformParams$DefaultAnimParams.getTopRightBadgeAlpha()), capsuleInternalAnimParams.toSpringInterpolation(capsuleInternalAnimParams$CapsuleInternalTransformParams$DefaultAnimParams.getTopRightBadgeScale()), i, (COUISpringInterpolator) null, Float.valueOf(1.0f), 0.0f, 0.0f, 152);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class GroupToMessageSingleAnimHelper {
        public static final GroupToMessageSingleAnimHelper INSTANCE = new GroupToMessageSingleAnimHelper();

        public final CapsuleNotificationContainerView.BaseCustomTransformation create(AnimationAction animationAction, int i) {
            switch (animationAction.ordinal()) {
                case 2:
                    CapsuleInternalAnimParams capsuleInternalAnimParams = CapsuleInternalAnimParams.INSTANCE;
                    CapsuleInternalAnimParams$CapsuleInternalTransformParams$GroupToMessageSingleParams capsuleInternalAnimParams$CapsuleInternalTransformParams$GroupToMessageSingleParams = CapsuleInternalAnimParams$CapsuleInternalTransformParams$GroupToMessageSingleParams.INSTANCE;
                    return new CapsuleNotificationContainerView.ScaleAndFadeTransformation(capsuleInternalAnimParams.toSpringInterpolation(capsuleInternalAnimParams$CapsuleInternalTransformParams$GroupToMessageSingleParams.getOldTitleAlpha()), (COUISpringInterpolator) null, i, capsuleInternalAnimParams.toSpringInterpolation(capsuleInternalAnimParams$CapsuleInternalTransformParams$GroupToMessageSingleParams.getOldTitleBlur()), (Float) null, 0.0f, 0.0f, 234);
                case 3:
                    CapsuleInternalAnimParams capsuleInternalAnimParams2 = CapsuleInternalAnimParams.INSTANCE;
                    CapsuleInternalAnimParams$CapsuleInternalTransformParams$GroupToMessageSingleParams capsuleInternalAnimParams$CapsuleInternalTransformParams$GroupToMessageSingleParams2 = CapsuleInternalAnimParams$CapsuleInternalTransformParams$GroupToMessageSingleParams.INSTANCE;
                    return new CapsuleNotificationContainerView.ScaleAndFadeTransformation(capsuleInternalAnimParams2.toSpringInterpolation(capsuleInternalAnimParams$CapsuleInternalTransformParams$GroupToMessageSingleParams2.getOldTextAlpha()), (COUISpringInterpolator) null, i, capsuleInternalAnimParams2.toSpringInterpolation(capsuleInternalAnimParams$CapsuleInternalTransformParams$GroupToMessageSingleParams2.getOldTextBlur()), (Float) null, 0.0f, 0.0f, 234);
                case 4:
                    CapsuleInternalAnimParams capsuleInternalAnimParams3 = CapsuleInternalAnimParams.INSTANCE;
                    CapsuleInternalAnimParams$CapsuleInternalTransformParams$GroupToMessageSingleParams capsuleInternalAnimParams$CapsuleInternalTransformParams$GroupToMessageSingleParams3 = CapsuleInternalAnimParams$CapsuleInternalTransformParams$GroupToMessageSingleParams.INSTANCE;
                    return new CapsuleNotificationContainerView.ScaleAndFadeTransformation(capsuleInternalAnimParams3.toSpringInterpolation(capsuleInternalAnimParams$CapsuleInternalTransformParams$GroupToMessageSingleParams3.getNewTitleAlpha()), (COUISpringInterpolator) null, i, capsuleInternalAnimParams3.toSpringInterpolation(capsuleInternalAnimParams$CapsuleInternalTransformParams$GroupToMessageSingleParams3.getNewTitleBlur()), (Float) null, 0.0f, 0.0f, 234);
                case 5:
                    CapsuleInternalAnimParams capsuleInternalAnimParams4 = CapsuleInternalAnimParams.INSTANCE;
                    CapsuleInternalAnimParams$CapsuleInternalTransformParams$GroupToMessageSingleParams capsuleInternalAnimParams$CapsuleInternalTransformParams$GroupToMessageSingleParams4 = CapsuleInternalAnimParams$CapsuleInternalTransformParams$GroupToMessageSingleParams.INSTANCE;
                    return new CapsuleNotificationContainerView.ScaleAndFadeTransformation(capsuleInternalAnimParams4.toSpringInterpolation(capsuleInternalAnimParams$CapsuleInternalTransformParams$GroupToMessageSingleParams4.getNewTextAlpha()), (COUISpringInterpolator) null, i, capsuleInternalAnimParams4.toSpringInterpolation(capsuleInternalAnimParams$CapsuleInternalTransformParams$GroupToMessageSingleParams4.getNewTextBlur()), (Float) null, 0.0f, 0.0f, 234);
                case 6:
                    CapsuleInternalAnimParams capsuleInternalAnimParams5 = CapsuleInternalAnimParams.INSTANCE;
                    CapsuleInternalAnimParams$CapsuleInternalTransformParams$GroupToMessageSingleParams capsuleInternalAnimParams$CapsuleInternalTransformParams$GroupToMessageSingleParams5 = CapsuleInternalAnimParams$CapsuleInternalTransformParams$GroupToMessageSingleParams.INSTANCE;
                    COUISpringInterpolator springInterpolation = capsuleInternalAnimParams5.toSpringInterpolation(capsuleInternalAnimParams$CapsuleInternalTransformParams$GroupToMessageSingleParams5.getContactIconScale());
                    float fFloatValue = capsuleInternalAnimParams$CapsuleInternalTransformParams$GroupToMessageSingleParams5.getContactIconStartScale().get().floatValue();
                    return new CapsuleNotificationContainerView.ScaleAndFadeTransformation((COUISpringInterpolator) null, springInterpolation, i, (COUISpringInterpolator) null, Float.valueOf(fFloatValue), capsuleInternalAnimParams$CapsuleInternalTransformParams$GroupToMessageSingleParams5.getContactIconEndScale().get().floatValue(), 0.0f, ThemeUtilsKt.OPACITY_60);
                case 7:
                    CapsuleInternalAnimParams capsuleInternalAnimParams6 = CapsuleInternalAnimParams.INSTANCE;
                    CapsuleInternalAnimParams$CapsuleInternalTransformParams$GroupToMessageSingleParams capsuleInternalAnimParams$CapsuleInternalTransformParams$GroupToMessageSingleParams6 = CapsuleInternalAnimParams$CapsuleInternalTransformParams$GroupToMessageSingleParams.INSTANCE;
                    return new CapsuleNotificationContainerView.BaseCustomTransformation(null, capsuleInternalAnimParams6.toSpringInterpolation(capsuleInternalAnimParams$CapsuleInternalTransformParams$GroupToMessageSingleParams6.getBottomRightBadgeScale()), capsuleInternalAnimParams6.toSpringInterpolation(capsuleInternalAnimParams$CapsuleInternalTransformParams$GroupToMessageSingleParams6.getBottomRightBadgeTranslation()), i, 0L);
                case 8:
                    return DefaultAnimHelper.INSTANCE.createBadge(i);
                default:
                    return null;
            }
        }
    }

    public final CapsuleNotificationContainerView.BaseCustomTransformation create(CapsuleAnimScene capsuleAnimScene, AnimationAction animationAction, int i) {
        int iOrdinal = capsuleAnimScene.ordinal();
        return iOrdinal != 1 ? iOrdinal != 4 ? DefaultAnimHelper.INSTANCE.create(animationAction, i) : CommonTransformationAnimHelper.INSTANCE.create(animationAction, i) : GroupToMessageSingleAnimHelper.INSTANCE.create(animationAction, i);
    }

    public final long getAnimateDuration() {
        return CapsuleInternalAnimParams$CapsuleInternalTransformParams$Common.INSTANCE.getTotalDuration().get().longValue();
    }

    public final void requestScreenState(String str, Context context) {
        if (CapsuleDataPinHandler.INSTANCE.getNeedKeepAodDisplayDoze().get()) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
                MediaTimeoutListener$PlaybackStateListener$$ExternalSyntheticOutline0.m("requestScreenState: reason = ", str, "CapsuleInternalAnimHelper-->", "SystemUi--Notification");
            }
            SmoothTransitionController.Companion.getInstance(context).requestScreenStateForSysUiComponent(str, (int) getAnimateDuration());
        }
    }
}

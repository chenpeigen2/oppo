package com.oplus.systemui.notification.lockscreen.olivelink;

import android.content.Context;
import com.coui.appcompat.animation.COUISpringInterpolator;
import com.oplusos.systemui.common.olivelink.OliveLinkConnector;
import com.oplusos.systemui.common.olivelink.Scalar;
import com.oplusos.systemui.common.olivelink.Spring;
import com.oplusos.systemui.common.olivelink.SpringType;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class CapsuleInternalAnimParams {
    public static final CapsuleInternalAnimParams INSTANCE = new CapsuleInternalAnimParams();
    private static final String OLIVE_LINK_SERVER_NAME = "CapsuleInternal";
    private static final String TAG = "CapsuleInternalAnimParams";

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes8.dex */
    public class OLiveLinkGroup {
        private final String groupName;
        private final String serverName;

        public OLiveLinkGroup(String str, String str2) {
            this.serverName = str;
            this.groupName = str2;
        }

        public static /* synthetic */ Spring safeSpring$default(OLiveLinkGroup oLiveLinkGroup, String str, float f, float f2) {
            return oLiveLinkGroup.safeSpring(str, f, f2, 0.0f, 0.0f, 0.0f, SpringType.SPRING_ANIMATION);
        }

        public final String getGroupName() {
            return this.groupName;
        }

        public final String getServerName() {
            return this.serverName;
        }

        public final <T extends Number> Scalar safeScalar(String str, T t) {
            return OliveLinkConnector.safeScalar$default(OliveLinkConnector.INSTANCE, this.serverName, str, this.groupName, t, 16);
        }

        public final Spring safeSpring(String str, float f, float f2, float f3, float f4, float f5, SpringType springType) {
            return OliveLinkConnector.safeSpring$default(OliveLinkConnector.INSTANCE, this.serverName, str, f, f2, f3, f4, f5, springType, this.groupName, null, 512);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes8.dex */
    public final class SameAppNotificationParams extends OLiveLinkGroup {
        public static final SameAppNotificationParams INSTANCE = new SameAppNotificationParams(CapsuleInternalAnimParams.OLIVE_LINK_SERVER_NAME, "05.卡内动画_同应用来通知");

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class NewCardInternal {
            public static final NewCardInternal INSTANCE = new NewCardInternal();
            private static final Spring badgeAlphaSpring;
            private static final Spring badgeBlurSpring;
            private static final Scalar badgeMaxBlur;
            private static final Spring badgeScaleSpring;
            private static final Spring iconSpring;
            private static final Scalar iconVelocity;
            private static final Spring textAlphaSpring;
            private static final Spring textBlurSpring;
            private static final Scalar textMaxBlur;
            private static final Spring textScaleSpring;
            private static final Scalar textStartScale;

            static {
                SameAppNotificationParams sameAppNotificationParams = SameAppNotificationParams.INSTANCE;
                iconSpring = OLiveLinkGroup.safeSpring$default(sameAppNotificationParams, "新卡ICON平移曲线(从中心返回)", 0.4f, 0.9f);
                iconVelocity = sameAppNotificationParams.safeScalar("新卡ICON初始速度", Float.valueOf(0.0f));
                textScaleSpring = OLiveLinkGroup.safeSpring$default(sameAppNotificationParams, "新卡文本缩放曲线(起始->1)", 0.2f, 0.6f);
                textAlphaSpring = OLiveLinkGroup.safeSpring$default(sameAppNotificationParams, "新卡文本淡入曲线(0->1)", 0.0f, 0.6f);
                textBlurSpring = OLiveLinkGroup.safeSpring$default(sameAppNotificationParams, "新卡文本模糊曲线(最大模糊->0)", 0.0f, 0.5f);
                textStartScale = sameAppNotificationParams.safeScalar("新卡文本起始缩放", Float.valueOf(0.2f));
                textMaxBlur = sameAppNotificationParams.safeScalar("新卡文本最大模糊", Float.valueOf(60.0f));
                badgeScaleSpring = OLiveLinkGroup.safeSpring$default(sameAppNotificationParams, "新卡角标缩放曲线(0->1)", 0.45f, 0.48f);
                badgeAlphaSpring = OLiveLinkGroup.safeSpring$default(sameAppNotificationParams, "新卡角标淡入曲线(0->1)", 0.0f, 0.2f);
                badgeBlurSpring = OLiveLinkGroup.safeSpring$default(sameAppNotificationParams, "新卡角标模糊曲线(最大模糊->0)", 0.2f, 0.2f);
                badgeMaxBlur = sameAppNotificationParams.safeScalar("新卡角标最大模糊", Float.valueOf(10.0f));
            }

            public final Spring getBadgeAlphaSpring() {
                return badgeAlphaSpring;
            }

            public final Spring getBadgeBlurSpring() {
                return badgeBlurSpring;
            }

            public final Scalar getBadgeMaxBlur() {
                return badgeMaxBlur;
            }

            public final Spring getBadgeScaleSpring() {
                return badgeScaleSpring;
            }

            public final Spring getIconSpring() {
                return iconSpring;
            }

            public final Scalar getIconVelocity() {
                return iconVelocity;
            }

            public final Spring getTextAlphaSpring() {
                return textAlphaSpring;
            }

            public final Spring getTextBlurSpring() {
                return textBlurSpring;
            }

            public final Scalar getTextMaxBlur() {
                return textMaxBlur;
            }

            public final Spring getTextScaleSpring() {
                return textScaleSpring;
            }

            public final Scalar getTextStartScale() {
                return textStartScale;
            }
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class OldCardInternal {
            public static final OldCardInternal INSTANCE = new OldCardInternal();
            private static final Spring iconSpring;
            private static final Scalar iconVelocity;
            private static final Spring textAlphaSpring;
            private static final Spring textBlurSpring;
            private static final Scalar textMaxBlur;
            private static final Spring textScaleSpring;

            static {
                SameAppNotificationParams sameAppNotificationParams = SameAppNotificationParams.INSTANCE;
                iconSpring = OLiveLinkGroup.safeSpring$default(sameAppNotificationParams, "旧卡ICON平移曲线(向右到中心)", 0.0f, 0.9f);
                iconVelocity = sameAppNotificationParams.safeScalar("旧卡ICON初始速度", Float.valueOf(2500.0f));
                textScaleSpring = OLiveLinkGroup.safeSpring$default(sameAppNotificationParams, "旧卡文本缩放曲线(1->0)", 0.2f, 0.3f);
                textAlphaSpring = OLiveLinkGroup.safeSpring$default(sameAppNotificationParams, "旧卡文本淡出曲线(1->0)", 0.0f, 0.4f);
                textBlurSpring = OLiveLinkGroup.safeSpring$default(sameAppNotificationParams, "旧卡文本模糊曲线(0->最大模糊)", 0.2f, 0.3f);
                textMaxBlur = sameAppNotificationParams.safeScalar("旧卡文本最大模糊", Float.valueOf(60.0f));
            }

            public final Spring getIconSpring() {
                return iconSpring;
            }

            public final Scalar getIconVelocity() {
                return iconVelocity;
            }

            public final Spring getTextAlphaSpring() {
                return textAlphaSpring;
            }

            public final Spring getTextBlurSpring() {
                return textBlurSpring;
            }

            public final Scalar getTextMaxBlur() {
                return textMaxBlur;
            }

            public final Spring getTextScaleSpring() {
                return textScaleSpring;
            }
        }
    }

    public final void initOliveLink(Context context) {
        OliveLinkConnector.INSTANCE.start(context, OLIVE_LINK_SERVER_NAME);
    }

    public final COUISpringInterpolator toSpringInterpolation(Spring spring) {
        return new COUISpringInterpolator(spring.response(), spring.bounce());
    }
}

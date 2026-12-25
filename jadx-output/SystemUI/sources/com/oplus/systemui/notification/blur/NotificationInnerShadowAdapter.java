package com.oplus.systemui.notification.blur;

import android.content.Context;
import android.graphics.Color;
import com.oplus.posteffect.params.InnerShadowParams;
import com.oplus.systemui.notification.row.material.NotificationBlurMode;
import com.oplusos.systemui.common.blurability.InnerShadowGroup;
import com.oplusos.systemui.common.olivelink.OliveLinkConnector;
import com.oplusos.systemui.common.olivelink.Scalar;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class NotificationInnerShadowAdapter {
    private static final String TAG = "NotificationInnerShadowAdapter";
    public static final NotificationInnerShadowAdapter INSTANCE = new NotificationInnerShadowAdapter();
    private static final Color DEFAULT_SHADOW_COLOR = Color.valueOf(-1);

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class CapsuleInnerShadowGroup extends NotificationInnerShadowGroup {
        public static final CapsuleInnerShadowGroup INSTANCE;
        private static final Lazy metaBallTouchOffsetScaleX$delegate;

        static {
            InnerShadowParams innerShadowParams = new InnerShadowParams();
            innerShadowParams.setShadowColor(Color.valueOf(-1));
            innerShadowParams.setOffsetShadowMaxAlpha(0.1f);
            innerShadowParams.setOffsetShadowMinAlpha(0.0f);
            innerShadowParams.setNoOffsetShadowAlpha(0.1f);
            innerShadowParams.setOffsetShadowRange(80.0f);
            innerShadowParams.setOffsetShadowX(0.0f);
            innerShadowParams.setOffsetShadowY(36.0f);
            innerShadowParams.setOffsetShadowScaleX(1.5f);
            innerShadowParams.setOffsetShadowScaleY(1.5f);
            innerShadowParams.setOffsetShadowPow(20.0f);
            innerShadowParams.setOffsetShadowMix(0.4f);
            innerShadowParams.setNoOffsetShadowRange(0.0f);
            innerShadowParams.setNoOffsetShadowPow(20.0f);
            innerShadowParams.setNoOffsetShadowMix(0.5f);
            INSTANCE = new CapsuleInnerShadowGroup(NotificationGradientStrokeLineAdapter.CAPSULE_OLIVE_LINK_SERVER_NAME, "锁屏胶囊内阴影", innerShadowParams, 1.0f);
            metaBallTouchOffsetScaleX$delegate = LazyKt__LazyJVMKt.lazy(new NotificationInnerShadowAdapter$CapsuleInnerShadowGroup$$ExternalSyntheticLambda0());
        }

        private final Scalar getMetaBallTouchOffsetScaleX() {
            return (Scalar) metaBallTouchOffsetScaleX$delegate.getValue();
        }

        @Override // com.oplusos.systemui.common.blurability.InnerShadowGroup
        public void registerChangeListener(Object obj, Function0 function0) {
            super.registerChangeListener(obj, function0);
            if (this.isDebug) {
                getMetaBallTouchOffsetScaleX().registerChangeListener(obj, function0);
            }
        }

        public final float resolveMetaBallTouchOffsetScaleX() {
            if (this.isDebug) {
                return getMetaBallTouchOffsetScaleX().get().floatValue();
            }
            return 1.0f;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class DecoratorsInnerShadowGroup extends NotificationInnerShadowGroup {
        public static final DecoratorsInnerShadowGroup INSTANCE;

        static {
            InnerShadowParams innerShadowParams = new InnerShadowParams();
            innerShadowParams.setShadowColor(Color.valueOf(-1));
            innerShadowParams.setOffsetShadowMaxAlpha(0.2f);
            innerShadowParams.setOffsetShadowMinAlpha(0.0f);
            innerShadowParams.setNoOffsetShadowAlpha(0.1f);
            innerShadowParams.setOffsetShadowRange(50.0f);
            innerShadowParams.setOffsetShadowX(0.0f);
            innerShadowParams.setOffsetShadowY(36.0f);
            innerShadowParams.setOffsetShadowScaleX(1.34f);
            innerShadowParams.setOffsetShadowScaleY(1.26f);
            innerShadowParams.setOffsetShadowPow(20.0f);
            innerShadowParams.setOffsetShadowMix(0.68f);
            innerShadowParams.setNoOffsetShadowRange(7.08f);
            innerShadowParams.setNoOffsetShadowPow(20.0f);
            innerShadowParams.setNoOffsetShadowMix(0.26f);
            INSTANCE = new DecoratorsInnerShadowGroup(NotificationBlurMixColorParams.OLIVE_LINK_SERVER_NAME, "删除，收起按钮内阴影", innerShadowParams, 0.6f);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class KeyguardFirstStackInnerShadowGroup extends NotificationInnerShadowGroup {
        public static final KeyguardFirstStackInnerShadowGroup INSTANCE = new KeyguardFirstStackInnerShadowGroup(NotificationBlurMixColorParams.OLIVE_LINK_SERVER_NAME_KEYGUARD_BLUR_MIX, "锁屏堆叠第一条内阴影亮暗色共用", NotificationInnerShadowAdapter.access$createKeyguardInnerShadowParams(NotificationInnerShadowAdapter.INSTANCE), 0.6f);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class KeyguardNotificationAInnerShadowGroup extends NotificationInnerShadowGroup {
        public static final KeyguardNotificationAInnerShadowGroup INSTANCE = new KeyguardNotificationAInnerShadowGroup(NotificationBlurMixColorParams.OLIVE_LINK_SERVER_NAME_KEYGUARD_BLUR_MIX, "锁屏通知和堆叠内阴影亮暗色共用_A区", NotificationInnerShadowAdapter.access$createKeyguardInnerShadowParams(NotificationInnerShadowAdapter.INSTANCE), 0.6f);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class KeyguardNotificationInnerShadowGroup extends NotificationInnerShadowGroup {
        public static final KeyguardNotificationInnerShadowGroup INSTANCE = new KeyguardNotificationInnerShadowGroup(NotificationBlurMixColorParams.OLIVE_LINK_SERVER_NAME_KEYGUARD_BLUR_MIX, "锁屏通知内阴影亮暗色共用", NotificationInnerShadowAdapter.access$createKeyguardInnerShadowParams(NotificationInnerShadowAdapter.INSTANCE), 0.6f);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class KeyguardSecondStackInnerShadowGroup extends NotificationInnerShadowGroup {
        public static final KeyguardSecondStackInnerShadowGroup INSTANCE = new KeyguardSecondStackInnerShadowGroup(NotificationBlurMixColorParams.OLIVE_LINK_SERVER_NAME_KEYGUARD_BLUR_MIX, "锁屏堆叠第二条内阴影亮暗色共用", NotificationInnerShadowAdapter.access$createKeyguardInnerShadowParams(NotificationInnerShadowAdapter.INSTANCE), 0.6f);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class NotifGroupHeaderBtnInnerShadowGroup extends NotificationInnerShadowGroup {
        public static final NotifGroupHeaderBtnInnerShadowGroup INSTANCE;

        static {
            InnerShadowParams innerShadowParams = new InnerShadowParams();
            innerShadowParams.setShadowColor(Color.valueOf(-1));
            innerShadowParams.setOffsetShadowMaxAlpha(0.15f);
            innerShadowParams.setOffsetShadowMinAlpha(0.0f);
            innerShadowParams.setNoOffsetShadowAlpha(0.4f);
            innerShadowParams.setOffsetShadowRange(50.0f);
            innerShadowParams.setOffsetShadowX(0.0f);
            innerShadowParams.setOffsetShadowY(50.0f);
            innerShadowParams.setOffsetShadowScaleX(1.3f);
            innerShadowParams.setOffsetShadowScaleY(1.8f);
            innerShadowParams.setOffsetShadowPow(10.0f);
            innerShadowParams.setOffsetShadowMix(0.4f);
            innerShadowParams.setNoOffsetShadowRange(0.5f);
            innerShadowParams.setNoOffsetShadowPow(8.0f);
            innerShadowParams.setNoOffsetShadowMix(0.5f);
            INSTANCE = new NotifGroupHeaderBtnInnerShadowGroup(NotificationBlurMixColorParams.OLIVE_LINK_SERVER_NAME, "组展开头按钮内阴影", innerShadowParams, 0.6f);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class NotificationInnerShadowDarkGroup extends NotificationInnerShadowGroup {
        public static final NotificationInnerShadowDarkGroup INSTANCE = new NotificationInnerShadowDarkGroup(NotificationBlurMixColorParams.OLIVE_LINK_SERVER_NAME, "普通通知内阴影暗色", NotificationInnerShadowAdapter.access$createDarkInnerShadowParams(NotificationInnerShadowAdapter.INSTANCE), 0.05f);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public class NotificationInnerShadowGroup extends InnerShadowGroup {
        public NotificationInnerShadowGroup(String str, String str2, InnerShadowParams innerShadowParams, float f) {
            super(str, str2, innerShadowParams, f, NotificationBlurMixColorParams.getNOTIFICATION_OPEN_OLIVE());
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class NotificationInnerShadowLightGroup extends NotificationInnerShadowGroup {
        public static final NotificationInnerShadowLightGroup INSTANCE = new NotificationInnerShadowLightGroup(NotificationBlurMixColorParams.OLIVE_LINK_SERVER_NAME, "普通通知内阴影亮色", NotificationInnerShadowAdapter.access$createLightInnerShadowParams(NotificationInnerShadowAdapter.INSTANCE), 0.8f);
    }

    public static final InnerShadowParams access$createDarkInnerShadowParams(NotificationInnerShadowAdapter notificationInnerShadowAdapter) {
        notificationInnerShadowAdapter.getClass();
        return new InnerShadowParams(DEFAULT_SHADOW_COLOR, 1.0f, 0.0f, 0.06f, 36.0f, 0.0f, 24.0f, 1.22f, 1.22f, 20.0f, 0.47f, 36.0f, 20.0f, 0.47f);
    }

    public static final InnerShadowParams access$createKeyguardInnerShadowParams(NotificationInnerShadowAdapter notificationInnerShadowAdapter) {
        notificationInnerShadowAdapter.getClass();
        return new InnerShadowParams(DEFAULT_SHADOW_COLOR, 0.15f, 0.0f, 0.3f, 70.0f, 0.0f, 90.0f, 1.3f, 1.8f, 10.0f, 0.4f, 0.5f, 8.0f, 0.5f);
    }

    public static final InnerShadowParams access$createLightInnerShadowParams(NotificationInnerShadowAdapter notificationInnerShadowAdapter) {
        notificationInnerShadowAdapter.getClass();
        return new InnerShadowParams(DEFAULT_SHADOW_COLOR, 0.15f, 0.0f, 0.4f, 70.0f, 0.0f, 90.0f, 1.3f, 1.8f, 10.0f, 0.4f, 0.5f, 8.0f, 0.5f);
    }

    public final InnerShadowParams createKeyguardStackingInnerShadowParams(int i, NotificationBlurMode notificationBlurMode) {
        return (i != 1 ? i != 2 ? KeyguardNotificationInnerShadowGroup.INSTANCE : notificationBlurMode == NotificationBlurMode.WALLPAPER_A ? KeyguardNotificationAInnerShadowGroup.INSTANCE : KeyguardSecondStackInnerShadowGroup.INSTANCE : notificationBlurMode == NotificationBlurMode.WALLPAPER_A ? KeyguardNotificationAInnerShadowGroup.INSTANCE : KeyguardFirstStackInnerShadowGroup.INSTANCE).createInnerShadowParams();
    }

    public final void initOliveLink(Context context) {
        OliveLinkConnector.INSTANCE.start(context, NotificationBlurMixColorParams.OLIVE_LINK_SERVER_NAME);
        NotificationGradientStrokeLineAdapter.INSTANCE.initCapsuleOliveLink(context);
        CapsuleInnerShadowGroup.INSTANCE.createInnerShadowParams();
    }

    public final void registerChangeListener(Object obj, Function0 function0) {
        NotificationInnerShadowLightGroup.INSTANCE.registerChangeListener(obj, function0);
        NotificationInnerShadowDarkGroup.INSTANCE.registerChangeListener(obj, function0);
        KeyguardFirstStackInnerShadowGroup.INSTANCE.registerChangeListener(obj, function0);
        KeyguardSecondStackInnerShadowGroup.INSTANCE.registerChangeListener(obj, function0);
        KeyguardNotificationInnerShadowGroup.INSTANCE.registerChangeListener(obj, function0);
        DecoratorsInnerShadowGroup.INSTANCE.registerChangeListener(obj, function0);
        CapsuleInnerShadowGroup.INSTANCE.registerChangeListener(obj, function0);
    }
}

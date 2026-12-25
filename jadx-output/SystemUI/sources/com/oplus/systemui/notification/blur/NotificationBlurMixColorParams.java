package com.oplus.systemui.notification.blur;

import android.content.Context;
import android.graphics.Color;
import android.os.SystemProperties;
import androidx.core.graphics.ColorUtils;
import com.oplus.systemui.notification.row.material.NotificationBlurMode;
import com.oplusos.systemui.common.blurability.MixColor;
import com.oplusos.systemui.common.blurability.OLiveLinkGroup;
import com.oplusos.systemui.common.olivelink.AndroidColor;
import com.oplusos.systemui.common.olivelink.OliveLinkConnector;
import com.oplusos.systemui.common.olivelink.Scalar;
import com.oplusos.systemui.common.olivelink.Spring;
import java.lang.invoke.VarHandle;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.ranges.RangesKt___RangesKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class NotificationBlurMixColorParams {
    private static final Color DEFAULT_CAPSULE_LIGHT_BOTTOM;
    private static final Color DEFAULT_CAPSULE_LIGHT_BOTTOM_NO_STROKE;
    private static final Color DEFAULT_CAPSULE_LIGHT_TOP;
    private static final Color DEFAULT_CAPSULE_LIGHT_TOP_NO_STROKE;
    private static final Color DEFAULT_CUSTOM_CARD_BOTTOM;
    private static final Color DEFAULT_CUSTOM_CARD_BOTTOM_IMMERSIVE;
    private static final Color DEFAULT_CUSTOM_CARD_TOP;
    private static final Color DEFAULT_CUSTOM_CARD_TOP_IMMERSIVE;
    private static final Color DEFAULT_DECORATORS_DARK_BOTTOM;
    private static final Color DEFAULT_DECORATORS_DARK_TOP;
    private static final Color DEFAULT_DECORATORS_LIGHT_BOTTOM;
    private static final Color DEFAULT_DECORATORS_LIGHT_BOTTOM_A;
    private static final Color DEFAULT_DECORATORS_LIGHT_BOTTOM_B;
    private static final Color DEFAULT_DECORATORS_LIGHT_TOP;
    private static final Color DEFAULT_DECORATORS_LIGHT_TOP_A;
    private static final Color DEFAULT_DECORATORS_LIGHT_TOP_B;
    private static final Color DEFAULT_DECORATORS_NO_STROKE_BOTTOM;
    private static final Color DEFAULT_DECORATORS_NO_STROKE_TOP;
    private static final Color DEFAULT_HEADS_UP_BOTTOM;
    private static final Color DEFAULT_HEADS_UP_BOTTOM_DARK;
    private static final Color DEFAULT_HEADS_UP_TOP;
    private static final Color DEFAULT_HEADS_UP_TOP_DARK;
    public static final String OLIVE_LINK_SERVER_NAME = "NotificationBlurMix";
    public static final String OLIVE_LINK_SERVER_NAME_KEYGUARD_BLUR_MIX = "KeyguardNotificationBlurMix";
    public static final NotificationBlurMixColorParams INSTANCE = new NotificationBlurMixColorParams();
    private static final String PROP_DEBUG_OPEN_NOTIFICATION_OLIVE = "debug.open.notificaiton.olive";
    public static final boolean NOTIFICATION_OPEN_OLIVE = SystemProperties.getBoolean(PROP_DEBUG_OPEN_NOTIFICATION_OLIVE, false);
    private static final Color DEFAULT_LIGHT_TOP = Color.valueOf(Color.parseColor("#19404040"));
    private static final Color DEFAULT_LIGHT_BOTTOM = Color.valueOf(Color.parseColor("#4D737373"));
    private static final Color DEFAULT_LIGHT_TOP_NO_STROKE = Color.valueOf(Color.parseColor("#80404040"));
    private static final Color DEFAULT_LIGHT_BOTTOM_NO_STROKE = Color.valueOf(Color.parseColor("#B2737373"));
    private static final Color DEFAULT_LIGHT_TOP_REGION_A = Color.valueOf(Color.parseColor("#4C595959"));
    private static final Color DEFAULT_LIGHT_BOTTOM_REGION_A = Color.valueOf(Color.parseColor("#724D4D4D"));
    private static final Color DEFAULT_LIGHT_TOP_REGION_B = Color.valueOf(Color.parseColor("#4D666666"));
    private static final Color DEFAULT_LIGHT_BOTTOM_REGION_B = Color.valueOf(Color.parseColor("#404D4D4D"));
    private static final Color DEFAULT_LIGHT_TOP_REGION_B_NO_STROKE = Color.valueOf(Color.parseColor("#73808080"));
    private static final Color DEFAULT_LIGHT_BOTTOM_REGION_B_NO_STROKE = Color.valueOf(Color.parseColor("#404D4D4D"));
    private static final Color DEFAULT_DARK_TOP = Color.valueOf(Color.parseColor("#59404040"));
    private static final Color DEFAULT_DARK_BOTTOM = Color.valueOf(Color.parseColor("#66737373"));
    private static final Color DEFAULT_DARK_TOP_NO_STROKE = Color.valueOf(Color.parseColor("#5A404040"));
    private static final Color DEFAULT_DARK_BOTTOM_NO_STROKE = Color.valueOf(Color.parseColor("#B2737373"));
    private static final Color SHOULD_DARKEN_STACK_FIRST_MIXED_TOP_LAYER_A = Color.valueOf(Color.parseColor("#4D595959"));
    private static final Color SHOULD_DARKEN_STACK_FIRST_MIXED_BOTTOM_LAYER_A = Color.valueOf(Color.parseColor("#594D4D4D"));
    private static final Color SHOULD_DARKEN_STACK_SECOND_MIXED_TOP_LAYER_A = Color.valueOf(Color.parseColor("#4D595959"));
    private static final Color SHOULD_DARKEN_STACK_SECOND_MIXED_BOTTOM_LAYER_A = Color.valueOf(Color.parseColor("#404D4D4D"));
    private static final Color SHOULD_DARKEN_STACK_FIRST_MIXED_TOP_LAYER_B = Color.valueOf(Color.parseColor("#4D595959"));
    private static final Color SHOULD_DARKEN_STACK_FIRST_MIXED_BOTTOM_LAYER_B = Color.valueOf(Color.parseColor("#404D4D4D"));
    private static final Color SHOULD_DARKEN_STACK_FIRST_MIXED_TOP_LAYER_B_NO_STROKE = Color.valueOf(Color.parseColor("#73737373"));
    private static final Color SHOULD_DARKEN_STACK_FIRST_MIXED_BOTTOM_LAYER_B_NO_STROKE = Color.valueOf(Color.parseColor("#404D4D4D"));
    private static final Color SHOULD_DARKEN_STACK_SECOND_MIXED_TOP_LAYER_B = Color.valueOf(Color.parseColor("#4D4D4D4D"));
    private static final Color SHOULD_DARKEN_STACK_SECOND_MIXED_BOTTOM_LAYER_B = Color.valueOf(Color.parseColor("#404D4D4D"));
    private static final Color SHOULD_DARKEN_STACK_SECOND_MIXED_TOP_LAYER_B_NO_STROKE = Color.valueOf(Color.parseColor("#73666666"));
    private static final Color SHOULD_DARKEN_STACK_SECOND_MIXED_BOTTOM_LAYER_B_NO_STROKE = Color.valueOf(Color.parseColor("#404D4D4D"));

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes8.dex */
    public final class CapsuleCardMixedColors extends NormalCardMixedColors {
        public static final CapsuleCardMixedColors INSTANCE = new CapsuleCardMixedColors(NotificationBlurMixColorParams.DEFAULT_CAPSULE_LIGHT_TOP, NotificationBlurMixColorParams.DEFAULT_CAPSULE_LIGHT_BOTTOM, "胶囊", NotificationGradientStrokeLineAdapter.CAPSULE_OLIVE_LINK_SERVER_NAME, "锁屏胶囊混色（有描边）");
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes8.dex */
    public final class CapsuleCardMixedColorsNoStroke extends NormalCardMixedColors {
        public static final CapsuleCardMixedColorsNoStroke INSTANCE = new CapsuleCardMixedColorsNoStroke(NotificationBlurMixColorParams.DEFAULT_CAPSULE_LIGHT_TOP_NO_STROKE, NotificationBlurMixColorParams.DEFAULT_CAPSULE_LIGHT_BOTTOM_NO_STROKE, "胶囊", NotificationGradientStrokeLineAdapter.CAPSULE_OLIVE_LINK_SERVER_NAME, "锁屏胶囊混色(无描边)");
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes8.dex */
    public final class DecoratorsCardMixedColorsA extends NormalCardMixedColors {
        public static final DecoratorsCardMixedColorsA INSTANCE = new DecoratorsCardMixedColorsA(NotificationBlurMixColorParams.DEFAULT_DECORATORS_LIGHT_TOP_A, NotificationBlurMixColorParams.DEFAULT_DECORATORS_LIGHT_BOTTOM_A, "亮色", NotificationBlurMixColorParams.OLIVE_LINK_SERVER_NAME_KEYGUARD_BLUR_MIX, "收起按钮混色-A区");
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes8.dex */
    public final class DecoratorsCardMixedColorsB extends NormalCardMixedColors {
        public static final DecoratorsCardMixedColorsB INSTANCE = new DecoratorsCardMixedColorsB(NotificationBlurMixColorParams.DEFAULT_DECORATORS_LIGHT_TOP_B, NotificationBlurMixColorParams.DEFAULT_DECORATORS_LIGHT_BOTTOM_B, "亮色", NotificationBlurMixColorParams.OLIVE_LINK_SERVER_NAME_KEYGUARD_BLUR_MIX, "收起按钮混色-B区");
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes8.dex */
    public final class DecoratorsCardMixedColorsDark extends NormalCardMixedColors {
        public static final DecoratorsCardMixedColorsDark INSTANCE = new DecoratorsCardMixedColorsDark(NotificationBlurMixColorParams.DEFAULT_DECORATORS_DARK_TOP, NotificationBlurMixColorParams.DEFAULT_DECORATORS_DARK_BOTTOM, "暗色", 8);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes8.dex */
    public final class DecoratorsCardMixedColorsDarkNoStroke extends NormalCardMixedColors {
        public static final DecoratorsCardMixedColorsDarkNoStroke INSTANCE = new DecoratorsCardMixedColorsDarkNoStroke(NotificationBlurMixColorParams.DEFAULT_DECORATORS_NO_STROKE_TOP, NotificationBlurMixColorParams.DEFAULT_DECORATORS_NO_STROKE_BOTTOM, "暗色_关闭描边", 8);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes8.dex */
    public final class DecoratorsCardMixedColorsLight extends NormalCardMixedColors {
        public static final DecoratorsCardMixedColorsLight INSTANCE = new DecoratorsCardMixedColorsLight(NotificationBlurMixColorParams.DEFAULT_DECORATORS_LIGHT_TOP, NotificationBlurMixColorParams.DEFAULT_DECORATORS_LIGHT_BOTTOM, "亮色", 8);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes8.dex */
    public final class DecoratorsCardMixedColorsLightNoStroke extends NormalCardMixedColors {
        public static final DecoratorsCardMixedColorsLightNoStroke INSTANCE = new DecoratorsCardMixedColorsLightNoStroke(NotificationBlurMixColorParams.DEFAULT_DECORATORS_NO_STROKE_TOP, NotificationBlurMixColorParams.DEFAULT_DECORATORS_NO_STROKE_BOTTOM, "亮色_关闭描边", 8);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes8.dex */
    public final class ExpandHeaderBtnMixedColorsA extends NormalCardMixedColors {
        public static final ExpandHeaderBtnMixedColorsA INSTANCE = new ExpandHeaderBtnMixedColorsA(NotificationBlurMixColorParams.DEFAULT_LIGHT_TOP_REGION_A, NotificationBlurMixColorParams.DEFAULT_LIGHT_BOTTOM_REGION_A, "亮色", NotificationBlurMixColorParams.OLIVE_LINK_SERVER_NAME, "组通知展开按钮-A区");
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes8.dex */
    public final class ExpandHeaderBtnMixedColorsB extends NormalCardMixedColors {
        public static final ExpandHeaderBtnMixedColorsB INSTANCE = new ExpandHeaderBtnMixedColorsB(NotificationBlurMixColorParams.DEFAULT_LIGHT_TOP_REGION_B, NotificationBlurMixColorParams.DEFAULT_LIGHT_BOTTOM_REGION_B, "亮色", NotificationBlurMixColorParams.OLIVE_LINK_SERVER_NAME, "组通知展开按钮-B区");
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes8.dex */
    public final class ExpandHeaderBtnMixedColorsDark extends NormalCardMixedColors {
        public static final ExpandHeaderBtnMixedColorsDark INSTANCE = new ExpandHeaderBtnMixedColorsDark(NotificationBlurMixColorParams.DEFAULT_DARK_TOP, NotificationBlurMixColorParams.DEFAULT_DARK_BOTTOM, "暗色", NotificationBlurMixColorParams.OLIVE_LINK_SERVER_NAME, "组通知展开按钮-其它");
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes8.dex */
    public final class ExpandHeaderBtnMixedColorsLight extends NormalCardMixedColors {
        public static final ExpandHeaderBtnMixedColorsLight INSTANCE = new ExpandHeaderBtnMixedColorsLight(NotificationBlurMixColorParams.DEFAULT_LIGHT_TOP, NotificationBlurMixColorParams.DEFAULT_LIGHT_BOTTOM, "亮色", NotificationBlurMixColorParams.OLIVE_LINK_SERVER_NAME, "组通知展开按钮-其它");
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class HeadsUpCardBlurParams extends OLiveLinkGroup {
        public static final HeadsUpCardBlurParams INSTANCE;
        private static final Scalar blendModeDark;
        private static final Scalar blendModeLight;
        private static final AndroidColor bottomLayerDark;
        private static final AndroidColor bottomLayerLight;
        private static final Scalar headsUpBlurRadius;
        private static final Scalar headsUpFadeFadeIn;
        private static final Scalar headsUpFadeOut;
        private static final Scalar headsUpFadeWidthScale;
        private static final Scalar headsUpLineAlpha;
        private static final Scalar headsUpLineAlphaDark;
        private static final Scalar headsUpLineAngle;
        private static final Scalar headsUpLineBlendMode;
        private static final Scalar headsUpLineStyle;
        private static final Scalar headsUpLineWidth;
        private static final Scalar headsUpShadowStyle;
        private static final AndroidColor topLayerDark;
        private static final AndroidColor topLayerLight;
        private static final Spring transitionAnimSpring;

        static {
            HeadsUpCardBlurParams headsUpCardBlurParams = new HeadsUpCardBlurParams(NotificationBlurMixColorParams.OLIVE_LINK_SERVER_NAME, "横幅通知质感", NotificationBlurMixColorParams.getNOTIFICATION_OPEN_OLIVE());
            INSTANCE = headsUpCardBlurParams;
            topLayerLight = headsUpCardBlurParams.color("01.白色字体-topLayer", NotificationBlurMixColorParams.DEFAULT_HEADS_UP_TOP, "");
            bottomLayerLight = headsUpCardBlurParams.color("02.白色字体-bottomLayer", NotificationBlurMixColorParams.DEFAULT_HEADS_UP_BOTTOM, "");
            blendModeLight = headsUpCardBlurParams.scalar("03.白色字体-blendMode", 5, "");
            topLayerDark = headsUpCardBlurParams.color("04.黑色字体-topLayer", NotificationBlurMixColorParams.DEFAULT_HEADS_UP_TOP_DARK, "");
            bottomLayerDark = headsUpCardBlurParams.color("05.黑色字体-bottomLayer", NotificationBlurMixColorParams.DEFAULT_HEADS_UP_BOTTOM_DARK, "");
            blendModeDark = headsUpCardBlurParams.scalar("06.黑色字体-blendMode", 5, "");
            headsUpBlurRadius = headsUpCardBlurParams.scalar("07.横幅模糊半径", 150, "");
            transitionAnimSpring = headsUpCardBlurParams.spring("08.模糊切换动画", 0.0f, 0.4f);
            Float fValueOf = Float.valueOf(1.0f);
            headsUpLineWidth = headsUpCardBlurParams.scalar("10.描边宽度", fValueOf, "");
            headsUpLineAlpha = headsUpCardBlurParams.scalar("11.描边透明度", Float.valueOf(0.4f), "");
            headsUpLineAngle = headsUpCardBlurParams.scalar("12.描边旋转角度", Float.valueOf(0.0f), "");
            headsUpLineStyle = headsUpCardBlurParams.scalar("13.内描边样式", 2, "");
            headsUpLineBlendMode = headsUpCardBlurParams.scalar("14.绘制光感描边时的混色模式", 3, "");
            headsUpLineAlphaDark = headsUpCardBlurParams.scalar("15.描边透明度-黑色字体", Float.valueOf(0.8f), "");
            headsUpFadeWidthScale = headsUpCardBlurParams.scalar("21.内阴影宽度比例", fValueOf, "");
            headsUpFadeFadeIn = headsUpCardBlurParams.scalar("22.内阴影透明度FadeIn", Float.valueOf(0.2f), "");
            headsUpFadeOut = headsUpCardBlurParams.scalar("23.内阴影透明度FadeOut", Float.valueOf(0.5f), "");
            headsUpShadowStyle = headsUpCardBlurParams.scalar("24.内阴影样式", 2, "");
        }

        public final Scalar getBlendModeDark() {
            return blendModeDark;
        }

        public final Scalar getBlendModeLight() {
            return blendModeLight;
        }

        public final AndroidColor getBottomLayerDark() {
            return bottomLayerDark;
        }

        public final AndroidColor getBottomLayerLight() {
            return bottomLayerLight;
        }

        public final Scalar getHeadsUpBlurRadius() {
            return headsUpBlurRadius;
        }

        public final Scalar getHeadsUpFadeFadeIn() {
            return headsUpFadeFadeIn;
        }

        public final Scalar getHeadsUpFadeOut() {
            return headsUpFadeOut;
        }

        public final Scalar getHeadsUpFadeWidthScale() {
            return headsUpFadeWidthScale;
        }

        public final Scalar getHeadsUpLineAlpha() {
            return headsUpLineAlpha;
        }

        public final Scalar getHeadsUpLineAlphaDark() {
            return headsUpLineAlphaDark;
        }

        public final Scalar getHeadsUpLineAngle() {
            return headsUpLineAngle;
        }

        public final Scalar getHeadsUpLineBlendMode() {
            return headsUpLineBlendMode;
        }

        public final Scalar getHeadsUpLineStyle() {
            return headsUpLineStyle;
        }

        public final Scalar getHeadsUpLineWidth() {
            return headsUpLineWidth;
        }

        public final Scalar getHeadsUpShadowStyle() {
            return headsUpShadowStyle;
        }

        public final AndroidColor getTopLayerDark() {
            return topLayerDark;
        }

        public final AndroidColor getTopLayerLight() {
            return topLayerLight;
        }

        public final Spring getTransitionAnimSpring() {
            return transitionAnimSpring;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes8.dex */
    public final class NormalCardMixedColorsA extends NormalCardMixedColors {
        public static final NormalCardMixedColorsA INSTANCE = new NormalCardMixedColorsA(NotificationBlurMixColorParams.DEFAULT_LIGHT_TOP_REGION_A, NotificationBlurMixColorParams.DEFAULT_LIGHT_BOTTOM_REGION_A, "A区", NotificationBlurMixColorParams.OLIVE_LINK_SERVER_NAME_KEYGUARD_BLUR_MIX, "锁屏通知混色");
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes8.dex */
    public final class NormalCardMixedColorsB extends NormalCardMixedColors {
        public static final NormalCardMixedColorsB INSTANCE = new NormalCardMixedColorsB(NotificationBlurMixColorParams.DEFAULT_LIGHT_TOP_REGION_B, NotificationBlurMixColorParams.DEFAULT_LIGHT_BOTTOM_REGION_B, "B区", NotificationBlurMixColorParams.OLIVE_LINK_SERVER_NAME_KEYGUARD_BLUR_MIX, "锁屏通知混色");
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes8.dex */
    public final class NormalCardMixedColorsBNoStroke extends NormalCardMixedColors {
        public static final NormalCardMixedColorsBNoStroke INSTANCE = new NormalCardMixedColorsBNoStroke(NotificationBlurMixColorParams.DEFAULT_LIGHT_TOP_REGION_B_NO_STROKE, NotificationBlurMixColorParams.DEFAULT_LIGHT_BOTTOM_REGION_B_NO_STROKE, "B区_关闭描边", NotificationBlurMixColorParams.OLIVE_LINK_SERVER_NAME_KEYGUARD_BLUR_MIX, "锁屏通知混色");
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes8.dex */
    public final class NormalCardMixedColorsDark extends NormalCardMixedColors {
        public static final NormalCardMixedColorsDark INSTANCE = new NormalCardMixedColorsDark(NotificationBlurMixColorParams.DEFAULT_DARK_TOP, NotificationBlurMixColorParams.DEFAULT_DARK_BOTTOM, "暗色", 24);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes8.dex */
    public final class NormalCardMixedColorsDarkNoStroke extends NormalCardMixedColors {
        public static final NormalCardMixedColorsDarkNoStroke INSTANCE = new NormalCardMixedColorsDarkNoStroke(NotificationBlurMixColorParams.DEFAULT_DARK_TOP_NO_STROKE, NotificationBlurMixColorParams.DEFAULT_DARK_BOTTOM_NO_STROKE, "暗色_关闭描边", 24);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes8.dex */
    public final class NormalCardMixedColorsLight extends NormalCardMixedColors {
        public static final NormalCardMixedColorsLight INSTANCE = new NormalCardMixedColorsLight(NotificationBlurMixColorParams.DEFAULT_LIGHT_TOP, NotificationBlurMixColorParams.DEFAULT_LIGHT_BOTTOM, null, 28);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes8.dex */
    public final class NormalCardMixedColorsLightNoStroke extends NormalCardMixedColors {
        public static final NormalCardMixedColorsLightNoStroke INSTANCE = new NormalCardMixedColorsLightNoStroke(NotificationBlurMixColorParams.DEFAULT_LIGHT_TOP_NO_STROKE, NotificationBlurMixColorParams.DEFAULT_LIGHT_BOTTOM_NO_STROKE, "亮色_关闭描边", 24);
    }

    static {
        Color colorValueOf = Color.valueOf(Color.parseColor("#33A6A6A6"));
        DEFAULT_DECORATORS_LIGHT_TOP = colorValueOf;
        Color colorValueOf2 = Color.valueOf(Color.parseColor("#99666666"));
        DEFAULT_DECORATORS_LIGHT_BOTTOM = colorValueOf2;
        DEFAULT_DECORATORS_NO_STROKE_TOP = Color.valueOf(Color.parseColor("#40A6A6A6"));
        DEFAULT_DECORATORS_NO_STROKE_BOTTOM = Color.valueOf(Color.parseColor("#A6666666"));
        DEFAULT_DECORATORS_DARK_TOP = colorValueOf;
        DEFAULT_DECORATORS_DARK_BOTTOM = colorValueOf2;
        DEFAULT_DECORATORS_LIGHT_TOP_A = Color.valueOf(Color.parseColor("#7F595959"));
        DEFAULT_DECORATORS_LIGHT_BOTTOM_A = Color.valueOf(Color.parseColor("#CC3E3E3E"));
        DEFAULT_DECORATORS_LIGHT_TOP_B = Color.valueOf(Color.parseColor("#7F404040"));
        DEFAULT_DECORATORS_LIGHT_BOTTOM_B = Color.valueOf(Color.parseColor("#CC595959"));
        DEFAULT_HEADS_UP_TOP = Color.valueOf(Color.parseColor("#73595959"));
        DEFAULT_HEADS_UP_BOTTOM = Color.valueOf(Color.parseColor("#E6333333"));
        DEFAULT_HEADS_UP_TOP_DARK = Color.valueOf(Color.parseColor("#80BFBFBF"));
        DEFAULT_HEADS_UP_BOTTOM_DARK = Color.valueOf(Color.parseColor("#CC333333"));
        DEFAULT_CUSTOM_CARD_TOP = Color.valueOf(Color.parseColor("#804F4F4F"));
        DEFAULT_CUSTOM_CARD_BOTTOM = Color.valueOf(Color.parseColor("#4D606060"));
        DEFAULT_CUSTOM_CARD_TOP_IMMERSIVE = Color.valueOf(Color.parseColor("#99333333"));
        DEFAULT_CUSTOM_CARD_BOTTOM_IMMERSIVE = Color.valueOf(Color.parseColor("#80999999"));
        DEFAULT_CAPSULE_LIGHT_TOP = Color.valueOf(Color.parseColor("#59595959"));
        DEFAULT_CAPSULE_LIGHT_BOTTOM = Color.valueOf(Color.parseColor("#404D4D4D"));
        DEFAULT_CAPSULE_LIGHT_TOP_NO_STROKE = Color.valueOf(Color.parseColor("#73808080"));
        DEFAULT_CAPSULE_LIGHT_BOTTOM_NO_STROKE = Color.valueOf(Color.parseColor("#404D4D4D"));
    }

    public static final boolean getNOTIFICATION_OPEN_OLIVE() {
        return NOTIFICATION_OPEN_OLIVE;
    }

    public static /* synthetic */ void getNOTIFICATION_OPEN_OLIVE$annotations() {
    }

    public static int resolveHeadsUpMotionMixBottomLayerByProgress(float f) {
        float fCoerceIn = RangesKt___RangesKt.coerceIn(f, 0.0f, 1.0f);
        HeadsUpCardBlurParams headsUpCardBlurParams = HeadsUpCardBlurParams.INSTANCE;
        return ColorUtils.blendARGB(headsUpCardBlurParams.getBottomLayerLight().get().toArgb(), headsUpCardBlurParams.getBottomLayerDark().get().toArgb(), fCoerceIn);
    }

    public static int resolveHeadsUpMotionMixModeByProgress(float f) {
        return RangesKt___RangesKt.coerceIn(f, 0.0f, 1.0f) >= 0.5f ? HeadsUpCardBlurParams.INSTANCE.getBlendModeDark().get().intValue() : HeadsUpCardBlurParams.INSTANCE.getBlendModeLight().get().intValue();
    }

    public static int resolveHeadsUpMotionMixTopLayerByProgress(float f) {
        float fCoerceIn = RangesKt___RangesKt.coerceIn(f, 0.0f, 1.0f);
        HeadsUpCardBlurParams headsUpCardBlurParams = HeadsUpCardBlurParams.INSTANCE;
        return ColorUtils.blendARGB(headsUpCardBlurParams.getTopLayerLight().get().toArgb(), headsUpCardBlurParams.getTopLayerDark().get().toArgb(), fCoerceIn);
    }

    public final Color getDEFAULT_CUSTOM_CARD_BOTTOM() {
        return DEFAULT_CUSTOM_CARD_BOTTOM;
    }

    public final Color getDEFAULT_CUSTOM_CARD_BOTTOM_IMMERSIVE() {
        return DEFAULT_CUSTOM_CARD_BOTTOM_IMMERSIVE;
    }

    public final Color getDEFAULT_CUSTOM_CARD_TOP() {
        return DEFAULT_CUSTOM_CARD_TOP;
    }

    public final Color getDEFAULT_CUSTOM_CARD_TOP_IMMERSIVE() {
        return DEFAULT_CUSTOM_CARD_TOP_IMMERSIVE;
    }

    public final void initOliveLink(Context context) {
        OliveLinkConnector.INSTANCE.start(context, OLIVE_LINK_SERVER_NAME);
    }

    public final void registerChangeListener(Object obj, Function0 function0) {
        Iterator it = CollectionsKt__CollectionsKt.listOf((Object[]) new NormalCardMixedColors[]{NormalCardMixedColorsLight.INSTANCE, NormalCardMixedColorsLightNoStroke.INSTANCE, NormalCardMixedColorsDark.INSTANCE, NormalCardMixedColorsDarkNoStroke.INSTANCE, NormalCardMixedColorsA.INSTANCE, NormalCardMixedColorsB.INSTANCE, NormalCardMixedColorsBNoStroke.INSTANCE, NotificationBlurMixColorParams$KeyguardStackingMixedColorsA$First.INSTANCE, NotificationBlurMixColorParams$KeyguardStackingMixedColorsA$Second.INSTANCE, NotificationBlurMixColorParams$KeyguardStackingMixedColorsB$First.INSTANCE, NotificationBlurMixColorParams$KeyguardStackingMixedColorsB$FirstNoStroke.INSTANCE, NotificationBlurMixColorParams$KeyguardStackingMixedColorsB$Second.INSTANCE, NotificationBlurMixColorParams$KeyguardStackingMixedColorsB$SecondNoStroke.INSTANCE, ExpandHeaderBtnMixedColorsA.INSTANCE, ExpandHeaderBtnMixedColorsB.INSTANCE, ExpandHeaderBtnMixedColorsLight.INSTANCE, ExpandHeaderBtnMixedColorsDark.INSTANCE, DecoratorsCardMixedColorsLight.INSTANCE, DecoratorsCardMixedColorsDark.INSTANCE, DecoratorsCardMixedColorsLightNoStroke.INSTANCE, DecoratorsCardMixedColorsDarkNoStroke.INSTANCE, DecoratorsCardMixedColorsA.INSTANCE, DecoratorsCardMixedColorsB.INSTANCE, CapsuleCardMixedColors.INSTANCE, CapsuleCardMixedColorsNoStroke.INSTANCE}).iterator();
        while (it.hasNext()) {
            ((NormalCardMixedColors) it.next()).registerChangeListener(obj, function0);
        }
    }

    public final int resolveHeadsUpBottomLayerColor(NotificationBlurMode notificationBlurMode) {
        return (notificationBlurMode == null || notificationBlurMode != NotificationBlurMode.HEADS_UP_MATERIAL_DARK) ? HeadsUpCardBlurParams.INSTANCE.getBottomLayerLight().get().toArgb() : HeadsUpCardBlurParams.INSTANCE.getBottomLayerDark().get().toArgb();
    }

    public final MixColor resolveHeadsUpMotionMixColor(float f) {
        return new MixColor(resolveHeadsUpMotionMixModeByProgress(f), resolveHeadsUpMotionMixTopLayerByProgress(f), resolveHeadsUpMotionMixBottomLayerByProgress(f));
    }

    public final int resolveHeadsUpMotionMixMode(NotificationBlurMode notificationBlurMode) {
        return (notificationBlurMode == null || notificationBlurMode != NotificationBlurMode.HEADS_UP_MATERIAL_DARK) ? HeadsUpCardBlurParams.INSTANCE.getBlendModeLight().get().intValue() : HeadsUpCardBlurParams.INSTANCE.getBlendModeDark().get().intValue();
    }

    public final int resolveHeadsUpTopLayerColor(NotificationBlurMode notificationBlurMode) {
        return (notificationBlurMode == null || notificationBlurMode != NotificationBlurMode.HEADS_UP_MATERIAL_DARK) ? HeadsUpCardBlurParams.INSTANCE.getTopLayerLight().get().toArgb() : HeadsUpCardBlurParams.INSTANCE.getTopLayerDark().get().toArgb();
    }

    public final Spring resolveHeadsUpTransitionSpring() {
        return HeadsUpCardBlurParams.INSTANCE.getTransitionAnimSpring();
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public class NormalCardMixedColors extends OLiveLinkGroup {
        private final Lazy bottomLayer$delegate;
        private final Color defaultBottomLayer;
        private final Color defaultTopLayer;
        private final String desName;
        private final Lazy topLayer$delegate;

        public NormalCardMixedColors(Color color, Color color2, String str, String str2, String str3) {
            super(str2, str3, NotificationBlurMixColorParams.getNOTIFICATION_OPEN_OLIVE());
            this.defaultTopLayer = color;
            this.defaultBottomLayer = color2;
            this.desName = str;
            NotificationBlurMixColorParams$NormalCardMixedColors$$ExternalSyntheticLambda0 notificationBlurMixColorParams$NormalCardMixedColors$$ExternalSyntheticLambda0 = new NotificationBlurMixColorParams$NormalCardMixedColors$$ExternalSyntheticLambda0(0);
            notificationBlurMixColorParams$NormalCardMixedColors$$ExternalSyntheticLambda0.f$0 = this;
            notificationBlurMixColorParams$NormalCardMixedColors$$ExternalSyntheticLambda0.f$1 = str3;
            VarHandle.storeStoreFence();
            this.topLayer$delegate = LazyKt__LazyJVMKt.lazy(notificationBlurMixColorParams$NormalCardMixedColors$$ExternalSyntheticLambda0);
            NotificationBlurMixColorParams$NormalCardMixedColors$$ExternalSyntheticLambda0 notificationBlurMixColorParams$NormalCardMixedColors$$ExternalSyntheticLambda02 = new NotificationBlurMixColorParams$NormalCardMixedColors$$ExternalSyntheticLambda0(1);
            notificationBlurMixColorParams$NormalCardMixedColors$$ExternalSyntheticLambda02.f$0 = this;
            notificationBlurMixColorParams$NormalCardMixedColors$$ExternalSyntheticLambda02.f$1 = str3;
            VarHandle.storeStoreFence();
            this.bottomLayer$delegate = LazyKt__LazyJVMKt.lazy(notificationBlurMixColorParams$NormalCardMixedColors$$ExternalSyntheticLambda02);
        }

        private final AndroidColor getBottomLayer() {
            return (AndroidColor) this.bottomLayer$delegate.getValue();
        }

        private final AndroidColor getTopLayer() {
            return (AndroidColor) this.topLayer$delegate.getValue();
        }

        public final int getBottomLayerColor() {
            return (this.isDebug ? getBottomLayer().get() : this.defaultBottomLayer).toArgb();
        }

        public final int getTopLayerColor() {
            return (this.isDebug ? getTopLayer().get() : this.defaultTopLayer).toArgb();
        }

        public final void registerChangeListener(Object obj, Function0 function0) {
            if (this.isDebug) {
                getTopLayer().registerChangeListener(obj, function0);
                getBottomLayer().registerChangeListener(obj, function0);
            }
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public /* synthetic */ NormalCardMixedColors(Color color, Color color2, String str, int i) {
            String str2;
            String str3 = (i & 4) != 0 ? "亮色" : str;
            if ((i & 16) != 0) {
                str2 = "普通通知混色";
            } else {
                str2 = "删除按钮混色";
            }
            this(color, color2, str3, NotificationBlurMixColorParams.OLIVE_LINK_SERVER_NAME, str2);
        }
    }
}

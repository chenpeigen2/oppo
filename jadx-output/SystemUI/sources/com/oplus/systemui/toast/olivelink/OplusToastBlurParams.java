package com.oplus.systemui.toast.olivelink;

import android.content.Context;
import android.graphics.Color;
import com.oplusos.systemui.common.olivelink.AndroidColor;
import com.oplusos.systemui.common.olivelink.OliveLinkConnector;
import com.oplusos.systemui.common.olivelink.Scalar;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusToastBlurParams {
    private static final Lazy BLUR_TOAST_LINE_LIGHT_ALPHA$delegate;
    private static final Lazy BLUR_TOAST_LINE_LIGHT_ANGLE$delegate;
    private static final Lazy BLUR_TOAST_LINE_LIGHT_WIDTH$delegate;
    private static final Lazy BLUR_TOAST_LINE_NIGHT_ALPHA$delegate;
    private static final Lazy BLUR_TOAST_LINE_NIGHT_ANGLE$delegate;
    private static final Lazy BLUR_TOAST_LINE_NIGHT_WIDTH$delegate;
    private static final Lazy BLUR_TOAST_MIX_COLOR_LUMINOSITY_LIGHT_COLOR$delegate;
    private static final Lazy BLUR_TOAST_MIX_COLOR_LUMINOSITY_NIGHT_COLOR$delegate;
    private static final Lazy BLUR_TOAST_MIX_COLOR_MODE$delegate;
    private static final Lazy BLUR_TOAST_MIX_COLOR_OVERLAY_LIGHT_COLOR$delegate;
    private static final Lazy BLUR_TOAST_MIX_COLOR_OVERLAY_NIGHT_COLOR$delegate;
    private static final Lazy BLUR_TOAST_RADIUS$delegate;
    private static final Lazy BLUR_TOAST_RADIUS_WEIGHT$delegate;
    private static final Lazy BLUR_TOAST_SHADOW_IN_LIGHT_ALPHA$delegate;
    private static final Lazy BLUR_TOAST_SHADOW_IN_NIGHT_ALPHA$delegate;
    private static final Lazy BLUR_TOAST_SHADOW_OUT_LIGHT_ALPHA$delegate;
    private static final Lazy BLUR_TOAST_SHADOW_OUT_NIGHT_ALPHA$delegate;
    private static final String GROUP_NAME = "Toast质感模糊";
    public static final OplusToastBlurParams INSTANCE = new OplusToastBlurParams();
    private static final String OLIVE_LINK_SERVER_NAME = "BlurToast";
    private static final String TAG = "OplusToastBlurParams";

    static {
        final int i = 0;
        BLUR_TOAST_RADIUS$delegate = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: com.oplus.systemui.toast.olivelink.OplusToastBlurParams$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                switch (i) {
                    case 0:
                        return OliveLinkConnector.safeScalar$default(OliveLinkConnector.INSTANCE, "BlurToast", "模糊半径", "Toast质感模糊", 150, 16);
                    case 1:
                        return OliveLinkConnector.INSTANCE.color("BlurToast", "混色模式luminosity暗色色值", "Toast质感模糊", Color.valueOf(Color.parseColor("#99262626")), "");
                    case 2:
                        return OliveLinkConnector.INSTANCE.color("BlurToast", "混色模式overlay亮色色值", "Toast质感模糊", Color.valueOf(Color.parseColor("#BFEEEEEE")), "");
                    case 3:
                        return OliveLinkConnector.INSTANCE.color("BlurToast", "混色模式luminosity亮色色值", "Toast质感模糊", Color.valueOf(Color.parseColor("#63CDCDCD")), "");
                    case 4:
                        return OliveLinkConnector.safeScalar$default(OliveLinkConnector.INSTANCE, "BlurToast", "暗色模式描边透明度", "Toast质感模糊", Float.valueOf(0.3f), 16);
                    case 5:
                        return OliveLinkConnector.safeScalar$default(OliveLinkConnector.INSTANCE, "BlurToast", "暗色模式描边宽度值", "Toast质感模糊", Float.valueOf(2.0f), 16);
                    case 6:
                        return OliveLinkConnector.safeScalar$default(OliveLinkConnector.INSTANCE, "BlurToast", "暗色模式内描边角度", "Toast质感模糊", Float.valueOf(0.0f), 16);
                    case 7:
                        return OliveLinkConnector.safeScalar$default(OliveLinkConnector.INSTANCE, "BlurToast", "暗色模式有偏移透明度", "Toast质感模糊", Float.valueOf(0.1f), 16);
                    case 8:
                        return OliveLinkConnector.safeScalar$default(OliveLinkConnector.INSTANCE, "BlurToast", "暗色模式无偏移透明度", "Toast质感模糊", Float.valueOf(0.0f), 16);
                    case 9:
                        return OliveLinkConnector.safeScalar$default(OliveLinkConnector.INSTANCE, "BlurToast", "亮色模式描边透明度", "Toast质感模糊", Float.valueOf(0.8f), 16);
                    case 10:
                        return OliveLinkConnector.safeScalar$default(OliveLinkConnector.INSTANCE, "BlurToast", "亮色模式描边宽度值", "Toast质感模糊", Float.valueOf(4.0f), 16);
                    case 11:
                        return OliveLinkConnector.safeScalar$default(OliveLinkConnector.INSTANCE, "BlurToast", "亮色模式内描边角度", "Toast质感模糊", Float.valueOf(0.0f), 16);
                    case 12:
                        return OliveLinkConnector.safeScalar$default(OliveLinkConnector.INSTANCE, "BlurToast", "亮色模式有偏移透明度", "Toast质感模糊", Float.valueOf(0.5f), 16);
                    case 13:
                        return OliveLinkConnector.safeScalar$default(OliveLinkConnector.INSTANCE, "BlurToast", "亮色模式无偏移透明度", "Toast质感模糊", Float.valueOf(0.0f), 16);
                    case 14:
                        return OliveLinkConnector.safeScalar$default(OliveLinkConnector.INSTANCE, "BlurToast", "平滑圆角weight", "Toast质感模糊", Float.valueOf(3.0f), 16);
                    case 15:
                        return OliveLinkConnector.safeScalar$default(OliveLinkConnector.INSTANCE, "BlurToast", "混色模式", "Toast质感模糊", 4, 16);
                    default:
                        return OliveLinkConnector.INSTANCE.color("BlurToast", "混色模式overlay暗色色值", "Toast质感模糊", Color.valueOf(Color.parseColor("#99262626")), "");
                }
            }
        });
        final int i2 = 15;
        BLUR_TOAST_MIX_COLOR_MODE$delegate = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: com.oplus.systemui.toast.olivelink.OplusToastBlurParams$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                switch (i2) {
                    case 0:
                        return OliveLinkConnector.safeScalar$default(OliveLinkConnector.INSTANCE, "BlurToast", "模糊半径", "Toast质感模糊", 150, 16);
                    case 1:
                        return OliveLinkConnector.INSTANCE.color("BlurToast", "混色模式luminosity暗色色值", "Toast质感模糊", Color.valueOf(Color.parseColor("#99262626")), "");
                    case 2:
                        return OliveLinkConnector.INSTANCE.color("BlurToast", "混色模式overlay亮色色值", "Toast质感模糊", Color.valueOf(Color.parseColor("#BFEEEEEE")), "");
                    case 3:
                        return OliveLinkConnector.INSTANCE.color("BlurToast", "混色模式luminosity亮色色值", "Toast质感模糊", Color.valueOf(Color.parseColor("#63CDCDCD")), "");
                    case 4:
                        return OliveLinkConnector.safeScalar$default(OliveLinkConnector.INSTANCE, "BlurToast", "暗色模式描边透明度", "Toast质感模糊", Float.valueOf(0.3f), 16);
                    case 5:
                        return OliveLinkConnector.safeScalar$default(OliveLinkConnector.INSTANCE, "BlurToast", "暗色模式描边宽度值", "Toast质感模糊", Float.valueOf(2.0f), 16);
                    case 6:
                        return OliveLinkConnector.safeScalar$default(OliveLinkConnector.INSTANCE, "BlurToast", "暗色模式内描边角度", "Toast质感模糊", Float.valueOf(0.0f), 16);
                    case 7:
                        return OliveLinkConnector.safeScalar$default(OliveLinkConnector.INSTANCE, "BlurToast", "暗色模式有偏移透明度", "Toast质感模糊", Float.valueOf(0.1f), 16);
                    case 8:
                        return OliveLinkConnector.safeScalar$default(OliveLinkConnector.INSTANCE, "BlurToast", "暗色模式无偏移透明度", "Toast质感模糊", Float.valueOf(0.0f), 16);
                    case 9:
                        return OliveLinkConnector.safeScalar$default(OliveLinkConnector.INSTANCE, "BlurToast", "亮色模式描边透明度", "Toast质感模糊", Float.valueOf(0.8f), 16);
                    case 10:
                        return OliveLinkConnector.safeScalar$default(OliveLinkConnector.INSTANCE, "BlurToast", "亮色模式描边宽度值", "Toast质感模糊", Float.valueOf(4.0f), 16);
                    case 11:
                        return OliveLinkConnector.safeScalar$default(OliveLinkConnector.INSTANCE, "BlurToast", "亮色模式内描边角度", "Toast质感模糊", Float.valueOf(0.0f), 16);
                    case 12:
                        return OliveLinkConnector.safeScalar$default(OliveLinkConnector.INSTANCE, "BlurToast", "亮色模式有偏移透明度", "Toast质感模糊", Float.valueOf(0.5f), 16);
                    case 13:
                        return OliveLinkConnector.safeScalar$default(OliveLinkConnector.INSTANCE, "BlurToast", "亮色模式无偏移透明度", "Toast质感模糊", Float.valueOf(0.0f), 16);
                    case 14:
                        return OliveLinkConnector.safeScalar$default(OliveLinkConnector.INSTANCE, "BlurToast", "平滑圆角weight", "Toast质感模糊", Float.valueOf(3.0f), 16);
                    case 15:
                        return OliveLinkConnector.safeScalar$default(OliveLinkConnector.INSTANCE, "BlurToast", "混色模式", "Toast质感模糊", 4, 16);
                    default:
                        return OliveLinkConnector.INSTANCE.color("BlurToast", "混色模式overlay暗色色值", "Toast质感模糊", Color.valueOf(Color.parseColor("#99262626")), "");
                }
            }
        });
        final int i3 = 16;
        BLUR_TOAST_MIX_COLOR_OVERLAY_NIGHT_COLOR$delegate = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: com.oplus.systemui.toast.olivelink.OplusToastBlurParams$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                switch (i3) {
                    case 0:
                        return OliveLinkConnector.safeScalar$default(OliveLinkConnector.INSTANCE, "BlurToast", "模糊半径", "Toast质感模糊", 150, 16);
                    case 1:
                        return OliveLinkConnector.INSTANCE.color("BlurToast", "混色模式luminosity暗色色值", "Toast质感模糊", Color.valueOf(Color.parseColor("#99262626")), "");
                    case 2:
                        return OliveLinkConnector.INSTANCE.color("BlurToast", "混色模式overlay亮色色值", "Toast质感模糊", Color.valueOf(Color.parseColor("#BFEEEEEE")), "");
                    case 3:
                        return OliveLinkConnector.INSTANCE.color("BlurToast", "混色模式luminosity亮色色值", "Toast质感模糊", Color.valueOf(Color.parseColor("#63CDCDCD")), "");
                    case 4:
                        return OliveLinkConnector.safeScalar$default(OliveLinkConnector.INSTANCE, "BlurToast", "暗色模式描边透明度", "Toast质感模糊", Float.valueOf(0.3f), 16);
                    case 5:
                        return OliveLinkConnector.safeScalar$default(OliveLinkConnector.INSTANCE, "BlurToast", "暗色模式描边宽度值", "Toast质感模糊", Float.valueOf(2.0f), 16);
                    case 6:
                        return OliveLinkConnector.safeScalar$default(OliveLinkConnector.INSTANCE, "BlurToast", "暗色模式内描边角度", "Toast质感模糊", Float.valueOf(0.0f), 16);
                    case 7:
                        return OliveLinkConnector.safeScalar$default(OliveLinkConnector.INSTANCE, "BlurToast", "暗色模式有偏移透明度", "Toast质感模糊", Float.valueOf(0.1f), 16);
                    case 8:
                        return OliveLinkConnector.safeScalar$default(OliveLinkConnector.INSTANCE, "BlurToast", "暗色模式无偏移透明度", "Toast质感模糊", Float.valueOf(0.0f), 16);
                    case 9:
                        return OliveLinkConnector.safeScalar$default(OliveLinkConnector.INSTANCE, "BlurToast", "亮色模式描边透明度", "Toast质感模糊", Float.valueOf(0.8f), 16);
                    case 10:
                        return OliveLinkConnector.safeScalar$default(OliveLinkConnector.INSTANCE, "BlurToast", "亮色模式描边宽度值", "Toast质感模糊", Float.valueOf(4.0f), 16);
                    case 11:
                        return OliveLinkConnector.safeScalar$default(OliveLinkConnector.INSTANCE, "BlurToast", "亮色模式内描边角度", "Toast质感模糊", Float.valueOf(0.0f), 16);
                    case 12:
                        return OliveLinkConnector.safeScalar$default(OliveLinkConnector.INSTANCE, "BlurToast", "亮色模式有偏移透明度", "Toast质感模糊", Float.valueOf(0.5f), 16);
                    case 13:
                        return OliveLinkConnector.safeScalar$default(OliveLinkConnector.INSTANCE, "BlurToast", "亮色模式无偏移透明度", "Toast质感模糊", Float.valueOf(0.0f), 16);
                    case 14:
                        return OliveLinkConnector.safeScalar$default(OliveLinkConnector.INSTANCE, "BlurToast", "平滑圆角weight", "Toast质感模糊", Float.valueOf(3.0f), 16);
                    case 15:
                        return OliveLinkConnector.safeScalar$default(OliveLinkConnector.INSTANCE, "BlurToast", "混色模式", "Toast质感模糊", 4, 16);
                    default:
                        return OliveLinkConnector.INSTANCE.color("BlurToast", "混色模式overlay暗色色值", "Toast质感模糊", Color.valueOf(Color.parseColor("#99262626")), "");
                }
            }
        });
        final int i4 = 1;
        BLUR_TOAST_MIX_COLOR_LUMINOSITY_NIGHT_COLOR$delegate = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: com.oplus.systemui.toast.olivelink.OplusToastBlurParams$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                switch (i4) {
                    case 0:
                        return OliveLinkConnector.safeScalar$default(OliveLinkConnector.INSTANCE, "BlurToast", "模糊半径", "Toast质感模糊", 150, 16);
                    case 1:
                        return OliveLinkConnector.INSTANCE.color("BlurToast", "混色模式luminosity暗色色值", "Toast质感模糊", Color.valueOf(Color.parseColor("#99262626")), "");
                    case 2:
                        return OliveLinkConnector.INSTANCE.color("BlurToast", "混色模式overlay亮色色值", "Toast质感模糊", Color.valueOf(Color.parseColor("#BFEEEEEE")), "");
                    case 3:
                        return OliveLinkConnector.INSTANCE.color("BlurToast", "混色模式luminosity亮色色值", "Toast质感模糊", Color.valueOf(Color.parseColor("#63CDCDCD")), "");
                    case 4:
                        return OliveLinkConnector.safeScalar$default(OliveLinkConnector.INSTANCE, "BlurToast", "暗色模式描边透明度", "Toast质感模糊", Float.valueOf(0.3f), 16);
                    case 5:
                        return OliveLinkConnector.safeScalar$default(OliveLinkConnector.INSTANCE, "BlurToast", "暗色模式描边宽度值", "Toast质感模糊", Float.valueOf(2.0f), 16);
                    case 6:
                        return OliveLinkConnector.safeScalar$default(OliveLinkConnector.INSTANCE, "BlurToast", "暗色模式内描边角度", "Toast质感模糊", Float.valueOf(0.0f), 16);
                    case 7:
                        return OliveLinkConnector.safeScalar$default(OliveLinkConnector.INSTANCE, "BlurToast", "暗色模式有偏移透明度", "Toast质感模糊", Float.valueOf(0.1f), 16);
                    case 8:
                        return OliveLinkConnector.safeScalar$default(OliveLinkConnector.INSTANCE, "BlurToast", "暗色模式无偏移透明度", "Toast质感模糊", Float.valueOf(0.0f), 16);
                    case 9:
                        return OliveLinkConnector.safeScalar$default(OliveLinkConnector.INSTANCE, "BlurToast", "亮色模式描边透明度", "Toast质感模糊", Float.valueOf(0.8f), 16);
                    case 10:
                        return OliveLinkConnector.safeScalar$default(OliveLinkConnector.INSTANCE, "BlurToast", "亮色模式描边宽度值", "Toast质感模糊", Float.valueOf(4.0f), 16);
                    case 11:
                        return OliveLinkConnector.safeScalar$default(OliveLinkConnector.INSTANCE, "BlurToast", "亮色模式内描边角度", "Toast质感模糊", Float.valueOf(0.0f), 16);
                    case 12:
                        return OliveLinkConnector.safeScalar$default(OliveLinkConnector.INSTANCE, "BlurToast", "亮色模式有偏移透明度", "Toast质感模糊", Float.valueOf(0.5f), 16);
                    case 13:
                        return OliveLinkConnector.safeScalar$default(OliveLinkConnector.INSTANCE, "BlurToast", "亮色模式无偏移透明度", "Toast质感模糊", Float.valueOf(0.0f), 16);
                    case 14:
                        return OliveLinkConnector.safeScalar$default(OliveLinkConnector.INSTANCE, "BlurToast", "平滑圆角weight", "Toast质感模糊", Float.valueOf(3.0f), 16);
                    case 15:
                        return OliveLinkConnector.safeScalar$default(OliveLinkConnector.INSTANCE, "BlurToast", "混色模式", "Toast质感模糊", 4, 16);
                    default:
                        return OliveLinkConnector.INSTANCE.color("BlurToast", "混色模式overlay暗色色值", "Toast质感模糊", Color.valueOf(Color.parseColor("#99262626")), "");
                }
            }
        });
        final int i5 = 2;
        BLUR_TOAST_MIX_COLOR_OVERLAY_LIGHT_COLOR$delegate = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: com.oplus.systemui.toast.olivelink.OplusToastBlurParams$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                switch (i5) {
                    case 0:
                        return OliveLinkConnector.safeScalar$default(OliveLinkConnector.INSTANCE, "BlurToast", "模糊半径", "Toast质感模糊", 150, 16);
                    case 1:
                        return OliveLinkConnector.INSTANCE.color("BlurToast", "混色模式luminosity暗色色值", "Toast质感模糊", Color.valueOf(Color.parseColor("#99262626")), "");
                    case 2:
                        return OliveLinkConnector.INSTANCE.color("BlurToast", "混色模式overlay亮色色值", "Toast质感模糊", Color.valueOf(Color.parseColor("#BFEEEEEE")), "");
                    case 3:
                        return OliveLinkConnector.INSTANCE.color("BlurToast", "混色模式luminosity亮色色值", "Toast质感模糊", Color.valueOf(Color.parseColor("#63CDCDCD")), "");
                    case 4:
                        return OliveLinkConnector.safeScalar$default(OliveLinkConnector.INSTANCE, "BlurToast", "暗色模式描边透明度", "Toast质感模糊", Float.valueOf(0.3f), 16);
                    case 5:
                        return OliveLinkConnector.safeScalar$default(OliveLinkConnector.INSTANCE, "BlurToast", "暗色模式描边宽度值", "Toast质感模糊", Float.valueOf(2.0f), 16);
                    case 6:
                        return OliveLinkConnector.safeScalar$default(OliveLinkConnector.INSTANCE, "BlurToast", "暗色模式内描边角度", "Toast质感模糊", Float.valueOf(0.0f), 16);
                    case 7:
                        return OliveLinkConnector.safeScalar$default(OliveLinkConnector.INSTANCE, "BlurToast", "暗色模式有偏移透明度", "Toast质感模糊", Float.valueOf(0.1f), 16);
                    case 8:
                        return OliveLinkConnector.safeScalar$default(OliveLinkConnector.INSTANCE, "BlurToast", "暗色模式无偏移透明度", "Toast质感模糊", Float.valueOf(0.0f), 16);
                    case 9:
                        return OliveLinkConnector.safeScalar$default(OliveLinkConnector.INSTANCE, "BlurToast", "亮色模式描边透明度", "Toast质感模糊", Float.valueOf(0.8f), 16);
                    case 10:
                        return OliveLinkConnector.safeScalar$default(OliveLinkConnector.INSTANCE, "BlurToast", "亮色模式描边宽度值", "Toast质感模糊", Float.valueOf(4.0f), 16);
                    case 11:
                        return OliveLinkConnector.safeScalar$default(OliveLinkConnector.INSTANCE, "BlurToast", "亮色模式内描边角度", "Toast质感模糊", Float.valueOf(0.0f), 16);
                    case 12:
                        return OliveLinkConnector.safeScalar$default(OliveLinkConnector.INSTANCE, "BlurToast", "亮色模式有偏移透明度", "Toast质感模糊", Float.valueOf(0.5f), 16);
                    case 13:
                        return OliveLinkConnector.safeScalar$default(OliveLinkConnector.INSTANCE, "BlurToast", "亮色模式无偏移透明度", "Toast质感模糊", Float.valueOf(0.0f), 16);
                    case 14:
                        return OliveLinkConnector.safeScalar$default(OliveLinkConnector.INSTANCE, "BlurToast", "平滑圆角weight", "Toast质感模糊", Float.valueOf(3.0f), 16);
                    case 15:
                        return OliveLinkConnector.safeScalar$default(OliveLinkConnector.INSTANCE, "BlurToast", "混色模式", "Toast质感模糊", 4, 16);
                    default:
                        return OliveLinkConnector.INSTANCE.color("BlurToast", "混色模式overlay暗色色值", "Toast质感模糊", Color.valueOf(Color.parseColor("#99262626")), "");
                }
            }
        });
        final int i6 = 3;
        BLUR_TOAST_MIX_COLOR_LUMINOSITY_LIGHT_COLOR$delegate = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: com.oplus.systemui.toast.olivelink.OplusToastBlurParams$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                switch (i6) {
                    case 0:
                        return OliveLinkConnector.safeScalar$default(OliveLinkConnector.INSTANCE, "BlurToast", "模糊半径", "Toast质感模糊", 150, 16);
                    case 1:
                        return OliveLinkConnector.INSTANCE.color("BlurToast", "混色模式luminosity暗色色值", "Toast质感模糊", Color.valueOf(Color.parseColor("#99262626")), "");
                    case 2:
                        return OliveLinkConnector.INSTANCE.color("BlurToast", "混色模式overlay亮色色值", "Toast质感模糊", Color.valueOf(Color.parseColor("#BFEEEEEE")), "");
                    case 3:
                        return OliveLinkConnector.INSTANCE.color("BlurToast", "混色模式luminosity亮色色值", "Toast质感模糊", Color.valueOf(Color.parseColor("#63CDCDCD")), "");
                    case 4:
                        return OliveLinkConnector.safeScalar$default(OliveLinkConnector.INSTANCE, "BlurToast", "暗色模式描边透明度", "Toast质感模糊", Float.valueOf(0.3f), 16);
                    case 5:
                        return OliveLinkConnector.safeScalar$default(OliveLinkConnector.INSTANCE, "BlurToast", "暗色模式描边宽度值", "Toast质感模糊", Float.valueOf(2.0f), 16);
                    case 6:
                        return OliveLinkConnector.safeScalar$default(OliveLinkConnector.INSTANCE, "BlurToast", "暗色模式内描边角度", "Toast质感模糊", Float.valueOf(0.0f), 16);
                    case 7:
                        return OliveLinkConnector.safeScalar$default(OliveLinkConnector.INSTANCE, "BlurToast", "暗色模式有偏移透明度", "Toast质感模糊", Float.valueOf(0.1f), 16);
                    case 8:
                        return OliveLinkConnector.safeScalar$default(OliveLinkConnector.INSTANCE, "BlurToast", "暗色模式无偏移透明度", "Toast质感模糊", Float.valueOf(0.0f), 16);
                    case 9:
                        return OliveLinkConnector.safeScalar$default(OliveLinkConnector.INSTANCE, "BlurToast", "亮色模式描边透明度", "Toast质感模糊", Float.valueOf(0.8f), 16);
                    case 10:
                        return OliveLinkConnector.safeScalar$default(OliveLinkConnector.INSTANCE, "BlurToast", "亮色模式描边宽度值", "Toast质感模糊", Float.valueOf(4.0f), 16);
                    case 11:
                        return OliveLinkConnector.safeScalar$default(OliveLinkConnector.INSTANCE, "BlurToast", "亮色模式内描边角度", "Toast质感模糊", Float.valueOf(0.0f), 16);
                    case 12:
                        return OliveLinkConnector.safeScalar$default(OliveLinkConnector.INSTANCE, "BlurToast", "亮色模式有偏移透明度", "Toast质感模糊", Float.valueOf(0.5f), 16);
                    case 13:
                        return OliveLinkConnector.safeScalar$default(OliveLinkConnector.INSTANCE, "BlurToast", "亮色模式无偏移透明度", "Toast质感模糊", Float.valueOf(0.0f), 16);
                    case 14:
                        return OliveLinkConnector.safeScalar$default(OliveLinkConnector.INSTANCE, "BlurToast", "平滑圆角weight", "Toast质感模糊", Float.valueOf(3.0f), 16);
                    case 15:
                        return OliveLinkConnector.safeScalar$default(OliveLinkConnector.INSTANCE, "BlurToast", "混色模式", "Toast质感模糊", 4, 16);
                    default:
                        return OliveLinkConnector.INSTANCE.color("BlurToast", "混色模式overlay暗色色值", "Toast质感模糊", Color.valueOf(Color.parseColor("#99262626")), "");
                }
            }
        });
        final int i7 = 4;
        BLUR_TOAST_LINE_NIGHT_ALPHA$delegate = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: com.oplus.systemui.toast.olivelink.OplusToastBlurParams$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                switch (i7) {
                    case 0:
                        return OliveLinkConnector.safeScalar$default(OliveLinkConnector.INSTANCE, "BlurToast", "模糊半径", "Toast质感模糊", 150, 16);
                    case 1:
                        return OliveLinkConnector.INSTANCE.color("BlurToast", "混色模式luminosity暗色色值", "Toast质感模糊", Color.valueOf(Color.parseColor("#99262626")), "");
                    case 2:
                        return OliveLinkConnector.INSTANCE.color("BlurToast", "混色模式overlay亮色色值", "Toast质感模糊", Color.valueOf(Color.parseColor("#BFEEEEEE")), "");
                    case 3:
                        return OliveLinkConnector.INSTANCE.color("BlurToast", "混色模式luminosity亮色色值", "Toast质感模糊", Color.valueOf(Color.parseColor("#63CDCDCD")), "");
                    case 4:
                        return OliveLinkConnector.safeScalar$default(OliveLinkConnector.INSTANCE, "BlurToast", "暗色模式描边透明度", "Toast质感模糊", Float.valueOf(0.3f), 16);
                    case 5:
                        return OliveLinkConnector.safeScalar$default(OliveLinkConnector.INSTANCE, "BlurToast", "暗色模式描边宽度值", "Toast质感模糊", Float.valueOf(2.0f), 16);
                    case 6:
                        return OliveLinkConnector.safeScalar$default(OliveLinkConnector.INSTANCE, "BlurToast", "暗色模式内描边角度", "Toast质感模糊", Float.valueOf(0.0f), 16);
                    case 7:
                        return OliveLinkConnector.safeScalar$default(OliveLinkConnector.INSTANCE, "BlurToast", "暗色模式有偏移透明度", "Toast质感模糊", Float.valueOf(0.1f), 16);
                    case 8:
                        return OliveLinkConnector.safeScalar$default(OliveLinkConnector.INSTANCE, "BlurToast", "暗色模式无偏移透明度", "Toast质感模糊", Float.valueOf(0.0f), 16);
                    case 9:
                        return OliveLinkConnector.safeScalar$default(OliveLinkConnector.INSTANCE, "BlurToast", "亮色模式描边透明度", "Toast质感模糊", Float.valueOf(0.8f), 16);
                    case 10:
                        return OliveLinkConnector.safeScalar$default(OliveLinkConnector.INSTANCE, "BlurToast", "亮色模式描边宽度值", "Toast质感模糊", Float.valueOf(4.0f), 16);
                    case 11:
                        return OliveLinkConnector.safeScalar$default(OliveLinkConnector.INSTANCE, "BlurToast", "亮色模式内描边角度", "Toast质感模糊", Float.valueOf(0.0f), 16);
                    case 12:
                        return OliveLinkConnector.safeScalar$default(OliveLinkConnector.INSTANCE, "BlurToast", "亮色模式有偏移透明度", "Toast质感模糊", Float.valueOf(0.5f), 16);
                    case 13:
                        return OliveLinkConnector.safeScalar$default(OliveLinkConnector.INSTANCE, "BlurToast", "亮色模式无偏移透明度", "Toast质感模糊", Float.valueOf(0.0f), 16);
                    case 14:
                        return OliveLinkConnector.safeScalar$default(OliveLinkConnector.INSTANCE, "BlurToast", "平滑圆角weight", "Toast质感模糊", Float.valueOf(3.0f), 16);
                    case 15:
                        return OliveLinkConnector.safeScalar$default(OliveLinkConnector.INSTANCE, "BlurToast", "混色模式", "Toast质感模糊", 4, 16);
                    default:
                        return OliveLinkConnector.INSTANCE.color("BlurToast", "混色模式overlay暗色色值", "Toast质感模糊", Color.valueOf(Color.parseColor("#99262626")), "");
                }
            }
        });
        final int i8 = 5;
        BLUR_TOAST_LINE_NIGHT_WIDTH$delegate = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: com.oplus.systemui.toast.olivelink.OplusToastBlurParams$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                switch (i8) {
                    case 0:
                        return OliveLinkConnector.safeScalar$default(OliveLinkConnector.INSTANCE, "BlurToast", "模糊半径", "Toast质感模糊", 150, 16);
                    case 1:
                        return OliveLinkConnector.INSTANCE.color("BlurToast", "混色模式luminosity暗色色值", "Toast质感模糊", Color.valueOf(Color.parseColor("#99262626")), "");
                    case 2:
                        return OliveLinkConnector.INSTANCE.color("BlurToast", "混色模式overlay亮色色值", "Toast质感模糊", Color.valueOf(Color.parseColor("#BFEEEEEE")), "");
                    case 3:
                        return OliveLinkConnector.INSTANCE.color("BlurToast", "混色模式luminosity亮色色值", "Toast质感模糊", Color.valueOf(Color.parseColor("#63CDCDCD")), "");
                    case 4:
                        return OliveLinkConnector.safeScalar$default(OliveLinkConnector.INSTANCE, "BlurToast", "暗色模式描边透明度", "Toast质感模糊", Float.valueOf(0.3f), 16);
                    case 5:
                        return OliveLinkConnector.safeScalar$default(OliveLinkConnector.INSTANCE, "BlurToast", "暗色模式描边宽度值", "Toast质感模糊", Float.valueOf(2.0f), 16);
                    case 6:
                        return OliveLinkConnector.safeScalar$default(OliveLinkConnector.INSTANCE, "BlurToast", "暗色模式内描边角度", "Toast质感模糊", Float.valueOf(0.0f), 16);
                    case 7:
                        return OliveLinkConnector.safeScalar$default(OliveLinkConnector.INSTANCE, "BlurToast", "暗色模式有偏移透明度", "Toast质感模糊", Float.valueOf(0.1f), 16);
                    case 8:
                        return OliveLinkConnector.safeScalar$default(OliveLinkConnector.INSTANCE, "BlurToast", "暗色模式无偏移透明度", "Toast质感模糊", Float.valueOf(0.0f), 16);
                    case 9:
                        return OliveLinkConnector.safeScalar$default(OliveLinkConnector.INSTANCE, "BlurToast", "亮色模式描边透明度", "Toast质感模糊", Float.valueOf(0.8f), 16);
                    case 10:
                        return OliveLinkConnector.safeScalar$default(OliveLinkConnector.INSTANCE, "BlurToast", "亮色模式描边宽度值", "Toast质感模糊", Float.valueOf(4.0f), 16);
                    case 11:
                        return OliveLinkConnector.safeScalar$default(OliveLinkConnector.INSTANCE, "BlurToast", "亮色模式内描边角度", "Toast质感模糊", Float.valueOf(0.0f), 16);
                    case 12:
                        return OliveLinkConnector.safeScalar$default(OliveLinkConnector.INSTANCE, "BlurToast", "亮色模式有偏移透明度", "Toast质感模糊", Float.valueOf(0.5f), 16);
                    case 13:
                        return OliveLinkConnector.safeScalar$default(OliveLinkConnector.INSTANCE, "BlurToast", "亮色模式无偏移透明度", "Toast质感模糊", Float.valueOf(0.0f), 16);
                    case 14:
                        return OliveLinkConnector.safeScalar$default(OliveLinkConnector.INSTANCE, "BlurToast", "平滑圆角weight", "Toast质感模糊", Float.valueOf(3.0f), 16);
                    case 15:
                        return OliveLinkConnector.safeScalar$default(OliveLinkConnector.INSTANCE, "BlurToast", "混色模式", "Toast质感模糊", 4, 16);
                    default:
                        return OliveLinkConnector.INSTANCE.color("BlurToast", "混色模式overlay暗色色值", "Toast质感模糊", Color.valueOf(Color.parseColor("#99262626")), "");
                }
            }
        });
        final int i9 = 6;
        BLUR_TOAST_LINE_NIGHT_ANGLE$delegate = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: com.oplus.systemui.toast.olivelink.OplusToastBlurParams$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                switch (i9) {
                    case 0:
                        return OliveLinkConnector.safeScalar$default(OliveLinkConnector.INSTANCE, "BlurToast", "模糊半径", "Toast质感模糊", 150, 16);
                    case 1:
                        return OliveLinkConnector.INSTANCE.color("BlurToast", "混色模式luminosity暗色色值", "Toast质感模糊", Color.valueOf(Color.parseColor("#99262626")), "");
                    case 2:
                        return OliveLinkConnector.INSTANCE.color("BlurToast", "混色模式overlay亮色色值", "Toast质感模糊", Color.valueOf(Color.parseColor("#BFEEEEEE")), "");
                    case 3:
                        return OliveLinkConnector.INSTANCE.color("BlurToast", "混色模式luminosity亮色色值", "Toast质感模糊", Color.valueOf(Color.parseColor("#63CDCDCD")), "");
                    case 4:
                        return OliveLinkConnector.safeScalar$default(OliveLinkConnector.INSTANCE, "BlurToast", "暗色模式描边透明度", "Toast质感模糊", Float.valueOf(0.3f), 16);
                    case 5:
                        return OliveLinkConnector.safeScalar$default(OliveLinkConnector.INSTANCE, "BlurToast", "暗色模式描边宽度值", "Toast质感模糊", Float.valueOf(2.0f), 16);
                    case 6:
                        return OliveLinkConnector.safeScalar$default(OliveLinkConnector.INSTANCE, "BlurToast", "暗色模式内描边角度", "Toast质感模糊", Float.valueOf(0.0f), 16);
                    case 7:
                        return OliveLinkConnector.safeScalar$default(OliveLinkConnector.INSTANCE, "BlurToast", "暗色模式有偏移透明度", "Toast质感模糊", Float.valueOf(0.1f), 16);
                    case 8:
                        return OliveLinkConnector.safeScalar$default(OliveLinkConnector.INSTANCE, "BlurToast", "暗色模式无偏移透明度", "Toast质感模糊", Float.valueOf(0.0f), 16);
                    case 9:
                        return OliveLinkConnector.safeScalar$default(OliveLinkConnector.INSTANCE, "BlurToast", "亮色模式描边透明度", "Toast质感模糊", Float.valueOf(0.8f), 16);
                    case 10:
                        return OliveLinkConnector.safeScalar$default(OliveLinkConnector.INSTANCE, "BlurToast", "亮色模式描边宽度值", "Toast质感模糊", Float.valueOf(4.0f), 16);
                    case 11:
                        return OliveLinkConnector.safeScalar$default(OliveLinkConnector.INSTANCE, "BlurToast", "亮色模式内描边角度", "Toast质感模糊", Float.valueOf(0.0f), 16);
                    case 12:
                        return OliveLinkConnector.safeScalar$default(OliveLinkConnector.INSTANCE, "BlurToast", "亮色模式有偏移透明度", "Toast质感模糊", Float.valueOf(0.5f), 16);
                    case 13:
                        return OliveLinkConnector.safeScalar$default(OliveLinkConnector.INSTANCE, "BlurToast", "亮色模式无偏移透明度", "Toast质感模糊", Float.valueOf(0.0f), 16);
                    case 14:
                        return OliveLinkConnector.safeScalar$default(OliveLinkConnector.INSTANCE, "BlurToast", "平滑圆角weight", "Toast质感模糊", Float.valueOf(3.0f), 16);
                    case 15:
                        return OliveLinkConnector.safeScalar$default(OliveLinkConnector.INSTANCE, "BlurToast", "混色模式", "Toast质感模糊", 4, 16);
                    default:
                        return OliveLinkConnector.INSTANCE.color("BlurToast", "混色模式overlay暗色色值", "Toast质感模糊", Color.valueOf(Color.parseColor("#99262626")), "");
                }
            }
        });
        final int i10 = 7;
        BLUR_TOAST_SHADOW_IN_NIGHT_ALPHA$delegate = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: com.oplus.systemui.toast.olivelink.OplusToastBlurParams$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                switch (i10) {
                    case 0:
                        return OliveLinkConnector.safeScalar$default(OliveLinkConnector.INSTANCE, "BlurToast", "模糊半径", "Toast质感模糊", 150, 16);
                    case 1:
                        return OliveLinkConnector.INSTANCE.color("BlurToast", "混色模式luminosity暗色色值", "Toast质感模糊", Color.valueOf(Color.parseColor("#99262626")), "");
                    case 2:
                        return OliveLinkConnector.INSTANCE.color("BlurToast", "混色模式overlay亮色色值", "Toast质感模糊", Color.valueOf(Color.parseColor("#BFEEEEEE")), "");
                    case 3:
                        return OliveLinkConnector.INSTANCE.color("BlurToast", "混色模式luminosity亮色色值", "Toast质感模糊", Color.valueOf(Color.parseColor("#63CDCDCD")), "");
                    case 4:
                        return OliveLinkConnector.safeScalar$default(OliveLinkConnector.INSTANCE, "BlurToast", "暗色模式描边透明度", "Toast质感模糊", Float.valueOf(0.3f), 16);
                    case 5:
                        return OliveLinkConnector.safeScalar$default(OliveLinkConnector.INSTANCE, "BlurToast", "暗色模式描边宽度值", "Toast质感模糊", Float.valueOf(2.0f), 16);
                    case 6:
                        return OliveLinkConnector.safeScalar$default(OliveLinkConnector.INSTANCE, "BlurToast", "暗色模式内描边角度", "Toast质感模糊", Float.valueOf(0.0f), 16);
                    case 7:
                        return OliveLinkConnector.safeScalar$default(OliveLinkConnector.INSTANCE, "BlurToast", "暗色模式有偏移透明度", "Toast质感模糊", Float.valueOf(0.1f), 16);
                    case 8:
                        return OliveLinkConnector.safeScalar$default(OliveLinkConnector.INSTANCE, "BlurToast", "暗色模式无偏移透明度", "Toast质感模糊", Float.valueOf(0.0f), 16);
                    case 9:
                        return OliveLinkConnector.safeScalar$default(OliveLinkConnector.INSTANCE, "BlurToast", "亮色模式描边透明度", "Toast质感模糊", Float.valueOf(0.8f), 16);
                    case 10:
                        return OliveLinkConnector.safeScalar$default(OliveLinkConnector.INSTANCE, "BlurToast", "亮色模式描边宽度值", "Toast质感模糊", Float.valueOf(4.0f), 16);
                    case 11:
                        return OliveLinkConnector.safeScalar$default(OliveLinkConnector.INSTANCE, "BlurToast", "亮色模式内描边角度", "Toast质感模糊", Float.valueOf(0.0f), 16);
                    case 12:
                        return OliveLinkConnector.safeScalar$default(OliveLinkConnector.INSTANCE, "BlurToast", "亮色模式有偏移透明度", "Toast质感模糊", Float.valueOf(0.5f), 16);
                    case 13:
                        return OliveLinkConnector.safeScalar$default(OliveLinkConnector.INSTANCE, "BlurToast", "亮色模式无偏移透明度", "Toast质感模糊", Float.valueOf(0.0f), 16);
                    case 14:
                        return OliveLinkConnector.safeScalar$default(OliveLinkConnector.INSTANCE, "BlurToast", "平滑圆角weight", "Toast质感模糊", Float.valueOf(3.0f), 16);
                    case 15:
                        return OliveLinkConnector.safeScalar$default(OliveLinkConnector.INSTANCE, "BlurToast", "混色模式", "Toast质感模糊", 4, 16);
                    default:
                        return OliveLinkConnector.INSTANCE.color("BlurToast", "混色模式overlay暗色色值", "Toast质感模糊", Color.valueOf(Color.parseColor("#99262626")), "");
                }
            }
        });
        final int i11 = 8;
        BLUR_TOAST_SHADOW_OUT_NIGHT_ALPHA$delegate = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: com.oplus.systemui.toast.olivelink.OplusToastBlurParams$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                switch (i11) {
                    case 0:
                        return OliveLinkConnector.safeScalar$default(OliveLinkConnector.INSTANCE, "BlurToast", "模糊半径", "Toast质感模糊", 150, 16);
                    case 1:
                        return OliveLinkConnector.INSTANCE.color("BlurToast", "混色模式luminosity暗色色值", "Toast质感模糊", Color.valueOf(Color.parseColor("#99262626")), "");
                    case 2:
                        return OliveLinkConnector.INSTANCE.color("BlurToast", "混色模式overlay亮色色值", "Toast质感模糊", Color.valueOf(Color.parseColor("#BFEEEEEE")), "");
                    case 3:
                        return OliveLinkConnector.INSTANCE.color("BlurToast", "混色模式luminosity亮色色值", "Toast质感模糊", Color.valueOf(Color.parseColor("#63CDCDCD")), "");
                    case 4:
                        return OliveLinkConnector.safeScalar$default(OliveLinkConnector.INSTANCE, "BlurToast", "暗色模式描边透明度", "Toast质感模糊", Float.valueOf(0.3f), 16);
                    case 5:
                        return OliveLinkConnector.safeScalar$default(OliveLinkConnector.INSTANCE, "BlurToast", "暗色模式描边宽度值", "Toast质感模糊", Float.valueOf(2.0f), 16);
                    case 6:
                        return OliveLinkConnector.safeScalar$default(OliveLinkConnector.INSTANCE, "BlurToast", "暗色模式内描边角度", "Toast质感模糊", Float.valueOf(0.0f), 16);
                    case 7:
                        return OliveLinkConnector.safeScalar$default(OliveLinkConnector.INSTANCE, "BlurToast", "暗色模式有偏移透明度", "Toast质感模糊", Float.valueOf(0.1f), 16);
                    case 8:
                        return OliveLinkConnector.safeScalar$default(OliveLinkConnector.INSTANCE, "BlurToast", "暗色模式无偏移透明度", "Toast质感模糊", Float.valueOf(0.0f), 16);
                    case 9:
                        return OliveLinkConnector.safeScalar$default(OliveLinkConnector.INSTANCE, "BlurToast", "亮色模式描边透明度", "Toast质感模糊", Float.valueOf(0.8f), 16);
                    case 10:
                        return OliveLinkConnector.safeScalar$default(OliveLinkConnector.INSTANCE, "BlurToast", "亮色模式描边宽度值", "Toast质感模糊", Float.valueOf(4.0f), 16);
                    case 11:
                        return OliveLinkConnector.safeScalar$default(OliveLinkConnector.INSTANCE, "BlurToast", "亮色模式内描边角度", "Toast质感模糊", Float.valueOf(0.0f), 16);
                    case 12:
                        return OliveLinkConnector.safeScalar$default(OliveLinkConnector.INSTANCE, "BlurToast", "亮色模式有偏移透明度", "Toast质感模糊", Float.valueOf(0.5f), 16);
                    case 13:
                        return OliveLinkConnector.safeScalar$default(OliveLinkConnector.INSTANCE, "BlurToast", "亮色模式无偏移透明度", "Toast质感模糊", Float.valueOf(0.0f), 16);
                    case 14:
                        return OliveLinkConnector.safeScalar$default(OliveLinkConnector.INSTANCE, "BlurToast", "平滑圆角weight", "Toast质感模糊", Float.valueOf(3.0f), 16);
                    case 15:
                        return OliveLinkConnector.safeScalar$default(OliveLinkConnector.INSTANCE, "BlurToast", "混色模式", "Toast质感模糊", 4, 16);
                    default:
                        return OliveLinkConnector.INSTANCE.color("BlurToast", "混色模式overlay暗色色值", "Toast质感模糊", Color.valueOf(Color.parseColor("#99262626")), "");
                }
            }
        });
        final int i12 = 9;
        BLUR_TOAST_LINE_LIGHT_ALPHA$delegate = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: com.oplus.systemui.toast.olivelink.OplusToastBlurParams$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                switch (i12) {
                    case 0:
                        return OliveLinkConnector.safeScalar$default(OliveLinkConnector.INSTANCE, "BlurToast", "模糊半径", "Toast质感模糊", 150, 16);
                    case 1:
                        return OliveLinkConnector.INSTANCE.color("BlurToast", "混色模式luminosity暗色色值", "Toast质感模糊", Color.valueOf(Color.parseColor("#99262626")), "");
                    case 2:
                        return OliveLinkConnector.INSTANCE.color("BlurToast", "混色模式overlay亮色色值", "Toast质感模糊", Color.valueOf(Color.parseColor("#BFEEEEEE")), "");
                    case 3:
                        return OliveLinkConnector.INSTANCE.color("BlurToast", "混色模式luminosity亮色色值", "Toast质感模糊", Color.valueOf(Color.parseColor("#63CDCDCD")), "");
                    case 4:
                        return OliveLinkConnector.safeScalar$default(OliveLinkConnector.INSTANCE, "BlurToast", "暗色模式描边透明度", "Toast质感模糊", Float.valueOf(0.3f), 16);
                    case 5:
                        return OliveLinkConnector.safeScalar$default(OliveLinkConnector.INSTANCE, "BlurToast", "暗色模式描边宽度值", "Toast质感模糊", Float.valueOf(2.0f), 16);
                    case 6:
                        return OliveLinkConnector.safeScalar$default(OliveLinkConnector.INSTANCE, "BlurToast", "暗色模式内描边角度", "Toast质感模糊", Float.valueOf(0.0f), 16);
                    case 7:
                        return OliveLinkConnector.safeScalar$default(OliveLinkConnector.INSTANCE, "BlurToast", "暗色模式有偏移透明度", "Toast质感模糊", Float.valueOf(0.1f), 16);
                    case 8:
                        return OliveLinkConnector.safeScalar$default(OliveLinkConnector.INSTANCE, "BlurToast", "暗色模式无偏移透明度", "Toast质感模糊", Float.valueOf(0.0f), 16);
                    case 9:
                        return OliveLinkConnector.safeScalar$default(OliveLinkConnector.INSTANCE, "BlurToast", "亮色模式描边透明度", "Toast质感模糊", Float.valueOf(0.8f), 16);
                    case 10:
                        return OliveLinkConnector.safeScalar$default(OliveLinkConnector.INSTANCE, "BlurToast", "亮色模式描边宽度值", "Toast质感模糊", Float.valueOf(4.0f), 16);
                    case 11:
                        return OliveLinkConnector.safeScalar$default(OliveLinkConnector.INSTANCE, "BlurToast", "亮色模式内描边角度", "Toast质感模糊", Float.valueOf(0.0f), 16);
                    case 12:
                        return OliveLinkConnector.safeScalar$default(OliveLinkConnector.INSTANCE, "BlurToast", "亮色模式有偏移透明度", "Toast质感模糊", Float.valueOf(0.5f), 16);
                    case 13:
                        return OliveLinkConnector.safeScalar$default(OliveLinkConnector.INSTANCE, "BlurToast", "亮色模式无偏移透明度", "Toast质感模糊", Float.valueOf(0.0f), 16);
                    case 14:
                        return OliveLinkConnector.safeScalar$default(OliveLinkConnector.INSTANCE, "BlurToast", "平滑圆角weight", "Toast质感模糊", Float.valueOf(3.0f), 16);
                    case 15:
                        return OliveLinkConnector.safeScalar$default(OliveLinkConnector.INSTANCE, "BlurToast", "混色模式", "Toast质感模糊", 4, 16);
                    default:
                        return OliveLinkConnector.INSTANCE.color("BlurToast", "混色模式overlay暗色色值", "Toast质感模糊", Color.valueOf(Color.parseColor("#99262626")), "");
                }
            }
        });
        final int i13 = 10;
        BLUR_TOAST_LINE_LIGHT_WIDTH$delegate = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: com.oplus.systemui.toast.olivelink.OplusToastBlurParams$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                switch (i13) {
                    case 0:
                        return OliveLinkConnector.safeScalar$default(OliveLinkConnector.INSTANCE, "BlurToast", "模糊半径", "Toast质感模糊", 150, 16);
                    case 1:
                        return OliveLinkConnector.INSTANCE.color("BlurToast", "混色模式luminosity暗色色值", "Toast质感模糊", Color.valueOf(Color.parseColor("#99262626")), "");
                    case 2:
                        return OliveLinkConnector.INSTANCE.color("BlurToast", "混色模式overlay亮色色值", "Toast质感模糊", Color.valueOf(Color.parseColor("#BFEEEEEE")), "");
                    case 3:
                        return OliveLinkConnector.INSTANCE.color("BlurToast", "混色模式luminosity亮色色值", "Toast质感模糊", Color.valueOf(Color.parseColor("#63CDCDCD")), "");
                    case 4:
                        return OliveLinkConnector.safeScalar$default(OliveLinkConnector.INSTANCE, "BlurToast", "暗色模式描边透明度", "Toast质感模糊", Float.valueOf(0.3f), 16);
                    case 5:
                        return OliveLinkConnector.safeScalar$default(OliveLinkConnector.INSTANCE, "BlurToast", "暗色模式描边宽度值", "Toast质感模糊", Float.valueOf(2.0f), 16);
                    case 6:
                        return OliveLinkConnector.safeScalar$default(OliveLinkConnector.INSTANCE, "BlurToast", "暗色模式内描边角度", "Toast质感模糊", Float.valueOf(0.0f), 16);
                    case 7:
                        return OliveLinkConnector.safeScalar$default(OliveLinkConnector.INSTANCE, "BlurToast", "暗色模式有偏移透明度", "Toast质感模糊", Float.valueOf(0.1f), 16);
                    case 8:
                        return OliveLinkConnector.safeScalar$default(OliveLinkConnector.INSTANCE, "BlurToast", "暗色模式无偏移透明度", "Toast质感模糊", Float.valueOf(0.0f), 16);
                    case 9:
                        return OliveLinkConnector.safeScalar$default(OliveLinkConnector.INSTANCE, "BlurToast", "亮色模式描边透明度", "Toast质感模糊", Float.valueOf(0.8f), 16);
                    case 10:
                        return OliveLinkConnector.safeScalar$default(OliveLinkConnector.INSTANCE, "BlurToast", "亮色模式描边宽度值", "Toast质感模糊", Float.valueOf(4.0f), 16);
                    case 11:
                        return OliveLinkConnector.safeScalar$default(OliveLinkConnector.INSTANCE, "BlurToast", "亮色模式内描边角度", "Toast质感模糊", Float.valueOf(0.0f), 16);
                    case 12:
                        return OliveLinkConnector.safeScalar$default(OliveLinkConnector.INSTANCE, "BlurToast", "亮色模式有偏移透明度", "Toast质感模糊", Float.valueOf(0.5f), 16);
                    case 13:
                        return OliveLinkConnector.safeScalar$default(OliveLinkConnector.INSTANCE, "BlurToast", "亮色模式无偏移透明度", "Toast质感模糊", Float.valueOf(0.0f), 16);
                    case 14:
                        return OliveLinkConnector.safeScalar$default(OliveLinkConnector.INSTANCE, "BlurToast", "平滑圆角weight", "Toast质感模糊", Float.valueOf(3.0f), 16);
                    case 15:
                        return OliveLinkConnector.safeScalar$default(OliveLinkConnector.INSTANCE, "BlurToast", "混色模式", "Toast质感模糊", 4, 16);
                    default:
                        return OliveLinkConnector.INSTANCE.color("BlurToast", "混色模式overlay暗色色值", "Toast质感模糊", Color.valueOf(Color.parseColor("#99262626")), "");
                }
            }
        });
        final int i14 = 11;
        BLUR_TOAST_LINE_LIGHT_ANGLE$delegate = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: com.oplus.systemui.toast.olivelink.OplusToastBlurParams$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                switch (i14) {
                    case 0:
                        return OliveLinkConnector.safeScalar$default(OliveLinkConnector.INSTANCE, "BlurToast", "模糊半径", "Toast质感模糊", 150, 16);
                    case 1:
                        return OliveLinkConnector.INSTANCE.color("BlurToast", "混色模式luminosity暗色色值", "Toast质感模糊", Color.valueOf(Color.parseColor("#99262626")), "");
                    case 2:
                        return OliveLinkConnector.INSTANCE.color("BlurToast", "混色模式overlay亮色色值", "Toast质感模糊", Color.valueOf(Color.parseColor("#BFEEEEEE")), "");
                    case 3:
                        return OliveLinkConnector.INSTANCE.color("BlurToast", "混色模式luminosity亮色色值", "Toast质感模糊", Color.valueOf(Color.parseColor("#63CDCDCD")), "");
                    case 4:
                        return OliveLinkConnector.safeScalar$default(OliveLinkConnector.INSTANCE, "BlurToast", "暗色模式描边透明度", "Toast质感模糊", Float.valueOf(0.3f), 16);
                    case 5:
                        return OliveLinkConnector.safeScalar$default(OliveLinkConnector.INSTANCE, "BlurToast", "暗色模式描边宽度值", "Toast质感模糊", Float.valueOf(2.0f), 16);
                    case 6:
                        return OliveLinkConnector.safeScalar$default(OliveLinkConnector.INSTANCE, "BlurToast", "暗色模式内描边角度", "Toast质感模糊", Float.valueOf(0.0f), 16);
                    case 7:
                        return OliveLinkConnector.safeScalar$default(OliveLinkConnector.INSTANCE, "BlurToast", "暗色模式有偏移透明度", "Toast质感模糊", Float.valueOf(0.1f), 16);
                    case 8:
                        return OliveLinkConnector.safeScalar$default(OliveLinkConnector.INSTANCE, "BlurToast", "暗色模式无偏移透明度", "Toast质感模糊", Float.valueOf(0.0f), 16);
                    case 9:
                        return OliveLinkConnector.safeScalar$default(OliveLinkConnector.INSTANCE, "BlurToast", "亮色模式描边透明度", "Toast质感模糊", Float.valueOf(0.8f), 16);
                    case 10:
                        return OliveLinkConnector.safeScalar$default(OliveLinkConnector.INSTANCE, "BlurToast", "亮色模式描边宽度值", "Toast质感模糊", Float.valueOf(4.0f), 16);
                    case 11:
                        return OliveLinkConnector.safeScalar$default(OliveLinkConnector.INSTANCE, "BlurToast", "亮色模式内描边角度", "Toast质感模糊", Float.valueOf(0.0f), 16);
                    case 12:
                        return OliveLinkConnector.safeScalar$default(OliveLinkConnector.INSTANCE, "BlurToast", "亮色模式有偏移透明度", "Toast质感模糊", Float.valueOf(0.5f), 16);
                    case 13:
                        return OliveLinkConnector.safeScalar$default(OliveLinkConnector.INSTANCE, "BlurToast", "亮色模式无偏移透明度", "Toast质感模糊", Float.valueOf(0.0f), 16);
                    case 14:
                        return OliveLinkConnector.safeScalar$default(OliveLinkConnector.INSTANCE, "BlurToast", "平滑圆角weight", "Toast质感模糊", Float.valueOf(3.0f), 16);
                    case 15:
                        return OliveLinkConnector.safeScalar$default(OliveLinkConnector.INSTANCE, "BlurToast", "混色模式", "Toast质感模糊", 4, 16);
                    default:
                        return OliveLinkConnector.INSTANCE.color("BlurToast", "混色模式overlay暗色色值", "Toast质感模糊", Color.valueOf(Color.parseColor("#99262626")), "");
                }
            }
        });
        final int i15 = 12;
        BLUR_TOAST_SHADOW_IN_LIGHT_ALPHA$delegate = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: com.oplus.systemui.toast.olivelink.OplusToastBlurParams$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                switch (i15) {
                    case 0:
                        return OliveLinkConnector.safeScalar$default(OliveLinkConnector.INSTANCE, "BlurToast", "模糊半径", "Toast质感模糊", 150, 16);
                    case 1:
                        return OliveLinkConnector.INSTANCE.color("BlurToast", "混色模式luminosity暗色色值", "Toast质感模糊", Color.valueOf(Color.parseColor("#99262626")), "");
                    case 2:
                        return OliveLinkConnector.INSTANCE.color("BlurToast", "混色模式overlay亮色色值", "Toast质感模糊", Color.valueOf(Color.parseColor("#BFEEEEEE")), "");
                    case 3:
                        return OliveLinkConnector.INSTANCE.color("BlurToast", "混色模式luminosity亮色色值", "Toast质感模糊", Color.valueOf(Color.parseColor("#63CDCDCD")), "");
                    case 4:
                        return OliveLinkConnector.safeScalar$default(OliveLinkConnector.INSTANCE, "BlurToast", "暗色模式描边透明度", "Toast质感模糊", Float.valueOf(0.3f), 16);
                    case 5:
                        return OliveLinkConnector.safeScalar$default(OliveLinkConnector.INSTANCE, "BlurToast", "暗色模式描边宽度值", "Toast质感模糊", Float.valueOf(2.0f), 16);
                    case 6:
                        return OliveLinkConnector.safeScalar$default(OliveLinkConnector.INSTANCE, "BlurToast", "暗色模式内描边角度", "Toast质感模糊", Float.valueOf(0.0f), 16);
                    case 7:
                        return OliveLinkConnector.safeScalar$default(OliveLinkConnector.INSTANCE, "BlurToast", "暗色模式有偏移透明度", "Toast质感模糊", Float.valueOf(0.1f), 16);
                    case 8:
                        return OliveLinkConnector.safeScalar$default(OliveLinkConnector.INSTANCE, "BlurToast", "暗色模式无偏移透明度", "Toast质感模糊", Float.valueOf(0.0f), 16);
                    case 9:
                        return OliveLinkConnector.safeScalar$default(OliveLinkConnector.INSTANCE, "BlurToast", "亮色模式描边透明度", "Toast质感模糊", Float.valueOf(0.8f), 16);
                    case 10:
                        return OliveLinkConnector.safeScalar$default(OliveLinkConnector.INSTANCE, "BlurToast", "亮色模式描边宽度值", "Toast质感模糊", Float.valueOf(4.0f), 16);
                    case 11:
                        return OliveLinkConnector.safeScalar$default(OliveLinkConnector.INSTANCE, "BlurToast", "亮色模式内描边角度", "Toast质感模糊", Float.valueOf(0.0f), 16);
                    case 12:
                        return OliveLinkConnector.safeScalar$default(OliveLinkConnector.INSTANCE, "BlurToast", "亮色模式有偏移透明度", "Toast质感模糊", Float.valueOf(0.5f), 16);
                    case 13:
                        return OliveLinkConnector.safeScalar$default(OliveLinkConnector.INSTANCE, "BlurToast", "亮色模式无偏移透明度", "Toast质感模糊", Float.valueOf(0.0f), 16);
                    case 14:
                        return OliveLinkConnector.safeScalar$default(OliveLinkConnector.INSTANCE, "BlurToast", "平滑圆角weight", "Toast质感模糊", Float.valueOf(3.0f), 16);
                    case 15:
                        return OliveLinkConnector.safeScalar$default(OliveLinkConnector.INSTANCE, "BlurToast", "混色模式", "Toast质感模糊", 4, 16);
                    default:
                        return OliveLinkConnector.INSTANCE.color("BlurToast", "混色模式overlay暗色色值", "Toast质感模糊", Color.valueOf(Color.parseColor("#99262626")), "");
                }
            }
        });
        final int i16 = 13;
        BLUR_TOAST_SHADOW_OUT_LIGHT_ALPHA$delegate = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: com.oplus.systemui.toast.olivelink.OplusToastBlurParams$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                switch (i16) {
                    case 0:
                        return OliveLinkConnector.safeScalar$default(OliveLinkConnector.INSTANCE, "BlurToast", "模糊半径", "Toast质感模糊", 150, 16);
                    case 1:
                        return OliveLinkConnector.INSTANCE.color("BlurToast", "混色模式luminosity暗色色值", "Toast质感模糊", Color.valueOf(Color.parseColor("#99262626")), "");
                    case 2:
                        return OliveLinkConnector.INSTANCE.color("BlurToast", "混色模式overlay亮色色值", "Toast质感模糊", Color.valueOf(Color.parseColor("#BFEEEEEE")), "");
                    case 3:
                        return OliveLinkConnector.INSTANCE.color("BlurToast", "混色模式luminosity亮色色值", "Toast质感模糊", Color.valueOf(Color.parseColor("#63CDCDCD")), "");
                    case 4:
                        return OliveLinkConnector.safeScalar$default(OliveLinkConnector.INSTANCE, "BlurToast", "暗色模式描边透明度", "Toast质感模糊", Float.valueOf(0.3f), 16);
                    case 5:
                        return OliveLinkConnector.safeScalar$default(OliveLinkConnector.INSTANCE, "BlurToast", "暗色模式描边宽度值", "Toast质感模糊", Float.valueOf(2.0f), 16);
                    case 6:
                        return OliveLinkConnector.safeScalar$default(OliveLinkConnector.INSTANCE, "BlurToast", "暗色模式内描边角度", "Toast质感模糊", Float.valueOf(0.0f), 16);
                    case 7:
                        return OliveLinkConnector.safeScalar$default(OliveLinkConnector.INSTANCE, "BlurToast", "暗色模式有偏移透明度", "Toast质感模糊", Float.valueOf(0.1f), 16);
                    case 8:
                        return OliveLinkConnector.safeScalar$default(OliveLinkConnector.INSTANCE, "BlurToast", "暗色模式无偏移透明度", "Toast质感模糊", Float.valueOf(0.0f), 16);
                    case 9:
                        return OliveLinkConnector.safeScalar$default(OliveLinkConnector.INSTANCE, "BlurToast", "亮色模式描边透明度", "Toast质感模糊", Float.valueOf(0.8f), 16);
                    case 10:
                        return OliveLinkConnector.safeScalar$default(OliveLinkConnector.INSTANCE, "BlurToast", "亮色模式描边宽度值", "Toast质感模糊", Float.valueOf(4.0f), 16);
                    case 11:
                        return OliveLinkConnector.safeScalar$default(OliveLinkConnector.INSTANCE, "BlurToast", "亮色模式内描边角度", "Toast质感模糊", Float.valueOf(0.0f), 16);
                    case 12:
                        return OliveLinkConnector.safeScalar$default(OliveLinkConnector.INSTANCE, "BlurToast", "亮色模式有偏移透明度", "Toast质感模糊", Float.valueOf(0.5f), 16);
                    case 13:
                        return OliveLinkConnector.safeScalar$default(OliveLinkConnector.INSTANCE, "BlurToast", "亮色模式无偏移透明度", "Toast质感模糊", Float.valueOf(0.0f), 16);
                    case 14:
                        return OliveLinkConnector.safeScalar$default(OliveLinkConnector.INSTANCE, "BlurToast", "平滑圆角weight", "Toast质感模糊", Float.valueOf(3.0f), 16);
                    case 15:
                        return OliveLinkConnector.safeScalar$default(OliveLinkConnector.INSTANCE, "BlurToast", "混色模式", "Toast质感模糊", 4, 16);
                    default:
                        return OliveLinkConnector.INSTANCE.color("BlurToast", "混色模式overlay暗色色值", "Toast质感模糊", Color.valueOf(Color.parseColor("#99262626")), "");
                }
            }
        });
        final int i17 = 14;
        BLUR_TOAST_RADIUS_WEIGHT$delegate = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: com.oplus.systemui.toast.olivelink.OplusToastBlurParams$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                switch (i17) {
                    case 0:
                        return OliveLinkConnector.safeScalar$default(OliveLinkConnector.INSTANCE, "BlurToast", "模糊半径", "Toast质感模糊", 150, 16);
                    case 1:
                        return OliveLinkConnector.INSTANCE.color("BlurToast", "混色模式luminosity暗色色值", "Toast质感模糊", Color.valueOf(Color.parseColor("#99262626")), "");
                    case 2:
                        return OliveLinkConnector.INSTANCE.color("BlurToast", "混色模式overlay亮色色值", "Toast质感模糊", Color.valueOf(Color.parseColor("#BFEEEEEE")), "");
                    case 3:
                        return OliveLinkConnector.INSTANCE.color("BlurToast", "混色模式luminosity亮色色值", "Toast质感模糊", Color.valueOf(Color.parseColor("#63CDCDCD")), "");
                    case 4:
                        return OliveLinkConnector.safeScalar$default(OliveLinkConnector.INSTANCE, "BlurToast", "暗色模式描边透明度", "Toast质感模糊", Float.valueOf(0.3f), 16);
                    case 5:
                        return OliveLinkConnector.safeScalar$default(OliveLinkConnector.INSTANCE, "BlurToast", "暗色模式描边宽度值", "Toast质感模糊", Float.valueOf(2.0f), 16);
                    case 6:
                        return OliveLinkConnector.safeScalar$default(OliveLinkConnector.INSTANCE, "BlurToast", "暗色模式内描边角度", "Toast质感模糊", Float.valueOf(0.0f), 16);
                    case 7:
                        return OliveLinkConnector.safeScalar$default(OliveLinkConnector.INSTANCE, "BlurToast", "暗色模式有偏移透明度", "Toast质感模糊", Float.valueOf(0.1f), 16);
                    case 8:
                        return OliveLinkConnector.safeScalar$default(OliveLinkConnector.INSTANCE, "BlurToast", "暗色模式无偏移透明度", "Toast质感模糊", Float.valueOf(0.0f), 16);
                    case 9:
                        return OliveLinkConnector.safeScalar$default(OliveLinkConnector.INSTANCE, "BlurToast", "亮色模式描边透明度", "Toast质感模糊", Float.valueOf(0.8f), 16);
                    case 10:
                        return OliveLinkConnector.safeScalar$default(OliveLinkConnector.INSTANCE, "BlurToast", "亮色模式描边宽度值", "Toast质感模糊", Float.valueOf(4.0f), 16);
                    case 11:
                        return OliveLinkConnector.safeScalar$default(OliveLinkConnector.INSTANCE, "BlurToast", "亮色模式内描边角度", "Toast质感模糊", Float.valueOf(0.0f), 16);
                    case 12:
                        return OliveLinkConnector.safeScalar$default(OliveLinkConnector.INSTANCE, "BlurToast", "亮色模式有偏移透明度", "Toast质感模糊", Float.valueOf(0.5f), 16);
                    case 13:
                        return OliveLinkConnector.safeScalar$default(OliveLinkConnector.INSTANCE, "BlurToast", "亮色模式无偏移透明度", "Toast质感模糊", Float.valueOf(0.0f), 16);
                    case 14:
                        return OliveLinkConnector.safeScalar$default(OliveLinkConnector.INSTANCE, "BlurToast", "平滑圆角weight", "Toast质感模糊", Float.valueOf(3.0f), 16);
                    case 15:
                        return OliveLinkConnector.safeScalar$default(OliveLinkConnector.INSTANCE, "BlurToast", "混色模式", "Toast质感模糊", 4, 16);
                    default:
                        return OliveLinkConnector.INSTANCE.color("BlurToast", "混色模式overlay暗色色值", "Toast质感模糊", Color.valueOf(Color.parseColor("#99262626")), "");
                }
            }
        });
    }

    public final Scalar getBLUR_TOAST_LINE_LIGHT_ALPHA() {
        return (Scalar) BLUR_TOAST_LINE_LIGHT_ALPHA$delegate.getValue();
    }

    public final Scalar getBLUR_TOAST_LINE_LIGHT_ANGLE() {
        return (Scalar) BLUR_TOAST_LINE_LIGHT_ANGLE$delegate.getValue();
    }

    public final Scalar getBLUR_TOAST_LINE_LIGHT_WIDTH() {
        return (Scalar) BLUR_TOAST_LINE_LIGHT_WIDTH$delegate.getValue();
    }

    public final Scalar getBLUR_TOAST_LINE_NIGHT_ALPHA() {
        return (Scalar) BLUR_TOAST_LINE_NIGHT_ALPHA$delegate.getValue();
    }

    public final Scalar getBLUR_TOAST_LINE_NIGHT_ANGLE() {
        return (Scalar) BLUR_TOAST_LINE_NIGHT_ANGLE$delegate.getValue();
    }

    public final Scalar getBLUR_TOAST_LINE_NIGHT_WIDTH() {
        return (Scalar) BLUR_TOAST_LINE_NIGHT_WIDTH$delegate.getValue();
    }

    public final AndroidColor getBLUR_TOAST_MIX_COLOR_LUMINOSITY_LIGHT_COLOR() {
        return (AndroidColor) BLUR_TOAST_MIX_COLOR_LUMINOSITY_LIGHT_COLOR$delegate.getValue();
    }

    public final AndroidColor getBLUR_TOAST_MIX_COLOR_LUMINOSITY_NIGHT_COLOR() {
        return (AndroidColor) BLUR_TOAST_MIX_COLOR_LUMINOSITY_NIGHT_COLOR$delegate.getValue();
    }

    public final Scalar getBLUR_TOAST_MIX_COLOR_MODE() {
        return (Scalar) BLUR_TOAST_MIX_COLOR_MODE$delegate.getValue();
    }

    public final AndroidColor getBLUR_TOAST_MIX_COLOR_OVERLAY_LIGHT_COLOR() {
        return (AndroidColor) BLUR_TOAST_MIX_COLOR_OVERLAY_LIGHT_COLOR$delegate.getValue();
    }

    public final AndroidColor getBLUR_TOAST_MIX_COLOR_OVERLAY_NIGHT_COLOR() {
        return (AndroidColor) BLUR_TOAST_MIX_COLOR_OVERLAY_NIGHT_COLOR$delegate.getValue();
    }

    public final Scalar getBLUR_TOAST_RADIUS() {
        return (Scalar) BLUR_TOAST_RADIUS$delegate.getValue();
    }

    public final Scalar getBLUR_TOAST_RADIUS_WEIGHT() {
        return (Scalar) BLUR_TOAST_RADIUS_WEIGHT$delegate.getValue();
    }

    public final Scalar getBLUR_TOAST_SHADOW_IN_LIGHT_ALPHA() {
        return (Scalar) BLUR_TOAST_SHADOW_IN_LIGHT_ALPHA$delegate.getValue();
    }

    public final Scalar getBLUR_TOAST_SHADOW_IN_NIGHT_ALPHA() {
        return (Scalar) BLUR_TOAST_SHADOW_IN_NIGHT_ALPHA$delegate.getValue();
    }

    public final Scalar getBLUR_TOAST_SHADOW_OUT_LIGHT_ALPHA() {
        return (Scalar) BLUR_TOAST_SHADOW_OUT_LIGHT_ALPHA$delegate.getValue();
    }

    public final Scalar getBLUR_TOAST_SHADOW_OUT_NIGHT_ALPHA() {
        return (Scalar) BLUR_TOAST_SHADOW_OUT_NIGHT_ALPHA$delegate.getValue();
    }

    public final void initOliveLink(Context context) {
        OliveLinkConnector.INSTANCE.start(context, OLIVE_LINK_SERVER_NAME);
    }
}

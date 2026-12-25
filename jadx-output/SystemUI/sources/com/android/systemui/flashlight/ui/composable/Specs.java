package com.android.systemui.flashlight.ui.composable;

import androidx.compose.ui.draw.BlurredEdgeTreatment;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.unit.Dp;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class Specs {
    public static final float BLUR_X;
    public static final float BLUR_Y;
    private static final Shape EdgeTreatment;
    public static final Specs INSTANCE = new Specs();
    public static final float MAX_TRACK_HEIGHT;
    public static final float MIN_TRACK_HEIGHT;
    public static final float THUMB_CENTER_TO_GAP_OUTSIDE;
    public static final float THUMB_GAP;
    public static final float THUMB_MAX_HEIGHT;
    public static final float THUMB_MIN_HEIGHT;
    public static final float THUMB_WIDTH;
    public static final float TOP_BORDER_HEIGHT;
    public static final float TOP_BORDER_WIDTH;
    public static final float TRACK_LENGTH;

    static {
        float fM4514constructorimpl = Dp.m4514constructorimpl(140.0f);
        TRACK_LENGTH = fM4514constructorimpl;
        MAX_TRACK_HEIGHT = Dp.m4514constructorimpl(80.0f);
        MIN_TRACK_HEIGHT = Dp.m4514constructorimpl(22.0f);
        THUMB_MIN_HEIGHT = Dp.m4514constructorimpl(48.0f);
        THUMB_MAX_HEIGHT = Dp.m4514constructorimpl(120.0f);
        float fM4514constructorimpl2 = Dp.m4514constructorimpl(4.0f);
        THUMB_WIDTH = fM4514constructorimpl2;
        float fM4514constructorimpl3 = Dp.m4514constructorimpl(2.0f);
        THUMB_GAP = fM4514constructorimpl3;
        THUMB_CENTER_TO_GAP_OUTSIDE = Dp.m4514constructorimpl(Dp.m4514constructorimpl(fM4514constructorimpl2 / 2.0f) + fM4514constructorimpl3);
        BLUR_X = Dp.m4514constructorimpl(20.0f);
        BLUR_Y = Dp.m4514constructorimpl(5.0f);
        TOP_BORDER_HEIGHT = Dp.m4514constructorimpl(2.0f);
        TOP_BORDER_WIDTH = Dp.m4514constructorimpl(fM4514constructorimpl - Dp.m4514constructorimpl(2.0f));
        EdgeTreatment = BlurredEdgeTreatment.m2738constructorimpl(new BeamShape());
    }

    /* renamed from: getBLUR_X-D9Ej5fM, reason: not valid java name */
    public final float m5761getBLUR_XD9Ej5fM() {
        return BLUR_X;
    }

    /* renamed from: getBLUR_Y-D9Ej5fM, reason: not valid java name */
    public final float m5762getBLUR_YD9Ej5fM() {
        return BLUR_Y;
    }

    /* renamed from: getEdgeTreatment---Goahg, reason: not valid java name */
    public final Shape m5763getEdgeTreatmentGoahg() {
        return EdgeTreatment;
    }

    /* renamed from: getMAX_TRACK_HEIGHT-D9Ej5fM, reason: not valid java name */
    public final float m5764getMAX_TRACK_HEIGHTD9Ej5fM() {
        return MAX_TRACK_HEIGHT;
    }

    /* renamed from: getMIN_TRACK_HEIGHT-D9Ej5fM, reason: not valid java name */
    public final float m5765getMIN_TRACK_HEIGHTD9Ej5fM() {
        return MIN_TRACK_HEIGHT;
    }

    /* renamed from: getTHUMB_CENTER_TO_GAP_OUTSIDE-D9Ej5fM, reason: not valid java name */
    public final float m5766getTHUMB_CENTER_TO_GAP_OUTSIDED9Ej5fM() {
        return THUMB_CENTER_TO_GAP_OUTSIDE;
    }

    /* renamed from: getTHUMB_GAP-D9Ej5fM, reason: not valid java name */
    public final float m5767getTHUMB_GAPD9Ej5fM() {
        return THUMB_GAP;
    }

    /* renamed from: getTHUMB_MAX_HEIGHT-D9Ej5fM, reason: not valid java name */
    public final float m5768getTHUMB_MAX_HEIGHTD9Ej5fM() {
        return THUMB_MAX_HEIGHT;
    }

    /* renamed from: getTHUMB_MIN_HEIGHT-D9Ej5fM, reason: not valid java name */
    public final float m5769getTHUMB_MIN_HEIGHTD9Ej5fM() {
        return THUMB_MIN_HEIGHT;
    }

    /* renamed from: getTHUMB_WIDTH-D9Ej5fM, reason: not valid java name */
    public final float m5770getTHUMB_WIDTHD9Ej5fM() {
        return THUMB_WIDTH;
    }

    /* renamed from: getTOP_BORDER_HEIGHT-D9Ej5fM, reason: not valid java name */
    public final float m5771getTOP_BORDER_HEIGHTD9Ej5fM() {
        return TOP_BORDER_HEIGHT;
    }

    /* renamed from: getTOP_BORDER_WIDTH-D9Ej5fM, reason: not valid java name */
    public final float m5772getTOP_BORDER_WIDTHD9Ej5fM() {
        return TOP_BORDER_WIDTH;
    }

    /* renamed from: getTRACK_LENGTH-D9Ej5fM, reason: not valid java name */
    public final float m5773getTRACK_LENGTHD9Ej5fM() {
        return TRACK_LENGTH;
    }
}

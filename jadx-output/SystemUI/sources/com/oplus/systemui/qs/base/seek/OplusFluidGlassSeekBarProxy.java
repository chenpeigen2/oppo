package com.oplus.systemui.qs.base.seek;

import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import com.coui.appcompat.shadowedge.COUIShadowEdgeDrawable;
import com.oplus.graphics.OplusPathAdapter;
import com.oplus.posteffect.util.OplusPathAdapterCompatUtils;
import com.oplus.systemui.qs.base.res.drawable.FluidGlassTileDrawable;
import com.oplus.systemui.qs.base.util.QsColorUtil;
import kotlin.collections.ArraysKt___ArraysJvmKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusFluidGlassSeekBarProxy {
    public static final Companion Companion = new Companion();
    private final RectF clipProgressRect;
    private final OplusPathAdapter fluidGlassPathAdapter;
    private final Path inactivePath;
    private final OplusQsVerticalSeekBar seekBar;
    private COUIShadowEdgeDrawable shadowEdgeDrawable;
    private final float[] smoothCornerRadii;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public OplusFluidGlassSeekBarProxy(OplusQsVerticalSeekBar oplusQsVerticalSeekBar) {
        this.seekBar = oplusQsVerticalSeekBar;
        Path path = new Path();
        this.inactivePath = path;
        this.fluidGlassPathAdapter = new OplusPathAdapter(path, 1);
        this.clipProgressRect = new RectF();
        this.smoothCornerRadii = new float[8];
    }

    public final void draw(Canvas canvas, boolean z) {
        Rect clipProgressRect$vendor__oplus__packages__apps__systemui__oplus_qs_base__android_common__OplusSystemUIQSBaseLib = this.seekBar.getClipProgressRect$vendor__oplus__packages__apps__systemui__oplus_qs_base__android_common__OplusSystemUIQSBaseLib();
        if (clipProgressRect$vendor__oplus__packages__apps__systemui__oplus_qs_base__android_common__OplusSystemUIQSBaseLib.isEmpty()) {
            return;
        }
        float curProgressRadius$vendor__oplus__packages__apps__systemui__oplus_qs_base__android_common__OplusSystemUIQSBaseLib = this.seekBar.getCurProgressRadius$vendor__oplus__packages__apps__systemui__oplus_qs_base__android_common__OplusSystemUIQSBaseLib();
        float backgroundCornerWeight = this.seekBar.getBackgroundCornerWeight();
        if (this.shadowEdgeDrawable == null) {
            FluidGlassTileDrawable.FluidGlassStrokeParams qs_tile_stroke_params = FluidGlassTileDrawable.Companion.getQS_TILE_STROKE_PARAMS();
            COUIShadowEdgeDrawable cOUIShadowEdgeDrawable = new COUIShadowEdgeDrawable();
            cOUIShadowEdgeDrawable.setEdgeEnable(true);
            cOUIShadowEdgeDrawable.setShadowEnable(true);
            cOUIShadowEdgeDrawable.setCornerRadius(curProgressRadius$vendor__oplus__packages__apps__systemui__oplus_qs_base__android_common__OplusSystemUIQSBaseLib);
            cOUIShadowEdgeDrawable.setWeight(backgroundCornerWeight);
            cOUIShadowEdgeDrawable.setIsDarkMode(qs_tile_stroke_params.isDarkMode);
            cOUIShadowEdgeDrawable.setCornerType(qs_tile_stroke_params.getCornerType());
            cOUIShadowEdgeDrawable.setEdgeStyle(qs_tile_stroke_params.getEdgeStyle());
            cOUIShadowEdgeDrawable.setShadowStyle(qs_tile_stroke_params.getShadowStyle());
            cOUIShadowEdgeDrawable.setLineAlpha(qs_tile_stroke_params.getLineAlpha());
            cOUIShadowEdgeDrawable.setLineWidth(qs_tile_stroke_params.getLineWidth());
            cOUIShadowEdgeDrawable.setLineAngle(qs_tile_stroke_params.getLineAngle());
            cOUIShadowEdgeDrawable.setFadeAlpha(qs_tile_stroke_params.getFadeAlphaIn(), qs_tile_stroke_params.getFadeAlphaOut());
            cOUIShadowEdgeDrawable.setFadeWidthScale(qs_tile_stroke_params.getFadeWidthScale());
            this.shadowEdgeDrawable = cOUIShadowEdgeDrawable;
        }
        COUIShadowEdgeDrawable cOUIShadowEdgeDrawable2 = this.shadowEdgeDrawable;
        if (cOUIShadowEdgeDrawable2 != null) {
            cOUIShadowEdgeDrawable2.setBounds(clipProgressRect$vendor__oplus__packages__apps__systemui__oplus_qs_base__android_common__OplusSystemUIQSBaseLib);
        }
        this.inactivePath.rewind();
        this.clipProgressRect.set(clipProgressRect$vendor__oplus__packages__apps__systemui__oplus_qs_base__android_common__OplusSystemUIQSBaseLib);
        if (z) {
            float[] fArr = this.smoothCornerRadii;
            ArraysKt___ArraysJvmKt.fill(fArr, curProgressRadius$vendor__oplus__packages__apps__systemui__oplus_qs_base__android_common__OplusSystemUIQSBaseLib, 0, fArr.length);
            OplusPathAdapterCompatUtils.INSTANCE.addSmoothRoundRect(this.fluidGlassPathAdapter, this.clipProgressRect, this.smoothCornerRadii, Path.Direction.CW, backgroundCornerWeight);
        } else {
            this.inactivePath.addRoundRect(clipProgressRect$vendor__oplus__packages__apps__systemui__oplus_qs_base__android_common__OplusSystemUIQSBaseLib.left, clipProgressRect$vendor__oplus__packages__apps__systemui__oplus_qs_base__android_common__OplusSystemUIQSBaseLib.top, clipProgressRect$vendor__oplus__packages__apps__systemui__oplus_qs_base__android_common__OplusSystemUIQSBaseLib.right, clipProgressRect$vendor__oplus__packages__apps__systemui__oplus_qs_base__android_common__OplusSystemUIQSBaseLib.bottom, curProgressRadius$vendor__oplus__packages__apps__systemui__oplus_qs_base__android_common__OplusSystemUIQSBaseLib, curProgressRadius$vendor__oplus__packages__apps__systemui__oplus_qs_base__android_common__OplusSystemUIQSBaseLib, Path.Direction.CW);
        }
        Path path = this.inactivePath;
        int iSave = canvas.save();
        canvas.clipPath(path);
        try {
            COUIShadowEdgeDrawable cOUIShadowEdgeDrawable3 = this.shadowEdgeDrawable;
            if (cOUIShadowEdgeDrawable3 != null) {
                cOUIShadowEdgeDrawable3.draw(canvas);
            }
        } finally {
            canvas.restoreToCount(iSave);
        }
    }

    public final void updateColor() {
        this.seekBar.applyFluidGlassColor$vendor__oplus__packages__apps__systemui__oplus_qs_base__android_common__OplusSystemUIQSBaseLib(ColorStateList.valueOf(QsColorUtil.LIGHT_OS_QS_TILE_BG_INACTIVE_FLUID_GLASS_COLOR), ColorStateList.valueOf(QsColorUtil.QS_TILE_BG_INACTIVE_COLOR));
    }
}

package com.oplus.systemui.qs.base.widget.strokeshader;

import android.graphics.Canvas;
import android.graphics.Rect;
import com.oplus.posteffect.params.GradientStrokeLineParams;
import com.oplus.systemui.qs.base.widget.strokeshader.GradientStrokeShader;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public interface IStrokeShader {
    default void drawShader(Canvas canvas, Function0 function0) {
    }

    default GradientStrokeLineParams getStrokeLineParams() {
        return null;
    }

    default void setCorner(GradientStrokeShader.CornerType cornerType, float f, float f2) {
    }

    default void setStrokeBackground(Function0 function0) {
    }

    default void setStrokeEnable(boolean z) {
    }

    default void updatePaddingRect(Rect rect) {
    }
}

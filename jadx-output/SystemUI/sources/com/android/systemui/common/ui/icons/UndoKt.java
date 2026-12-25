package com.android.systemui.common.ui.icons;

import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.SolidColor;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.graphics.vector.PathBuilder;
import androidx.compose.ui.graphics.vector.VectorKt;
import androidx.compose.ui.unit.Dp;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class UndoKt {
    private static ImageVector _Undo;

    public static final ImageVector getUndo() {
        ImageVector imageVector = _Undo;
        if (imageVector != null) {
            return imageVector;
        }
        ImageVector.Builder builder = new ImageVector.Builder("Undo", Dp.m4514constructorimpl(24.0f), Dp.m4514constructorimpl(24.0f), 960.0f, 960.0f, 0L, 0, true, 96);
        SolidColor solidColor = new SolidColor(Color.Companion.m3018getBlack0d7_KjU());
        int defaultStrokeLineCap = VectorKt.getDefaultStrokeLineCap();
        int defaultStrokeLineJoin = VectorKt.getDefaultStrokeLineJoin();
        int defaultFillType = VectorKt.getDefaultFillType();
        PathBuilder pathBuilder = new PathBuilder();
        pathBuilder.moveTo(320.0f, 760.0f);
        pathBuilder.quadTo(303.0f, 760.0f, 291.5f, 748.5f);
        pathBuilder.quadTo(280.0f, 737.0f, 280.0f, 720.0f);
        pathBuilder.quadTo(280.0f, 703.0f, 291.5f, 691.5f);
        pathBuilder.quadTo(303.0f, 680.0f, 320.0f, 680.0f);
        pathBuilder.lineTo(564.0f, 680.0f);
        pathBuilder.quadTo(627.0f, 680.0f, 673.5f, 640.0f);
        pathBuilder.quadTo(720.0f, 600.0f, 720.0f, 540.0f);
        pathBuilder.quadTo(720.0f, 480.0f, 673.5f, 440.0f);
        pathBuilder.quadTo(627.0f, 400.0f, 564.0f, 400.0f);
        pathBuilder.lineTo(312.0f, 400.0f);
        pathBuilder.lineTo(388.0f, 476.0f);
        pathBuilder.quadTo(399.0f, 487.0f, 399.0f, 504.0f);
        pathBuilder.quadTo(399.0f, 521.0f, 388.0f, 532.0f);
        pathBuilder.quadTo(377.0f, 543.0f, 360.0f, 543.0f);
        pathBuilder.quadTo(343.0f, 543.0f, 332.0f, 532.0f);
        pathBuilder.lineTo(188.0f, 388.0f);
        pathBuilder.quadTo(182.0f, 382.0f, 179.5f, 375.0f);
        pathBuilder.quadTo(177.0f, 368.0f, 177.0f, 360.0f);
        pathBuilder.quadTo(177.0f, 352.0f, 179.5f, 345.0f);
        pathBuilder.quadTo(182.0f, 338.0f, 188.0f, 332.0f);
        pathBuilder.lineTo(332.0f, 188.0f);
        pathBuilder.quadTo(343.0f, 177.0f, 360.0f, 177.0f);
        pathBuilder.quadTo(377.0f, 177.0f, 388.0f, 188.0f);
        pathBuilder.quadTo(399.0f, 199.0f, 399.0f, 216.0f);
        pathBuilder.quadTo(399.0f, 233.0f, 388.0f, 244.0f);
        pathBuilder.lineTo(312.0f, 320.0f);
        pathBuilder.lineTo(564.0f, 320.0f);
        pathBuilder.quadTo(661.0f, 320.0f, 730.5f, 383.0f);
        pathBuilder.quadTo(800.0f, 446.0f, 800.0f, 540.0f);
        pathBuilder.quadTo(800.0f, 634.0f, 730.5f, 697.0f);
        pathBuilder.quadTo(661.0f, 760.0f, 564.0f, 760.0f);
        pathBuilder.lineTo(320.0f, 760.0f);
        pathBuilder.close();
        builder.m3327addPathoIyEayM(pathBuilder.getNodes(), defaultFillType, "", solidColor, 1.0f, null, 1.0f, 0.0f, defaultStrokeLineCap, defaultStrokeLineJoin, 4.0f, 0.0f, 1.0f, 0.0f);
        ImageVector imageVectorBuild = builder.build();
        _Undo = imageVectorBuild;
        imageVectorBuild.getClass();
        return imageVectorBuild;
    }
}

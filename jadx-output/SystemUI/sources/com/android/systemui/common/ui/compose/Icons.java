package com.android.systemui.common.ui.compose;

import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.SolidColor;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.graphics.vector.PathBuilder;
import androidx.compose.ui.graphics.vector.VectorKt;
import androidx.compose.ui.unit.Dp;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class Icons {
    public static final Icons INSTANCE = new Icons();
    private static ImageVector _ChevronRight;

    private static /* synthetic */ void get_ChevronRight$annotations() {
    }

    public final ImageVector getChevronRight() {
        ImageVector imageVector = _ChevronRight;
        if (imageVector != null) {
            return imageVector;
        }
        ImageVector.Builder builder = new ImageVector.Builder("ChevronRight", Dp.m4514constructorimpl(24.0f), Dp.m4514constructorimpl(24.0f), 960.0f, 960.0f, 0L, 0, true, 96);
        SolidColor solidColor = new SolidColor(Color.Companion.m3018getBlack0d7_KjU());
        int defaultStrokeLineCap = VectorKt.getDefaultStrokeLineCap();
        int defaultStrokeLineJoin = VectorKt.getDefaultStrokeLineJoin();
        int defaultFillType = VectorKt.getDefaultFillType();
        PathBuilder pathBuilder = new PathBuilder();
        pathBuilder.moveTo(472.0f, 480.0f);
        pathBuilder.lineTo(332.0f, 340.0f);
        pathBuilder.quadToRelative(-18.0f, -18.0f, -18.0f, -44.0f);
        pathBuilder.reflectiveQuadToRelative(18.0f, -44.0f);
        pathBuilder.quadToRelative(18.0f, -18.0f, 44.0f, -18.0f);
        pathBuilder.reflectiveQuadToRelative(44.0f, 18.0f);
        pathBuilder.lineToRelative(183.0f, 183.0f);
        pathBuilder.quadToRelative(9.0f, 9.0f, 14.0f, 21.0f);
        pathBuilder.reflectiveQuadToRelative(5.0f, 24.0f);
        pathBuilder.quadToRelative(0.0f, 12.0f, -5.0f, 24.0f);
        pathBuilder.reflectiveQuadToRelative(-14.0f, 21.0f);
        pathBuilder.lineTo(420.0f, 708.0f);
        pathBuilder.quadToRelative(-18.0f, 18.0f, -44.0f, 18.0f);
        pathBuilder.reflectiveQuadToRelative(-44.0f, -18.0f);
        pathBuilder.quadToRelative(-18.0f, -18.0f, -18.0f, -44.0f);
        pathBuilder.reflectiveQuadToRelative(18.0f, -44.0f);
        pathBuilder.lineToRelative(140.0f, -140.0f);
        pathBuilder.close();
        builder.m3327addPathoIyEayM(pathBuilder.getNodes(), defaultFillType, "", solidColor, 1.0f, null, 1.0f, 0.0f, defaultStrokeLineCap, defaultStrokeLineJoin, 4.0f, 0.0f, 1.0f, 0.0f);
        ImageVector imageVectorBuild = builder.build();
        _ChevronRight = imageVectorBuild;
        imageVectorBuild.getClass();
        return imageVectorBuild;
    }
}

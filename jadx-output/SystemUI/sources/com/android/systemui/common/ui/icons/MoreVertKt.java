package com.android.systemui.common.ui.icons;

import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.SolidColor;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.graphics.vector.PathBuilder;
import androidx.compose.ui.graphics.vector.VectorKt;
import androidx.compose.ui.unit.Dp;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class MoreVertKt {
    private static ImageVector _MoreVert;

    public static final ImageVector getMoreVert() {
        ImageVector imageVector = _MoreVert;
        if (imageVector != null) {
            return imageVector;
        }
        ImageVector.Builder builder = new ImageVector.Builder("MoreVert", Dp.m4514constructorimpl(24.0f), Dp.m4514constructorimpl(24.0f), 960.0f, 960.0f, 0L, 0, true, 96);
        SolidColor solidColor = new SolidColor(ColorKt.Color(4293454573L));
        int defaultStrokeLineCap = VectorKt.getDefaultStrokeLineCap();
        int defaultStrokeLineJoin = VectorKt.getDefaultStrokeLineJoin();
        int defaultFillType = VectorKt.getDefaultFillType();
        PathBuilder pathBuilder = new PathBuilder();
        pathBuilder.moveTo(480.0f, 800.0f);
        pathBuilder.quadToRelative(-33.0f, 0.0f, -56.5f, -23.5f);
        pathBuilder.reflectiveQuadTo(400.0f, 720.0f);
        pathBuilder.quadToRelative(0.0f, -33.0f, 23.5f, -56.5f);
        pathBuilder.reflectiveQuadTo(480.0f, 640.0f);
        pathBuilder.quadToRelative(33.0f, 0.0f, 56.5f, 23.5f);
        pathBuilder.reflectiveQuadTo(560.0f, 720.0f);
        pathBuilder.quadToRelative(0.0f, 33.0f, -23.5f, 56.5f);
        pathBuilder.reflectiveQuadTo(480.0f, 800.0f);
        pathBuilder.close();
        pathBuilder.moveTo(480.0f, 560.0f);
        pathBuilder.quadToRelative(-33.0f, 0.0f, -56.5f, -23.5f);
        pathBuilder.reflectiveQuadTo(400.0f, 480.0f);
        pathBuilder.quadToRelative(0.0f, -33.0f, 23.5f, -56.5f);
        pathBuilder.reflectiveQuadTo(480.0f, 400.0f);
        pathBuilder.quadToRelative(33.0f, 0.0f, 56.5f, 23.5f);
        pathBuilder.reflectiveQuadTo(560.0f, 480.0f);
        pathBuilder.quadToRelative(0.0f, 33.0f, -23.5f, 56.5f);
        pathBuilder.reflectiveQuadTo(480.0f, 560.0f);
        pathBuilder.close();
        pathBuilder.moveTo(480.0f, 320.0f);
        pathBuilder.quadToRelative(-33.0f, 0.0f, -56.5f, -23.5f);
        pathBuilder.reflectiveQuadTo(400.0f, 240.0f);
        pathBuilder.quadToRelative(0.0f, -33.0f, 23.5f, -56.5f);
        pathBuilder.reflectiveQuadTo(480.0f, 160.0f);
        pathBuilder.quadToRelative(33.0f, 0.0f, 56.5f, 23.5f);
        pathBuilder.reflectiveQuadTo(560.0f, 240.0f);
        pathBuilder.quadToRelative(0.0f, 33.0f, -23.5f, 56.5f);
        pathBuilder.reflectiveQuadTo(480.0f, 320.0f);
        pathBuilder.close();
        builder.m3327addPathoIyEayM(pathBuilder.getNodes(), defaultFillType, "", solidColor, 1.0f, null, 1.0f, 0.0f, defaultStrokeLineCap, defaultStrokeLineJoin, 4.0f, 0.0f, 1.0f, 0.0f);
        ImageVector imageVectorBuild = builder.build();
        _MoreVert = imageVectorBuild;
        imageVectorBuild.getClass();
        return imageVectorBuild;
    }

    private static /* synthetic */ void get_MoreVert$annotations() {
    }
}

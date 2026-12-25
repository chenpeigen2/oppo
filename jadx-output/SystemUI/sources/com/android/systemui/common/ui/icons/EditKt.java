package com.android.systemui.common.ui.icons;

import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.PathFillType;
import androidx.compose.ui.graphics.SolidColor;
import androidx.compose.ui.graphics.StrokeCap;
import androidx.compose.ui.graphics.StrokeJoin;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.graphics.vector.PathBuilder;
import androidx.compose.ui.unit.Dp;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class EditKt {
    private static ImageVector _Edit;

    public static final ImageVector getEdit() {
        ImageVector imageVector = _Edit;
        if (imageVector != null) {
            return imageVector;
        }
        ImageVector.Builder builder = new ImageVector.Builder("Edit", Dp.m4514constructorimpl(24.0f), Dp.m4514constructorimpl(24.0f), 960.0f, 960.0f, 0L, 0, false, 224);
        SolidColor solidColor = new SolidColor(ColorKt.Color(4293454573L));
        int iM3165getButtKaPHkGw = StrokeCap.Companion.m3165getButtKaPHkGw();
        int iM3170getMiterLxFBmk8 = StrokeJoin.Companion.m3170getMiterLxFBmk8();
        int iM3119getNonZeroRgk1Os = PathFillType.Companion.m3119getNonZeroRgk1Os();
        PathBuilder pathBuilder = new PathBuilder();
        pathBuilder.moveTo(160.0f, 840.0f);
        pathBuilder.quadToRelative(-17.0f, 0.0f, -28.5f, -11.5f);
        pathBuilder.reflectiveQuadTo(120.0f, 800.0f);
        pathBuilder.verticalLineToRelative(-97.0f);
        pathBuilder.quadToRelative(0.0f, -16.0f, 6.0f, -30.5f);
        pathBuilder.reflectiveQuadToRelative(17.0f, -25.5f);
        pathBuilder.lineToRelative(505.0f, -504.0f);
        pathBuilder.quadToRelative(12.0f, -11.0f, 26.5f, -17.0f);
        pathBuilder.reflectiveQuadToRelative(30.5f, -6.0f);
        pathBuilder.quadToRelative(16.0f, 0.0f, 31.0f, 6.0f);
        pathBuilder.reflectiveQuadToRelative(26.0f, 18.0f);
        pathBuilder.lineToRelative(55.0f, 56.0f);
        pathBuilder.quadToRelative(12.0f, 11.0f, 17.5f, 26.0f);
        pathBuilder.reflectiveQuadToRelative(5.5f, 30.0f);
        pathBuilder.quadToRelative(0.0f, 16.0f, -5.5f, 30.5f);
        pathBuilder.reflectiveQuadTo(817.0f, 313.0f);
        pathBuilder.lineTo(313.0f, 817.0f);
        pathBuilder.quadToRelative(-11.0f, 11.0f, -25.5f, 17.0f);
        pathBuilder.reflectiveQuadToRelative(-30.5f, 6.0f);
        pathBuilder.horizontalLineToRelative(-97.0f);
        pathBuilder.close();
        pathBuilder.moveToRelative(544.0f, -528.0f);
        pathBuilder.lineToRelative(56.0f, -56.0f);
        pathBuilder.lineToRelative(-56.0f, -56.0f);
        pathBuilder.lineToRelative(-56.0f, 56.0f);
        pathBuilder.lineToRelative(56.0f, 56.0f);
        pathBuilder.close();
        builder.m3327addPathoIyEayM(pathBuilder.getNodes(), iM3119getNonZeroRgk1Os, "", solidColor, 1.0f, null, 1.0f, 1.0f, iM3165getButtKaPHkGw, iM3170getMiterLxFBmk8, 1.0f, 0.0f, 1.0f, 0.0f);
        ImageVector imageVectorBuild = builder.build();
        _Edit = imageVectorBuild;
        imageVectorBuild.getClass();
        return imageVectorBuild;
    }
}

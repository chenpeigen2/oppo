package androidx.compose.material3;

import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.shape.CornerSize;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material3.tokens.ButtonGroupSmallTokens;
import androidx.compose.material3.tokens.ConnectedButtonGroupSmallTokens;
import androidx.compose.material3.tokens.ShapeTokens;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.ui.graphics.Shape;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class ButtonGroupDefaults {
    public static final ButtonGroupDefaults INSTANCE = new ButtonGroupDefaults();
    private static final Arrangement.Horizontal HorizontalArrangement = Arrangement.INSTANCE.m384spacedBy0680j_4(ButtonGroupSmallTokens.INSTANCE.m1968getBetweenSpaceD9Ej5fM());
    public static final float ConnectedSpaceBetween = ConnectedButtonGroupSmallTokens.INSTANCE.m2116getBetweenSpaceD9Ej5fM();
    private static final RoundedCornerShape connectedButtonCheckedShape = ShapeTokens.INSTANCE.getCornerFull();

    /* JADX WARN: Removed duplicated region for block: B:100:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x01aa  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x01b6  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x01bf  */
    /* JADX WARN: Removed duplicated region for block: B:110:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00bb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void OverflowIndicator(androidx.compose.material3.ButtonGroupMenuState r20, androidx.compose.ui.Modifier r21, boolean r22, androidx.compose.ui.graphics.Shape r23, androidx.compose.material3.IconButtonColors r24, androidx.compose.foundation.interaction.MutableInteractionSource r25, androidx.compose.runtime.Composer r26, int r27, int r28) {
        /*
            Method dump skipped, instructions count: 477
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material3.ButtonGroupDefaults.OverflowIndicator(androidx.compose.material3.ButtonGroupMenuState, androidx.compose.ui.Modifier, boolean, androidx.compose.ui.graphics.Shape, androidx.compose.material3.IconButtonColors, androidx.compose.foundation.interaction.MutableInteractionSource, androidx.compose.runtime.Composer, int, int):void");
    }

    public final ToggleButtonShapes connectedLeadingButtonShapes(Shape shape, Shape shape2, Shape shape3, Composer composer, int i, int i2) {
        if ((i2 & 1) != 0) {
            shape = getConnectedLeadingButtonShape(composer, (i >> 9) & 14);
        }
        if ((i2 & 2) != 0) {
            shape2 = getConnectedLeadingButtonPressShape(composer, (i >> 9) & 14);
        }
        if ((i2 & 4) != 0) {
            shape3 = connectedButtonCheckedShape;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1795302403, i, -1, "androidx.compose.material3.ButtonGroupDefaults.connectedLeadingButtonShapes (ButtonGroup.kt:366)");
        }
        ToggleButtonShapes toggleButtonShapes = new ToggleButtonShapes(shape, shape2, shape3);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return toggleButtonShapes;
    }

    public final ToggleButtonShapes connectedMiddleButtonShapes(Shape shape, Shape shape2, Shape shape3, Composer composer, int i, int i2) {
        if ((i2 & 1) != 0) {
            shape = ShapeDefaults.INSTANCE.getSmall();
        }
        if ((i2 & 2) != 0) {
            shape2 = getConnectedMiddleButtonPressShape(composer, (i >> 9) & 14);
        }
        if ((i2 & 4) != 0) {
            shape3 = connectedButtonCheckedShape;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-669854558, i, -1, "androidx.compose.material3.ButtonGroupDefaults.connectedMiddleButtonShapes (ButtonGroup.kt:378)");
        }
        ToggleButtonShapes toggleButtonShapes = new ToggleButtonShapes(shape, shape2, shape3);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return toggleButtonShapes;
    }

    public final ToggleButtonShapes connectedTrailingButtonShapes(Shape shape, Shape shape2, Shape shape3, Composer composer, int i, int i2) {
        if ((i2 & 1) != 0) {
            shape = getConnectedTrailingButtonShape(composer, (i >> 9) & 14);
        }
        if ((i2 & 2) != 0) {
            shape2 = getConnectedTrailingButtonPressShape(composer, (i >> 9) & 14);
        }
        if ((i2 & 4) != 0) {
            shape3 = connectedButtonCheckedShape;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1136219689, i, -1, "androidx.compose.material3.ButtonGroupDefaults.connectedTrailingButtonShapes (ButtonGroup.kt:387)");
        }
        ToggleButtonShapes toggleButtonShapes = new ToggleButtonShapes(shape, shape2, shape3);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return toggleButtonShapes;
    }

    public final RoundedCornerShape getConnectedButtonCheckedShape() {
        return connectedButtonCheckedShape;
    }

    public final Shape getConnectedLeadingButtonPressShape(Composer composer, int i) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1457991935, i, -1, "androidx.compose.material3.ButtonGroupDefaults.<get-connectedLeadingButtonPressShape> (ButtonGroup.kt:322)");
        }
        ShapeDefaults shapeDefaults = ShapeDefaults.INSTANCE;
        CornerSize cornerFull$material3 = shapeDefaults.getCornerFull$material3();
        CornerSize cornerFull$material32 = shapeDefaults.getCornerFull$material3();
        ConnectedButtonGroupSmallTokens connectedButtonGroupSmallTokens = ConnectedButtonGroupSmallTokens.INSTANCE;
        RoundedCornerShape roundedCornerShape = new RoundedCornerShape(cornerFull$material3, connectedButtonGroupSmallTokens.getPressedInnerCornerCornerSize(), connectedButtonGroupSmallTokens.getPressedInnerCornerCornerSize(), cornerFull$material32);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return roundedCornerShape;
    }

    public final Shape getConnectedLeadingButtonShape(Composer composer, int i) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1246076717, i, -1, "androidx.compose.material3.ButtonGroupDefaults.<get-connectedLeadingButtonShape> (ButtonGroup.kt:311)");
        }
        ShapeDefaults shapeDefaults = ShapeDefaults.INSTANCE;
        CornerSize cornerFull$material3 = shapeDefaults.getCornerFull$material3();
        CornerSize cornerFull$material32 = shapeDefaults.getCornerFull$material3();
        ConnectedButtonGroupSmallTokens connectedButtonGroupSmallTokens = ConnectedButtonGroupSmallTokens.INSTANCE;
        RoundedCornerShape roundedCornerShape = new RoundedCornerShape(cornerFull$material3, connectedButtonGroupSmallTokens.getInnerCornerCornerSize(), connectedButtonGroupSmallTokens.getInnerCornerCornerSize(), cornerFull$material32);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return roundedCornerShape;
    }

    public final Shape getConnectedMiddleButtonPressShape(Composer composer, int i) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-285671115, i, -1, "androidx.compose.material3.ButtonGroupDefaults.<get-connectedMiddleButtonPressShape> (ButtonGroup.kt:357)");
        }
        RoundedCornerShape RoundedCornerShape = RoundedCornerShapeKt.RoundedCornerShape(ConnectedButtonGroupSmallTokens.INSTANCE.getPressedInnerCornerCornerSize());
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return RoundedCornerShape;
    }

    /* renamed from: getConnectedSpaceBetween-D9Ej5fM, reason: not valid java name */
    public final float m1120getConnectedSpaceBetweenD9Ej5fM() {
        return ConnectedSpaceBetween;
    }

    public final Shape getConnectedTrailingButtonPressShape(Composer composer, int i) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-52557273, i, -1, "androidx.compose.material3.ButtonGroupDefaults.<get-connectedTrailingButtonPressShape> (ButtonGroup.kt:344)");
        }
        ShapeDefaults shapeDefaults = ShapeDefaults.INSTANCE;
        CornerSize cornerFull$material3 = shapeDefaults.getCornerFull$material3();
        CornerSize cornerFull$material32 = shapeDefaults.getCornerFull$material3();
        ConnectedButtonGroupSmallTokens connectedButtonGroupSmallTokens = ConnectedButtonGroupSmallTokens.INSTANCE;
        RoundedCornerShape roundedCornerShape = new RoundedCornerShape(connectedButtonGroupSmallTokens.getPressedInnerCornerCornerSize(), cornerFull$material3, cornerFull$material32, connectedButtonGroupSmallTokens.getPressedInnerCornerCornerSize());
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return roundedCornerShape;
    }

    public final Shape getConnectedTrailingButtonShape(Composer composer, int i) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-2057653407, i, -1, "androidx.compose.material3.ButtonGroupDefaults.<get-connectedTrailingButtonShape> (ButtonGroup.kt:333)");
        }
        ShapeDefaults shapeDefaults = ShapeDefaults.INSTANCE;
        CornerSize cornerFull$material3 = shapeDefaults.getCornerFull$material3();
        CornerSize cornerFull$material32 = shapeDefaults.getCornerFull$material3();
        ConnectedButtonGroupSmallTokens connectedButtonGroupSmallTokens = ConnectedButtonGroupSmallTokens.INSTANCE;
        RoundedCornerShape roundedCornerShape = new RoundedCornerShape(connectedButtonGroupSmallTokens.getInnerCornerCornerSize(), cornerFull$material3, cornerFull$material32, connectedButtonGroupSmallTokens.getInnerCornerCornerSize());
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return roundedCornerShape;
    }

    public final float getExpandedRatio() {
        return 0.15f;
    }

    public final Arrangement.Horizontal getHorizontalArrangement() {
        return HorizontalArrangement;
    }
}

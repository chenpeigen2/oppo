package com.android.systemui.shade.ui.composable;

import android.content.Context;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.res.PrimitiveResources_androidKt;
import com.android.compose.animation.scene.ElementKey;
import com.android.compose.animation.scene.LowestZIndexContentPicker;
import com.android.systemui.R;
import com.android.systemui.shade.ui.ShadeColors;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class OverlayShade {
    public static final OverlayShade INSTANCE = new OverlayShade();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Colors {
        public static final Colors INSTANCE = new Colors();

        public final long getScrimBackground(Composer composer, int i) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1920836461, i, -1, "com.android.systemui.shade.ui.composable.OverlayShade.Colors.<get-ScrimBackground> (OverlayShade.kt:230)");
            }
            long jColor = ColorKt.Color(ShadeColors.shadePanelScrimBehind((Context) composer.consume(AndroidCompositionLocals_androidKt.getLocalContext())));
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            return jColor;
        }

        /* renamed from: panelBackground-XeAY9LY, reason: not valid java name */
        public final long m6669panelBackgroundXeAY9LY(boolean z, Composer composer, int i) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2048423756, i, -1, "com.android.systemui.shade.ui.composable.OverlayShade.Colors.panelBackground (OverlayShade.kt:234)");
            }
            long jColor = ColorKt.Color(ShadeColors.shadePanel((Context) composer.consume(AndroidCompositionLocals_androidKt.getLocalContext()), z, false));
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            return jColor;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Dimensions {
        public static final Dimensions INSTANCE = new Dimensions();

        public final float getPanelCornerRadius(Composer composer, int i) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(774564443, i, -1, "com.android.systemui.shade.ui.composable.OverlayShade.Dimensions.<get-PanelCornerRadius> (OverlayShade.kt:249)");
            }
            float fDimensionResource = PrimitiveResources_androidKt.dimensionResource(R.dimen.overlay_shade_panel_shape_radius, composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            return fDimensionResource;
        }

        public final float getPanelPaddingHorizontal(Composer composer, int i) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(333434755, i, -1, "com.android.systemui.shade.ui.composable.OverlayShade.Dimensions.<get-PanelPaddingHorizontal> (OverlayShade.kt:254)");
            }
            float fDimensionResource = PrimitiveResources_androidKt.dimensionResource(R.dimen.shade_panel_margin_horizontal, composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            return fDimensionResource;
        }

        public final float getPanelWidth(Composer composer, int i) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1285324443, i, -1, "com.android.systemui.shade.ui.composable.OverlayShade.Dimensions.<get-PanelWidth> (OverlayShade.kt:257)");
            }
            float fDimensionResource = PrimitiveResources_androidKt.dimensionResource(R.dimen.shade_panel_width, composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            return fDimensionResource;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Elements {
        public static final Elements INSTANCE = new Elements();
        private static final ElementKey Scrim = new ElementKey("OverlayShadeScrim", null, LowestZIndexContentPicker.INSTANCE, false, 10, null);

        public final ElementKey getScrim() {
            return Scrim;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0041  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.android.mechanics.behavior.VerticalExpandContainerSpec rememberShadeExpansionMotion(boolean r16, androidx.compose.runtime.Composer r17, int r18) {
        /*
            r15 = this;
            r0 = r16
            r1 = r17
            r2 = r18
            boolean r3 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r3 == 0) goto L15
            r3 = -1
            java.lang.String r4 = "com.android.systemui.shade.ui.composable.OverlayShade.rememberShadeExpansionMotion (OverlayShade.kt:261)"
            r5 = 1260515836(0x4b21f1fc, float:1.0613244E7)
            androidx.compose.runtime.ComposerKt.traceEventStart(r5, r2, r3, r4)
        L15:
            com.android.systemui.shade.ui.composable.OverlayShade$Dimensions r3 = com.android.systemui.shade.ui.composable.OverlayShade.Dimensions.INSTANCE
            r4 = 6
            float r3 = r3.getPanelCornerRadius(r1, r4)
            boolean r5 = r1.changed(r3)
            r6 = r2 & 14
            r6 = r6 ^ r4
            r7 = 4
            if (r6 <= r7) goto L2c
            boolean r6 = r1.changed(r0)
            if (r6 != 0) goto L2f
        L2c:
            r2 = r2 & r4
            if (r2 != r7) goto L31
        L2f:
            r2 = 1
            goto L32
        L31:
            r2 = 0
        L32:
            r2 = r2 | r5
            java.lang.Object r4 = r1.rememberedValue()
            if (r2 != 0) goto L41
            androidx.compose.runtime.Composer$Companion r2 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r2 = r2.getEmpty()
            if (r4 != r2) goto La0
        L41:
            com.android.mechanics.behavior.VerticalExpandContainerSpec r4 = new com.android.mechanics.behavior.VerticalExpandContainerSpec
            r2 = r0 ^ 1
            com.android.mechanics.behavior.VerticalExpandContainerSpec$Companion$Defaults r5 = com.android.mechanics.behavior.VerticalExpandContainerSpec.Companion.Defaults.INSTANCE
            float r6 = r5.m5170getMinRadiusD9Ej5fM()
            float r7 = r5.m5173getVisibleHeightD9Ej5fM()
            float r8 = r5.getPreDetachRatio()
            if (r0 != 0) goto L5d
            r9 = 1077936128(0x40400000, float:3.0)
            float r9 = r9 * r3
            float r9 = androidx.compose.ui.unit.Dp.m4514constructorimpl(r9)
            goto L61
        L5d:
            float r9 = r5.m5168getDetachHeightD9Ej5fM()
        L61:
            if (r0 != 0) goto L6b
            r0 = 1073741824(0x40000000, float:2.0)
            float r0 = r0 * r3
            float r0 = androidx.compose.ui.unit.Dp.m4514constructorimpl(r0)
            goto L6f
        L6b:
            float r0 = r5.m5166getAttachHeightD9Ej5fM()
        L6f:
            float r10 = r5.m5174getWidthOffsetD9Ej5fM()
            long r11 = r5.m5167getAttachSpringXm82nJY()
            long r13 = r5.m5169getDetachSpringXm82nJY()
            r15 = r13
            long r13 = r5.m5171getOpacitySpringXm82nJY()
            r4.<init>()
            r4.isFloating = r2
            r4.minRadius = r6
            r4.radius = r3
            r4.visibleHeight = r7
            r4.preDetachRatio = r8
            r4.detachHeight = r9
            r4.attachHeight = r0
            r4.widthOffset = r10
            r4.attachSpring = r11
            r2 = r15
            r4.detachSpring = r2
            r4.opacitySpring = r13
            java.lang.invoke.VarHandle.storeStoreFence()
            r1.updateRememberedValue(r4)
        La0:
            com.android.mechanics.behavior.VerticalExpandContainerSpec r4 = (com.android.mechanics.behavior.VerticalExpandContainerSpec) r4
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto Lab
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        Lab:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.shade.ui.composable.OverlayShade.rememberShadeExpansionMotion(boolean, androidx.compose.runtime.Composer, int):com.android.mechanics.behavior.VerticalExpandContainerSpec");
    }
}

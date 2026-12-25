package androidx.compose.foundation.contextmenu;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class ContextMenuUi_androidKt {
    public static final ContextMenuColors computeContextMenuColors(int i, int i2, Composer composer, int i3) throws Resources.NotFoundException {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1689505294, i3, -1, "androidx.compose.foundation.contextmenu.computeContextMenuColors (ContextMenuUi.android.kt:41)");
        }
        Context context = (Context) composer.consume(AndroidCompositionLocals_androidKt.getLocalContext());
        boolean zChanged = composer.changed((Configuration) composer.consume(AndroidCompositionLocals_androidKt.getLocalConfiguration())) | composer.changed(context);
        Object objRememberedValue = composer.rememberedValue();
        if (zChanged || objRememberedValue == Composer.Companion.getEmpty()) {
            long jM207getBackgroundColor0d7_KjU = ContextMenuUiKt.getDefaultContextMenuColors().m207getBackgroundColor0d7_KjU();
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(i, new int[]{R.attr.colorBackground});
            int iM3041toArgb8_81llA = ColorKt.m3041toArgb8_81llA(jM207getBackgroundColor0d7_KjU);
            int color = typedArrayObtainStyledAttributes.getColor(0, iM3041toArgb8_81llA);
            typedArrayObtainStyledAttributes.recycle();
            if (color != iM3041toArgb8_81llA) {
                jM207getBackgroundColor0d7_KjU = ColorKt.Color(color);
            }
            long j = jM207getBackgroundColor0d7_KjU;
            TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(i2, new int[]{R.attr.textColorPrimary});
            ColorStateList colorStateList = typedArrayObtainStyledAttributes2.getColorStateList(0);
            typedArrayObtainStyledAttributes2.recycle();
            long jM211getTextColor0d7_KjU = ContextMenuUiKt.getDefaultContextMenuColors().m211getTextColor0d7_KjU();
            int iM3041toArgb8_81llA2 = ColorKt.m3041toArgb8_81llA(jM211getTextColor0d7_KjU);
            Integer numValueOf = colorStateList != null ? Integer.valueOf(colorStateList.getColorForState(new int[]{R.attr.state_enabled}, iM3041toArgb8_81llA2)) : null;
            if (numValueOf != null && numValueOf.intValue() != iM3041toArgb8_81llA2) {
                jM211getTextColor0d7_KjU = ColorKt.Color(numValueOf.intValue());
            }
            long j2 = jM211getTextColor0d7_KjU;
            long jM209getDisabledTextColor0d7_KjU = ContextMenuUiKt.getDefaultContextMenuColors().m209getDisabledTextColor0d7_KjU();
            int iM3041toArgb8_81llA3 = ColorKt.m3041toArgb8_81llA(jM209getDisabledTextColor0d7_KjU);
            Integer numValueOf2 = colorStateList != null ? Integer.valueOf(colorStateList.getColorForState(new int[]{-16842910}, iM3041toArgb8_81llA3)) : null;
            if (numValueOf2 != null && numValueOf2.intValue() != iM3041toArgb8_81llA3) {
                jM209getDisabledTextColor0d7_KjU = ColorKt.Color(numValueOf2.intValue());
            }
            long j3 = jM209getDisabledTextColor0d7_KjU;
            Object contextMenuColors = new ContextMenuColors(j, j2, j2, j3, j3);
            composer.updateRememberedValue(contextMenuColors);
            objRememberedValue = contextMenuColors;
        }
        ContextMenuColors contextMenuColors2 = (ContextMenuColors) objRememberedValue;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return contextMenuColors2;
    }

    public static final ContextMenuColors computeContextMenuColors(Composer composer, int i) throws Resources.NotFoundException {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1428061410, i, -1, "androidx.compose.foundation.contextmenu.computeContextMenuColors (ContextMenuUi.android.kt:32)");
        }
        ContextMenuColors contextMenuColorsComputeContextMenuColors = computeContextMenuColors(R.style.Widget.PopupMenu, R.style.TextAppearance.Widget.PopupMenu.Large, composer, 54);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return contextMenuColorsComputeContextMenuColors;
    }
}

package com.android.systemui.shade.ui.composable;

import android.content.res.Configuration;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.State;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import com.android.compose.animation.scene.ContentScope;
import com.android.systemui.shade.ui.viewmodel.ShadeHeaderViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class ShadeHeaderKt$$ExternalSyntheticLambda9 implements Function3 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ ContentScope f$0;
    public /* synthetic */ ShadeHeaderViewModel f$1;
    public /* synthetic */ long f$2;
    public /* synthetic */ State f$3;

    public /* synthetic */ ShadeHeaderKt$$ExternalSyntheticLambda9(int i) {
        this.$r8$classId = i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r16v13, types: [androidx.compose.ui.Modifier] */
    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        switch (this.$r8$classId) {
            case 0:
                ContentScope contentScope = this.f$0;
                ShadeHeaderViewModel shadeHeaderViewModel = this.f$1;
                long j = this.f$2;
                State state = this.f$3;
                RowScope rowScope = (RowScope) obj;
                Composer composer = (Composer) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                if ((iIntValue & 6) == 0) {
                    iIntValue |= composer.changed(rowScope) ? 4 : 2;
                }
                int i = iIntValue;
                if (composer.shouldExecute((i & 19) != 18, i & 1)) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-498280379, i, -1, "com.android.systemui.shade.ui.composable.ExpandedShadeHeader.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ShadeHeader.kt:347)");
                    }
                    ShadeHeaderKt.StatusIcons(contentScope, shadeHeaderViewModel, ((Boolean) state.getValue()).booleanValue(), ColorKt.m3041toArgb8_81llA(j), ColorKt.m3041toArgb8_81llA(ShadeHeader$Colors.INSTANCE.getInverseTextColor(composer, 6)), rowScope.weight(PaddingKt.m468paddingqDBjuR0$default(Modifier.Companion, 0.0f, 0.0f, ((Density) composer.consume(CompositionLocalsKt.getLocalDensity())).mo234toDpGaN1DYA(TextUnitKt.getSp(3)), 0.0f, 11, null), 1.0f, false), composer, 0);
                    ShadeHeaderKt.m6676BatteryInfoFHprtrg(shadeHeaderViewModel, true, true, null, j, null, composer, 432, 40);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                } else {
                    composer.skipToGroupEnd();
                }
                break;
            default:
                ContentScope contentScope2 = this.f$0;
                ShadeHeaderViewModel shadeHeaderViewModel2 = this.f$1;
                long j2 = this.f$2;
                State state2 = this.f$3;
                RowScope rowScope2 = (RowScope) obj;
                Composer composer2 = (Composer) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                if ((iIntValue2 & 6) == 0) {
                    iIntValue2 |= composer2.changed(rowScope2) ? 4 : 2;
                }
                int i2 = iIntValue2;
                if (composer2.shouldExecute((i2 & 19) != 18, i2 & 1)) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1055639561, i2, -1, "com.android.systemui.shade.ui.composable.CollapsedShadeHeader.<anonymous>.<anonymous>.<anonymous> (ShadeHeader.kt:258)");
                    }
                    float fMo234toDpGaN1DYA = ((Density) composer2.consume(CompositionLocalsKt.getLocalDensity())).mo234toDpGaN1DYA(TextUnitKt.getSp(3));
                    boolean zBooleanValue = ((Boolean) state2.getValue()).booleanValue();
                    int iM3041toArgb8_81llA = ColorKt.m3041toArgb8_81llA(j2);
                    int iM3041toArgb8_81llA2 = ColorKt.m3041toArgb8_81llA(ShadeHeader$Colors.INSTANCE.getInverseTextColor(composer2, 6));
                    Modifier.Companion companion = Modifier.Companion;
                    ShadeHeaderKt.StatusIcons(contentScope2, shadeHeaderViewModel2, zBooleanValue, iM3041toArgb8_81llA, iM3041toArgb8_81llA2, rowScope2.weight(PaddingKt.m468paddingqDBjuR0$default(companion, 0.0f, 0.0f, fMo234toDpGaN1DYA, 0.0f, 11, null), 1.0f, false), composer2, 0);
                    ShadeHeaderKt.m6676BatteryInfoFHprtrg(shadeHeaderViewModel2, true, ((Boolean) state2.getValue()).booleanValue(), ((Configuration) composer2.consume(AndroidCompositionLocals_androidKt.getLocalConfiguration())).equals((Object) 1) ? PaddingKt.m466paddingVpY3zN4$default(companion, 0.0f, Dp.m4514constructorimpl(8.0f), 1, null) : companion, j2, null, composer2, 48, 32);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                } else {
                    composer2.skipToGroupEnd();
                }
                break;
        }
        return Unit.INSTANCE;
    }
}

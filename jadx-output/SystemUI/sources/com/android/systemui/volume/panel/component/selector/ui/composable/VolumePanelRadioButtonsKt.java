package com.android.systemui.volume.panel.component.selector.ui.composable;

import androidx.compose.foundation.layout.RowScope;
import androidx.compose.material3.ContentColorKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.ProvidedValue;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.graphics.Color;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public abstract class VolumePanelRadioButtonsKt {
    private static final Function3 Empty = ComposableSingletons$VolumePanelRadioButtonsKt.INSTANCE.getLambda$1445654965$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core();

    public static Unit $r8$lambda$19s3oxluxzFF9rUSyJLLcY7FpqM(List list, int i, VolumePanelRadioButtonBarColors volumePanelRadioButtonBarColors, VolumePanelRadioButtonBarScopeImpl volumePanelRadioButtonBarScopeImpl, RowScope rowScope, Composer composer, int i2) {
        if ((i2 & 6) == 0) {
            i2 |= composer.changed(rowScope) ? 4 : 2;
        }
        int i3 = 1;
        if (composer.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(246403073, i2, -1, "com.android.systemui.volume.panel.component.selector.ui.composable.VolumePanelRadioButtonBar.<anonymous>.<anonymous>.<anonymous> (VolumePanelRadioButtons.kt:167)");
            }
            if (((Item) list.get(i)).getIcon() != Empty) {
                composer.startReplaceGroup(494950853);
                ProvidedValue providedValueProvides = ContentColorKt.getLocalContentColor().provides(Color.m2994boximpl(i == volumePanelRadioButtonBarScopeImpl.getSelectedIndex() ? volumePanelRadioButtonBarColors.m6940getSelectedLabelColor0d7_KjU() : volumePanelRadioButtonBarColors.m6938getLabelColor0d7_KjU()));
                VolumePanelRadioButtonsKt$$ExternalSyntheticLambda4 volumePanelRadioButtonsKt$$ExternalSyntheticLambda4 = new VolumePanelRadioButtonsKt$$ExternalSyntheticLambda4(i3);
                volumePanelRadioButtonsKt$$ExternalSyntheticLambda4.f$0 = list;
                volumePanelRadioButtonsKt$$ExternalSyntheticLambda4.f$1 = i;
                volumePanelRadioButtonsKt$$ExternalSyntheticLambda4.f$2 = rowScope;
                VarHandle.storeStoreFence();
                CompositionLocalKt.CompositionLocalProvider(providedValueProvides, ComposableLambdaKt.rememberComposableLambda(-322520890, true, volumePanelRadioButtonsKt$$ExternalSyntheticLambda4, composer, 54), composer, 56);
            } else {
                composer.startReplaceGroup(487267937);
            }
            composer.endReplaceGroup();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:139:0x0267  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x02fc  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x0403  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x040b  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x0464  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x0660  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x066f  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x04e7 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:232:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x00fd  */
    /* JADX WARN: Type inference failed for: r10v21 */
    /* JADX WARN: Type inference failed for: r10v22, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r10v25 */
    /* JADX WARN: Type inference failed for: r13v18, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r13v19, types: [com.android.systemui.volume.panel.component.selector.ui.composable.VolumePanelRadioButtonsKt$$ExternalSyntheticLambda3, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r13v20 */
    /* JADX WARN: Type inference failed for: r14v2 */
    /* JADX WARN: Type inference failed for: r14v3, types: [androidx.compose.runtime.Composer] */
    /* JADX WARN: Type inference failed for: r14v4 */
    /* JADX WARN: Type inference failed for: r14v5 */
    /* JADX WARN: Type inference failed for: r44v0, types: [java.lang.Object, kotlin.jvm.functions.Function1] */
    /* renamed from: VolumePanelRadioButtonBar-cjTkxnM, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m6947VolumePanelRadioButtonBarcjTkxnM(androidx.compose.ui.Modifier r37, float r38, float r39, float r40, androidx.compose.foundation.shape.CornerSize r41, androidx.compose.foundation.shape.CornerSize r42, com.android.systemui.volume.panel.component.selector.ui.composable.VolumePanelRadioButtonBarColors r43, kotlin.jvm.functions.Function1 r44, androidx.compose.runtime.Composer r45, int r46, int r47) {
        /*
            Method dump skipped, instructions count: 1681
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.volume.panel.component.selector.ui.composable.VolumePanelRadioButtonsKt.m6947VolumePanelRadioButtonBarcjTkxnM(androidx.compose.ui.Modifier, float, float, float, androidx.compose.foundation.shape.CornerSize, androidx.compose.foundation.shape.CornerSize, com.android.systemui.volume.panel.component.selector.ui.composable.VolumePanelRadioButtonBarColors, kotlin.jvm.functions.Function1, androidx.compose.runtime.Composer, int, int):void");
    }
}

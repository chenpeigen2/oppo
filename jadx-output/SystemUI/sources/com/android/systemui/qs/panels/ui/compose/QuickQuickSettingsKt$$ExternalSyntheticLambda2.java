package com.android.systemui.qs.panels.ui.compose;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import com.android.compose.animation.scene.ContentScope;
import com.android.compose.animation.scene.ElementKey;
import com.android.systemui.qs.panels.shared.model.SizedTile;
import com.android.systemui.qs.panels.ui.viewmodel.QuickQuickSettingsViewModel;
import com.android.systemui.qs.panels.ui.viewmodel.TileViewModel;
import com.android.systemui.qs.shared.ui.QuickSettings$Elements;
import com.heytap.accessory.constant.FastPairConstants;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function7;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class QuickQuickSettingsKt$$ExternalSyntheticLambda2 implements Function7 {
    public /* synthetic */ List f$0;
    public /* synthetic */ ContentScope f$1;
    public /* synthetic */ List f$2;
    public /* synthetic */ int f$3;
    public /* synthetic */ QuickQuickSettingsViewModel f$4;
    public /* synthetic */ State f$5;
    public /* synthetic */ CoroutineScope f$6;
    public /* synthetic */ Function0 f$7;

    @Override // kotlin.jvm.functions.Function7
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7) {
        int i;
        List list = this.f$0;
        ContentScope contentScope = this.f$1;
        List list2 = this.f$2;
        int i2 = this.f$3;
        QuickQuickSettingsViewModel quickQuickSettingsViewModel = this.f$4;
        State state = this.f$5;
        CoroutineScope coroutineScope = this.f$6;
        Function0 function0 = this.f$7;
        int iIntValue = ((Integer) obj2).intValue();
        int iIntValue2 = ((Integer) obj3).intValue();
        boolean zBooleanValue = ((Boolean) obj4).booleanValue();
        boolean zBooleanValue2 = ((Boolean) obj5).booleanValue();
        Composer composer = (Composer) obj6;
        int iIntValue3 = ((Integer) obj7).intValue();
        if ((iIntValue3 & 48) == 0) {
            i = (composer.changed(iIntValue) ? 32 : 16) | iIntValue3;
        } else {
            i = iIntValue3;
        }
        if ((iIntValue3 & 384) == 0) {
            i |= composer.changed(iIntValue2) ? 256 : 128;
        }
        if ((iIntValue3 & 3072) == 0) {
            i |= composer.changed(zBooleanValue) ? 2048 : 1024;
        }
        if ((iIntValue3 & 24576) == 0) {
            i |= composer.changed(zBooleanValue2) ? FastPairConstants.PAIR_TYPE_BR_EDR_IN_PAIR : 8192;
        }
        if (composer.shouldExecute((74897 & i) != 74896, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1384616666, i, -1, "com.android.systemui.qs.panels.ui.compose.QuickQuickSettings.<anonymous>.<anonymous> (QuickQuickSettings.kt:64)");
            }
            SizedTile sizedTile = (SizedTile) list.get(iIntValue);
            ElementKey elementKey = QuickSettings$Elements.INSTANCE.toElementKey(((TileViewModel) sizedTile.getTile()).getSpec());
            Modifier.Companion companion = Modifier.Companion;
            QuickQuickSettingsKt$$ExternalSyntheticLambda4 quickQuickSettingsKt$$ExternalSyntheticLambda4 = new QuickQuickSettingsKt$$ExternalSyntheticLambda4();
            quickQuickSettingsKt$$ExternalSyntheticLambda4.f$0 = sizedTile;
            quickQuickSettingsKt$$ExternalSyntheticLambda4.f$1 = list2;
            quickQuickSettingsKt$$ExternalSyntheticLambda4.f$2 = iIntValue;
            quickQuickSettingsKt$$ExternalSyntheticLambda4.f$3 = iIntValue2;
            quickQuickSettingsKt$$ExternalSyntheticLambda4.f$4 = i2;
            quickQuickSettingsKt$$ExternalSyntheticLambda4.f$5 = zBooleanValue;
            quickQuickSettingsKt$$ExternalSyntheticLambda4.f$6 = zBooleanValue2;
            quickQuickSettingsKt$$ExternalSyntheticLambda4.f$7 = quickQuickSettingsViewModel;
            quickQuickSettingsKt$$ExternalSyntheticLambda4.f$8 = contentScope;
            quickQuickSettingsKt$$ExternalSyntheticLambda4.f$9 = state;
            quickQuickSettingsKt$$ExternalSyntheticLambda4.f$10 = coroutineScope;
            quickQuickSettingsKt$$ExternalSyntheticLambda4.f$11 = function0;
            VarHandle.storeStoreFence();
            contentScope.Element(elementKey, companion, ComposableLambdaKt.rememberComposableLambda(-382661570, true, quickQuickSettingsKt$$ExternalSyntheticLambda4, composer, 54), composer, 432);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}

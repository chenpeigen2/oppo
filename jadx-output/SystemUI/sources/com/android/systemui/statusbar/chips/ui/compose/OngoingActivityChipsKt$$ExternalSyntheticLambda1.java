package com.android.systemui.statusbar.chips.ui.compose;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.ui.Modifier;
import com.android.systemui.statusbar.chips.ui.model.OngoingActivityChipModel;
import com.android.systemui.statusbar.notification.icon.ui.viewbinder.NotificationIconContainerViewBinder;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class OngoingActivityChipsKt$$ExternalSyntheticLambda1 implements Function3 {
    public /* synthetic */ OngoingActivityChipModel.Active f$0;
    public /* synthetic */ NotificationIconContainerViewBinder.IconViewStore f$1;
    public /* synthetic */ Modifier f$2;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        OngoingActivityChipModel.Active active = this.f$0;
        NotificationIconContainerViewBinder.IconViewStore iconViewStore = this.f$1;
        Modifier modifier = this.f$2;
        Composer composer = (Composer) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1934310198, iIntValue, -1, "com.android.systemui.statusbar.chips.ui.compose.OngoingActivityChips.<anonymous>.<anonymous>.<anonymous>.<anonymous> (OngoingActivityChips.kt:95)");
        }
        OngoingActivityChipKt.OngoingActivityChip(active, iconViewStore, modifier, composer, 8, 0);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return Unit.INSTANCE;
    }
}

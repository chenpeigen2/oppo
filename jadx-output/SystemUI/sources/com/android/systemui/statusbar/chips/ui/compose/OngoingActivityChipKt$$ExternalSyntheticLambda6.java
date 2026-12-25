package com.android.systemui.statusbar.chips.ui.compose;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import com.android.systemui.statusbar.chips.ui.model.OngoingActivityChipModel;
import com.android.systemui.statusbar.notification.icon.ui.viewbinder.NotificationIconContainerViewBinder;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class OngoingActivityChipKt$$ExternalSyntheticLambda6 implements Function2 {
    public /* synthetic */ OngoingActivityChipModel.Active f$0;
    public /* synthetic */ NotificationIconContainerViewBinder.IconViewStore f$1;
    public /* synthetic */ float f$2;
    public /* synthetic */ Modifier f$3;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) throws Throwable {
        ((Integer) obj2).getClass();
        OngoingActivityChipKt.m6727ChipBody942rkJo(this.f$0, this.f$1, this.f$2, this.f$3, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(9));
        return Unit.INSTANCE;
    }
}

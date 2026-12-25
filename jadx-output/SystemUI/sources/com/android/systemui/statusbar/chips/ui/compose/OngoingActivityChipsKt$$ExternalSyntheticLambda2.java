package com.android.systemui.statusbar.chips.ui.compose;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import com.android.systemui.statusbar.chips.ui.model.MultipleOngoingActivityChipsModel;
import com.android.systemui.statusbar.notification.icon.ui.viewbinder.NotificationIconContainerViewBinder;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class OngoingActivityChipsKt$$ExternalSyntheticLambda2 implements Function2 {
    public /* synthetic */ MultipleOngoingActivityChipsModel f$0;
    public /* synthetic */ NotificationIconContainerViewBinder.IconViewStore f$1;
    public /* synthetic */ Function2 f$2;
    public /* synthetic */ Modifier f$3;
    public /* synthetic */ int f$4;
    public /* synthetic */ int f$5;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        MultipleOngoingActivityChipsModel multipleOngoingActivityChipsModel = this.f$0;
        NotificationIconContainerViewBinder.IconViewStore iconViewStore = this.f$1;
        Function2 function2 = this.f$2;
        Modifier modifier = this.f$3;
        int i = this.f$4;
        int i2 = this.f$5;
        ((Integer) obj2).intValue();
        OngoingActivityChipsKt.OngoingActivityChips(multipleOngoingActivityChipsModel, iconViewStore, function2, modifier, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }
}

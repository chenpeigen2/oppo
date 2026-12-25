package com.android.systemui.communal.ui.compose.section;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import com.android.systemui.statusbar.phone.SystemUIDialogFactory;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class HubOnboardingSectionKt$$ExternalSyntheticLambda1 implements Function2 {
    public /* synthetic */ SystemUIDialogFactory f$1;
    public /* synthetic */ Function0 f$2;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ((Integer) obj2).getClass();
        HubOnboardingSectionKt.HubOnboardingBottomSheet(this.f$1, this.f$2, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(7));
        return Unit.INSTANCE;
    }
}

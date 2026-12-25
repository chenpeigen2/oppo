package com.android.systemui.communal.ui.compose.section;

import androidx.compose.runtime.MutableState;
import com.android.systemui.statusbar.phone.ComponentSystemUIDialog;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class HubOnboardingSectionKt$$ExternalSyntheticLambda3 implements Function0 {
    public /* synthetic */ MutableState f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        ComponentSystemUIDialog componentSystemUIDialog = (ComponentSystemUIDialog) this.f$0.getValue();
        if (componentSystemUIDialog != null) {
            componentSystemUIDialog.dismiss();
        }
        return Unit.INSTANCE;
    }
}

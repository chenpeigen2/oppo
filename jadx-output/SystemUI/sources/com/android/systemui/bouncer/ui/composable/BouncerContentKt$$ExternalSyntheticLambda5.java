package com.android.systemui.bouncer.ui.composable;

import android.app.AlertDialog;
import androidx.compose.runtime.MutableState;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class BouncerContentKt$$ExternalSyntheticLambda5 implements Function0 {
    public /* synthetic */ MutableState f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        MutableState mutableState = this.f$0;
        AlertDialog alertDialog = (AlertDialog) mutableState.getValue();
        if (alertDialog != null) {
            alertDialog.dismiss();
        }
        mutableState.setValue(null);
        return Unit.INSTANCE;
    }
}

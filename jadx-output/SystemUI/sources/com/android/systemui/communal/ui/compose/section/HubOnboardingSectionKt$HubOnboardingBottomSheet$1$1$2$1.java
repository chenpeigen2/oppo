package com.android.systemui.communal.ui.compose.section;

import android.content.DialogInterface;
import androidx.compose.runtime.MutableState;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class HubOnboardingSectionKt$HubOnboardingBottomSheet$1$1$2$1 implements DialogInterface.OnDismissListener {
    public /* synthetic */ MutableState $dismissingDueToCancel$delegate;
    public /* synthetic */ Function0 $onDismiss;

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        if (((Boolean) this.$dismissingDueToCancel$delegate.getValue()).booleanValue()) {
            return;
        }
        this.$onDismiss.invoke();
    }
}

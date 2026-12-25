package com.android.systemui.communal.ui.compose.section;

import android.content.DialogInterface;
import androidx.compose.runtime.MutableState;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class HubOnboardingSectionKt$HubOnboardingBottomSheet$1$1$2$2 implements DialogInterface.OnCancelListener {
    public /* synthetic */ MutableState $dismissingDueToCancel$delegate;

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        this.$dismissingDueToCancel$delegate.setValue(Boolean.TRUE);
    }
}

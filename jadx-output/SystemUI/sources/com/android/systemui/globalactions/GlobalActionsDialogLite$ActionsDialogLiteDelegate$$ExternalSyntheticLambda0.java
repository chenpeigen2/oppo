package com.android.systemui.globalactions;

import com.android.systemui.MultiListLayout;
import com.android.systemui.globalactions.GlobalActionsDialogLite;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class GlobalActionsDialogLite$ActionsDialogLiteDelegate$$ExternalSyntheticLambda0 implements MultiListLayout.RotationListener {
    public /* synthetic */ GlobalActionsDialogLite.ActionsDialogLiteDelegate f$0;

    @Override // com.android.systemui.MultiListLayout.RotationListener
    public final void onRotate() {
        this.f$0.refreshDialog();
    }
}

package com.android.systemui.globalactions;

import androidx.lifecycle.Observer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class GlobalActionsDialogLite$$ExternalSyntheticLambda3 implements Observer {
    public /* synthetic */ GlobalActionsDialogLite f$0;

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        this.f$0.mHandler.sendEmptyMessage(1);
    }
}

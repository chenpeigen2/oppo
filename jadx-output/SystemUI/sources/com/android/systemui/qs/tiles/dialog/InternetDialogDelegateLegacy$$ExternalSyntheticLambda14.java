package com.android.systemui.qs.tiles.dialog;

import androidx.lifecycle.Observer;
import com.android.systemui.qs.tiles.dialog.InternetDialogDelegateLegacy;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class InternetDialogDelegateLegacy$$ExternalSyntheticLambda14 implements Observer {
    public /* synthetic */ InternetDialogDelegateLegacy f$0;

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        this.f$0.updateDialogUI((InternetDialogDelegateLegacy.InternetContent) obj);
    }
}

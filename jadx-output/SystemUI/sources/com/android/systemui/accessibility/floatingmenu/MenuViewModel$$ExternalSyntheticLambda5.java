package com.android.systemui.accessibility.floatingmenu;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class MenuViewModel$$ExternalSyntheticLambda5 implements Observer {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ MenuViewModel f$0;
    public /* synthetic */ LiveData f$1;

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                MenuViewModel menuViewModel = this.f$0;
                LiveData liveData = this.f$1;
                menuViewModel.recalculateTargetFeatures((List) menuViewModel.mOriginalTargets.getValue(), (Boolean) obj, (Boolean) liveData.getValue(), (Boolean) menuViewModel.mIsGuardedScene.getValue());
                break;
            default:
                MenuViewModel menuViewModel2 = this.f$0;
                LiveData liveData2 = this.f$1;
                menuViewModel2.recalculateTargetFeatures((List) menuViewModel2.mOriginalTargets.getValue(), (Boolean) liveData2.getValue(), (Boolean) obj, (Boolean) menuViewModel2.mIsGuardedScene.getValue());
                break;
        }
    }
}

package com.android.systemui.accessibility.floatingmenu;

import androidx.lifecycle.MutableLiveData;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class MenuViewModel$$ExternalSyntheticLambda2 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ MutableLiveData f$0;

    public final void onReady(Object obj) {
        Object obj2;
        int i = this.$r8$classId;
        MutableLiveData mutableLiveData = this.f$0;
        switch (i) {
            case 0:
                obj2 = (Integer) obj;
                break;
            case 1:
                obj2 = (List) obj;
                break;
            default:
                obj2 = (MenuFadeEffectInfo) obj;
                break;
        }
        mutableLiveData.setValue(obj2);
    }
}

package com.android.systemui.navigationbar.views;

import android.graphics.Rect;
import java.lang.invoke.VarHandle;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class NavigationBarView$$ExternalSyntheticLambda2 implements Consumer {
    public /* synthetic */ NavigationBarView f$0;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        NavigationBarView navigationBarView = this.f$0;
        int i = NavigationBarView.$r8$clinit;
        NavigationBarView$$ExternalSyntheticLambda3 navigationBarView$$ExternalSyntheticLambda3 = new NavigationBarView$$ExternalSyntheticLambda3();
        navigationBarView$$ExternalSyntheticLambda3.f$0 = navigationBarView;
        navigationBarView$$ExternalSyntheticLambda3.f$1 = (Rect) obj;
        VarHandle.storeStoreFence();
        navigationBarView.post(navigationBarView$$ExternalSyntheticLambda3);
    }
}

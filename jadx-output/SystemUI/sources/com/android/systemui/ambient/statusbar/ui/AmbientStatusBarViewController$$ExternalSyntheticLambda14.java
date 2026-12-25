package com.android.systemui.ambient.statusbar.ui;

import java.util.List;
import java.util.stream.Collectors;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class AmbientStatusBarViewController$$ExternalSyntheticLambda14 implements Runnable {
    public /* synthetic */ AmbientStatusBarViewController f$0;
    public /* synthetic */ List f$1;

    @Override // java.lang.Runnable
    public final void run() {
        AmbientStatusBarViewController ambientStatusBarViewController = this.f$0;
        List list = this.f$1;
        ambientStatusBarViewController.mExtraStatusBarItems.clear();
        ambientStatusBarViewController.mExtraStatusBarItems.addAll(list);
        ((AmbientStatusBarView) ambientStatusBarViewController.mView).setExtraStatusBarItemViews((List) list.stream().map(new AmbientStatusBarViewController$$ExternalSyntheticLambda15()).collect(Collectors.toList()));
    }
}

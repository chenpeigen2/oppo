package com.android.systemui.statusbar.window;

import com.android.systemui.statusbar.layout.StatusBarContentInsetsChangedListener;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class StatusBarWindowControllerImpl$$ExternalSyntheticLambda10 implements StatusBarContentInsetsChangedListener {
    public /* synthetic */ StatusBarWindowControllerImpl f$0;

    @Override // com.android.systemui.statusbar.layout.StatusBarContentInsetsChangedListener
    public final void onStatusBarContentInsetsChanged() {
        this.f$0.calculateStatusBarLocationsForAllRotations();
    }
}

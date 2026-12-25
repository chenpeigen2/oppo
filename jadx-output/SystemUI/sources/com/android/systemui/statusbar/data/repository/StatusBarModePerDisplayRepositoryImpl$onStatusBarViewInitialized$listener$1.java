package com.android.systemui.statusbar.data.repository;

import com.android.systemui.statusbar.layout.BoundsPair;
import com.android.systemui.statusbar.layout.StatusBarBoundsProvider;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class StatusBarModePerDisplayRepositoryImpl$onStatusBarViewInitialized$listener$1 implements StatusBarBoundsProvider.BoundsChangeListener {
    public /* synthetic */ StatusBarModePerDisplayRepositoryImpl this$0;

    @Override // com.android.systemui.statusbar.layout.StatusBarBoundsProvider.BoundsChangeListener
    public final void onStatusBarBoundsChanged(BoundsPair boundsPair) {
        this.this$0._statusBarBounds.setValue(boundsPair);
    }
}

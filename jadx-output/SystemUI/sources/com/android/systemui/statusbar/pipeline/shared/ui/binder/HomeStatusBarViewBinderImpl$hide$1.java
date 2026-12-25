package com.android.systemui.statusbar.pipeline.shared.ui.binder;

import android.view.View;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class HomeStatusBarViewBinderImpl$hide$1 implements Runnable {
    public /* synthetic */ int $state;
    public /* synthetic */ View $this_hide;

    @Override // java.lang.Runnable
    public final void run() {
        this.$this_hide.setVisibility(this.$state);
    }
}

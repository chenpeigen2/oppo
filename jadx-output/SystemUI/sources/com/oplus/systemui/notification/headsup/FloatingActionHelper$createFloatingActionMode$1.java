package com.oplus.systemui.notification.headsup;

import android.view.ViewTreeObserver;
import com.android.internal.view.FloatingActionMode;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class FloatingActionHelper$createFloatingActionMode$1 implements ViewTreeObserver.OnPreDrawListener {
    public /* synthetic */ FloatingActionMode $mode;

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        this.$mode.updateViewLocationInWindow();
        return true;
    }
}

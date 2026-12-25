package com.android.systemui.shade;

import android.view.ViewTreeObserver;
import com.android.internal.view.FloatingActionMode;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class NotificationShadeWindowView$$ExternalSyntheticLambda0 implements ViewTreeObserver.OnPreDrawListener {
    public /* synthetic */ FloatingActionMode f$0;

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        FloatingActionMode floatingActionMode = this.f$0;
        int i = NotificationShadeWindowView.$r8$clinit;
        floatingActionMode.updateViewLocationInWindow();
        return true;
    }
}

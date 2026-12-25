package com.android.systemui.statusbar.notification.stack;

import android.view.View;
import com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayout;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class NotificationStackScrollLayout$9$$ExternalSyntheticLambda0 implements View.OnLayoutChangeListener {
    public /* synthetic */ NotificationStackScrollLayout.AnonymousClass9 f$0;
    public /* synthetic */ Function1 f$1;

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        this.f$1.invoke(Integer.valueOf(NotificationStackScrollLayout.this.getLeft()));
    }
}

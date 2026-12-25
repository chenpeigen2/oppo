package com.android.systemui.statusbar.notification.stack;

import com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayout;
import kotlinx.coroutines.DisposableHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class NotificationStackScrollLayout$9$$ExternalSyntheticLambda1 implements DisposableHandle {
    public /* synthetic */ NotificationStackScrollLayout.AnonymousClass9 f$0;
    public /* synthetic */ NotificationStackScrollLayout$9$$ExternalSyntheticLambda0 f$1;

    @Override // kotlinx.coroutines.DisposableHandle
    public final void dispose() {
        NotificationStackScrollLayout.AnonymousClass9 anonymousClass9 = this.f$0;
        NotificationStackScrollLayout.this.removeOnLayoutChangeListener(this.f$1);
    }
}

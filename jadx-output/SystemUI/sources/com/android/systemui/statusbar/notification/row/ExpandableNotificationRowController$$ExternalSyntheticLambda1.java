package com.android.systemui.statusbar.notification.row;

import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final /* synthetic */ class ExpandableNotificationRowController$$ExternalSyntheticLambda1 implements Consumer {
    public /* synthetic */ ExpandableNotificationRow f$0;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        this.f$0.setIsBlurSupported(((Boolean) obj).booleanValue());
    }
}

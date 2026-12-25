package com.android.systemui.statusbar.notification.row;

import android.util.IndentingPrintWriter;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ActivatableNotificationView$$ExternalSyntheticLambda1 implements Runnable {
    public /* synthetic */ ActivatableNotificationView f$0;
    public /* synthetic */ IndentingPrintWriter f$1;
    public /* synthetic */ String[] f$2;

    @Override // java.lang.Runnable
    public final void run() {
        ActivatableNotificationView activatableNotificationView = this.f$0;
        activatableNotificationView.mBackgroundNormal.dump(this.f$1, this.f$2);
    }
}

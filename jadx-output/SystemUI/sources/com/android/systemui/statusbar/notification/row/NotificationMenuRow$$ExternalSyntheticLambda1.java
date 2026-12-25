package com.android.systemui.statusbar.notification.row;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class NotificationMenuRow$$ExternalSyntheticLambda1 implements Function0 {
    public /* synthetic */ NotificationMenuRow f$0;
    public /* synthetic */ BundleHeaderGutsContent f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        NotificationMenuRow notificationMenuRow = this.f$0;
        BundleHeaderGutsContent bundleHeaderGutsContent = this.f$1;
        notificationMenuRow.mParent.getGuts().resetFalsingCheck();
        notificationMenuRow.mParent.getDismissButtonOnClickListener().onClick(bundleHeaderGutsContent.getContentView());
        return Unit.INSTANCE;
    }
}

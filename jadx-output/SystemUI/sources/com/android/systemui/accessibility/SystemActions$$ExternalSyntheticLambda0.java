package com.android.systemui.accessibility;

import com.android.systemui.statusbar.phone.StatusBarWindowCallback;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final /* synthetic */ class SystemActions$$ExternalSyntheticLambda0 implements StatusBarWindowCallback {
    public /* synthetic */ SystemActions f$0;

    @Override // com.android.systemui.statusbar.phone.StatusBarWindowCallback
    public final void onStateChanged(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8) {
        this.f$0.registerOrUnregisterDismissNotificationShadeAction();
    }
}

package com.oplus.deviceplugin.sdk;

import android.database.ContentObserver;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class e extends ContentObserver {
    public final /* synthetic */ SysUiPluginService a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(SysUiPluginService sysUiPluginService) {
        super(null);
        this.a = sysUiPluginService;
    }

    @Override // android.database.ContentObserver
    public final void onChange(boolean z) {
        super.onChange(z);
        SysUiPluginService.access$onSubscriptionChanged(this.a);
    }
}

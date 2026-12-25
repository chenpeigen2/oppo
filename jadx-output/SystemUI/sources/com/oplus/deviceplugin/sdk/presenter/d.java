package com.oplus.deviceplugin.sdk.presenter;

import android.database.ContentObserver;
import com.oplus.deviceplugin.sdk.utils.PluginLog;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class d extends ContentObserver {
    public final /* synthetic */ l a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(l lVar) {
        super(null);
        this.a = lVar;
    }

    @Override // android.database.ContentObserver
    public final void onChange(boolean z) {
        super.onChange(z);
        PluginLog.INSTANCE.d("DevicePanelPresenter", "onChange()");
        this.a.b(2);
    }
}

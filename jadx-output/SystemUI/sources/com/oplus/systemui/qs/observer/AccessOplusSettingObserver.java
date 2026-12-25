package com.oplus.systemui.qs.observer;

import android.content.Context;
import android.net.Uri;
import com.oplusos.systemui.common.observer.AbstractObserver;
import com.oplusos.systemui.qs.util.QsSettingsValueProxy;
import java.util.function.Function;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public abstract class AccessOplusSettingObserver extends AbstractObserver {
    public boolean isInitialized;
    public int oldValue;

    @Override // com.oplusos.systemui.common.observer.AbstractObserver
    public String getKey() {
        return QsSettingsValueProxy.KEY_PERSIST_SYS_ACCESS_FLAG;
    }

    public final int getOldValue() {
        return this.oldValue;
    }

    @Override // com.oplusos.systemui.common.observer.AbstractObserver
    public Function<String, Uri> getUri() {
        return AbstractObserver.Companion.toSystemUri();
    }

    @Override // com.oplusos.systemui.common.observer.AbstractObserver
    public void onRegister(Context context) {
        super.onRegister(context);
        if (this.isInitialized) {
            return;
        }
        setOldValue(AccessOplusSettingValueProxy.Companion.getAccessOplusSettingValue(context));
    }

    public final void setInitialized(boolean z) {
        this.isInitialized = z;
    }

    public final void setOldValue(int i) {
        this.isInitialized = true;
        this.oldValue = i;
    }
}

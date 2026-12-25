package com.oplus.systemui.aod.utils;

import android.content.Context;
import android.net.Uri;
import com.oplus.systemui.aod.proxy.AodSettingsValueProxy;
import com.oplusos.keyguard.utils.KgdLogUtil;
import com.oplusos.systemui.common.observer.AbstractObserver;
import java.util.function.Function;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class AodSwitchEnableObserver extends AbstractObserver {
    private static final String TAG = "AodSwitchEnableObserver";
    public volatile int aodEnableState;
    public static final Companion Companion = new Companion();
    private static final Lazy instance$delegate = LazyKt__LazyJVMKt.lazy(new AodSwitchEnableObserver$$ExternalSyntheticLambda0());

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final AodSwitchEnableObserver getInstance() {
            return (AodSwitchEnableObserver) AodSwitchEnableObserver.instance$delegate.getValue();
        }
    }

    public final int getAodEnableState() {
        return this.aodEnableState;
    }

    @Override // com.oplusos.systemui.common.observer.AbstractObserver
    public String getKey() {
        return "Setting_AodSwitchEnable";
    }

    @Override // com.oplusos.systemui.common.observer.AbstractObserver
    public Function<String, Uri> getUri() {
        return AbstractObserver.Companion.toSecureUri();
    }

    @Override // com.oplusos.systemui.common.observer.AbstractObserver
    public final void onChange(boolean z) {
        Context context = getContext();
        if (context == null) {
            KgdLogUtil.w(TAG, "onChange: Context is null");
        } else {
            this.aodEnableState = AodSettingsValueProxy.getAodSwitchEnable(context);
            super.onChange(z);
        }
    }

    public final void setAodEnable(boolean z) {
    }

    public final void setAodEnableState(int i) {
        this.aodEnableState = i;
    }
}

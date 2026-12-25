package com.oplus.systemui.aod.utils;

import android.content.Context;
import android.net.Uri;
import com.oplusos.keyguard.utils.KgdLogUtil;
import com.oplusos.systemui.common.observer.AbstractObserver;
import com.oplusos.systemui.common.settingsvalue.AbsSettingsValueProxy;
import java.util.function.Function;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class SubAodSwitchEnableObserver extends AbstractObserver {
    private static final String TAG = "SubAodSwitchEnableObser";
    public volatile int subAodEnableState;
    public static final Companion Companion = new Companion();
    private static final Lazy instance$delegate = LazyKt__LazyJVMKt.lazy(new SubAodSwitchEnableObserver$$ExternalSyntheticLambda0());

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final SubAodSwitchEnableObserver getInstance() {
            return (SubAodSwitchEnableObserver) SubAodSwitchEnableObserver.instance$delegate.getValue();
        }
    }

    @Override // com.oplusos.systemui.common.observer.AbstractObserver
    public String getKey() {
        return "Setting_Sub_AodSwitchEnable";
    }

    public final int getSubAodEnableState() {
        return this.subAodEnableState;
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
            this.subAodEnableState = AbsSettingsValueProxy.getSecureIntValue(context, "Setting_Sub_AodSwitchEnable", 0);
            super.onChange(z);
        }
    }

    public final void setSubAodEnable(boolean z) {
    }

    public final void setSubAodEnableState(int i) {
        this.subAodEnableState = i;
    }
}

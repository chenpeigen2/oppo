package com.oplus.systemui.keyguard.underagemode;

import android.content.Context;
import android.net.Uri;
import android.os.Trace;
import com.oplusos.systemui.common.observer.AbstractObserver;
import com.oplusos.systemui.common.settingsvalue.AbsSettingsValueProxy;
import java.util.function.Function;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class UnderageModeObserver extends AbstractObserver {
    private static final String MINORS_MODE_ENABLED = "minors_mode_enabled";
    public int minorsMode;
    public static final Companion Companion = new Companion();
    private static final Lazy instance$delegate = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) new UnderageModeObserver$$ExternalSyntheticLambda0());

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final UnderageModeObserver getInstance() {
            return (UnderageModeObserver) UnderageModeObserver.instance$delegate.getValue();
        }
    }

    @Override // com.oplusos.systemui.common.observer.AbstractObserver
    public String getKey() {
        return MINORS_MODE_ENABLED;
    }

    @Override // com.oplusos.systemui.common.observer.AbstractObserver
    public Function<String, Uri> getUri() {
        return AbstractObserver.Companion.toSecureUri();
    }

    @Override // com.oplusos.systemui.common.observer.AbstractObserver
    public final void onChange(boolean z) {
        Trace.traceBegin(8L, "UnderageModeObserver.onChange");
        Context context = getContext();
        if (context != null) {
            this.minorsMode = AbsSettingsValueProxy.Companion.getSecureIntValue(context, getKey(), -1);
        }
        super.onChange(z);
        Trace.traceEnd(8L);
    }

    @Override // com.oplusos.systemui.common.observer.AbstractObserver
    public void onRegister(Context context) {
        super.onRegister(context);
        this.minorsMode = AbsSettingsValueProxy.Companion.getSecureIntValue(context, getKey(), -1);
    }
}

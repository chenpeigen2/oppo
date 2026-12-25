package com.oplus.systemui.keyguard.data.personalise.observer;

import android.content.Context;
import android.net.Uri;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.oplusos.keyguard.utils.KgdLogUtil;
import com.oplusos.systemui.common.multiuser.MultiUserContentHelper;
import com.oplusos.systemui.common.observer.AbstractObserver;
import java.util.function.Function;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class DualClockShowingStateObserver extends AbstractObserver implements IPersonalityDataRecorder {
    private static final String KEYGUARD_STYLE_DUAL_CLOCK_SHOWING = "oplus_keyguardstyle_dual_clock_showing";
    private static final String TAG = "DualClockShowingStateObserver";
    public boolean isEnable;
    public static final Companion Companion = new Companion();
    private static final Lazy instance$delegate = LazyKt__LazyJVMKt.lazy(new DualClockShowingStateObserver$$ExternalSyntheticLambda0());

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes2.dex */
    public final class Companion {
        public final int getDualClockShowingState(Context context) {
            return MultiUserContentHelper.Companion.getSystemIntValue(context, DualClockShowingStateObserver.KEYGUARD_STYLE_DUAL_CLOCK_SHOWING, 0, KeyguardUpdateMonitor.getCurrentUser());
        }

        public final DualClockShowingStateObserver getInstance() {
            return (DualClockShowingStateObserver) DualClockShowingStateObserver.instance$delegate.getValue();
        }

        public final void putSettings(Context context, boolean z) {
            MultiUserContentHelper.Companion.setSystemIntValue(context, DualClockShowingStateObserver.KEYGUARD_STYLE_DUAL_CLOCK_SHOWING, z ? 1 : 0, KeyguardUpdateMonitor.getCurrentUser());
        }
    }

    @Override // com.oplusos.systemui.common.observer.AbstractObserver
    public String getKey() {
        return KEYGUARD_STYLE_DUAL_CLOCK_SHOWING;
    }

    @Override // com.oplusos.systemui.common.observer.AbstractObserver
    public Function<String, Uri> getUri() {
        return AbstractObserver.Companion.toSystemUri();
    }

    @Override // com.oplusos.systemui.common.observer.AbstractObserver
    public final void onChange(boolean z) {
        KgdLogUtil.w(TAG, "onChange: selfChange=" + z + " userid=" + KeyguardUpdateMonitor.getCurrentUser());
        readContentValue$3();
        super.onChange(z);
    }

    @Override // com.oplus.systemui.keyguard.data.personalise.observer.IPersonalityDataRecorder
    public final void readContentValue$3() {
        Context context = getContext();
        boolean z = false;
        if (context != null && Companion.getDualClockShowingState(context) == 1) {
            z = true;
        }
        this.isEnable = z;
    }
}

package com.oplus.systemui.aod.utils;

import android.net.Uri;
import com.android.systemui.statusbar.notification.OplusPhysicsPropertyAnimator$$ExternalSyntheticOutline0;
import com.oplus.dispatch.OCDHandler;
import com.oplus.systemui.aod.aodclock.util.AodThreadUtil;
import com.oplusos.systemui.common.observer.AbstractObserver;
import com.oplusos.systemui.common.settingsvalue.AbsSettingsValueProxy;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;
import java.util.function.Function;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class AodPeakRefreshRateObserver extends AbstractObserver {
    public static final String TAG = "AodPeakRefreshRateObserver";
    public static float peakRefreshRate;
    public static final Companion Companion = new Companion();
    private static final Lazy instance$delegate = LazyKt__LazyJVMKt.lazy(new AodPeakRefreshRateObserver$$ExternalSyntheticLambda0());

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final AodPeakRefreshRateObserver getInstance() {
            return (AodPeakRefreshRateObserver) AodPeakRefreshRateObserver.instance$delegate.getValue();
        }

        public final float getPeakRefreshRate() {
            return AodPeakRefreshRateObserver.peakRefreshRate;
        }

        public final void setPeakRefreshRate(float f) {
            AodPeakRefreshRateObserver.peakRefreshRate = f;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.aod.utils.AodPeakRefreshRateObserver$onChange$1, reason: invalid class name */
    public final class AnonymousClass1 implements Runnable {
        public /* synthetic */ AodPeakRefreshRateObserver this$0;

        @Override // java.lang.Runnable
        public final void run() {
            Companion companion = AodPeakRefreshRateObserver.Companion;
            companion.setPeakRefreshRate(AbsSettingsValueProxy.getSystemFloatValue(this.this$0.getContext(), "peak_refresh_rate", 0.0f));
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_AOD)) {
                OplusPhysicsPropertyAnimator$$ExternalSyntheticOutline0.m("AodPeakRefreshRateObserver: peakRefreshRate= ", companion.getPeakRefreshRate(), "AodPeakRefreshRateObserver-->", "SystemUi--Aod");
            }
        }
    }

    @Override // com.oplusos.systemui.common.observer.AbstractObserver
    public String getKey() {
        return "peak_refresh_rate";
    }

    @Override // com.oplusos.systemui.common.observer.AbstractObserver
    public Function<String, Uri> getUri() {
        return AbstractObserver.Companion.toSystemUri();
    }

    @Override // com.oplusos.systemui.common.observer.AbstractObserver
    public final void onChange(boolean z) {
        OCDHandler oCDHandler = AodThreadUtil.getsWorkHandler();
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        oCDHandler.post(anonymousClass1);
    }
}

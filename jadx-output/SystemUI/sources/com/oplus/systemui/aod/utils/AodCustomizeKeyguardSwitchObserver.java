package com.oplus.systemui.aod.utils;

import android.net.Uri;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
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
public final class AodCustomizeKeyguardSwitchObserver extends AbstractObserver {
    public static final String TAG = "AodCustomizeKeyguardSwitchObserver";
    public static boolean isCustomizeKgdSwitchOFF;
    public static final Companion Companion = new Companion();
    private static final Lazy instance$delegate = LazyKt__LazyJVMKt.lazy(new AodCustomizeKeyguardSwitchObserver$$ExternalSyntheticLambda0());

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final AodCustomizeKeyguardSwitchObserver getInstance() {
            return (AodCustomizeKeyguardSwitchObserver) AodCustomizeKeyguardSwitchObserver.instance$delegate.getValue();
        }

        public final void setCustomizeKgdSwitchOFF(boolean z) {
            AodCustomizeKeyguardSwitchObserver.isCustomizeKgdSwitchOFF = z;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.aod.utils.AodCustomizeKeyguardSwitchObserver$onChange$1, reason: invalid class name */
    public final class AnonymousClass1 implements Runnable {
        public /* synthetic */ AodCustomizeKeyguardSwitchObserver this$0;

        @Override // java.lang.Runnable
        public final void run() {
            AodCustomizeKeyguardSwitchObserver.Companion.setCustomizeKgdSwitchOFF(AbsSettingsValueProxy.getSystemIntValue(this.this$0.getContext(), "oplus_customize_key_guard_switch_value", 0) == 1);
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_AOD)) {
                OplusLockIconView$$ExternalSyntheticOutline0.m("AodCustomizeKeyguardSwitchObserver: isCustomizeKgdSwitchOFF= ", "AodCustomizeKeyguardSwitchObserver-->", "SystemUi--Aod", AodCustomizeKeyguardSwitchObserver.isCustomizeKgdSwitchOFF);
            }
        }
    }

    @Override // com.oplusos.systemui.common.observer.AbstractObserver
    public String getKey() {
        return "oplus_customize_key_guard_switch_value";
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

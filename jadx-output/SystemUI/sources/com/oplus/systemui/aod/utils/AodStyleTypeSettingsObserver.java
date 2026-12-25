package com.oplus.systemui.aod.utils;

import android.content.Context;
import android.net.Uri;
import com.oplus.systemui.aod.aodclock.util.AodThreadUtil;
import com.oplus.systemui.aod.display.SmoothTransitionController;
import com.oplus.systemui.aod.proxy.AodSettingsValueProxy;
import com.oplusos.keyguard.utils.KgdLogUtil;
import com.oplusos.systemui.common.observer.AbstractObserver;
import java.lang.invoke.VarHandle;
import java.util.function.Function;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class AodStyleTypeSettingsObserver extends AbstractObserver {
    private static final String TAG = "AodStyleTypeSettingsObs";
    public volatile int aodStyleType;
    public volatile boolean mHasOnChangeTriggered;
    public static final Companion Companion = new Companion();
    private static final Lazy instance$delegate = LazyKt__LazyJVMKt.lazy(new AodStyleTypeSettingsObserver$$ExternalSyntheticLambda0());

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final AodStyleTypeSettingsObserver getInstance() {
            return (AodStyleTypeSettingsObserver) AodStyleTypeSettingsObserver.instance$delegate.getValue();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.aod.utils.AodStyleTypeSettingsObserver$onChange$1, reason: invalid class name */
    /* loaded from: classes4.dex */
    public final class AnonymousClass1 implements Runnable {
        public /* synthetic */ Context $context;

        @Override // java.lang.Runnable
        public final void run() {
            SmoothTransitionController.Companion companion = SmoothTransitionController.Companion;
            companion.getInstance(this.$context).setBackLightFullScreenAOD();
            companion.getInstance(this.$context).setDisplayStateByCurrentAodStyleType();
        }
    }

    public final int getAodStyleType() {
        return this.aodStyleType;
    }

    @Override // com.oplusos.systemui.common.observer.AbstractObserver
    public String getKey() {
        return "Setting_AodState";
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
            return;
        }
        KgdLogUtil.i(TAG, "onChange");
        this.mHasOnChangeTriggered = true;
        this.aodStyleType = AodSettingsValueProxy.getAodType(context);
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.$context = context;
        VarHandle.storeStoreFence();
        AodThreadUtil.runOnWorkThread(anonymousClass1);
        super.onChange(z);
    }

    public final void setAodStyleType(int i) {
        this.aodStyleType = i;
    }
}

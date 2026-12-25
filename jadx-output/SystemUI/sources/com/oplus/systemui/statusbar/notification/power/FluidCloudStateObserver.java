package com.oplus.systemui.statusbar.notification.power;

import android.content.Context;
import android.net.Uri;
import com.android.systemui.keyguard.KeyguardService$$ExternalSyntheticOutline0;
import com.oplusos.systemui.common.observer.AbstractObserver;
import com.oplusos.systemui.common.settingsvalue.AbsSettingsValueProxy;
import com.oplusos.systemui.common.util.LogUtil;
import java.util.function.Function;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class FluidCloudStateObserver extends AbstractObserver {
    private static final String FLUID_CLOUD_NOT_SUPPORT = "fluid_cloud_not_support";
    private static final String TAG = "FluidCloudStateObserver";
    public int mCurrentFluidCloudState;
    public static final Companion Companion = new Companion();
    private static final Lazy instance$delegate = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) new FluidCloudStateObserver$$ExternalSyntheticLambda0());

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final FluidCloudStateObserver getInstance() {
            return (FluidCloudStateObserver) FluidCloudStateObserver.instance$delegate.getValue();
        }
    }

    @Override // com.oplusos.systemui.common.observer.AbstractObserver
    public String getKey() {
        return FLUID_CLOUD_NOT_SUPPORT;
    }

    @Override // com.oplusos.systemui.common.observer.AbstractObserver
    public Function<String, Uri> getUri() {
        return AbstractObserver.Companion.toGlobalUri();
    }

    @Override // com.oplusos.systemui.common.observer.AbstractObserver
    public final void onChange(boolean z) {
        super.onChange(z);
        Context context = getContext();
        if (context != null) {
            this.mCurrentFluidCloudState = AbsSettingsValueProxy.Companion.getGlobalIntValue(context, getKey(), 0);
            if (LogUtil.getNormalDebug() && LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_COMMON)) {
                KeyguardService$$ExternalSyntheticOutline0.m(this.mCurrentFluidCloudState, "onChange mCurrentFluidCloudState = ", "FluidCloudStateObserver-->", "SystemUi--Common");
            }
        }
    }
}

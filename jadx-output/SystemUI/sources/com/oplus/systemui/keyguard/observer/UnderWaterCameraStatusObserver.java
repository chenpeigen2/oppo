package com.oplus.systemui.keyguard.observer;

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
/* loaded from: classes4.dex */
public final class UnderWaterCameraStatusObserver extends AbstractObserver {
    private static final String TAG = "UnderWaterCameraStatusObserver";
    private static final String UNDER_WATER_CAMERA_STATUS_KEY = "under_water_camera_status";
    public volatile int underWaterMode;
    public static final Companion Companion = new Companion();
    private static final Lazy instance$delegate = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) new UnderWaterCameraStatusObserver$$ExternalSyntheticLambda0());

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final UnderWaterCameraStatusObserver getInstance() {
            return (UnderWaterCameraStatusObserver) UnderWaterCameraStatusObserver.instance$delegate.getValue();
        }
    }

    @Override // com.oplusos.systemui.common.observer.AbstractObserver
    public String getKey() {
        return UNDER_WATER_CAMERA_STATUS_KEY;
    }

    @Override // com.oplusos.systemui.common.observer.AbstractObserver
    public Function<String, Uri> getUri() {
        return AbstractObserver.Companion.toSystemUri();
    }

    @Override // com.oplusos.systemui.common.observer.AbstractObserver
    public final void onChange(boolean z) {
        Context context = getContext();
        if (context != null) {
            this.underWaterMode = AbsSettingsValueProxy.Companion.getSystemIntValue(context, UNDER_WATER_CAMERA_STATUS_KEY, 0);
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                KeyguardService$$ExternalSyntheticOutline0.m(this.underWaterMode, "onChanged under_water_camera_status=", "UnderWaterCameraStatusObserver-->", "SystemUi--Keyguard");
            }
        }
        super.onChange(z);
    }

    @Override // com.oplusos.systemui.common.observer.AbstractObserver
    public void onRegister(Context context) {
        super.onRegister(context);
        this.underWaterMode = AbsSettingsValueProxy.Companion.getSystemIntValue(context, UNDER_WATER_CAMERA_STATUS_KEY, 0);
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            KeyguardService$$ExternalSyntheticOutline0.m(this.underWaterMode, "onRegister under_water_camera_status=", "UnderWaterCameraStatusObserver-->", "SystemUi--Keyguard");
        }
    }
}

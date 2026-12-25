package com.oplus.systemui.statusbar.notification.power;

import android.content.Context;
import android.net.Uri;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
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
public final class AutoSaveModeSwitchObserver extends AbstractObserver {
    public static final String AUTO_SAVE_POWER_SWITCH_STRING = "power_save_open_level_switch";
    public static final Companion Companion = new Companion();
    private static final Lazy instance$delegate = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) new AutoSaveModeSwitchObserver$$ExternalSyntheticLambda0());
    public boolean isAutoSaveModeOn;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final AutoSaveModeSwitchObserver getInstance() {
            return (AutoSaveModeSwitchObserver) AutoSaveModeSwitchObserver.instance$delegate.getValue();
        }
    }

    @Override // com.oplusos.systemui.common.observer.AbstractObserver
    public String getKey() {
        return AUTO_SAVE_POWER_SWITCH_STRING;
    }

    @Override // com.oplusos.systemui.common.observer.AbstractObserver
    public Function<String, Uri> getUri() {
        return AbstractObserver.Companion.toSystemUri();
    }

    @Override // com.oplusos.systemui.common.observer.AbstractObserver
    public final void onChange(boolean z) {
        super.onChange(z);
        Context context = getContext();
        if (context != null) {
            this.isAutoSaveModeOn = AbsSettingsValueProxy.Companion.getSystemIntValue(context, getKey(), 0, 0) == 1;
            if (LogUtil.getNormalDebug() && LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_COMMON)) {
                OplusLockIconView$$ExternalSyntheticOutline0.m("onChange isAutoSaveModeOn = ", "Oplus_PowerUI-->", "SystemUi--Common", this.isAutoSaveModeOn);
            }
        }
    }

    public final void setAutoSaveModeOn(boolean z) {
        this.isAutoSaveModeOn = z;
    }
}

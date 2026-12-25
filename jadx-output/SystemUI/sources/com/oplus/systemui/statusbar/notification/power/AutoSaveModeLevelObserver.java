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
/* loaded from: classes4.dex */
public final class AutoSaveModeLevelObserver extends AbstractObserver {
    public static final String AUTO_SAVE_MODE_LEVEL_STRING = "power_save_open_level";
    public static final String TAG = "AutoSaveModeLevelObserver";
    public int autoSaveModeLevel;
    public static final Companion Companion = new Companion();
    private static final Lazy instance$delegate = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) new AutoSaveModeLevelObserver$$ExternalSyntheticLambda0());

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final AutoSaveModeLevelObserver getInstance() {
            return (AutoSaveModeLevelObserver) AutoSaveModeLevelObserver.instance$delegate.getValue();
        }
    }

    public final int getAutoSaveModeLevel() {
        return this.autoSaveModeLevel;
    }

    @Override // com.oplusos.systemui.common.observer.AbstractObserver
    public String getKey() {
        return AUTO_SAVE_MODE_LEVEL_STRING;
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
            this.autoSaveModeLevel = AbsSettingsValueProxy.Companion.getSystemIntValue(context, getKey(), 15, 0);
            if (LogUtil.getNormalDebug() && LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_COMMON)) {
                KeyguardService$$ExternalSyntheticOutline0.m(this.autoSaveModeLevel, "onChange autoSaveModeLevel = ", "Oplus_PowerUI-->", "SystemUi--Common");
            }
        }
    }

    public final void setAutoSaveModeLevel(int i) {
        this.autoSaveModeLevel = i;
    }
}

package com.oplus.systemui.statusbar.observer;

import android.content.ContentResolver;
import android.content.Context;
import android.net.Uri;
import android.provider.Settings;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.oplusos.systemui.common.observer.AbstractObserver;
import com.oplusos.systemui.common.settingsvalue.CommonSettingsValueProxy;
import com.oplusos.systemui.common.util.LogUtil;
import java.util.function.Function;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class PowerSavingModeObserver extends AbstractObserver {
    public static final Companion Companion = new Companion();
    private static final Lazy INSTANCE$delegate = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) new PowerSavingModeObserver$$ExternalSyntheticLambda0());
    public static final String TAG = "PowerSavingModeObserver";
    public boolean batterySavingMode;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        private final PowerSavingModeObserver getINSTANCE() {
            return (PowerSavingModeObserver) PowerSavingModeObserver.INSTANCE$delegate.getValue();
        }

        public final PowerSavingModeObserver getInstance() {
            return getINSTANCE();
        }
    }

    public static final PowerSavingModeObserver getInstance() {
        return Companion.getInstance();
    }

    @Override // com.oplusos.systemui.common.observer.AbstractObserver
    public String getKey() {
        return CommonSettingsValueProxy.KEY_POWER_SAVING_MODE;
    }

    @Override // com.oplusos.systemui.common.observer.AbstractObserver
    public Function<String, Uri> getUri() {
        return AbstractObserver.Companion.toGlobalUri();
    }

    @Override // com.oplusos.systemui.common.observer.AbstractObserver
    public final void onChange(boolean z) {
        ContentResolver contentResolver;
        Context context = getContext();
        if (context != null && (contentResolver = context.getContentResolver()) != null) {
            this.batterySavingMode = Settings.Global.getInt(contentResolver, CommonSettingsValueProxy.KEY_POWER_SAVING_MODE, 0) != 0;
        }
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_STATUSBAR)) {
            OplusLockIconView$$ExternalSyntheticOutline0.m("onChange batterySavingMode: ", "PowerSavingModeObserver-->", "SystemUi--Statusbar", this.batterySavingMode);
        }
        super.onChange(z);
    }

    @Override // com.oplusos.systemui.common.observer.AbstractObserver
    public void onRegister(Context context) {
        ContentResolver contentResolver;
        super.onRegister(context);
        Context context2 = getContext();
        if (context2 != null && (contentResolver = context2.getContentResolver()) != null) {
            this.batterySavingMode = Settings.Global.getInt(contentResolver, CommonSettingsValueProxy.KEY_POWER_SAVING_MODE, 0) != 0;
        }
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_STATUSBAR)) {
            OplusLockIconView$$ExternalSyntheticOutline0.m("onRegister batterySavingMode: ", "PowerSavingModeObserver-->", "SystemUi--Statusbar", this.batterySavingMode);
        }
    }
}

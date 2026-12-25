package com.oplus.systemui.aod.proxy;

import android.content.Context;
import android.net.Uri;
import com.oplus.systemui.aod.aodclock.constant.AodConstants;
import com.oplusos.keyguard.utils.KgdLogUtil;
import com.oplusos.systemui.common.multiuser.MultiUserContentHelper;
import com.oplusos.systemui.common.observer.AbstractObserver;
import com.oplusos.systemui.common.settingsvalue.AbsSettingsValueProxy;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class AodEnableEnergySavingObserver extends AbstractObserver {
    private static String TAG = "AodEnableEnergySavingObserver";
    public int aodEnableEnergySaving;
    public static final Companion Companion = new Companion();
    private static final Lazy instance$delegate = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) new AodEnableEnergySavingObserver$$ExternalSyntheticLambda0());

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final AodEnableEnergySavingObserver getInstance() {
            return (AodEnableEnergySavingObserver) AodEnableEnergySavingObserver.instance$delegate.getValue();
        }
    }

    public final int getAodEnableEnergySaving() {
        return this.aodEnableEnergySaving;
    }

    public final boolean getAodEnableEnergySavingOpen() {
        return this.aodEnableEnergySaving != 0;
    }

    @Override // com.oplusos.systemui.common.observer.AbstractObserver
    public String getKey() {
        return "Setting_AodUserEnergySavingSet";
    }

    @Override // com.oplusos.systemui.common.observer.AbstractObserver
    public Uri getUri(Context context) {
        return MultiUserContentHelper.Companion.getSecureUri(getKey());
    }

    @Override // com.oplusos.systemui.common.observer.AbstractObserver
    public final void onChange(boolean z) {
        Context context = getContext();
        if (context == null) {
            KgdLogUtil.e(TAG, "AodEnableEnergySavingObserver context is null");
            return;
        }
        int secureIntValue = AbsSettingsValueProxy.getSecureIntValue(context, "Setting_AodUserEnergySavingSet", AodConstants.getDefaultAodUserEnergySavingSet());
        if (secureIntValue != this.aodEnableEnergySaving) {
            this.aodEnableEnergySaving = secureIntValue;
            super.onChange(z);
        }
    }

    @Override // com.oplusos.systemui.common.observer.AbstractObserver
    public void onRegister(Context context) {
        super.onRegister(context);
        this.aodEnableEnergySaving = AbsSettingsValueProxy.getSecureIntValue(context, "Setting_AodUserEnergySavingSet", AodConstants.getDefaultAodUserEnergySavingSet());
    }

    public final void setAodEnableEnergySaving(int i) {
        this.aodEnableEnergySaving = i;
    }
}

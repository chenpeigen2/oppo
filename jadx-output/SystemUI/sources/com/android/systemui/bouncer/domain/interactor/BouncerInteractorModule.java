package com.android.systemui.bouncer.domain.interactor;

import android.content.Context;
import android.content.Intent;
import android.telecom.TelecomManager;
import android.telephony.euicc.EuiccManager;
import com.android.internal.util.EmergencyAffordanceManager;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class BouncerInteractorModule {
    public static final BouncerInteractorModule INSTANCE = new BouncerInteractorModule();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.bouncer.domain.interactor.BouncerInteractorModule$emergencyDialerIntentFactory$1, reason: invalid class name */
    /* loaded from: classes6.dex */
    public final class AnonymousClass1 implements EmergencyDialerIntentFactory {
        public /* synthetic */ TelecomManager $telecomManager;

        @Override // com.android.systemui.bouncer.domain.interactor.EmergencyDialerIntentFactory
        public final Intent invoke() {
            TelecomManager telecomManager = this.$telecomManager;
            if (telecomManager != null) {
                return telecomManager.createLaunchEmergencyDialerIntent(null);
            }
            return null;
        }
    }

    public final EmergencyAffordanceManager emergencyAffordanceManager(Context context) {
        return new EmergencyAffordanceManager(context);
    }

    public final EmergencyDialerIntentFactory emergencyDialerIntentFactory(TelecomManager telecomManager) {
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.$telecomManager = telecomManager;
        VarHandle.storeStoreFence();
        return anonymousClass1;
    }

    public final EuiccManager provideEuiccManager(Context context) {
        return (EuiccManager) context.getSystemService("euicc");
    }
}

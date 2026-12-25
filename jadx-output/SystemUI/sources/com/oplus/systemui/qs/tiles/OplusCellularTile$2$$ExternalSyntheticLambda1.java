package com.oplus.systemui.qs.tiles;

import android.os.Handler;
import android.telephony.SubscriptionInfo;
import android.telephony.SubscriptionManager;
import android.text.TextUtils;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.oplus.systemui.qs.tiles.OplusCellularTile;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class OplusCellularTile$2$$ExternalSyntheticLambda1 implements Runnable {
    public /* synthetic */ OplusCellularTile.AnonymousClass2 f$0;
    public /* synthetic */ int f$1;
    public /* synthetic */ int f$2;

    @Override // java.lang.Runnable
    public final void run() {
        OplusCellularTile.AnonymousClass2 anonymousClass2 = this.f$0;
        int i = this.f$1;
        int i2 = this.f$2;
        OplusCellularTile oplusCellularTile = anonymousClass2.this$0;
        if (SubscriptionManager.isValidSubscriptionId(i) && SubscriptionManager.isValidSlotIndex(i2)) {
            KeyguardUpdateMonitor keyguardUpdateMonitor = oplusCellularTile.mKeyguardUpdateMonitor;
            SubscriptionInfo subscriptionInfoForSubId = keyguardUpdateMonitor != null ? keyguardUpdateMonitor.getSubscriptionInfoForSubId(i) : null;
            String number = "";
            oplusCellularTile.mCarrierLineNumber[i2] = "";
            oplusCellularTile.mCarrierDataUsage[i2] = "";
            if (subscriptionInfoForSubId != null) {
                number = subscriptionInfoForSubId.getNumber();
                oplusCellularTile.mCarrierDataUsage[i2] = oplusCellularTile.mOplusDataUsageController.getDataUsageInfo(i);
            }
            if (TextUtils.isEmpty(number)) {
                LogUtil.i(LogUtil.TAG_QS, oplusCellularTile.TAG, "rawNumber is empty will get line number");
                String line1Number = oplusCellularTile.mTelephonyManager.getLine1Number(i);
                if (TextUtils.isEmpty(line1Number)) {
                    return;
                }
                oplusCellularTile.mCarrierLineNumber[i2] = line1Number;
                oplusCellularTile.mCarrierPhoneNumber[i2] = line1Number;
                oplusCellularTile.mCarrierDataUsage[i2] = oplusCellularTile.mOplusDataUsageController.getDataUsageInfo(i);
                Handler handler = oplusCellularTile.mMainLooperHandler;
                OplusCellularTile$2$$ExternalSyntheticLambda0 oplusCellularTile$2$$ExternalSyntheticLambda0 = new OplusCellularTile$2$$ExternalSyntheticLambda0(1);
                oplusCellularTile$2$$ExternalSyntheticLambda0.f$0 = anonymousClass2;
                VarHandle.storeStoreFence();
                handler.post(oplusCellularTile$2$$ExternalSyntheticLambda0);
            }
        }
    }
}

package com.android.systemui.keyguard;

import android.app.PendingIntent;
import android.content.Intent;
import android.os.SystemClock;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import com.android.systemui.util.time.SystemClockImpl;
import com.oplusos.keyguard.utils.KgdLogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class KeyguardViewMediator$$ExternalSyntheticLambda24 implements Runnable {
    public /* synthetic */ KeyguardViewMediator f$0;
    public /* synthetic */ int f$1;
    public /* synthetic */ long f$2;

    @Override // java.lang.Runnable
    public final void run() {
        KeyguardViewMediator keyguardViewMediator = this.f$0;
        int i = this.f$1;
        long j = this.f$2;
        ((SystemClockImpl) keyguardViewMediator.mSystemClock).getClass();
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        KgdLogUtil.d("KeyguardViewMediator", "setDelayedKeyguardAlarm start, seq=" + i + ", when=" + j);
        Intent intent = new Intent("com.android.internal.policy.impl.PhoneWindowManager.DELAYED_KEYGUARD");
        intent.setPackage(keyguardViewMediator.mContext.getPackageName());
        intent.putExtra("seq", i);
        intent.addFlags(268435456);
        intent.setPackage("com.android.systemui");
        keyguardViewMediator.mAlarmManager.setExactAndAllowWhileIdle(2, j, PendingIntent.getBroadcast(keyguardViewMediator.mContext, 0, intent, 335544320));
        StringBuilder sbM = ListPopupWindow$$ExternalSyntheticOutline0.m(i, "setDelayedKeyguardAlarm end, seq=", ", cost=");
        sbM.append(SystemClock.elapsedRealtime() - jElapsedRealtime);
        KgdLogUtil.d("KeyguardViewMediator", sbM.toString());
    }
}

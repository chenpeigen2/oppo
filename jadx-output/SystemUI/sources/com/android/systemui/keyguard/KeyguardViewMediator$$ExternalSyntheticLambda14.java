package com.android.systemui.keyguard;

import android.app.PendingIntent;
import android.content.Intent;
import android.os.SystemClock;
import android.os.UserHandle;
import android.os.UserManager;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import com.android.systemui.util.time.SystemClockImpl;
import com.oplusos.keyguard.utils.KgdLogUtil;
import com.oplusos.systemui.common.utils.Util;
import java.io.Serializable;
import java.util.ArrayList;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final /* synthetic */ class KeyguardViewMediator$$ExternalSyntheticLambda14 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ KeyguardViewMediator f$0;
    public /* synthetic */ Object f$1;
    public /* synthetic */ Object f$2;
    public /* synthetic */ int f$3;

    public /* synthetic */ KeyguardViewMediator$$ExternalSyntheticLambda14(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                KeyguardViewMediator keyguardViewMediator = this.f$0;
                UserManager userManager = (UserManager) this.f$1;
                UserHandle userHandle = (UserHandle) this.f$2;
                int i = this.f$3;
                keyguardViewMediator.getClass();
                for (int i2 : userManager.getProfileIdsWithDisabled(userHandle.getIdentifier())) {
                    keyguardViewMediator.mContext.sendBroadcastAsUser(KeyguardViewMediator.USER_PRESENT_INTENT, UserHandle.of(i2), null, KeyguardViewMediator.USER_PRESENT_INTENT_OPTIONS);
                }
                if (!Util.isChildrenOrStudyCenterMode() || keyguardViewMediator.mNeeedSendUserPresentInChildrenOrStudyCenterMode) {
                    keyguardViewMediator.mNeeedSendUserPresentInChildrenOrStudyCenterMode = false;
                    keyguardViewMediator.mLockPatternUtils.userPresent(i);
                    break;
                }
                break;
            default:
                KeyguardViewMediator keyguardViewMediator2 = this.f$0;
                ArrayList arrayList = (ArrayList) this.f$1;
                ArrayList arrayList2 = (ArrayList) this.f$2;
                int i3 = this.f$3;
                ((SystemClockImpl) keyguardViewMediator2.mSystemClock).getClass();
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                StringBuilder sbM = ListPopupWindow$$ExternalSyntheticOutline0.m(i3, "setDelayedProfileLockAlarms start, seq=", ", count=");
                sbM.append(arrayList.size());
                KgdLogUtil.d("KeyguardViewMediator", sbM.toString());
                for (int i4 = 0; i4 < arrayList.size(); i4++) {
                    Intent intent = new Intent("com.android.internal.policy.impl.PhoneWindowManager.DELAYED_LOCK");
                    intent.setPackage(keyguardViewMediator2.mContext.getPackageName());
                    intent.putExtra("seq", i3);
                    intent.putExtra("android.intent.extra.USER_ID", (Serializable) arrayList.get(i4));
                    intent.addFlags(268435456);
                    intent.setPackage("com.android.systemui");
                    keyguardViewMediator2.mAlarmManager.setExactAndAllowWhileIdle(2, ((Long) arrayList2.get(i4)).longValue(), PendingIntent.getBroadcast(keyguardViewMediator2.mContext, 0, intent, 335544320));
                }
                StringBuilder sbM2 = ListPopupWindow$$ExternalSyntheticOutline0.m(i3, "setDelayedProfileLockAlarms end, seq=", ", cost=");
                sbM2.append(SystemClock.elapsedRealtime() - jElapsedRealtime);
                KgdLogUtil.d("KeyguardViewMediator", sbM2.toString());
                break;
        }
    }
}

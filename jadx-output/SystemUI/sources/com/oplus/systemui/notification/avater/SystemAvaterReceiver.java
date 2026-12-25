package com.oplus.systemui.notification.avater;

import com.oplusos.systemui.common.receiver.AbstractReceiver;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class SystemAvaterReceiver extends AbstractReceiver {
    public static volatile SystemAvaterReceiver sInstance;
    public boolean mClickAvatarNotificationFlag;
    public int mStatusBarState;

    public static SystemAvaterReceiver getInstance() {
        if (sInstance == null) {
            synchronized (SystemAvaterReceiver.class) {
                try {
                    if (sInstance == null) {
                        SystemAvaterReceiver systemAvaterReceiver = new SystemAvaterReceiver();
                        systemAvaterReceiver.mStatusBarState = 0;
                        systemAvaterReceiver.mClickAvatarNotificationFlag = false;
                        SystemAvaterReceiver$$ExternalSyntheticLambda0 systemAvaterReceiver$$ExternalSyntheticLambda0 = new SystemAvaterReceiver$$ExternalSyntheticLambda0();
                        systemAvaterReceiver$$ExternalSyntheticLambda0.f$0 = systemAvaterReceiver;
                        VarHandle.storeStoreFence();
                        systemAvaterReceiver.addListener(systemAvaterReceiver$$ExternalSyntheticLambda0);
                        sInstance = systemAvaterReceiver;
                    }
                } finally {
                }
            }
        }
        return sInstance;
    }

    @Override // com.oplusos.systemui.common.receiver.AbstractReceiver
    public String[] getActions() {
        return new String[]{"android.intent.switch_user", "android.intent.action.USER_SWITCHED", "android.intent.action.USER_REMOVED"};
    }
}

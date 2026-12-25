package com.oplus.systemui.notification.aon;

import android.content.Context;
import android.net.Uri;
import android.util.Log;
import com.oplusos.systemui.common.multiuser.MultiUserContentHelper;
import com.oplusos.systemui.common.observer.AbstractObserver;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public abstract class AonEnableObserver extends AbstractObserver {
    public static final Companion Companion = new Companion();
    public static final String SMART_ANTI_VOYEUR_ENABLE = "smart_anti_voyeur_enable";
    private static final String TAG = "AonEnableObserver";
    public boolean isAonEnabled;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    @Override // com.oplusos.systemui.common.observer.AbstractObserver
    public String getKey() {
        return SMART_ANTI_VOYEUR_ENABLE;
    }

    @Override // com.oplusos.systemui.common.observer.AbstractObserver
    public Uri getUri(Context context) {
        return MultiUserContentHelper.Companion.getSecureUri(getKey());
    }

    @Override // com.oplusos.systemui.common.observer.AbstractObserver
    public void onChange(boolean z) {
        Context context = getContext();
        if (context == null) {
            return;
        }
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
            Log.d("SystemUi--Notification", "AonEnableObserver-->onChange");
        }
        this.isAonEnabled = AonEnableSettingsValueProxy.Companion.getAonSwitchState(context);
        super.onChange(z);
    }

    @Override // com.oplusos.systemui.common.observer.AbstractObserver
    public void onRegister(Context context) {
        super.onRegister(context);
        this.isAonEnabled = AonEnableSettingsValueProxy.Companion.getAonSwitchState(context);
    }
}

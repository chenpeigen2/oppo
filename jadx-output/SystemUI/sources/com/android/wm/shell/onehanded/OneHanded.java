package com.android.wm.shell.onehanded;

import android.content.res.Configuration;
import android.os.SystemProperties;
import com.android.wm.shell.shared.annotations.ExternalThread;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
@ExternalThread
/* loaded from: classes4.dex */
public interface OneHanded {
    public static final boolean sIsSupportOneHandedMode = SystemProperties.getBoolean(OneHandedController.SUPPORT_ONE_HANDED_MODE, false);

    default IOneHanded createExternalInterface() {
        return null;
    }

    boolean isOneHandedEnabled();

    void onConfigChanged(Configuration configuration);

    void onKeyguardVisibilityChanged(boolean z);

    void onUserSwitch(int i);

    void registerEventCallback(OneHandedEventCallback oneHandedEventCallback);

    void registerTransitionCallback(OneHandedTransitionCallback oneHandedTransitionCallback);

    void setLockedDisabled(boolean z, boolean z2);

    void startOneHanded();

    void stopOneHanded();

    void stopOneHanded(int i);
}

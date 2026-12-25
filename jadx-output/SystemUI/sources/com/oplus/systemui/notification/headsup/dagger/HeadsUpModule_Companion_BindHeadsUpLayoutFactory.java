package com.oplus.systemui.notification.headsup.dagger;

import com.oplus.systemui.notification.headsup.windowframe.HeadsUpContainerWindow;
import com.oplus.systemui.notification.headsup.windowframe.HeadsUpLayout;
import dagger.internal.Factory;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public abstract class HeadsUpModule_Companion_BindHeadsUpLayoutFactory implements Factory {
    public static HeadsUpLayout bindHeadsUpLayout(HeadsUpContainerWindow headsUpContainerWindow) {
        HeadsUpLayout headsUpLayoutBindHeadsUpLayout = HeadsUpModule.Companion.bindHeadsUpLayout(headsUpContainerWindow);
        headsUpLayoutBindHeadsUpLayout.getClass();
        return headsUpLayoutBindHeadsUpLayout;
    }
}

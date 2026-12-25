package com.oplus.systemui.statusbar.notification.helper;

import android.content.Context;
import com.android.systemui.statusbar.policy.ConfigurationController;
import com.oplus.systemui.notification.interruption.gamespace.QSNoDisturbObserver;
import com.oplus.systemui.statusbar.observer.GameBarrageObserver;
import com.oplus.systemui.statusbar.observer.GameSpaceObserver;
import com.oplus.systemui.statusbar.observer.InCallUIFloatingWindowObserver;
import dagger.internal.Factory;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public abstract class HeadsUpHelper_Factory implements Factory {
    public static HeadsUpHelper newInstance(Context context, GameSpaceObserver gameSpaceObserver, QSNoDisturbObserver qSNoDisturbObserver, GameBarrageObserver gameBarrageObserver, InCallUIFloatingWindowObserver inCallUIFloatingWindowObserver, ConfigurationController configurationController) {
        return new HeadsUpHelper(context, gameSpaceObserver, qSNoDisturbObserver, gameBarrageObserver, inCallUIFloatingWindowObserver, configurationController);
    }
}

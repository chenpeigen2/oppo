package com.oplus.systemui.notification.collection.sleepmode;

import android.content.Context;
import com.android.systemui.CoreStartable;
import com.android.systemui.statusbar.notification.collection.NotifPipeline;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OplusSleepModeManager implements CoreStartable {
    private final Context context;
    private final NotifPipeline pipeline;

    public OplusSleepModeManager(Context context, NotifPipeline notifPipeline) {
        this.context = context;
        this.pipeline = notifPipeline;
    }

    @Override // com.android.systemui.CoreStartable
    public final void start() {
        SleepModeHelper.Companion.getInstance().init$vendor__oplus__packages__apps__systemui__oplus_systemui__android_common__Oplus_SystemUI_application_domestic(this.context);
    }
}

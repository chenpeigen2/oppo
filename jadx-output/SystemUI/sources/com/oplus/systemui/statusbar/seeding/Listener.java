package com.oplus.systemui.statusbar.seeding;

import android.content.Context;
import android.view.MotionEvent;
import com.android.systemui.plugins.statusbar.SeedlingPlugin;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface Listener {
    default void onDispatchTouchEvent(MotionEvent motionEvent) {
    }

    void onPluginAdded(SeedlingPlugin seedlingPlugin, Context context);

    void onPluginRemove(SeedlingPlugin seedlingPlugin);
}

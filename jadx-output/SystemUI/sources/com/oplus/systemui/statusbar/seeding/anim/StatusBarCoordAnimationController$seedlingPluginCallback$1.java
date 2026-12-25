package com.oplus.systemui.statusbar.seeding.anim;

import android.content.Context;
import android.view.MotionEvent;
import com.android.systemui.plugins.statusbar.SeedlingPlugin;
import com.oplus.systemui.statusbar.seeding.Listener;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class StatusBarCoordAnimationController$seedlingPluginCallback$1 implements Listener {
    public /* synthetic */ StatusBarCoordAnimationController this$0;

    @Override // com.oplus.systemui.statusbar.seeding.Listener
    public /* bridge */ /* synthetic */ void onDispatchTouchEvent(MotionEvent motionEvent) {
        super.onDispatchTouchEvent(motionEvent);
    }

    @Override // com.oplus.systemui.statusbar.seeding.Listener
    public final void onPluginAdded(SeedlingPlugin seedlingPlugin, Context context) {
        if (seedlingPlugin != null) {
            seedlingPlugin.addChangeListener(this.this$0);
        }
    }

    @Override // com.oplus.systemui.statusbar.seeding.Listener
    public final void onPluginRemove(SeedlingPlugin seedlingPlugin) {
        if (seedlingPlugin != null) {
            seedlingPlugin.removeChangeListener(this.this$0);
        }
    }
}

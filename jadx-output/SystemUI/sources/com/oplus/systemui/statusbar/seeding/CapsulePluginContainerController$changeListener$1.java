package com.oplus.systemui.statusbar.seeding;

import android.os.Bundle;
import com.android.systemui.plugins.statusbar.SeedlingPlugin;
import com.android.systemui.statusbar.phone.StatusBarLocation;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class CapsulePluginContainerController$changeListener$1 implements SeedlingPlugin.ChangeListener {
    public /* synthetic */ CapsulePluginContainerController this$0;

    @Override // com.android.systemui.plugins.statusbar.SeedlingPlugin.ChangeListener
    public final void onChangeCancel(Bundle bundle) {
    }

    @Override // com.android.systemui.plugins.statusbar.SeedlingPlugin.ChangeListener
    public final void onChangeEnd(Bundle bundle) {
    }

    @Override // com.android.systemui.plugins.statusbar.SeedlingPlugin.ChangeListener
    public final void onChangeStart(Bundle bundle) {
    }

    @Override // com.android.systemui.plugins.statusbar.SeedlingPlugin.ChangeListener
    public final void onPreChange(Bundle bundle) {
        CapsulePluginContainerController capsulePluginContainerController = this.this$0;
        if (bundle.containsKey("hiddenIconList")) {
            capsulePluginContainerController.hiddenStatusBarIconView(bundle);
            return;
        }
        int i = bundle.getInt("placeholder_location", -1);
        int i2 = bundle.getInt("placeholder_width");
        if (i == 0) {
            ConcurrentHashMap concurrentHashMap = capsulePluginContainerController.capsuleWithMap;
            StatusBarLocation statusBarLocation = StatusBarLocation.HOME;
            concurrentHashMap.put(statusBarLocation, Integer.valueOf(i2));
            capsulePluginContainerController.notifyRect(statusBarLocation);
            return;
        }
        if (i == 1) {
            ConcurrentHashMap concurrentHashMap2 = capsulePluginContainerController.capsuleWithMap;
            StatusBarLocation statusBarLocation2 = StatusBarLocation.KEYGUARD;
            concurrentHashMap2.put(statusBarLocation2, Integer.valueOf(i2));
            capsulePluginContainerController.notifyRect(statusBarLocation2);
            return;
        }
        if (i != 3) {
            return;
        }
        ConcurrentHashMap concurrentHashMap3 = capsulePluginContainerController.capsuleWithMap;
        StatusBarLocation statusBarLocation3 = StatusBarLocation.HOME;
        concurrentHashMap3.put(statusBarLocation3, Integer.valueOf(i2));
        ConcurrentHashMap concurrentHashMap4 = capsulePluginContainerController.capsuleWithMap;
        StatusBarLocation statusBarLocation4 = StatusBarLocation.KEYGUARD;
        concurrentHashMap4.put(statusBarLocation4, Integer.valueOf(i2));
        capsulePluginContainerController.notifyRect(statusBarLocation3);
        capsulePluginContainerController.notifyRect(statusBarLocation4);
    }
}

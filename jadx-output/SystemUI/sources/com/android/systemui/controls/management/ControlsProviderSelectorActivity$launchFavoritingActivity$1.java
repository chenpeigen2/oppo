package com.android.systemui.controls.management;

import android.app.ActivityOptions;
import android.content.ComponentName;
import android.content.Intent;
import android.util.Pair;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ControlsProviderSelectorActivity$launchFavoritingActivity$1 implements Runnable {
    public /* synthetic */ ComponentName $component;
    public /* synthetic */ ControlsProviderSelectorActivity this$0;

    @Override // java.lang.Runnable
    public final void run() {
        ComponentName componentName = this.$component;
        if (componentName != null) {
            ControlsProviderSelectorActivity controlsProviderSelectorActivity = this.this$0;
            Intent intent = new Intent(controlsProviderSelectorActivity.getApplicationContext(), (Class<?>) ControlsFavoritingActivity.class);
            intent.putExtra("extra_app_label", controlsProviderSelectorActivity.listingController.getAppLabel(componentName));
            intent.putExtra("android.intent.extra.COMPONENT_NAME", componentName);
            intent.putExtra(ControlsFavoritingActivity.EXTRA_SOURCE, (byte) 1);
            controlsProviderSelectorActivity.startActivity(intent, ActivityOptions.makeSceneTransitionAnimation(controlsProviderSelectorActivity, new Pair[0]).toBundle());
        }
    }
}

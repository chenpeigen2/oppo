package com.android.systemui.tuner;

import android.content.Intent;
import android.net.Uri;
import android.view.View;
import com.android.systemui.tuner.PluginFragment;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class PluginFragment$PluginPreference$$ExternalSyntheticLambda1 implements View.OnLongClickListener {
    public /* synthetic */ PluginFragment.PluginPreference f$0;

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        PluginFragment.PluginPreference pluginPreference = this.f$0;
        Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
        intent.setData(Uri.fromParts("package", pluginPreference.mInfo.packageName, null));
        pluginPreference.getContext().startActivity(intent);
        return true;
    }
}

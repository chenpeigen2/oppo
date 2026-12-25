package com.android.systemui.tuner;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ResolveInfo;
import android.view.View;
import com.android.systemui.tuner.PluginFragment;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class PluginFragment$PluginPreference$$ExternalSyntheticLambda0 implements View.OnClickListener {
    public /* synthetic */ PluginFragment.PluginPreference f$0;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ResolveInfo resolveInfoResolveActivity = view.getContext().getPackageManager().resolveActivity(new Intent("com.android.systemui.action.PLUGIN_SETTINGS").setPackage(this.f$0.mInfo.packageName), 0);
        if (resolveInfoResolveActivity != null) {
            Context context = view.getContext();
            Intent intent = new Intent();
            ActivityInfo activityInfo = resolveInfoResolveActivity.activityInfo;
            context.startActivity(intent.setComponent(new ComponentName(activityInfo.packageName, activityInfo.name)));
        }
    }
}

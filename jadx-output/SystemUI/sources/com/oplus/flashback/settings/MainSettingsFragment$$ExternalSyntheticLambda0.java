package com.oplus.flashback.settings;

import android.content.ComponentName;
import android.content.DialogInterface;
import android.content.Intent;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class MainSettingsFragment$$ExternalSyntheticLambda0 implements DialogInterface.OnClickListener {
    public /* synthetic */ MainSettingsFragment f$0;

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        MainSettingsFragment mainSettingsFragment = this.f$0;
        Intent intent = new Intent("com.oplus.aod.action.external_edit");
        intent.setComponent(new ComponentName("com.oplus.aod", "com.oplus.aod.activity.AodExternalEditActivity"));
        intent.putExtra("scene_high_light_key", "key_aod_scene_info");
        mainSettingsFragment.startActivity(intent);
    }
}

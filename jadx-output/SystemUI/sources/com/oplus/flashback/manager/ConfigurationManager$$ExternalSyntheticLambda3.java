package com.oplus.flashback.manager;

import android.content.Context;
import android.content.SharedPreferences;
import com.oplus.flashback.utils.LogUtils;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class ConfigurationManager$$ExternalSyntheticLambda3 implements Runnable {
    public /* synthetic */ int f$0;
    public /* synthetic */ Context f$1;

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f$0;
        Context context = this.f$1;
        if (LogUtils.DEBUG_ALL) {
            LogUtils.d("ConfigurationManager", "setFlagOfShowFlashViews " + i);
        }
        SharedPreferences.Editor editorEdit = context.getSharedPreferences(ConfigurationManager.NAME_PREFERENCE_FILE, 0).edit();
        editorEdit.putInt("has_show_guide_views", i);
        editorEdit.apply();
    }
}

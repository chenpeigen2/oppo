package com.oplus.systemui.keyguard.data.personalise.observer;

import android.content.SharedPreferences;
import android.util.Log;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class AssociatedSignalHub$sharedPreferencesListener$1 implements SharedPreferences.OnSharedPreferenceChangeListener {
    public /* synthetic */ AssociatedSignalHub this$0;

    @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
    public final void onSharedPreferenceChanged(SharedPreferences sharedPreferences, String str) {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            Log.d("SystemUi--Keyguard", "AssociatedSignalHub-->OnSharedPreferenceChangeListener");
        }
        this.this$0.updateAffordanceConfig();
    }
}

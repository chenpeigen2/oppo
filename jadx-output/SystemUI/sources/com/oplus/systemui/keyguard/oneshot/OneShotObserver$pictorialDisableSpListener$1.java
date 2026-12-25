package com.oplus.systemui.keyguard.oneshot;

import android.content.SharedPreferences;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OneShotObserver$pictorialDisableSpListener$1 implements SharedPreferences.OnSharedPreferenceChangeListener {
    public /* synthetic */ OneShotObserver this$0;

    @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
    public final void onSharedPreferenceChanged(SharedPreferences sharedPreferences, String str) {
        if (str == null || (str.hashCode() == 1940303068 && str.equals("disable_one_shot_for_pictorial"))) {
            OneShotObserver oneShotObserver = this.this$0;
            sharedPreferences.getClass();
            oneShotObserver.refreshDisableOneShotForPictorial(sharedPreferences, "onSharedPreferenceChanged");
        }
    }
}

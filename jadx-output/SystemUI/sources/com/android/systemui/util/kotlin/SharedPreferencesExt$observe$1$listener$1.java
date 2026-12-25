package com.android.systemui.util.kotlin;

import android.content.SharedPreferences;
import kotlin.Unit;
import kotlinx.coroutines.channels.ProducerScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class SharedPreferencesExt$observe$1$listener$1 implements SharedPreferences.OnSharedPreferenceChangeListener {
    public /* synthetic */ ProducerScope $$this$conflatedCallbackFlow;

    @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
    public final void onSharedPreferenceChanged(SharedPreferences sharedPreferences, String str) {
        this.$$this$conflatedCallbackFlow.mo11133trySendJP2dKIU(Unit.INSTANCE);
    }
}

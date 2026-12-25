package com.android.systemui.util.kotlin;

import android.content.SharedPreferences;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.channels.ProducerScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class SharedPreferencesExt$observeValue$1$listener$1 implements SharedPreferences.OnSharedPreferenceChangeListener {
    public /* synthetic */ ProducerScope $$this$conflatedCallbackFlow;
    public /* synthetic */ Function1 $fetchValue;
    public /* synthetic */ String $key;
    public /* synthetic */ SharedPreferences $this_observeValue;

    @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
    public final void onSharedPreferenceChanged(SharedPreferences sharedPreferences, String str) {
        if (Intrinsics.areEqual(str, this.$key)) {
            this.$$this$conflatedCallbackFlow.mo11133trySendJP2dKIU(this.$fetchValue.invoke(this.$this_observeValue));
        }
    }
}

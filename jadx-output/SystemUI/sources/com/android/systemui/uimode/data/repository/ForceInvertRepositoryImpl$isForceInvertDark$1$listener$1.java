package com.android.systemui.uimode.data.repository;

import android.app.UiModeManager;
import kotlin.Unit;
import kotlinx.coroutines.channels.ProducerScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class ForceInvertRepositoryImpl$isForceInvertDark$1$listener$1 implements UiModeManager.ForceInvertStateChangeListener {
    public /* synthetic */ ProducerScope $$this$conflatedCallbackFlow;

    public final void onForceInvertStateChanged(int i) {
        this.$$this$conflatedCallbackFlow.mo11133trySendJP2dKIU(Unit.INSTANCE);
    }
}

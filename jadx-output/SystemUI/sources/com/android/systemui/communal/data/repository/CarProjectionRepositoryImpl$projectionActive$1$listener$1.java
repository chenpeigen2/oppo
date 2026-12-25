package com.android.systemui.communal.data.repository;

import android.app.UiModeManager;
import java.util.Set;
import kotlin.Unit;
import kotlinx.coroutines.channels.ProducerScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class CarProjectionRepositoryImpl$projectionActive$1$listener$1 implements UiModeManager.OnProjectionStateChangedListener {
    public /* synthetic */ ProducerScope $$this$conflatedCallbackFlow;

    public final void onProjectionStateChanged(int i, Set set) {
        this.$$this$conflatedCallbackFlow.mo11133trySendJP2dKIU(Unit.INSTANCE);
    }
}

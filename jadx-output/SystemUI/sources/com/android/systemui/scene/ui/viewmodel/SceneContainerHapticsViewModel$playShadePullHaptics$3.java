package com.android.systemui.scene.ui.viewmodel;

import com.google.android.msdl.data.model.MSDLToken;
import com.google.android.msdl.domain.MSDLPlayer;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.FlowCollector;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class SceneContainerHapticsViewModel$playShadePullHaptics$3 implements FlowCollector {
    public /* synthetic */ SceneContainerHapticsViewModel this$0;

    @Override // kotlinx.coroutines.flow.FlowCollector
    public final Object emit(Object obj, Continuation continuation) {
        ((Boolean) obj).getClass();
        MSDLPlayer mSDLPlayer = this.this$0.msdlPlayer;
        MSDLToken mSDLToken = MSDLToken.SWIPE_THRESHOLD_INDICATOR;
        MSDLPlayer.Companion companion = MSDLPlayer.Companion;
        mSDLPlayer.playToken(mSDLToken, null);
        return Unit.INSTANCE;
    }
}

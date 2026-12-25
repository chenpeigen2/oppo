package com.oplus.systemui.statusbar.pipeline.shared.domain.interactor;

import com.oplus.systemui.statusbar.pipeline.shared.domain.model.StatClockSeedlingState;
import com.oplus.systemui.statusbar.seeding.HiddenIconDispatcher;
import java.io.PrintWriter;
import java.util.ArrayList;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.coroutines.channels.ProducerScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class StatClockSeedlingInteractor$createSeedlingStateFlow$1$receiver$1 implements HiddenIconDispatcher.HiddenReceiver {
    public /* synthetic */ ProducerScope $$this$callbackFlow;
    public /* synthetic */ Ref$ObjectRef $currentState;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.android.systemui.Dumpable
    public final void dump(PrintWriter printWriter, String[] strArr) {
        printWriter.println("StatClockSeedlingInteractor seedlingState:");
        printWriter.println("  hiddenAreas=" + ((StatClockSeedlingState) this.$currentState.element).getHiddenAreas());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [T, com.oplus.systemui.statusbar.pipeline.shared.domain.model.StatClockSeedlingState, java.lang.Object] */
    @Override // com.oplus.systemui.statusbar.seeding.HiddenIconDispatcher.HiddenReceiver
    public final void onHiddenChanged(ArrayList arrayList, boolean z) {
        Ref$ObjectRef ref$ObjectRef = this.$currentState;
        ?? statClockSeedlingState = new StatClockSeedlingState(arrayList, z);
        ref$ObjectRef.element = statClockSeedlingState;
        this.$$this$callbackFlow.mo11133trySendJP2dKIU(statClockSeedlingState);
    }

    @Override // com.oplus.systemui.statusbar.seeding.HiddenIconDispatcher.HiddenReceiver
    public /* bridge */ /* synthetic */ void setHiddenIconListChanged(boolean z, ArrayList arrayList) {
        super.setHiddenIconListChanged(z, arrayList);
    }
}

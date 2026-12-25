package com.android.systemui.statusbar.pipeline.shared.data.repository;

import com.android.systemui.statusbar.pipeline.shared.ConnectivityInputLogger;
import com.android.systemui.statusbar.pipeline.shared.data.repository.ConnectivityRepositoryImpl;
import com.android.systemui.tuner.TunerService;
import java.util.List;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.channels.ProducerScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class ConnectivityRepositoryImpl$forceHiddenSlots$1$callback$1 implements TunerService.Tunable {
    public /* synthetic */ ProducerScope $$this$conflatedCallbackFlow;
    public /* synthetic */ ConnectivityInputLogger $logger;
    public /* synthetic */ ConnectivityRepositoryImpl this$0;

    @Override // com.android.systemui.tuner.TunerService.Tunable
    public final void onTuningChanged(String str, String str2) {
        Set setAccess$toSlotSet;
        List listSplit$default;
        ConnectivityRepositoryImpl connectivityRepositoryImpl = this.this$0;
        if (Intrinsics.areEqual(str, ConnectivityRepositoryImpl.HIDDEN_ICONS_TUNABLE_KEY)) {
            this.$logger.logTuningChanged(str2);
            if (str2 == null || (listSplit$default = StringsKt__StringsKt.split$default(str2, new String[]{","}, 0, 6)) == null || (setAccess$toSlotSet = ConnectivityRepositoryImpl.Companion.access$toSlotSet(ConnectivityRepositoryImpl.Companion, listSplit$default, connectivityRepositoryImpl.connectivitySlots)) == null) {
                setAccess$toSlotSet = connectivityRepositoryImpl.defaultHiddenIcons;
            }
            this.$$this$conflatedCallbackFlow.mo11133trySendJP2dKIU(setAccess$toSlotSet);
        }
    }
}

package com.android.systemui.keyguard.data.quickaffordance;

import androidx.lifecycle.Observer;
import com.android.systemui.CoreStartable;
import com.android.systemui.keyguard.data.repository.KeyguardQuickAffordanceRepository;
import com.android.systemui.settings.UserFileManager;
import com.android.systemui.settings.UserTracker;
import com.android.systemui.util.RingerModeTracker;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class MuteQuickAffordanceCoreStartable implements CoreStartable {
    private final CoroutineDispatcher backgroundDispatcher;
    private final CoroutineScope coroutineScope;
    private final KeyguardQuickAffordanceRepository keyguardQuickAffordanceRepository;
    private final Observer observer;
    private final RingerModeTracker ringerModeTracker;
    private final UserFileManager userFileManager;
    private final UserTracker userTracker;

    public MuteQuickAffordanceCoreStartable(UserTracker userTracker, RingerModeTracker ringerModeTracker, UserFileManager userFileManager, KeyguardQuickAffordanceRepository keyguardQuickAffordanceRepository, CoroutineScope coroutineScope, CoroutineDispatcher coroutineDispatcher) {
        this.userTracker = userTracker;
        this.ringerModeTracker = ringerModeTracker;
        this.userFileManager = userFileManager;
        this.keyguardQuickAffordanceRepository = keyguardQuickAffordanceRepository;
        this.coroutineScope = coroutineScope;
        this.backgroundDispatcher = coroutineDispatcher;
        MuteQuickAffordanceCoreStartable$observer$1 muteQuickAffordanceCoreStartable$observer$1 = new MuteQuickAffordanceCoreStartable$observer$1();
        muteQuickAffordanceCoreStartable$observer$1.$tmp0 = this;
        VarHandle.storeStoreFence();
        this.observer = muteQuickAffordanceCoreStartable$observer$1;
    }

    @Override // com.android.systemui.CoreStartable
    public final void start() {
        StateFlow selections = this.keyguardQuickAffordanceRepository.getSelections();
        MuteQuickAffordanceCoreStartable$start$$inlined$map$1 muteQuickAffordanceCoreStartable$start$$inlined$map$1 = new MuteQuickAffordanceCoreStartable$start$$inlined$map$1();
        muteQuickAffordanceCoreStartable$start$$inlined$map$1.$this_unsafeTransform$inlined = selections;
        muteQuickAffordanceCoreStartable$start$$inlined$map$1.this$0 = this;
        VarHandle.storeStoreFence();
        FlowKt.launchIn(muteQuickAffordanceCoreStartable$start$$inlined$map$1, this.coroutineScope);
    }
}

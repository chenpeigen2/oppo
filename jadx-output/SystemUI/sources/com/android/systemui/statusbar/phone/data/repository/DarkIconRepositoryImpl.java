package com.android.systemui.statusbar.phone.data.repository;

import android.util.Log;
import com.android.app.displaylib.PerDisplayRepository;
import com.android.systemui.display.dagger.ReferenceSysUIDisplaySubcomponent;
import com.android.systemui.statusbar.phone.DarkIconDispatcherImpl;
import com.android.systemui.statusbar.phone.SysuiDarkIconDispatcher;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class DarkIconRepositoryImpl implements DarkIconRepository {
    private static final Companion Companion = new Companion();

    @Deprecated
    public static final String TAG = "DarkIconRepositoryImpl";
    private final PerDisplayRepository displaySubComponentRepository;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public DarkIconRepositoryImpl(PerDisplayRepository perDisplayRepository) {
        this.displaySubComponentRepository = perDisplayRepository;
    }

    @Override // com.android.systemui.statusbar.phone.data.repository.DarkIconRepository
    public StateFlow darkState(int i) {
        ReferenceSysUIDisplaySubcomponent referenceSysUIDisplaySubcomponent = (ReferenceSysUIDisplaySubcomponent) this.displaySubComponentRepository.get(i);
        if (referenceSysUIDisplaySubcomponent != null) {
            return FlowKt.asStateFlow(((DarkIconDispatcherImpl) referenceSysUIDisplaySubcomponent.getSysuiDarkIconDispatcher()).mDarkChangeFlow);
        }
        Log.e(TAG, "DarkIconDispatcher for display " + i + " is null. Returning flow of DarkChange.EMPTY");
        return StateFlowKt.MutableStateFlow(SysuiDarkIconDispatcher.DarkChange.EMPTY);
    }
}

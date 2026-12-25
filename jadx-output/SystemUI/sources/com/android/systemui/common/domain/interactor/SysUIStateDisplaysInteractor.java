package com.android.systemui.common.domain.interactor;

import android.view.Display;
import com.android.app.displaylib.PerDisplayRepository;
import com.android.systemui.display.data.repository.DisplayRepository;
import com.android.systemui.model.StateChange;
import com.android.systemui.model.SysUiState;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;
import kotlin.collections.SetsKt__SetsJVMKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class SysUIStateDisplaysInteractor {
    private static final Companion Companion = new Companion();

    @Deprecated
    public static final String TAG = "SysUIStateInteractor";
    private final DisplayRepository displayRepository;
    private final PerDisplayRepository sysUIStateRepository;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public SysUIStateDisplaysInteractor(PerDisplayRepository perDisplayRepository, DisplayRepository displayRepository) {
        this.sysUIStateRepository = perDisplayRepository;
        this.displayRepository = displayRepository;
    }

    public final void setFlags(int i, StateChange stateChange) {
        SysUiState sysUiState = (SysUiState) this.sysUIStateRepository.get(i);
        if (sysUiState != null) {
            stateChange.applyTo(sysUiState);
            sysUiState.commitUpdate();
        }
    }

    public final void setFlagsExclusivelyToDisplay(int i, StateChange stateChange) {
        setFlagsExclusivelyToDisplays(SetsKt__SetsJVMKt.setOf(Integer.valueOf(i)), stateChange);
    }

    public final void setFlagsExclusivelyToDisplays(Set<Integer> set, StateChange stateChange) {
        Iterable iterable = (Iterable) this.displayRepository.getDisplays().getValue();
        ArrayList arrayList = new ArrayList();
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            SysUiState sysUiState = (SysUiState) this.sysUIStateRepository.get(((Display) it.next()).getDisplayId());
            if (sysUiState != null) {
                arrayList.add(sysUiState);
            }
        }
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            SysUiState sysUiState2 = (SysUiState) obj;
            if (set.contains(Integer.valueOf(sysUiState2.getDisplayId()))) {
                stateChange.applyTo(sysUiState2);
            } else {
                stateChange.clearFrom(sysUiState2);
            }
        }
        int size2 = arrayList.size();
        while (i < size2) {
            Object obj2 = arrayList.get(i);
            i++;
            ((SysUiState) obj2).commitUpdate();
        }
    }
}

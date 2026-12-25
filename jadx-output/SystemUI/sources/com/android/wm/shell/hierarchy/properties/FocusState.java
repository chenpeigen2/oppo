package com.android.wm.shell.hierarchy.properties;

import androidx.compose.foundation.text.input.TextFieldBuffer$$ExternalSyntheticOutline0;
import com.android.wm.shell.hierarchy.updates.HierarchyChangeFlags;
import java.util.LinkedHashMap;
import java.util.Map;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class FocusState {
    private int globallyFocusedDisplayId;
    private int globallyFocusedTaskId = -1;
    private Map<Integer, Integer> perDisplayFocusedTaskId = new LinkedHashMap();

    public final void copyFrom(FocusState focusState) {
        this.globallyFocusedDisplayId = focusState.globallyFocusedDisplayId;
        this.globallyFocusedTaskId = focusState.globallyFocusedTaskId;
        this.perDisplayFocusedTaskId.clear();
        this.perDisplayFocusedTaskId.putAll(focusState.perDisplayFocusedTaskId);
    }

    public final void diff(FocusState focusState, HierarchyChangeFlags hierarchyChangeFlags) {
        hierarchyChangeFlags.compareAndSet(Integer.valueOf(this.globallyFocusedDisplayId), Integer.valueOf(focusState.globallyFocusedDisplayId), 201);
        hierarchyChangeFlags.compareAndSet(Integer.valueOf(this.globallyFocusedTaskId), Integer.valueOf(focusState.globallyFocusedTaskId), 201);
        hierarchyChangeFlags.compareAndSet(this.perDisplayFocusedTaskId, focusState.perDisplayFocusedTaskId, 201);
    }

    public final int getGloballyFocusedDisplayId() {
        return this.globallyFocusedDisplayId;
    }

    public final int getGloballyFocusedTaskId() {
        return this.globallyFocusedTaskId;
    }

    public final Map<Integer, Integer> getPerDisplayFocusedTaskId() {
        return this.perDisplayFocusedTaskId;
    }

    public final void setGloballyFocusedDisplayId(int i) {
        this.globallyFocusedDisplayId = i;
    }

    public final void setGloballyFocusedTaskId(int i) {
        this.globallyFocusedTaskId = i;
    }

    public final void setPerDisplayFocusedTaskId(Map<Integer, Integer> map) {
        this.perDisplayFocusedTaskId = map;
    }

    public String toString() {
        return TextFieldBuffer$$ExternalSyntheticOutline0.m(this.globallyFocusedDisplayId, this.globallyFocusedTaskId, "FOCUS display=", " task=");
    }
}

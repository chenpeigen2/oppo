package com.android.systemui.locationbutton.data.repository;

import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.snapshots.SnapshotStateMap;
import com.android.systemui.locationbutton.shared.model.ButtonModel;
import kotlin.jvm.functions.Function1;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class LocationButtonRepository {
    private final SnapshotStateMap buttonStatesMap = SnapshotStateKt.mutableStateMapOf();

    public final void clear() {
        this.buttonStatesMap.clear();
    }

    public final ButtonModel getButtonState(int i) {
        return (ButtonModel) this.buttonStatesMap.get(Integer.valueOf(i));
    }

    public final void removeButtonState(int i) {
        this.buttonStatesMap.remove(Integer.valueOf(i));
    }

    public final void setButtonState(int i, ButtonModel buttonModel) {
        this.buttonStatesMap.put(Integer.valueOf(i), buttonModel);
    }

    public final void updateButtonState(int i, Function1 function1) {
        ButtonModel buttonModel = (ButtonModel) this.buttonStatesMap.get(Integer.valueOf(i));
        if (buttonModel == null) {
            Path$$ExternalSyntheticBUOutline0.m((Object) ListPopupWindow$$ExternalSyntheticOutline0.m(i, "Failed to update ButtonModel: No state found for session ID "));
        } else {
            this.buttonStatesMap.put(Integer.valueOf(i), (ButtonModel) function1.invoke(buttonModel));
        }
    }
}

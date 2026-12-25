package com.android.systemui.controls.management;

import androidx.recyclerview.widget.RecyclerView;
import com.android.systemui.controls.controller.ControlInfo;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public interface ControlsModel {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface ControlsModelCallback {
        void onChange();

        void onFirstChange();
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface MoveHelper {
    }

    default void attachAdapter(RecyclerView.Adapter adapter) {
    }

    default void changeFavoriteStatus(String str, boolean z) {
    }

    List<ElementWrapper> getElements();

    List<ControlInfo> getFavorites();

    MoveHelper getMoveHelper();
}

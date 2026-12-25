package com.android.systemui.controls.controller;

import com.android.systemui.controls.ControlStatus;
import com.android.systemui.controls.controller.ControlsController;
import java.lang.invoke.VarHandle;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class ControlsControllerKt {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.controls.controller.ControlsControllerKt$createLoadDataObject$1, reason: invalid class name */
    public final class AnonymousClass1 implements ControlsController.LoadData {
        public List allControls;
        public boolean errorOnLoad;
        public List favoritesIds;

        @Override // com.android.systemui.controls.controller.ControlsController.LoadData
        public List<ControlStatus> getAllControls() {
            return this.allControls;
        }

        @Override // com.android.systemui.controls.controller.ControlsController.LoadData
        public boolean getErrorOnLoad() {
            return this.errorOnLoad;
        }

        @Override // com.android.systemui.controls.controller.ControlsController.LoadData
        public List<String> getFavoritesIds() {
            return this.favoritesIds;
        }
    }

    public static final ControlsController.LoadData createLoadDataObject(List<ControlStatus> list, List<String> list2, boolean z) {
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.allControls = list;
        anonymousClass1.favoritesIds = list2;
        anonymousClass1.errorOnLoad = z;
        VarHandle.storeStoreFence();
        return anonymousClass1;
    }
}

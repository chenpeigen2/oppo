package com.android.systemui.controls.controller;

import android.content.ComponentName;
import android.os.UserHandle;
import android.service.controls.actions.ControlAction;
import com.android.systemui.util.UserAwareController;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface ControlsBindingController extends UserAwareController {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface LoadCallback extends Consumer {
        void error(String str);
    }

    void action(ComponentName componentName, ControlInfo controlInfo, ControlAction controlAction);

    Runnable bindAndLoad(ComponentName componentName, LoadCallback loadCallback);

    void bindAndLoadSuggested(ComponentName componentName, LoadCallback loadCallback);

    void bindService(ComponentName componentName);

    void bindServiceForPanel(ComponentName componentName);

    @Override // com.android.systemui.util.UserAwareController
    /* bridge */ /* synthetic */ default void changeUser(UserHandle userHandle) {
        super.changeUser(userHandle);
    }

    @Override // com.android.systemui.util.UserAwareController
    /* synthetic */ int getCurrentUserId();

    void onComponentRemoved(ComponentName componentName);

    void subscribe(StructureInfo structureInfo);
}

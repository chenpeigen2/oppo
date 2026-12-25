package com.android.wm.shell.compatui.impl;

import android.content.Context;
import com.android.wm.shell.common.DisplayController;
import com.android.wm.shell.common.SyncTransactionQueue;
import com.android.wm.shell.compatui.api.CompatUIComponent;
import com.android.wm.shell.compatui.api.CompatUIComponentFactory;
import com.android.wm.shell.compatui.api.CompatUIComponentRepository;
import com.android.wm.shell.compatui.api.CompatUIInfo;
import com.android.wm.shell.compatui.api.CompatUISharedStateRepository;
import com.android.wm.shell.compatui.api.CompatUISpec;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class DefaultCompatUIComponentFactory implements CompatUIComponentFactory {
    private final CompatUIComponentRepository componentUIComponentRepository;
    private final Context context;
    private final DisplayController displayController;
    private final CompatUISharedStateRepository sharedStateRepository;
    private final SyncTransactionQueue syncQueue;

    public DefaultCompatUIComponentFactory(Context context, SyncTransactionQueue syncTransactionQueue, DisplayController displayController, CompatUIComponentRepository compatUIComponentRepository, CompatUISharedStateRepository compatUISharedStateRepository) {
        this.context = context;
        this.syncQueue = syncTransactionQueue;
        this.displayController = displayController;
        this.componentUIComponentRepository = compatUIComponentRepository;
        this.sharedStateRepository = compatUISharedStateRepository;
    }

    @Override // com.android.wm.shell.compatui.api.CompatUIComponentFactory
    public CompatUIComponent create(CompatUISpec compatUISpec, String str, CompatUIInfo compatUIInfo) {
        return new CompatUIComponent(compatUISpec, str, this.context, this.sharedStateRepository, this.componentUIComponentRepository, compatUIInfo, this.syncQueue, this.displayController.getDisplayLayout(compatUIInfo.getTaskInfo().displayId));
    }
}

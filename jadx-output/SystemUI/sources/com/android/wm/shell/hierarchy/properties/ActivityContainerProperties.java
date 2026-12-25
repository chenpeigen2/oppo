package com.android.wm.shell.hierarchy.properties;

import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.wm.shell.dagger.hierarchy.WmSyncedProperty;
import com.oplus.systemui.scenario.host.impl.data.util.ScenarioDataTransformUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class ActivityContainerProperties extends ContainerProperties {
    private final int taskId;

    public ActivityContainerProperties(@WmSyncedProperty int i) {
        super(0, 1, null);
        this.taskId = i;
    }

    @Override // com.android.wm.shell.hierarchy.properties.ContainerProperties
    public ActivityContainerProperties copy() {
        ActivityContainerProperties activityContainerProperties = new ActivityContainerProperties(this.taskId);
        activityContainerProperties.copyFrom(this);
        return activityContainerProperties;
    }

    public final int getTaskId() {
        return this.taskId;
    }

    @Override // com.android.wm.shell.hierarchy.properties.ContainerProperties
    public String getTypeName() {
        return ScenarioDataTransformUtil.ACTIVITY;
    }

    @Override // com.android.wm.shell.hierarchy.properties.ContainerProperties
    public String propsToString() {
        return KeyguardLogger$$ExternalSyntheticOutline0.m("taskId=", this.taskId, " ", super.propsToString());
    }
}

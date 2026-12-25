package com.android.wm.shell.hierarchy.properties;

import android.window.TransitionInfo;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.wm.shell.dagger.hierarchy.WmSyncedProperty;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class DisplayAreaContainerProperties extends ContainerProperties {
    private final int featureId;

    public DisplayAreaContainerProperties(@WmSyncedProperty int i) {
        super(0, 1, null);
        this.featureId = i;
    }

    @Override // com.android.wm.shell.hierarchy.properties.ContainerProperties
    public DisplayAreaContainerProperties copy() {
        DisplayAreaContainerProperties displayAreaContainerProperties = new DisplayAreaContainerProperties(this.featureId);
        displayAreaContainerProperties.copyFrom(this);
        return displayAreaContainerProperties;
    }

    public final int getFeatureId() {
        return this.featureId;
    }

    @Override // com.android.wm.shell.hierarchy.properties.ContainerProperties
    public String getTypeName() {
        return this.featureId == 1 ? "TDA" : "DA";
    }

    @Override // com.android.wm.shell.hierarchy.properties.ContainerProperties
    public String propsToString() {
        return KeyguardLogger$$ExternalSyntheticOutline0.m("featureId=", this.featureId, " | ", super.propsToString());
    }

    @Override // com.android.wm.shell.hierarchy.properties.ContainerProperties
    public void updateFromWindowChange(TransitionInfo.Change change) {
        super.updateFromWindowChange(change);
    }
}

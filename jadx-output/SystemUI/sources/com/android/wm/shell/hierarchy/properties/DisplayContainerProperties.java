package com.android.wm.shell.hierarchy.properties;

import android.content.Context;
import android.content.res.Configuration;
import android.hardware.display.DisplayManager;
import android.view.InsetsState;
import android.window.TransitionInfo;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.wm.shell.dagger.hierarchy.WmSyncedProperty;
import com.android.wm.shell.hierarchy.updates.HierarchyChangeFlags;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class DisplayContainerProperties extends ContainerProperties {
    private Context cachedContext;
    private final int displayId;
    private final DisplayInsetsState insetsState;
    private final Configuration tmpConfig;

    public DisplayContainerProperties(@WmSyncedProperty int i) {
        super(0, 1, null);
        this.displayId = i;
        this.insetsState = new DisplayInsetsState(this);
        this.tmpConfig = new Configuration();
    }

    @WmSyncedProperty
    public static /* synthetic */ void getInsetsState$annotations() {
    }

    @Override // com.android.wm.shell.hierarchy.properties.ContainerProperties
    public DisplayContainerProperties copy() {
        DisplayContainerProperties displayContainerProperties = new DisplayContainerProperties(this.displayId);
        displayContainerProperties.copyFrom(this);
        return displayContainerProperties;
    }

    @Override // com.android.wm.shell.hierarchy.properties.ContainerProperties
    public void copyFrom(ContainerProperties containerProperties) {
        this.insetsState.copyFrom(((DisplayContainerProperties) containerProperties).insetsState);
        super.copyFrom(containerProperties);
    }

    public final Context createWindowContext(Context context) {
        return getDisplayContext(context).createWindowContext(2, null);
    }

    @Override // com.android.wm.shell.hierarchy.properties.ContainerProperties
    public void diff(ContainerProperties containerProperties, HierarchyChangeFlags hierarchyChangeFlags) {
        super.diff(containerProperties, hierarchyChangeFlags);
        this.insetsState.diff(((DisplayContainerProperties) containerProperties).insetsState, hierarchyChangeFlags);
    }

    public final Context getDisplayContext(Context context) {
        Context context2 = this.cachedContext;
        if (context2 != null) {
            context2.getClass();
            return context2;
        }
        if (this.displayId != 0) {
            DisplayManager displayManager = (DisplayManager) context.getSystemService(DisplayManager.class);
            displayManager.getClass();
            context = context.createDisplayContext(displayManager.getDisplay(this.displayId));
        }
        this.cachedContext = context;
        context.getClass();
        return context;
    }

    public final int getDisplayId() {
        return this.displayId;
    }

    public final DisplayInsetsState getInsetsState() {
        return this.insetsState;
    }

    @Override // com.android.wm.shell.hierarchy.properties.ContainerProperties
    public String getTypeName() {
        return ListPopupWindow$$ExternalSyntheticOutline0.m(this.displayId, "Display#");
    }

    @Override // com.android.wm.shell.hierarchy.properties.ContainerProperties
    public String propsToString() {
        int i = this.displayId;
        String strPropsToString = super.propsToString();
        DisplayInsetsState displayInsetsState = this.insetsState;
        StringBuilder sbM = KeyguardLogger$$ExternalSyntheticOutline0.m(i, "#", " | ", strPropsToString, " | ");
        sbM.append(displayInsetsState);
        return sbM.toString();
    }

    @Override // com.android.wm.shell.hierarchy.properties.ContainerProperties
    public void updateFromWindowChange(TransitionInfo.Change change) {
        this.tmpConfig.setTo(getConfig());
        super.updateFromWindowChange(change);
        if (this.tmpConfig.diff(getConfig()) != 0) {
            this.cachedContext = null;
        }
    }

    public final boolean updateInsetsState(InsetsState insetsState) {
        if (Intrinsics.areEqual(this.insetsState.getInsetsState(), insetsState)) {
            return false;
        }
        this.insetsState.setInsetsState(insetsState);
        return true;
    }
}

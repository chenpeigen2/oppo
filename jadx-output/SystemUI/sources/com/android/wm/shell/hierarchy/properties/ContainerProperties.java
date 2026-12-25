package com.android.wm.shell.hierarchy.properties;

import android.app.WindowConfiguration;
import android.content.res.Configuration;
import android.graphics.RectF;
import android.hidl.base.V1_0.DebugInfo$$ExternalSyntheticOutline0;
import android.window.TransitionInfo;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import androidx.compose.material3.internal.TextFieldImplKt;
import androidx.constraintlayout.core.widgets.ConstraintWidget$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.wm.shell.dagger.hierarchy.WmSyncedProperty;
import com.android.wm.shell.hierarchy.updates.HierarchyChangeFlags;
import com.android.wm.shell.hierarchy.utils.HierarchyDebugUtils;
import com.android.wm.shell.hierarchy.utils.ImmutableRectF;
import com.android.wm.shell.shared.TransitionUtil;
import kotlin.jvm.internal.DefaultConstructorMarker;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public class ContainerProperties {
    private Configuration config;
    private final int userId;
    private boolean visibleRequested;

    public ContainerProperties(int i) {
        this.userId = i;
        this.config = new Configuration();
    }

    public static /* synthetic */ void getActivityType$annotations() {
    }

    @WmSyncedProperty
    public static /* synthetic */ void getConfig$annotations() {
    }

    public static /* synthetic */ void getRotation$annotations() {
    }

    public static /* synthetic */ void getWindowingMode$annotations() {
    }

    public ContainerProperties copy() {
        ContainerProperties containerProperties = new ContainerProperties(this.userId);
        containerProperties.copyFrom(this);
        return containerProperties;
    }

    public void copyFrom(ContainerProperties containerProperties) {
        if (equals(containerProperties)) {
            Path$$ExternalSyntheticBUOutline0.m$1("You've probably accidentally passed in the same instance into the copy method.");
        } else {
            setConfig(containerProperties.config);
            this.visibleRequested = containerProperties.visibleRequested;
        }
    }

    public void diff(ContainerProperties containerProperties, HierarchyChangeFlags hierarchyChangeFlags) {
        hierarchyChangeFlags.compareAndSet(Boolean.valueOf(this.visibleRequested), Boolean.valueOf(containerProperties.visibleRequested), 7);
        hierarchyChangeFlags.compareAndSet(getBounds(), containerProperties.getBounds(), 4);
        hierarchyChangeFlags.compareAndSet(Integer.valueOf(getRotation()), Integer.valueOf(containerProperties.getRotation()), 5);
        hierarchyChangeFlags.compareAndSet(Integer.valueOf(getWindowingMode()), Integer.valueOf(containerProperties.getWindowingMode()), 6);
    }

    public final int getActivityType() {
        return this.config.windowConfiguration.getActivityType();
    }

    public final RectF getBounds() {
        return new ImmutableRectF(this.config.windowConfiguration.getBounds());
    }

    public final Configuration getConfig() {
        return this.config;
    }

    public final int getRotation() {
        return this.config.windowConfiguration.getRotation();
    }

    public String getTypeName() {
        return TextFieldImplKt.ContainerId;
    }

    public final int getUserId() {
        return this.userId;
    }

    public final boolean getVisibleRequested() {
        return this.visibleRequested;
    }

    public final int getWindowingMode() {
        return this.config.windowConfiguration.getWindowingMode();
    }

    public String propsToString() {
        HierarchyDebugUtils.Companion companion = HierarchyDebugUtils.Companion;
        String strCapitalize = companion.capitalize(WindowConfiguration.windowingModeToString(getWindowingMode()));
        String strCapitalize2 = companion.capitalize(WindowConfiguration.activityTypeToString(getActivityType()));
        String strM = getRotation() != this.config.windowConfiguration.getDisplayRotation() ? ListPopupWindow$$ExternalSyntheticOutline0.m(companion.rotationToDegrees(getRotation()), " rot=") : "";
        int i = this.userId;
        boolean z = this.visibleRequested;
        String shortString = getBounds().toShortString();
        StringBuilder sbM = KeyguardLogger$$ExternalSyntheticOutline0.m("u", i, " vis=", " winMode=", z);
        ConstraintWidget$$ExternalSyntheticOutline0.m(sbM, strCapitalize, " actType=", strCapitalize2, " bounds=");
        return DebugInfo$$ExternalSyntheticOutline0.m(sbM, shortString, strM);
    }

    public final void setConfig(Configuration configuration) {
        this.config.setTo(configuration);
    }

    public final void setVisibleRequested(boolean z) {
        this.visibleRequested = z;
    }

    public final String toString() {
        return Bundler$$ExternalSyntheticOutline0.m("p {", propsToString(), "}");
    }

    public void updateFromWindowChange(TransitionInfo.Change change) {
        if (TransitionUtil.isOpeningMode(change.getMode())) {
            this.visibleRequested = true;
        } else if (TransitionUtil.isClosingMode(change.getMode())) {
            this.visibleRequested = false;
        }
        int iWidth = change.getEndAbsBounds().width();
        int iHeight = change.getEndAbsBounds().height();
        this.config.windowConfiguration.setBounds(change.getEndAbsBounds());
        this.config.windowConfiguration.setMaxBounds(change.getEndAbsBounds());
        this.config.windowConfiguration.setRotation(change.getEndRotation());
        this.config.orientation = iWidth >= iHeight ? 2 : 1;
    }

    public ContainerProperties() {
        this(0, 1, null);
    }

    public /* synthetic */ ContainerProperties(int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? ContainerPropertiesKt.getNO_USER() : i);
    }
}

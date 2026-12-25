package com.android.wm.shell.hierarchy.containers;

import _COROUTINE.CoroutineDebuggingKt$$ExternalSyntheticOutline0;
import android.content.res.Configuration;
import android.graphics.RectF;
import android.view.SurfaceControl;
import android.window.TransitionInfo;
import android.window.WindowContainerToken;
import com.android.wm.shell.hierarchy.modes.Mode;
import com.android.wm.shell.hierarchy.properties.ActivityContainerProperties;
import com.android.wm.shell.hierarchy.properties.ContainerProperties;
import com.android.wm.shell.hierarchy.properties.DisplayAreaContainerProperties;
import com.android.wm.shell.hierarchy.properties.DisplayContainerProperties;
import com.android.wm.shell.hierarchy.properties.RootContainerProperties;
import com.android.wm.shell.hierarchy.properties.SurfaceProperties;
import com.android.wm.shell.hierarchy.properties.TaskContainerProperties;
import com.android.wm.shell.hierarchy.properties.WallpaperContainerProperties;
import com.android.wm.shell.hierarchy.utils.HierarchyDebugUtils;
import com.android.wm.shell.hierarchy.utils.HierarchyUtils;
import com.google.protobuf.Internal$$ExternalSyntheticBUOutline0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.UninitializedPropertyAccessException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public class Container {
    private final List<Container> children;
    private boolean isTemporaryAnimatingContainer;
    private SurfaceControl leash;
    private Mode mode;
    private String name;
    private Container parent;
    private final ContainerProperties props;
    private final SurfaceProperties surface;
    private final WindowContainerToken token;

    public Container(WindowContainerToken windowContainerToken, ContainerProperties containerProperties, String str) {
        this.token = windowContainerToken;
        this.props = containerProperties;
        this.name = CoroutineDebuggingKt$$ExternalSyntheticOutline0.m(str == null ? containerProperties.getTypeName() : str, " ", HierarchyDebugUtils.Companion.tokenToString(windowContainerToken));
        this.leash = ContainerKt.getNULL_SURFACE();
        this.surface = new SurfaceProperties(this);
        this.children = new ArrayList();
    }

    public final ActivityContainerProperties activityProps() {
        return (ActivityContainerProperties) this.props;
    }

    public final DisplayAreaContainerProperties displayAreaProps() {
        return (DisplayAreaContainerProperties) this.props;
    }

    public final DisplayContainerProperties displayProps() {
        return (DisplayContainerProperties) this.props;
    }

    public final List<Container> getChildren() {
        return this.children;
    }

    public final SurfaceControl getLeash() {
        if (this.leash != ContainerKt.getNULL_SURFACE()) {
            return this.leash;
        }
        throw new UninitializedPropertyAccessException("Expected leash to be set on " + this.token);
    }

    public final Mode getMode() {
        return this.mode;
    }

    public final String getName() {
        return this.name;
    }

    public final Container getParent() {
        return this.parent;
    }

    public final ContainerProperties getProps() {
        return this.props;
    }

    public final SurfaceProperties getSurface() {
        return this.surface;
    }

    public final WindowContainerToken getToken() {
        return this.token;
    }

    public final boolean isActivity() {
        return this.props instanceof ActivityContainerProperties;
    }

    public final boolean isDisplay() {
        return this.props instanceof DisplayContainerProperties;
    }

    public final boolean isDisplayArea() {
        return this.props instanceof DisplayAreaContainerProperties;
    }

    public final boolean isRoot() {
        return this.props instanceof RootContainerProperties;
    }

    public final boolean isTask() {
        return this.props instanceof TaskContainerProperties;
    }

    public final boolean isTemporaryAnimatingContainer() {
        return this.isTemporaryAnimatingContainer;
    }

    public final boolean isViewOverlay() {
        return this instanceof ViewOverlayContainer;
    }

    public final boolean isWallpaper() {
        return this.props instanceof WallpaperContainerProperties;
    }

    public final <T extends ContainerProperties> T props() {
        getProps();
        Intrinsics.throwUndefinedForReified();
        throw null;
    }

    public final void reorderChild(Container container, boolean z) {
        if (!Intrinsics.areEqual(container.parent, this)) {
            Internal$$ExternalSyntheticBUOutline0.m("Reorder failed, not a child={", container, ".token}");
            return;
        }
        this.children.remove(container);
        List<Container> list = this.children;
        if (z) {
            list.add(container);
        } else {
            list.add(0, container);
        }
    }

    public final RootContainerProperties rootProps() {
        return (RootContainerProperties) this.props;
    }

    public final void setLeash(SurfaceControl surfaceControl) {
        this.leash = surfaceControl;
    }

    public final void setMode(Mode mode) {
        if (Intrinsics.areEqual(this.mode, mode)) {
            return;
        }
        this.mode = mode;
    }

    public final void setName(String str) {
        this.name = str;
    }

    public final void setParent(Container container) {
        List<Container> list;
        List<Container> list2;
        if (Intrinsics.areEqual(this.parent, container)) {
            return;
        }
        Container container2 = this.parent;
        if (container2 != null && (list2 = container2.children) != null) {
            list2.remove(this);
        }
        this.parent = container;
        if (container == null || (list = container.children) == null) {
            return;
        }
        list.add(this);
    }

    public final void setTemporaryAnimatingContainer(boolean z) {
        this.isTemporaryAnimatingContainer = z;
    }

    public final TaskContainerProperties taskProps() {
        return (TaskContainerProperties) this.props;
    }

    public String toString() {
        return this.name;
    }

    public void updateConfigurationFromParentIfNeeded(Configuration configuration) {
    }

    public final void updateFromWindowChange(Container container, TransitionInfo.Change change) {
        this.props.updateFromWindowChange(change);
        setParent(HierarchyUtils.Companion.resolveParentForContainer(container, this, change.getParent(), change.getEndDisplayId()));
        updateSurfaceFromPropertyChanges();
        this.leash = change.getLeash();
        Iterator<Container> it = this.children.iterator();
        while (it.hasNext()) {
            it.next().updateConfigurationFromParentIfNeeded(this.props.getConfig());
        }
    }

    public final void updateSurfaceFromPropertyChanges() {
        RectF rectF;
        ContainerProperties containerProperties;
        Container container = this.parent;
        if (container == null || (containerProperties = container.props) == null || (rectF = containerProperties.getBounds()) == null) {
            rectF = new RectF();
        }
        RectF rectF2 = new RectF(this.props.getBounds());
        rectF2.offset(-rectF.left, -rectF.top);
        this.surface.updateReferenceFrame(rectF2);
    }

    public final WallpaperContainerProperties wallpaperProps() {
        return (WallpaperContainerProperties) this.props;
    }

    public Container() {
        this(null, null, null, 7, null);
    }

    public /* synthetic */ Container(WindowContainerToken windowContainerToken, ContainerProperties containerProperties, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? WindowContainerToken.createProxy(":container") : windowContainerToken, (i & 2) != 0 ? new ContainerProperties(0, 1, null) : containerProperties, (i & 4) != 0 ? null : str);
    }
}

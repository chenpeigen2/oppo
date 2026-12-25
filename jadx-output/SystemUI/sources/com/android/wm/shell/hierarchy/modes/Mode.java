package com.android.wm.shell.hierarchy.modes;

import android.view.SurfaceControl;
import android.window.WindowContainerTransaction;
import com.android.wm.shell.hierarchy.containers.Container;
import com.android.wm.shell.hierarchy.properties.DisplayContainerProperties;
import com.android.wm.shell.hierarchy.updates.HierarchySnapshot;
import com.android.wm.shell.transition.AnimationPlan;
import java.io.PrintWriter;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Reflection;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface Mode {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    public final class EnterRequestContext {
        private final int displayId;

        public EnterRequestContext(int i) {
            this.displayId = i;
        }

        public final int getDisplayId() {
            return this.displayId;
        }
    }

    default void cleanupForDisplay(UpdateContext updateContext, Container container) {
    }

    default void containersChanged(UpdateContext updateContext, List<? extends Container> list, List<? extends Container> list2, boolean z, HierarchySnapshot hierarchySnapshot, AnimationPlan animationPlan) {
    }

    default void containersRemoved(UpdateContext updateContext, List<? extends Container> list, List<? extends Container> list2, HierarchySnapshot hierarchySnapshot, AnimationPlan animationPlan) {
    }

    default String getId() {
        String simpleName = Reflection.getOrCreateKotlinClass(getClass()).getSimpleName();
        simpleName.getClass();
        return simpleName;
    }

    default void onShellCommand(int i, List<String> list, PrintWriter printWriter) {
    }

    default void prepareForDisplay(UpdateContext updateContext, Container container) {
    }

    default boolean requestEnterMode(Container container, EnterRequestContext enterRequestContext, WindowContainerTransaction windowContainerTransaction) {
        throw new IllegalStateException("Not supported");
    }

    default void requestUpdateForDisplayChange(Container container, DisplayContainerProperties displayContainerProperties, DisplayContainerProperties displayContainerProperties2, WindowContainerTransaction windowContainerTransaction) {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    public final class UpdateContext {
        private Container dumpOnlyContainer;
        private SurfaceControl.Transaction preTransitionTx;
        private String reason;

        public /* synthetic */ UpdateContext(String str, SurfaceControl.Transaction transaction, Container container, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? "No reason given" : str, (i & 2) != 0 ? null : transaction, (i & 4) != 0 ? null : container);
        }

        public final Container getDumpOnlyContainer() {
            return this.dumpOnlyContainer;
        }

        public final SurfaceControl.Transaction getPreTransitionTx() {
            return this.preTransitionTx;
        }

        public final String getReason() {
            return this.reason;
        }

        public final void setDumpOnlyContainer(Container container) {
            this.dumpOnlyContainer = container;
        }

        public final void setPreTransitionTx(SurfaceControl.Transaction transaction) {
            this.preTransitionTx = transaction;
        }

        public final void setReason(String str) {
            this.reason = str;
        }

        public UpdateContext(String str, SurfaceControl.Transaction transaction, Container container) {
            this.reason = str;
            this.preTransitionTx = transaction;
            this.dumpOnlyContainer = container;
        }

        public UpdateContext() {
            this(null, null, null, 7, null);
        }
    }
}

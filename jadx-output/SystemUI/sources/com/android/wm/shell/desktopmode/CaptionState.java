package com.android.wm.shell.desktopmode;

import android.app.ActivityManager;
import android.graphics.Rect;
import androidx.appcompat.app.AppCompatDelegateImpl$$ExternalSyntheticOutline0;
import androidx.car.app.model.constraints.ActionsConstraints$$ExternalSyntheticOutline0;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.window.embedding.EmbeddedActivityWindowInfo$$ExternalSyntheticOutline0;
import com.android.wm.shell.windowdecor.viewholder.AppHandleIdentifier;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public abstract class CaptionState {
    private static final Companion Companion = new Companion(null);
    private static final int INVALID_TASK_ID = -1;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class AppHandle extends CaptionState {
        private final AppHandleIdentifier appHandleIdentifier;
        private final Rect globalAppHandleBounds;
        private final boolean isFocused;
        private final boolean isHandleMenuExpanded;
        private final ActivityManager.RunningTaskInfo runningTaskInfo;

        public AppHandle(ActivityManager.RunningTaskInfo runningTaskInfo, boolean z, Rect rect, AppHandleIdentifier appHandleIdentifier, boolean z2) {
            super(null);
            this.runningTaskInfo = runningTaskInfo;
            this.isHandleMenuExpanded = z;
            this.globalAppHandleBounds = rect;
            this.appHandleIdentifier = appHandleIdentifier;
            this.isFocused = z2;
        }

        public static /* synthetic */ AppHandle copy$default(AppHandle appHandle, ActivityManager.RunningTaskInfo runningTaskInfo, boolean z, Rect rect, AppHandleIdentifier appHandleIdentifier, boolean z2, int i, Object obj) {
            if ((i & 1) != 0) {
                runningTaskInfo = appHandle.runningTaskInfo;
            }
            if ((i & 2) != 0) {
                z = appHandle.isHandleMenuExpanded;
            }
            if ((i & 4) != 0) {
                rect = appHandle.globalAppHandleBounds;
            }
            if ((i & 8) != 0) {
                appHandleIdentifier = appHandle.appHandleIdentifier;
            }
            if ((i & 16) != 0) {
                z2 = appHandle.isFocused;
            }
            boolean z3 = z2;
            Rect rect2 = rect;
            return appHandle.copy(runningTaskInfo, z, rect2, appHandleIdentifier, z3);
        }

        public final ActivityManager.RunningTaskInfo component1() {
            return this.runningTaskInfo;
        }

        public final boolean component2() {
            return this.isHandleMenuExpanded;
        }

        public final Rect component3() {
            return this.globalAppHandleBounds;
        }

        public final AppHandleIdentifier component4() {
            return this.appHandleIdentifier;
        }

        public final boolean component5() {
            return this.isFocused;
        }

        public final AppHandle copy(ActivityManager.RunningTaskInfo runningTaskInfo, boolean z, Rect rect, AppHandleIdentifier appHandleIdentifier, boolean z2) {
            return new AppHandle(runningTaskInfo, z, rect, appHandleIdentifier, z2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof AppHandle)) {
                return false;
            }
            AppHandle appHandle = (AppHandle) obj;
            return Intrinsics.areEqual(this.runningTaskInfo, appHandle.runningTaskInfo) && this.isHandleMenuExpanded == appHandle.isHandleMenuExpanded && Intrinsics.areEqual(this.globalAppHandleBounds, appHandle.globalAppHandleBounds) && Intrinsics.areEqual(this.appHandleIdentifier, appHandle.appHandleIdentifier) && this.isFocused == appHandle.isFocused;
        }

        public final AppHandleIdentifier getAppHandleIdentifier() {
            return this.appHandleIdentifier;
        }

        public final Rect getGlobalAppHandleBounds() {
            return this.globalAppHandleBounds;
        }

        public final ActivityManager.RunningTaskInfo getRunningTaskInfo() {
            return this.runningTaskInfo;
        }

        public int hashCode() {
            return Boolean.hashCode(this.isFocused) + ((this.appHandleIdentifier.hashCode() + EmbeddedActivityWindowInfo$$ExternalSyntheticOutline0.m(this.globalAppHandleBounds, ChangeSize$$ExternalSyntheticOutline0.m(this.runningTaskInfo.hashCode() * 31, 31, this.isHandleMenuExpanded), 31)) * 31);
        }

        @Override // com.android.wm.shell.desktopmode.CaptionState
        public boolean isFocused() {
            return this.isFocused;
        }

        public final boolean isHandleMenuExpanded() {
            return this.isHandleMenuExpanded;
        }

        public String toString() {
            ActivityManager.RunningTaskInfo runningTaskInfo = this.runningTaskInfo;
            boolean z = this.isHandleMenuExpanded;
            Rect rect = this.globalAppHandleBounds;
            AppHandleIdentifier appHandleIdentifier = this.appHandleIdentifier;
            boolean z2 = this.isFocused;
            StringBuilder sb = new StringBuilder("AppHandle(runningTaskInfo=");
            sb.append(runningTaskInfo);
            sb.append(", isHandleMenuExpanded=");
            sb.append(z);
            sb.append(", globalAppHandleBounds=");
            sb.append(rect);
            sb.append(", appHandleIdentifier=");
            sb.append(appHandleIdentifier);
            sb.append(", isFocused=");
            return AppCompatDelegateImpl$$ExternalSyntheticOutline0.m(")", sb, z2);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class AppHeader extends CaptionState {
        private final Rect globalAppChipBounds;
        private final boolean isFocused;
        private final boolean isHeaderMenuExpanded;
        private final ActivityManager.RunningTaskInfo runningTaskInfo;

        public AppHeader(ActivityManager.RunningTaskInfo runningTaskInfo, boolean z, Rect rect, boolean z2) {
            super(null);
            this.runningTaskInfo = runningTaskInfo;
            this.isHeaderMenuExpanded = z;
            this.globalAppChipBounds = rect;
            this.isFocused = z2;
        }

        public static /* synthetic */ AppHeader copy$default(AppHeader appHeader, ActivityManager.RunningTaskInfo runningTaskInfo, boolean z, Rect rect, boolean z2, int i, Object obj) {
            if ((i & 1) != 0) {
                runningTaskInfo = appHeader.runningTaskInfo;
            }
            if ((i & 2) != 0) {
                z = appHeader.isHeaderMenuExpanded;
            }
            if ((i & 4) != 0) {
                rect = appHeader.globalAppChipBounds;
            }
            if ((i & 8) != 0) {
                z2 = appHeader.isFocused;
            }
            return appHeader.copy(runningTaskInfo, z, rect, z2);
        }

        public final ActivityManager.RunningTaskInfo component1() {
            return this.runningTaskInfo;
        }

        public final boolean component2() {
            return this.isHeaderMenuExpanded;
        }

        public final Rect component3() {
            return this.globalAppChipBounds;
        }

        public final boolean component4() {
            return this.isFocused;
        }

        public final AppHeader copy(ActivityManager.RunningTaskInfo runningTaskInfo, boolean z, Rect rect, boolean z2) {
            return new AppHeader(runningTaskInfo, z, rect, z2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof AppHeader)) {
                return false;
            }
            AppHeader appHeader = (AppHeader) obj;
            return Intrinsics.areEqual(this.runningTaskInfo, appHeader.runningTaskInfo) && this.isHeaderMenuExpanded == appHeader.isHeaderMenuExpanded && Intrinsics.areEqual(this.globalAppChipBounds, appHeader.globalAppChipBounds) && this.isFocused == appHeader.isFocused;
        }

        public final Rect getGlobalAppChipBounds() {
            return this.globalAppChipBounds;
        }

        public final ActivityManager.RunningTaskInfo getRunningTaskInfo() {
            return this.runningTaskInfo;
        }

        public int hashCode() {
            return Boolean.hashCode(this.isFocused) + EmbeddedActivityWindowInfo$$ExternalSyntheticOutline0.m(this.globalAppChipBounds, ChangeSize$$ExternalSyntheticOutline0.m(this.runningTaskInfo.hashCode() * 31, 31, this.isHeaderMenuExpanded), 31);
        }

        @Override // com.android.wm.shell.desktopmode.CaptionState
        public boolean isFocused() {
            return this.isFocused;
        }

        public final boolean isHeaderMenuExpanded() {
            return this.isHeaderMenuExpanded;
        }

        public String toString() {
            return "AppHeader(runningTaskInfo=" + this.runningTaskInfo + ", isHeaderMenuExpanded=" + this.isHeaderMenuExpanded + ", globalAppChipBounds=" + this.globalAppChipBounds + ", isFocused=" + this.isFocused + ")";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class FullscreenHeader extends CaptionState {
        private final Rect globalAppChipBounds;
        private final boolean isFocused;
        private final boolean isHeaderMenuExpanded;
        private final ActivityManager.RunningTaskInfo runningTaskInfo;

        public FullscreenHeader(ActivityManager.RunningTaskInfo runningTaskInfo, boolean z, Rect rect, boolean z2) {
            super(null);
            this.runningTaskInfo = runningTaskInfo;
            this.isHeaderMenuExpanded = z;
            this.globalAppChipBounds = rect;
            this.isFocused = z2;
        }

        public static /* synthetic */ FullscreenHeader copy$default(FullscreenHeader fullscreenHeader, ActivityManager.RunningTaskInfo runningTaskInfo, boolean z, Rect rect, boolean z2, int i, Object obj) {
            if ((i & 1) != 0) {
                runningTaskInfo = fullscreenHeader.runningTaskInfo;
            }
            if ((i & 2) != 0) {
                z = fullscreenHeader.isHeaderMenuExpanded;
            }
            if ((i & 4) != 0) {
                rect = fullscreenHeader.globalAppChipBounds;
            }
            if ((i & 8) != 0) {
                z2 = fullscreenHeader.isFocused;
            }
            return fullscreenHeader.copy(runningTaskInfo, z, rect, z2);
        }

        public final ActivityManager.RunningTaskInfo component1() {
            return this.runningTaskInfo;
        }

        public final boolean component2() {
            return this.isHeaderMenuExpanded;
        }

        public final Rect component3() {
            return this.globalAppChipBounds;
        }

        public final boolean component4() {
            return this.isFocused;
        }

        public final FullscreenHeader copy(ActivityManager.RunningTaskInfo runningTaskInfo, boolean z, Rect rect, boolean z2) {
            return new FullscreenHeader(runningTaskInfo, z, rect, z2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof FullscreenHeader)) {
                return false;
            }
            FullscreenHeader fullscreenHeader = (FullscreenHeader) obj;
            return Intrinsics.areEqual(this.runningTaskInfo, fullscreenHeader.runningTaskInfo) && this.isHeaderMenuExpanded == fullscreenHeader.isHeaderMenuExpanded && Intrinsics.areEqual(this.globalAppChipBounds, fullscreenHeader.globalAppChipBounds) && this.isFocused == fullscreenHeader.isFocused;
        }

        public final Rect getGlobalAppChipBounds() {
            return this.globalAppChipBounds;
        }

        public final ActivityManager.RunningTaskInfo getRunningTaskInfo() {
            return this.runningTaskInfo;
        }

        public int hashCode() {
            return Boolean.hashCode(this.isFocused) + EmbeddedActivityWindowInfo$$ExternalSyntheticOutline0.m(this.globalAppChipBounds, ChangeSize$$ExternalSyntheticOutline0.m(this.runningTaskInfo.hashCode() * 31, 31, this.isHeaderMenuExpanded), 31);
        }

        @Override // com.android.wm.shell.desktopmode.CaptionState
        public boolean isFocused() {
            return this.isFocused;
        }

        public final boolean isHeaderMenuExpanded() {
            return this.isHeaderMenuExpanded;
        }

        public String toString() {
            return "FullscreenHeader(runningTaskInfo=" + this.runningTaskInfo + ", isHeaderMenuExpanded=" + this.isHeaderMenuExpanded + ", globalAppChipBounds=" + this.globalAppChipBounds + ", isFocused=" + this.isFocused + ")";
        }
    }

    public /* synthetic */ CaptionState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public final ActivityManager.RunningTaskInfo getTaskInfo() {
        if (this instanceof AppHandle) {
            return ((AppHandle) this).getRunningTaskInfo();
        }
        if (this instanceof AppHeader) {
            return ((AppHeader) this).getRunningTaskInfo();
        }
        if (this instanceof FullscreenHeader) {
            return ((FullscreenHeader) this).getRunningTaskInfo();
        }
        if (this instanceof NoCaption) {
            return null;
        }
        LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
        return null;
    }

    public abstract boolean isFocused();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    private CaptionState() {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class NoCaption extends CaptionState {
        private final boolean isFocused;
        private final int taskId;

        public /* synthetic */ NoCaption(int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? -1 : i);
        }

        public static /* synthetic */ NoCaption copy$default(NoCaption noCaption, int i, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                i = noCaption.taskId;
            }
            return noCaption.copy(i);
        }

        public final int component1() {
            return this.taskId;
        }

        public final NoCaption copy(int i) {
            return new NoCaption(i);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof NoCaption) && this.taskId == ((NoCaption) obj).taskId;
        }

        public final int getTaskId() {
            return this.taskId;
        }

        public int hashCode() {
            return Integer.hashCode(this.taskId);
        }

        @Override // com.android.wm.shell.desktopmode.CaptionState
        public boolean isFocused() {
            return this.isFocused;
        }

        public String toString() {
            return ActionsConstraints$$ExternalSyntheticOutline0.m(this.taskId, "NoCaption(taskId=", ")");
        }

        public NoCaption(int i) {
            super(null);
            this.taskId = i;
        }

        public NoCaption() {
            this(0, 1, null);
        }
    }
}

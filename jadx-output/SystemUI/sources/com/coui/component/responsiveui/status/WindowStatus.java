package com.coui.component.responsiveui.status;

import com.coui.component.responsiveui.window.LayoutGridWindowSize;
import com.coui.component.responsiveui.window.WindowSizeClass;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class WindowStatus implements IWindowStatus {
    private LayoutGridWindowSize layoutGridWindowSize;
    public int orientation;
    private WindowSizeClass windowSizeClass;

    public WindowStatus(int i, WindowSizeClass windowSizeClass, LayoutGridWindowSize layoutGridWindowSize) {
        this.orientation = i;
        this.windowSizeClass = windowSizeClass;
        this.layoutGridWindowSize = layoutGridWindowSize;
    }

    public static /* synthetic */ WindowStatus copy$default(WindowStatus windowStatus, int i, WindowSizeClass windowSizeClass, LayoutGridWindowSize layoutGridWindowSize, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = windowStatus.orientation;
        }
        if ((i2 & 2) != 0) {
            windowSizeClass = windowStatus.windowSizeClass;
        }
        if ((i2 & 4) != 0) {
            layoutGridWindowSize = windowStatus.layoutGridWindowSize;
        }
        return windowStatus.copy(i, windowSizeClass, layoutGridWindowSize);
    }

    public final int component1() {
        return this.orientation;
    }

    public final WindowSizeClass component2() {
        return this.windowSizeClass;
    }

    public final LayoutGridWindowSize component3() {
        return this.layoutGridWindowSize;
    }

    public final WindowStatus copy(int i, WindowSizeClass windowSizeClass, LayoutGridWindowSize layoutGridWindowSize) {
        return new WindowStatus(i, windowSizeClass, layoutGridWindowSize);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof WindowStatus)) {
            return false;
        }
        WindowStatus windowStatus = (WindowStatus) obj;
        return this.orientation == windowStatus.orientation && Intrinsics.areEqual(this.windowSizeClass, windowStatus.windowSizeClass) && Intrinsics.areEqual(this.layoutGridWindowSize, windowStatus.layoutGridWindowSize);
    }

    public final LayoutGridWindowSize getLayoutGridWindowSize() {
        return this.layoutGridWindowSize;
    }

    public final int getOrientation() {
        return this.orientation;
    }

    public final WindowSizeClass getWindowSizeClass() {
        return this.windowSizeClass;
    }

    public int hashCode() {
        return this.layoutGridWindowSize.hashCode() + ((this.windowSizeClass.hashCode() + (Integer.hashCode(this.orientation) * 31)) * 31);
    }

    @Override // com.coui.component.responsiveui.status.IWindowStatus
    public LayoutGridWindowSize layoutGridWindowSize() {
        return this.layoutGridWindowSize;
    }

    public final void setLayoutGridWindowSize(LayoutGridWindowSize layoutGridWindowSize) {
        this.layoutGridWindowSize = layoutGridWindowSize;
    }

    public final void setOrientation(int i) {
        this.orientation = i;
    }

    public final void setWindowSizeClass(WindowSizeClass windowSizeClass) {
        this.windowSizeClass = windowSizeClass;
    }

    public String toString() {
        return "WindowStatus { orientation = " + this.orientation + ", windowSizeClass = " + this.windowSizeClass + ", windowSize = " + this.layoutGridWindowSize + " }";
    }

    @Override // com.coui.component.responsiveui.status.IWindowStatus
    public int windowOrientation() {
        return this.orientation;
    }

    @Override // com.coui.component.responsiveui.status.IWindowStatus
    public WindowSizeClass windowSizeClass() {
        return this.windowSizeClass;
    }

    public /* synthetic */ WindowStatus(int i, WindowSizeClass windowSizeClass, LayoutGridWindowSize layoutGridWindowSize, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? 0 : i, windowSizeClass, layoutGridWindowSize);
    }
}

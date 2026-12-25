package com.android.systemui.statusbar.pipeline.battery.shared.ui;

import android.hidl.base.V1_0.DebugInfo$$ExternalSyntheticOutline0;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.ui.graphics.Path;
import androidx.compose.ui.unit.Dp;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class PathSpec {
    private final Path path;
    public final float viewportHeight;
    public final float viewportWidth;

    public PathSpec(Path path, float f, float f2) {
        this.path = path;
        this.viewportWidth = f;
        this.viewportHeight = f2;
    }

    public final Path component1() {
        return this.path;
    }

    /* renamed from: copy-VpY3zN4, reason: not valid java name */
    public final PathSpec m6787copyVpY3zN4(Path path, float f, float f2) {
        return new PathSpec(path, f, f2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PathSpec)) {
            return false;
        }
        PathSpec pathSpec = (PathSpec) obj;
        return Intrinsics.areEqual(this.path, pathSpec.path) && Dp.m4515equalsimpl0(this.viewportWidth, pathSpec.viewportWidth) && Dp.m4515equalsimpl0(this.viewportHeight, pathSpec.viewportHeight);
    }

    public final Path getPath() {
        return this.path;
    }

    /* renamed from: getViewportHeight-D9Ej5fM, reason: not valid java name */
    public final float m6788getViewportHeightD9Ej5fM() {
        return this.viewportHeight;
    }

    /* renamed from: getViewportWidth-D9Ej5fM, reason: not valid java name */
    public final float m6789getViewportWidthD9Ej5fM() {
        return this.viewportWidth;
    }

    public final int hashCode() {
        int iHashCode = this.path.hashCode() * 31;
        Dp.Companion companion = Dp.Companion;
        return Float.hashCode(this.viewportHeight) + ChangeSize$$ExternalSyntheticOutline0.m(this.viewportWidth, iHashCode, 31);
    }

    public String toString() {
        Path path = this.path;
        String strM4516toStringimpl = Dp.m4516toStringimpl(this.viewportWidth);
        String strM4516toStringimpl2 = Dp.m4516toStringimpl(this.viewportHeight);
        StringBuilder sb = new StringBuilder("PathSpec(path=");
        sb.append(path);
        sb.append(", viewportWidth=");
        sb.append(strM4516toStringimpl);
        sb.append(", viewportHeight=");
        return DebugInfo$$ExternalSyntheticOutline0.m(sb, strM4516toStringimpl2, ")");
    }
}

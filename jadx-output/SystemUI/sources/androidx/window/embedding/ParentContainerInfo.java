package androidx.window.embedding;

import android.content.res.Configuration;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.window.core.Bounds;
import androidx.window.layout.WindowLayoutInfo;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class ParentContainerInfo {
    private final Configuration configuration;
    public final float density;
    private final Bounds windowBounds;
    private final WindowLayoutInfo windowLayoutInfo;

    public ParentContainerInfo(Bounds bounds, WindowLayoutInfo windowLayoutInfo, Configuration configuration, float f) {
        this.windowBounds = bounds;
        this.windowLayoutInfo = windowLayoutInfo;
        this.configuration = configuration;
        this.density = f;
    }

    public final Bounds component1() {
        return this.windowBounds;
    }

    public final WindowLayoutInfo component2() {
        return this.windowLayoutInfo;
    }

    public final Configuration component3() {
        return this.configuration;
    }

    public final ParentContainerInfo copy(Bounds bounds, WindowLayoutInfo windowLayoutInfo, Configuration configuration, float f) {
        return new ParentContainerInfo(bounds, windowLayoutInfo, configuration, f);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ParentContainerInfo)) {
            return false;
        }
        ParentContainerInfo parentContainerInfo = (ParentContainerInfo) obj;
        return Intrinsics.areEqual(this.windowBounds, parentContainerInfo.windowBounds) && Intrinsics.areEqual(this.windowLayoutInfo, parentContainerInfo.windowLayoutInfo) && Intrinsics.areEqual(this.configuration, parentContainerInfo.configuration) && Float.compare(this.density, parentContainerInfo.density) == 0;
    }

    public final Configuration getConfiguration() {
        return this.configuration;
    }

    public final float getDensity() {
        return this.density;
    }

    public final Bounds getWindowBounds() {
        return this.windowBounds;
    }

    public final WindowLayoutInfo getWindowLayoutInfo() {
        return this.windowLayoutInfo;
    }

    public final int hashCode() {
        return Float.hashCode(this.density) + ((this.configuration.hashCode() + ((this.windowLayoutInfo.hashCode() + (this.windowBounds.hashCode() * 31)) * 31)) * 31);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("ParentContainerInfo(windowBounds=");
        sb.append(this.windowBounds);
        sb.append(", windowLayoutInfo=");
        sb.append(this.windowLayoutInfo);
        sb.append(", configuration=");
        sb.append(this.configuration);
        sb.append(", density=");
        return ChangeSize$$ExternalSyntheticOutline0.m(sb, this.density, ')');
    }
}

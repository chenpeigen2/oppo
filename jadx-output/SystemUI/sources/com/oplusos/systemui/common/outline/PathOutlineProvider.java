package com.oplusos.systemui.common.outline;

import android.graphics.Matrix;
import android.graphics.Outline;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import com.oplus.graphics.OplusPath;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class PathOutlineProvider extends CornerOutlineProvider {
    private final Path originPath;
    public final float stdHeight;
    public final float stdWidth;
    private final Matrix tmpMatrix = new Matrix();
    private final Path tmpPath = new Path();

    public PathOutlineProvider(Path path, float f, float f2) {
        this.originPath = path;
        this.stdWidth = f;
        this.stdHeight = f2;
    }

    public final void adaptPath(Path path, int i, int i2) {
        float f = this.stdWidth;
        if (f > 0.0f) {
            float f2 = this.stdHeight;
            if (f2 > 0.0f && i > 0 && i2 > 0) {
                this.tmpMatrix.reset();
                this.tmpMatrix.setScale(i / f, i2 / f2);
                path.set(this.originPath);
                path.transform(this.tmpMatrix);
                return;
            }
        }
        path.reset();
    }

    public final PathOutlineProvider copy(Path path, float f, float f2) {
        return new PathOutlineProvider(path, f, f2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PathOutlineProvider)) {
            return false;
        }
        PathOutlineProvider pathOutlineProvider = (PathOutlineProvider) obj;
        return Intrinsics.areEqual(this.originPath, pathOutlineProvider.originPath) && Float.compare(this.stdWidth, pathOutlineProvider.stdWidth) == 0 && Float.compare(this.stdHeight, pathOutlineProvider.stdHeight) == 0;
    }

    @Override // android.view.ViewOutlineProvider
    public void getOutline(View view, Outline outline) {
        adaptPath(this.tmpPath, view.getWidth(), view.getHeight());
        outline.setPath(this.tmpPath);
    }

    public final int hashCode() {
        return Float.hashCode(this.stdHeight) + ChangeSize$$ExternalSyntheticOutline0.m(this.stdWidth, this.originPath.hashCode() * 31, 31);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("PathOutlineProvider(originPath=");
        sb.append(this.originPath);
        sb.append(", stdWidth=");
        sb.append(this.stdWidth);
        sb.append(", stdHeight=");
        return ChangeSize$$ExternalSyntheticOutline0.m(sb, this.stdHeight, ')');
    }

    @Override // com.oplusos.systemui.common.outline.CornerOutlineProvider
    public void updatePath(Drawable drawable, Path path, OplusPath oplusPath, Object obj) {
        Rect bounds = drawable.getBounds();
        adaptPath(path, bounds.width(), bounds.height());
    }
}

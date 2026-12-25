package com.android.systemui.decor;

import android.graphics.Paint;
import android.graphics.Path;
import android.util.Size;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import androidx.compose.foundation.shape.DpCornerSize$$ExternalSyntheticOutline0;
import com.android.launcher3.icons.IconProvider$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class DebugRoundedCornerModel {
    public final int height;
    private final Path path;
    public final float scaleX;
    public final float scaleY;
    public final int width;

    public DebugRoundedCornerModel(Path path, int i, int i2, float f, float f2) {
        this.path = path;
        this.width = i;
        this.height = i2;
        this.scaleX = f;
        this.scaleY = f2;
    }

    public final Path component1() {
        return this.path;
    }

    public final DebugRoundedCornerModel copy(Path path, int i, int i2, float f, float f2) {
        return new DebugRoundedCornerModel(path, i, i2, f, f2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DebugRoundedCornerModel)) {
            return false;
        }
        DebugRoundedCornerModel debugRoundedCornerModel = (DebugRoundedCornerModel) obj;
        return Intrinsics.areEqual(this.path, debugRoundedCornerModel.path) && this.width == debugRoundedCornerModel.width && this.height == debugRoundedCornerModel.height && Float.compare(this.scaleX, debugRoundedCornerModel.scaleX) == 0 && Float.compare(this.scaleY, debugRoundedCornerModel.scaleY) == 0;
    }

    public final int getHeight() {
        return this.height;
    }

    public final Path getPath() {
        return this.path;
    }

    public final float getScaleX() {
        return this.scaleX;
    }

    public final float getScaleY() {
        return this.scaleY;
    }

    public final int getWidth() {
        return this.width;
    }

    public final int hashCode() {
        return Float.hashCode(this.scaleY) + ChangeSize$$ExternalSyntheticOutline0.m(this.scaleX, MonoSpline$$ExternalSyntheticOutline0.m(this.height, MonoSpline$$ExternalSyntheticOutline0.m(this.width, this.path.hashCode() * 31, 31), 31), 31);
    }

    public final Size size() {
        return new Size(this.width, this.height);
    }

    public final PathDrawable toPathDrawable(Paint paint) {
        return new PathDrawable(this.path, this.width, this.height, this.scaleX, this.scaleY, paint);
    }

    public String toString() {
        Path path = this.path;
        StringBuilder sb = new StringBuilder("DebugRoundedCornerModel(path=");
        sb.append(path);
        sb.append(", width=");
        sb.append(this.width);
        sb.append(", height=");
        IconProvider$$ExternalSyntheticOutline0.m(this.scaleX, this.height, ", scaleX=", ", scaleY=", sb);
        return DpCornerSize$$ExternalSyntheticOutline0.m(this.scaleY, ")", sb);
    }
}

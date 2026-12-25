package com.android.systemui.cursorposition.data.model;

import androidx.car.app.SurfaceContainer$$ExternalSyntheticOutline0;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class CursorPosition {
    public final int displayId;
    public final float x;
    public final float y;

    public CursorPosition(float f, float f2, int i) {
        this.x = f;
        this.y = f2;
        this.displayId = i;
    }

    public final CursorPosition copy(float f, float f2, int i) {
        return new CursorPosition(f, f2, i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CursorPosition)) {
            return false;
        }
        CursorPosition cursorPosition = (CursorPosition) obj;
        return Float.compare(this.x, cursorPosition.x) == 0 && Float.compare(this.y, cursorPosition.y) == 0 && this.displayId == cursorPosition.displayId;
    }

    public final int getDisplayId() {
        return this.displayId;
    }

    public final float getX() {
        return this.x;
    }

    public final float getY() {
        return this.y;
    }

    public final int hashCode() {
        return Integer.hashCode(this.displayId) + ChangeSize$$ExternalSyntheticOutline0.m(this.y, Float.hashCode(this.x) * 31, 31);
    }

    public String toString() {
        return SurfaceContainer$$ExternalSyntheticOutline0.m(this.displayId, ")", MonoSpline$$ExternalSyntheticOutline0.m("CursorPosition(x=", this.x, ", y=", this.y, ", displayId="));
    }
}

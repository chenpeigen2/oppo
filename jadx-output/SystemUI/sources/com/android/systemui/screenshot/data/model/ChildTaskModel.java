package com.android.systemui.screenshot.data.model;

import android.content.ComponentName;
import android.graphics.Rect;
import androidx.compose.animation.graphics.vector.PropertyValuesHolder2D$$ExternalSyntheticOutline0;
import androidx.window.embedding.EmbeddedActivityWindowInfo$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ChildTaskModel {
    private final Rect bounds;
    public final int id;
    private final String name;
    public final int userId;

    public ChildTaskModel(int i, String str, Rect rect, int i2) {
        this.id = i;
        this.name = str;
        this.bounds = rect;
        this.userId = i2;
    }

    public final String component2() {
        return this.name;
    }

    public final Rect component3() {
        return this.bounds;
    }

    public final ChildTaskModel copy(int i, String str, Rect rect, int i2) {
        return new ChildTaskModel(i, str, rect, i2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ChildTaskModel)) {
            return false;
        }
        ChildTaskModel childTaskModel = (ChildTaskModel) obj;
        return this.id == childTaskModel.id && Intrinsics.areEqual(this.name, childTaskModel.name) && Intrinsics.areEqual(this.bounds, childTaskModel.bounds) && this.userId == childTaskModel.userId;
    }

    public final Rect getBounds() {
        return this.bounds;
    }

    public final ComponentName getComponentName() {
        return ComponentName.unflattenFromString(this.name);
    }

    public final int getId() {
        return this.id;
    }

    public final String getName() {
        return this.name;
    }

    public final int getUserId() {
        return this.userId;
    }

    public final int hashCode() {
        return Integer.hashCode(this.userId) + EmbeddedActivityWindowInfo$$ExternalSyntheticOutline0.m(this.bounds, PropertyValuesHolder2D$$ExternalSyntheticOutline0.m(Integer.hashCode(this.id) * 31, 31, this.name), 31);
    }

    public String toString() {
        String str = this.name;
        Rect rect = this.bounds;
        StringBuilder sbM = KeyguardLogger$$ExternalSyntheticOutline0.m(this.id, "ChildTaskModel(id=", ", name=", str, ", bounds=");
        sbM.append(rect);
        sbM.append(", userId=");
        sbM.append(this.userId);
        sbM.append(")");
        return sbM.toString();
    }
}

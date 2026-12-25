package com.android.systemui.shade.data.repository;

import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import com.android.systemui.shade.NotificationPanelViewController$$ExternalSyntheticOutline0;
import java.util.UUID;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class FlingInfo {
    public final boolean expand;
    private final UUID id;
    public final float velocity;

    public FlingInfo(boolean z, float f, UUID uuid) {
        this.expand = z;
        this.velocity = f;
        this.id = uuid;
    }

    public final UUID component3() {
        return this.id;
    }

    public final FlingInfo copy(boolean z, float f, UUID uuid) {
        return new FlingInfo(z, f, uuid);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FlingInfo)) {
            return false;
        }
        FlingInfo flingInfo = (FlingInfo) obj;
        return this.expand == flingInfo.expand && Float.compare(this.velocity, flingInfo.velocity) == 0 && Intrinsics.areEqual(this.id, flingInfo.id);
    }

    public final boolean getExpand() {
        return this.expand;
    }

    public final UUID getId() {
        return this.id;
    }

    public final float getVelocity() {
        return this.velocity;
    }

    public final int hashCode() {
        return this.id.hashCode() + ChangeSize$$ExternalSyntheticOutline0.m(this.velocity, Boolean.hashCode(this.expand) * 31, 31);
    }

    public String toString() {
        UUID uuid = this.id;
        StringBuilder sbM = NotificationPanelViewController$$ExternalSyntheticOutline0.m("FlingInfo(expand=", this.expand, ", velocity=", this.velocity, ", id=");
        sbM.append(uuid);
        sbM.append(")");
        return sbM.toString();
    }
}

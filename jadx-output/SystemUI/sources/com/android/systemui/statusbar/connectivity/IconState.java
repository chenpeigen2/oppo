package com.android.systemui.statusbar.connectivity;

import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import androidx.compose.runtime.OpaqueKey$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class IconState {
    public final String contentDescription;
    public final int icon;
    public final boolean visible;

    public IconState(boolean z, int i, String str) {
        this.visible = z;
        this.icon = i;
        this.contentDescription = str;
    }

    public final String component3() {
        return this.contentDescription;
    }

    public final IconState copy(boolean z, int i, String str) {
        return new IconState(z, i, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof IconState)) {
            return false;
        }
        IconState iconState = (IconState) obj;
        return this.visible == iconState.visible && this.icon == iconState.icon && Intrinsics.areEqual(this.contentDescription, iconState.contentDescription);
    }

    public final int hashCode() {
        return this.contentDescription.hashCode() + MonoSpline$$ExternalSyntheticOutline0.m(this.icon, Boolean.hashCode(this.visible) * 31, 31);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("[visible=");
        sb.append(this.visible);
        sb.append(",icon=");
        sb.append(this.icon);
        sb.append(",contentDescription=");
        return OpaqueKey$$ExternalSyntheticOutline0.m(sb, this.contentDescription, ']');
    }
}

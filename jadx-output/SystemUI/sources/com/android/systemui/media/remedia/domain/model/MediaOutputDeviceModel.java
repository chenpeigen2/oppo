package com.android.systemui.media.remedia.domain.model;

import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import com.android.systemui.common.shared.model.Icon;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class MediaOutputDeviceModel {
    private final Icon icon;
    public final boolean isInProgress;
    private final CharSequence name;
    private final Function1 onClick;

    public MediaOutputDeviceModel(CharSequence charSequence, Icon icon, boolean z, Function1 function1) {
        this.name = charSequence;
        this.icon = icon;
        this.isInProgress = z;
        this.onClick = function1;
    }

    public final CharSequence component1() {
        return this.name;
    }

    public final Icon component2() {
        return this.icon;
    }

    public final Function1 component4() {
        return this.onClick;
    }

    public final MediaOutputDeviceModel copy(CharSequence charSequence, Icon icon, boolean z, Function1 function1) {
        return new MediaOutputDeviceModel(charSequence, icon, z, function1);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MediaOutputDeviceModel)) {
            return false;
        }
        MediaOutputDeviceModel mediaOutputDeviceModel = (MediaOutputDeviceModel) obj;
        return Intrinsics.areEqual(this.name, mediaOutputDeviceModel.name) && Intrinsics.areEqual(this.icon, mediaOutputDeviceModel.icon) && this.isInProgress == mediaOutputDeviceModel.isInProgress && Intrinsics.areEqual(this.onClick, mediaOutputDeviceModel.onClick);
    }

    public final Icon getIcon() {
        return this.icon;
    }

    public final CharSequence getName() {
        return this.name;
    }

    public final Function1 getOnClick() {
        return this.onClick;
    }

    public final int hashCode() {
        CharSequence charSequence = this.name;
        return this.onClick.hashCode() + ChangeSize$$ExternalSyntheticOutline0.m((this.icon.hashCode() + ((charSequence == null ? 0 : charSequence.hashCode()) * 31)) * 31, 31, this.isInProgress);
    }

    public String toString() {
        CharSequence charSequence = this.name;
        return "MediaOutputDeviceModel(name=" + ((Object) charSequence) + ", icon=" + this.icon + ", isInProgress=" + this.isInProgress + ", onClick=" + this.onClick + ")";
    }
}

package com.android.systemui.media.remedia.ui.viewmodel;

import android.hidl.base.V1_0.DebugInfo$$ExternalSyntheticOutline0;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import com.android.systemui.common.shared.model.Icon;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class MediaDeviceChipViewModel {
    private final String defaultDescription;
    private final Icon icon;
    public final boolean isConnecting;
    private final Function1 onClick;
    private final CharSequence text;

    public MediaDeviceChipViewModel(Icon icon, CharSequence charSequence, boolean z, Function1 function1, String str) {
        this.icon = icon;
        this.text = charSequence;
        this.isConnecting = z;
        this.onClick = function1;
        this.defaultDescription = str;
    }

    public final Icon component1() {
        return this.icon;
    }

    public final CharSequence component2() {
        return this.text;
    }

    public final Function1 component4() {
        return this.onClick;
    }

    public final String component5() {
        return this.defaultDescription;
    }

    public final MediaDeviceChipViewModel copy(Icon icon, CharSequence charSequence, boolean z, Function1 function1, String str) {
        return new MediaDeviceChipViewModel(icon, charSequence, z, function1, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MediaDeviceChipViewModel)) {
            return false;
        }
        MediaDeviceChipViewModel mediaDeviceChipViewModel = (MediaDeviceChipViewModel) obj;
        return Intrinsics.areEqual(this.icon, mediaDeviceChipViewModel.icon) && Intrinsics.areEqual(this.text, mediaDeviceChipViewModel.text) && this.isConnecting == mediaDeviceChipViewModel.isConnecting && Intrinsics.areEqual(this.onClick, mediaDeviceChipViewModel.onClick) && Intrinsics.areEqual(this.defaultDescription, mediaDeviceChipViewModel.defaultDescription);
    }

    public final String getDefaultDescription() {
        return this.defaultDescription;
    }

    public final Icon getIcon() {
        return this.icon;
    }

    public final Function1 getOnClick() {
        return this.onClick;
    }

    public final CharSequence getText() {
        return this.text;
    }

    public final int hashCode() {
        int iHashCode = this.icon.hashCode() * 31;
        CharSequence charSequence = this.text;
        return this.defaultDescription.hashCode() + ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m((iHashCode + (charSequence == null ? 0 : charSequence.hashCode())) * 31, 31, this.isConnecting), 31, this.onClick);
    }

    public String toString() {
        Icon icon = this.icon;
        CharSequence charSequence = this.text;
        Function1 function1 = this.onClick;
        String str = this.defaultDescription;
        StringBuilder sb = new StringBuilder("MediaDeviceChipViewModel(icon=");
        sb.append(icon);
        sb.append(", text=");
        sb.append((Object) charSequence);
        sb.append(", isConnecting=");
        sb.append(this.isConnecting);
        sb.append(", onClick=");
        sb.append(function1);
        sb.append(", defaultDescription=");
        return DebugInfo$$ExternalSyntheticOutline0.m(sb, str, ")");
    }
}

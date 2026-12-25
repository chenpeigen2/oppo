package com.android.systemui.media.remedia.ui.viewmodel;

import com.android.systemui.common.shared.model.Icon;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class MediaSettingsButtonViewModel {
    private final Icon.Resource icon;
    private final Function0 onClick;

    public MediaSettingsButtonViewModel(Icon.Resource resource, Function0 function0) {
        this.icon = resource;
        this.onClick = function0;
    }

    public final Icon.Resource component1() {
        return this.icon;
    }

    public final Function0 component2() {
        return this.onClick;
    }

    public final MediaSettingsButtonViewModel copy(Icon.Resource resource, Function0 function0) {
        return new MediaSettingsButtonViewModel(resource, function0);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MediaSettingsButtonViewModel)) {
            return false;
        }
        MediaSettingsButtonViewModel mediaSettingsButtonViewModel = (MediaSettingsButtonViewModel) obj;
        return Intrinsics.areEqual(this.icon, mediaSettingsButtonViewModel.icon) && Intrinsics.areEqual(this.onClick, mediaSettingsButtonViewModel.onClick);
    }

    public final Icon.Resource getIcon() {
        return this.icon;
    }

    public final Function0 getOnClick() {
        return this.onClick;
    }

    public final int hashCode() {
        return this.onClick.hashCode() + (this.icon.hashCode() * 31);
    }

    public String toString() {
        return "MediaSettingsButtonViewModel(icon=" + this.icon + ", onClick=" + this.onClick + ")";
    }
}

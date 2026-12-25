package com.android.systemui.media.remedia.ui.viewmodel;

import com.android.systemui.common.shared.model.Icon;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class MediaGutsSettingsButtonViewModel {
    private final Icon icon;
    private final Function0 onClick;

    public MediaGutsSettingsButtonViewModel(Icon icon, Function0 function0) {
        this.icon = icon;
        this.onClick = function0;
    }

    public final Icon component1() {
        return this.icon;
    }

    public final Function0 component2() {
        return this.onClick;
    }

    public final MediaGutsSettingsButtonViewModel copy(Icon icon, Function0 function0) {
        return new MediaGutsSettingsButtonViewModel(icon, function0);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MediaGutsSettingsButtonViewModel)) {
            return false;
        }
        MediaGutsSettingsButtonViewModel mediaGutsSettingsButtonViewModel = (MediaGutsSettingsButtonViewModel) obj;
        return Intrinsics.areEqual(this.icon, mediaGutsSettingsButtonViewModel.icon) && Intrinsics.areEqual(this.onClick, mediaGutsSettingsButtonViewModel.onClick);
    }

    public final Icon getIcon() {
        return this.icon;
    }

    public final Function0 getOnClick() {
        return this.onClick;
    }

    public final int hashCode() {
        return this.onClick.hashCode() + (this.icon.hashCode() * 31);
    }

    public String toString() {
        return "MediaGutsSettingsButtonViewModel(icon=" + this.icon + ", onClick=" + this.onClick + ")";
    }
}

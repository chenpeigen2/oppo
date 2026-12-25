package com.android.systemui.media.remedia.ui.viewmodel;

import com.android.systemui.common.shared.model.Icon;
import com.android.systemui.media.remedia.shared.model.MediaSessionState;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class MediaPlayPauseActionViewModel {
    private final Icon icon;
    private final Function0 onClick;
    private final MediaSessionState state;

    public MediaPlayPauseActionViewModel(MediaSessionState mediaSessionState, Icon icon, Function0 function0) {
        this.state = mediaSessionState;
        this.icon = icon;
        this.onClick = function0;
    }

    public final MediaSessionState component1() {
        return this.state;
    }

    public final Icon component2() {
        return this.icon;
    }

    public final Function0 component3() {
        return this.onClick;
    }

    public final MediaPlayPauseActionViewModel copy(MediaSessionState mediaSessionState, Icon icon, Function0 function0) {
        return new MediaPlayPauseActionViewModel(mediaSessionState, icon, function0);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MediaPlayPauseActionViewModel)) {
            return false;
        }
        MediaPlayPauseActionViewModel mediaPlayPauseActionViewModel = (MediaPlayPauseActionViewModel) obj;
        return Intrinsics.areEqual(this.state, mediaPlayPauseActionViewModel.state) && Intrinsics.areEqual(this.icon, mediaPlayPauseActionViewModel.icon) && Intrinsics.areEqual(this.onClick, mediaPlayPauseActionViewModel.onClick);
    }

    public final Icon getIcon() {
        return this.icon;
    }

    public final Function0 getOnClick() {
        return this.onClick;
    }

    public final MediaSessionState getState() {
        return this.state;
    }

    public final int hashCode() {
        int iHashCode = this.state.hashCode() * 31;
        Icon icon = this.icon;
        int iHashCode2 = (iHashCode + (icon == null ? 0 : icon.hashCode())) * 31;
        Function0 function0 = this.onClick;
        return iHashCode2 + (function0 != null ? function0.hashCode() : 0);
    }

    public String toString() {
        return "MediaPlayPauseActionViewModel(state=" + this.state + ", icon=" + this.icon + ", onClick=" + this.onClick + ")";
    }
}

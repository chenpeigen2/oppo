package com.android.systemui.media.remedia.ui.viewmodel;

import androidx.compose.animation.graphics.vector.PropertyValuesHolder2D$$ExternalSyntheticOutline0;
import com.android.systemui.authentication.shared.model.AuthenticationResultModel$$ExternalSyntheticOutline0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class MediaCardGutsViewModel {
    public final boolean isVisible;
    private final Function0 onLongClick;
    private final MediaGutsButtonViewModel primaryAction;
    private final MediaGutsButtonViewModel secondaryAction;
    private final MediaGutsSettingsButtonViewModel settingsButton;
    private final String text;

    public MediaCardGutsViewModel(boolean z, String str, MediaGutsButtonViewModel mediaGutsButtonViewModel, MediaGutsButtonViewModel mediaGutsButtonViewModel2, MediaGutsSettingsButtonViewModel mediaGutsSettingsButtonViewModel, Function0 function0) {
        this.isVisible = z;
        this.text = str;
        this.primaryAction = mediaGutsButtonViewModel;
        this.secondaryAction = mediaGutsButtonViewModel2;
        this.settingsButton = mediaGutsSettingsButtonViewModel;
        this.onLongClick = function0;
    }

    public final String component2() {
        return this.text;
    }

    public final MediaGutsButtonViewModel component3() {
        return this.primaryAction;
    }

    public final MediaGutsButtonViewModel component4() {
        return this.secondaryAction;
    }

    public final MediaGutsSettingsButtonViewModel component5() {
        return this.settingsButton;
    }

    public final Function0 component6() {
        return this.onLongClick;
    }

    public final MediaCardGutsViewModel copy(boolean z, String str, MediaGutsButtonViewModel mediaGutsButtonViewModel, MediaGutsButtonViewModel mediaGutsButtonViewModel2, MediaGutsSettingsButtonViewModel mediaGutsSettingsButtonViewModel, Function0 function0) {
        return new MediaCardGutsViewModel(z, str, mediaGutsButtonViewModel, mediaGutsButtonViewModel2, mediaGutsSettingsButtonViewModel, function0);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MediaCardGutsViewModel)) {
            return false;
        }
        MediaCardGutsViewModel mediaCardGutsViewModel = (MediaCardGutsViewModel) obj;
        return this.isVisible == mediaCardGutsViewModel.isVisible && Intrinsics.areEqual(this.text, mediaCardGutsViewModel.text) && Intrinsics.areEqual(this.primaryAction, mediaCardGutsViewModel.primaryAction) && Intrinsics.areEqual(this.secondaryAction, mediaCardGutsViewModel.secondaryAction) && Intrinsics.areEqual(this.settingsButton, mediaCardGutsViewModel.settingsButton) && Intrinsics.areEqual(this.onLongClick, mediaCardGutsViewModel.onLongClick);
    }

    public final Function0 getOnLongClick() {
        return this.onLongClick;
    }

    public final MediaGutsButtonViewModel getPrimaryAction() {
        return this.primaryAction;
    }

    public final MediaGutsButtonViewModel getSecondaryAction() {
        return this.secondaryAction;
    }

    public final MediaGutsSettingsButtonViewModel getSettingsButton() {
        return this.settingsButton;
    }

    public final String getText() {
        return this.text;
    }

    public final int hashCode() {
        int iHashCode = (this.primaryAction.hashCode() + PropertyValuesHolder2D$$ExternalSyntheticOutline0.m(Boolean.hashCode(this.isVisible) * 31, 31, this.text)) * 31;
        MediaGutsButtonViewModel mediaGutsButtonViewModel = this.secondaryAction;
        return this.onLongClick.hashCode() + ((this.settingsButton.hashCode() + ((iHashCode + (mediaGutsButtonViewModel == null ? 0 : mediaGutsButtonViewModel.hashCode())) * 31)) * 31);
    }

    public String toString() {
        String str = this.text;
        MediaGutsButtonViewModel mediaGutsButtonViewModel = this.primaryAction;
        MediaGutsButtonViewModel mediaGutsButtonViewModel2 = this.secondaryAction;
        MediaGutsSettingsButtonViewModel mediaGutsSettingsButtonViewModel = this.settingsButton;
        Function0 function0 = this.onLongClick;
        StringBuilder sbM = AuthenticationResultModel$$ExternalSyntheticOutline0.m("MediaCardGutsViewModel(isVisible=", ", text=", str, this.isVisible, ", primaryAction=");
        sbM.append(mediaGutsButtonViewModel);
        sbM.append(", secondaryAction=");
        sbM.append(mediaGutsButtonViewModel2);
        sbM.append(", settingsButton=");
        sbM.append(mediaGutsSettingsButtonViewModel);
        sbM.append(", onLongClick=");
        sbM.append(function0);
        sbM.append(")");
        return sbM.toString();
    }
}

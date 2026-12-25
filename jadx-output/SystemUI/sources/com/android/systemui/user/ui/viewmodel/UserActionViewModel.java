package com.android.systemui.user.ui.viewmodel;

import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class UserActionViewModel {
    public final int iconResourceId;
    private final Function0 onClicked;
    public final int textResourceId;
    public final long viewKey;

    public UserActionViewModel(long j, int i, int i2, Function0 function0) {
        this.viewKey = j;
        this.iconResourceId = i;
        this.textResourceId = i2;
        this.onClicked = function0;
    }

    public final Function0 component4() {
        return this.onClicked;
    }

    public final UserActionViewModel copy(long j, int i, int i2, Function0 function0) {
        return new UserActionViewModel(j, i, i2, function0);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof UserActionViewModel)) {
            return false;
        }
        UserActionViewModel userActionViewModel = (UserActionViewModel) obj;
        return this.viewKey == userActionViewModel.viewKey && this.iconResourceId == userActionViewModel.iconResourceId && this.textResourceId == userActionViewModel.textResourceId && Intrinsics.areEqual(this.onClicked, userActionViewModel.onClicked);
    }

    public final int getIconResourceId() {
        return this.iconResourceId;
    }

    public final Function0 getOnClicked() {
        return this.onClicked;
    }

    public final int getTextResourceId() {
        return this.textResourceId;
    }

    public final long getViewKey() {
        return this.viewKey;
    }

    public final int hashCode() {
        return this.onClicked.hashCode() + MonoSpline$$ExternalSyntheticOutline0.m(this.textResourceId, MonoSpline$$ExternalSyntheticOutline0.m(this.iconResourceId, Long.hashCode(this.viewKey) * 31, 31), 31);
    }

    public String toString() {
        return "UserActionViewModel(viewKey=" + this.viewKey + ", iconResourceId=" + this.iconResourceId + ", textResourceId=" + this.textResourceId + ", onClicked=" + this.onClicked + ")";
    }
}

package com.android.systemui.user.ui.viewmodel;

import android.graphics.drawable.Drawable;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import com.android.systemui.common.shared.model.Text;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class UserViewModel {
    public final float alpha;
    private final Drawable image;
    public final boolean isSelectionMarkerVisible;
    private final Text name;
    private final Function0 onClicked;
    public final int viewKey;

    public UserViewModel(int i, Text text, Drawable drawable, boolean z, float f, Function0 function0) {
        this.viewKey = i;
        this.name = text;
        this.image = drawable;
        this.isSelectionMarkerVisible = z;
        this.alpha = f;
        this.onClicked = function0;
    }

    public final Text component2() {
        return this.name;
    }

    public final Drawable component3() {
        return this.image;
    }

    public final Function0 component6() {
        return this.onClicked;
    }

    public final UserViewModel copy(int i, Text text, Drawable drawable, boolean z, float f, Function0 function0) {
        return new UserViewModel(i, text, drawable, z, f, function0);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof UserViewModel)) {
            return false;
        }
        UserViewModel userViewModel = (UserViewModel) obj;
        return this.viewKey == userViewModel.viewKey && Intrinsics.areEqual(this.name, userViewModel.name) && Intrinsics.areEqual(this.image, userViewModel.image) && this.isSelectionMarkerVisible == userViewModel.isSelectionMarkerVisible && Float.compare(this.alpha, userViewModel.alpha) == 0 && Intrinsics.areEqual(this.onClicked, userViewModel.onClicked);
    }

    public final float getAlpha() {
        return this.alpha;
    }

    public final Drawable getImage() {
        return this.image;
    }

    public final Text getName() {
        return this.name;
    }

    public final Function0 getOnClicked() {
        return this.onClicked;
    }

    public final int getViewKey() {
        return this.viewKey;
    }

    public final int hashCode() {
        int iM = ChangeSize$$ExternalSyntheticOutline0.m(this.alpha, ChangeSize$$ExternalSyntheticOutline0.m((this.image.hashCode() + ((this.name.hashCode() + (Integer.hashCode(this.viewKey) * 31)) * 31)) * 31, 31, this.isSelectionMarkerVisible), 31);
        Function0 function0 = this.onClicked;
        return iM + (function0 == null ? 0 : function0.hashCode());
    }

    public String toString() {
        return "UserViewModel(viewKey=" + this.viewKey + ", name=" + this.name + ", image=" + this.image + ", isSelectionMarkerVisible=" + this.isSelectionMarkerVisible + ", alpha=" + this.alpha + ", onClicked=" + this.onClicked + ")";
    }
}

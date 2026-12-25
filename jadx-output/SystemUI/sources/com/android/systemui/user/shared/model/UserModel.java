package com.android.systemui.user.shared.model;

import android.graphics.drawable.Drawable;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import com.android.settingslib.media.DynamicRouteAttributes$$ExternalSyntheticOutline0;
import com.android.systemui.common.shared.model.Text;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class UserModel {
    public final int id;
    private final Drawable image;
    public final boolean isGuest;
    public final boolean isSelectable;
    public final boolean isSelected;
    private final Text name;

    public UserModel(int i, Text text, Drawable drawable, boolean z, boolean z2, boolean z3) {
        this.id = i;
        this.name = text;
        this.image = drawable;
        this.isSelected = z;
        this.isSelectable = z2;
        this.isGuest = z3;
    }

    public final Text component2() {
        return this.name;
    }

    public final Drawable component3() {
        return this.image;
    }

    public final UserModel copy(int i, Text text, Drawable drawable, boolean z, boolean z2, boolean z3) {
        return new UserModel(i, text, drawable, z, z2, z3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof UserModel)) {
            return false;
        }
        UserModel userModel = (UserModel) obj;
        return this.id == userModel.id && Intrinsics.areEqual(this.name, userModel.name) && Intrinsics.areEqual(this.image, userModel.image) && this.isSelected == userModel.isSelected && this.isSelectable == userModel.isSelectable && this.isGuest == userModel.isGuest;
    }

    public final int getId() {
        return this.id;
    }

    public final Drawable getImage() {
        return this.image;
    }

    public final Text getName() {
        return this.name;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.isGuest) + ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m((this.image.hashCode() + ((this.name.hashCode() + (Integer.hashCode(this.id) * 31)) * 31)) * 31, 31, this.isSelected), 31, this.isSelectable);
    }

    public String toString() {
        Text text = this.name;
        Drawable drawable = this.image;
        StringBuilder sb = new StringBuilder("UserModel(id=");
        sb.append(this.id);
        sb.append(", name=");
        sb.append(text);
        sb.append(", image=");
        sb.append(drawable);
        sb.append(", isSelected=");
        sb.append(this.isSelected);
        sb.append(", isSelectable=");
        return DynamicRouteAttributes$$ExternalSyntheticOutline0.m(", isGuest=", ")", sb, this.isSelectable, this.isGuest);
    }
}

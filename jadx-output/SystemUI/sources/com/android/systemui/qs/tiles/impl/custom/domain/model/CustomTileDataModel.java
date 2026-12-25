package com.android.systemui.qs.tiles.impl.custom.domain.model;

import android.content.ComponentName;
import android.graphics.drawable.Icon;
import android.os.UserHandle;
import android.service.quicksettings.Tile;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import com.android.systemui.accessibility.keygesture.shared.model.KeyGestureConfirmInfo$$ExternalSyntheticOutline0;
import com.android.systemui.inputmethod.ui.viewmodel.ImeSwitcherMenuViewModel$MenuItem$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class CustomTileDataModel {
    public final int callingAppUid;
    private final ComponentName componentName;
    private final Icon defaultTileIcon;
    private final CharSequence defaultTileLabel;
    public final boolean hasPendingBind;
    public final boolean isToggleable;
    private final Tile tile;
    private final UserHandle user;

    public CustomTileDataModel(UserHandle userHandle, ComponentName componentName, Tile tile, boolean z, int i, boolean z2, CharSequence charSequence, Icon icon) {
        this.user = userHandle;
        this.componentName = componentName;
        this.tile = tile;
        this.isToggleable = z;
        this.callingAppUid = i;
        this.hasPendingBind = z2;
        this.defaultTileLabel = charSequence;
        this.defaultTileIcon = icon;
    }

    public final UserHandle component1() {
        return this.user;
    }

    public final ComponentName component2() {
        return this.componentName;
    }

    public final Tile component3() {
        return this.tile;
    }

    public final CharSequence component7() {
        return this.defaultTileLabel;
    }

    public final Icon component8() {
        return this.defaultTileIcon;
    }

    public final CustomTileDataModel copy(UserHandle userHandle, ComponentName componentName, Tile tile, boolean z, int i, boolean z2, CharSequence charSequence, Icon icon) {
        return new CustomTileDataModel(userHandle, componentName, tile, z, i, z2, charSequence, icon);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CustomTileDataModel)) {
            return false;
        }
        CustomTileDataModel customTileDataModel = (CustomTileDataModel) obj;
        return Intrinsics.areEqual(this.user, customTileDataModel.user) && Intrinsics.areEqual(this.componentName, customTileDataModel.componentName) && Intrinsics.areEqual(this.tile, customTileDataModel.tile) && this.isToggleable == customTileDataModel.isToggleable && this.callingAppUid == customTileDataModel.callingAppUid && this.hasPendingBind == customTileDataModel.hasPendingBind && Intrinsics.areEqual(this.defaultTileLabel, customTileDataModel.defaultTileLabel) && Intrinsics.areEqual(this.defaultTileIcon, customTileDataModel.defaultTileIcon);
    }

    public final int getCallingAppUid() {
        return this.callingAppUid;
    }

    public final ComponentName getComponentName() {
        return this.componentName;
    }

    public final Icon getDefaultTileIcon() {
        return this.defaultTileIcon;
    }

    public final CharSequence getDefaultTileLabel() {
        return this.defaultTileLabel;
    }

    public final boolean getHasPendingBind() {
        return this.hasPendingBind;
    }

    public final Tile getTile() {
        return this.tile;
    }

    public final UserHandle getUser() {
        return this.user;
    }

    public final int hashCode() {
        return this.defaultTileIcon.hashCode() + KeyGestureConfirmInfo$$ExternalSyntheticOutline0.m(this.defaultTileLabel, ChangeSize$$ExternalSyntheticOutline0.m(MonoSpline$$ExternalSyntheticOutline0.m(this.callingAppUid, ChangeSize$$ExternalSyntheticOutline0.m((this.tile.hashCode() + ((this.componentName.hashCode() + (this.user.hashCode() * 31)) * 31)) * 31, 31, this.isToggleable), 31), 31, this.hasPendingBind), 31);
    }

    public String toString() {
        UserHandle userHandle = this.user;
        ComponentName componentName = this.componentName;
        Tile tile = this.tile;
        CharSequence charSequence = this.defaultTileLabel;
        Icon icon = this.defaultTileIcon;
        StringBuilder sb = new StringBuilder("CustomTileDataModel(user=");
        sb.append(userHandle);
        sb.append(", componentName=");
        sb.append(componentName);
        sb.append(", tile=");
        sb.append(tile);
        sb.append(", isToggleable=");
        sb.append(this.isToggleable);
        sb.append(", callingAppUid=");
        ImeSwitcherMenuViewModel$MenuItem$$ExternalSyntheticOutline0.m(this.callingAppUid, ", hasPendingBind=", ", defaultTileLabel=", sb, this.hasPendingBind);
        sb.append((Object) charSequence);
        sb.append(", defaultTileIcon=");
        sb.append(icon);
        sb.append(")");
        return sb.toString();
    }
}

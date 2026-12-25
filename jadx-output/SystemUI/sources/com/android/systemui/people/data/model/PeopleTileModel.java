package com.android.systemui.people.data.model;

import android.graphics.drawable.Icon;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.animation.graphics.vector.PropertyValuesHolder2D$$ExternalSyntheticOutline0;
import com.android.settingslib.media.DynamicRouteAttributes$$ExternalSyntheticOutline0;
import com.android.systemui.people.widget.PeopleTileKey;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class PeopleTileModel {
    public final boolean hasNewStory;
    public final boolean isDndBlocking;
    public final boolean isImportant;
    private final PeopleTileKey key;
    private final Icon userIcon;
    private final String username;

    public PeopleTileModel(PeopleTileKey peopleTileKey, String str, Icon icon, boolean z, boolean z2, boolean z3) {
        this.key = peopleTileKey;
        this.username = str;
        this.userIcon = icon;
        this.hasNewStory = z;
        this.isImportant = z2;
        this.isDndBlocking = z3;
    }

    public final PeopleTileKey component1() {
        return this.key;
    }

    public final String component2() {
        return this.username;
    }

    public final Icon component3() {
        return this.userIcon;
    }

    public final PeopleTileModel copy(PeopleTileKey peopleTileKey, String str, Icon icon, boolean z, boolean z2, boolean z3) {
        return new PeopleTileModel(peopleTileKey, str, icon, z, z2, z3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PeopleTileModel)) {
            return false;
        }
        PeopleTileModel peopleTileModel = (PeopleTileModel) obj;
        return Intrinsics.areEqual(this.key, peopleTileModel.key) && Intrinsics.areEqual(this.username, peopleTileModel.username) && Intrinsics.areEqual(this.userIcon, peopleTileModel.userIcon) && this.hasNewStory == peopleTileModel.hasNewStory && this.isImportant == peopleTileModel.isImportant && this.isDndBlocking == peopleTileModel.isDndBlocking;
    }

    public final boolean getHasNewStory() {
        return this.hasNewStory;
    }

    public final PeopleTileKey getKey() {
        return this.key;
    }

    public final Icon getUserIcon() {
        return this.userIcon;
    }

    public final String getUsername() {
        return this.username;
    }

    public final int hashCode() {
        int iM = PropertyValuesHolder2D$$ExternalSyntheticOutline0.m(this.key.hashCode() * 31, 31, this.username);
        Icon icon = this.userIcon;
        return Boolean.hashCode(this.isDndBlocking) + ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m((iM + (icon == null ? 0 : icon.hashCode())) * 31, 31, this.hasNewStory), 31, this.isImportant);
    }

    public String toString() {
        PeopleTileKey peopleTileKey = this.key;
        String str = this.username;
        Icon icon = this.userIcon;
        StringBuilder sb = new StringBuilder("PeopleTileModel(key=");
        sb.append(peopleTileKey);
        sb.append(", username=");
        sb.append(str);
        sb.append(", userIcon=");
        sb.append(icon);
        sb.append(", hasNewStory=");
        sb.append(this.hasNewStory);
        sb.append(", isImportant=");
        return DynamicRouteAttributes$$ExternalSyntheticOutline0.m(", isDndBlocking=", ")", sb, this.isImportant, this.isDndBlocking);
    }
}

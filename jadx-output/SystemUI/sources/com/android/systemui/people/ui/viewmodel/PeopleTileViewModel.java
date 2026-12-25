package com.android.systemui.people.ui.viewmodel;

import android.graphics.Bitmap;
import android.hidl.base.V1_0.DebugInfo$$ExternalSyntheticOutline0;
import com.android.systemui.people.widget.PeopleTileKey;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class PeopleTileViewModel {
    private final Bitmap icon;
    private final PeopleTileKey key;
    private final String username;

    public PeopleTileViewModel(PeopleTileKey peopleTileKey, Bitmap bitmap, String str) {
        this.key = peopleTileKey;
        this.icon = bitmap;
        this.username = str;
    }

    public final PeopleTileKey component1() {
        return this.key;
    }

    public final Bitmap component2() {
        return this.icon;
    }

    public final String component3() {
        return this.username;
    }

    public final PeopleTileViewModel copy(PeopleTileKey peopleTileKey, Bitmap bitmap, String str) {
        return new PeopleTileViewModel(peopleTileKey, bitmap, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PeopleTileViewModel)) {
            return false;
        }
        PeopleTileViewModel peopleTileViewModel = (PeopleTileViewModel) obj;
        return Intrinsics.areEqual(this.key, peopleTileViewModel.key) && Intrinsics.areEqual(this.icon, peopleTileViewModel.icon) && Intrinsics.areEqual(this.username, peopleTileViewModel.username);
    }

    public final Bitmap getIcon() {
        return this.icon;
    }

    public final PeopleTileKey getKey() {
        return this.key;
    }

    public final String getUsername() {
        return this.username;
    }

    public final int hashCode() {
        int iHashCode = (this.icon.hashCode() + (this.key.hashCode() * 31)) * 31;
        String str = this.username;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        PeopleTileKey peopleTileKey = this.key;
        Bitmap bitmap = this.icon;
        String str = this.username;
        StringBuilder sb = new StringBuilder("PeopleTileViewModel(key=");
        sb.append(peopleTileKey);
        sb.append(", icon=");
        sb.append(bitmap);
        sb.append(", username=");
        return DebugInfo$$ExternalSyntheticOutline0.m(sb, str, ")");
    }
}

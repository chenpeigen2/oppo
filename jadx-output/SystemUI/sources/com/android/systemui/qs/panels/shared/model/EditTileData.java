package com.android.systemui.qs.panels.shared.model;

import com.android.systemui.common.shared.model.Icon;
import com.android.systemui.common.shared.model.Text;
import com.android.systemui.qs.pipeline.shared.TileSpec;
import com.android.systemui.qs.shared.model.TileCategory;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.sync.MutexImpl$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class EditTileData {
    private final Icon appIcon;
    private final Text appName;
    private final TileCategory category;
    private final Icon icon;
    private final Text label;
    private final TileSpec tileSpec;

    public EditTileData(TileSpec tileSpec, Icon icon, Text text, Text text2, Icon icon2, TileCategory tileCategory) {
        this.tileSpec = tileSpec;
        this.icon = icon;
        this.label = text;
        this.appName = text2;
        this.appIcon = icon2;
        this.category = tileCategory;
        if ((tileSpec instanceof TileSpec.PlatformTileSpec) && text2 == null) {
            return;
        }
        if (!(tileSpec instanceof TileSpec.CustomTileSpec) || text2 == null) {
            MutexImpl$$ExternalSyntheticBUOutline0.m("tileSpec: ", tileSpec, " - appName: ", text2, ". appName must be non-null for custom tiles and only for custom tiles.");
            throw null;
        }
    }

    public final TileSpec component1() {
        return this.tileSpec;
    }

    public final Icon component2() {
        return this.icon;
    }

    public final Text component3() {
        return this.label;
    }

    public final Text component4() {
        return this.appName;
    }

    public final Icon component5() {
        return this.appIcon;
    }

    public final TileCategory component6() {
        return this.category;
    }

    public final EditTileData copy(TileSpec tileSpec, Icon icon, Text text, Text text2, Icon icon2, TileCategory tileCategory) {
        return new EditTileData(tileSpec, icon, text, text2, icon2, tileCategory);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof EditTileData)) {
            return false;
        }
        EditTileData editTileData = (EditTileData) obj;
        return Intrinsics.areEqual(this.tileSpec, editTileData.tileSpec) && Intrinsics.areEqual(this.icon, editTileData.icon) && Intrinsics.areEqual(this.label, editTileData.label) && Intrinsics.areEqual(this.appName, editTileData.appName) && Intrinsics.areEqual(this.appIcon, editTileData.appIcon) && this.category == editTileData.category;
    }

    public final Icon getAppIcon() {
        return this.appIcon;
    }

    public final Text getAppName() {
        return this.appName;
    }

    public final TileCategory getCategory() {
        return this.category;
    }

    public final Icon getIcon() {
        return this.icon;
    }

    public final Text getLabel() {
        return this.label;
    }

    public final TileSpec getTileSpec() {
        return this.tileSpec;
    }

    public final int hashCode() {
        int iHashCode = (this.label.hashCode() + ((this.icon.hashCode() + (this.tileSpec.hashCode() * 31)) * 31)) * 31;
        Text text = this.appName;
        int iHashCode2 = (iHashCode + (text == null ? 0 : text.hashCode())) * 31;
        Icon icon = this.appIcon;
        return this.category.hashCode() + ((iHashCode2 + (icon != null ? icon.hashCode() : 0)) * 31);
    }

    public String toString() {
        return "EditTileData(tileSpec=" + this.tileSpec + ", icon=" + this.icon + ", label=" + this.label + ", appName=" + this.appName + ", appIcon=" + this.appIcon + ", category=" + this.category + ")";
    }
}

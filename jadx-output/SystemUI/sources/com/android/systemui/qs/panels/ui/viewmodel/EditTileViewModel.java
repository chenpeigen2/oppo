package com.android.systemui.qs.panels.ui.viewmodel;

import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.ui.text.AnnotatedString;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.common.shared.model.Icon;
import com.android.systemui.qs.pipeline.shared.TileSpec;
import com.android.systemui.qs.shared.model.CategoryAndName;
import com.android.systemui.qs.shared.model.TileCategory;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class EditTileViewModel implements CategoryAndName {
    private final Icon appIcon;
    private final AnnotatedString appName;
    private final Set<AvailableEditActions> availableEditActions;
    private final TileCategory category;
    private final Icon icon;
    private final AnnotatedString inlinedLabel;
    public final boolean isCurrent;
    public final boolean isDualTarget;
    private final AnnotatedString label;
    private final TileSpec tileSpec;

    /* JADX WARN: Multi-variable type inference failed */
    public EditTileViewModel(TileSpec tileSpec, Icon icon, AnnotatedString annotatedString, AnnotatedString annotatedString2, AnnotatedString annotatedString3, Icon icon2, boolean z, boolean z2, Set<? extends AvailableEditActions> set, TileCategory tileCategory) {
        this.tileSpec = tileSpec;
        this.icon = icon;
        this.label = annotatedString;
        this.inlinedLabel = annotatedString2;
        this.appName = annotatedString3;
        this.appIcon = icon2;
        this.isCurrent = z;
        this.isDualTarget = z2;
        this.availableEditActions = set;
        this.category = tileCategory;
    }

    public final TileSpec component1() {
        return this.tileSpec;
    }

    public final TileCategory component10() {
        return this.category;
    }

    public final Icon component2() {
        return this.icon;
    }

    public final AnnotatedString component3() {
        return this.label;
    }

    public final AnnotatedString component4() {
        return this.inlinedLabel;
    }

    public final AnnotatedString component5() {
        return this.appName;
    }

    public final Icon component6() {
        return this.appIcon;
    }

    public final Set<AvailableEditActions> component9() {
        return this.availableEditActions;
    }

    public final EditTileViewModel copy(TileSpec tileSpec, Icon icon, AnnotatedString annotatedString, AnnotatedString annotatedString2, AnnotatedString annotatedString3, Icon icon2, boolean z, boolean z2, Set<? extends AvailableEditActions> set, TileCategory tileCategory) {
        return new EditTileViewModel(tileSpec, icon, annotatedString, annotatedString2, annotatedString3, icon2, z, z2, set, tileCategory);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof EditTileViewModel)) {
            return false;
        }
        EditTileViewModel editTileViewModel = (EditTileViewModel) obj;
        return Intrinsics.areEqual(this.tileSpec, editTileViewModel.tileSpec) && Intrinsics.areEqual(this.icon, editTileViewModel.icon) && Intrinsics.areEqual(this.label, editTileViewModel.label) && Intrinsics.areEqual(this.inlinedLabel, editTileViewModel.inlinedLabel) && Intrinsics.areEqual(this.appName, editTileViewModel.appName) && Intrinsics.areEqual(this.appIcon, editTileViewModel.appIcon) && this.isCurrent == editTileViewModel.isCurrent && this.isDualTarget == editTileViewModel.isDualTarget && Intrinsics.areEqual(this.availableEditActions, editTileViewModel.availableEditActions) && this.category == editTileViewModel.category;
    }

    public final Icon getAppIcon() {
        return this.appIcon;
    }

    public final AnnotatedString getAppName() {
        return this.appName;
    }

    public final Set<AvailableEditActions> getAvailableEditActions() {
        return this.availableEditActions;
    }

    @Override // com.android.systemui.qs.shared.model.CategoryAndName
    public TileCategory getCategory() {
        return this.category;
    }

    public final Icon getIcon() {
        return this.icon;
    }

    public final AnnotatedString getInlinedLabel() {
        return this.inlinedLabel;
    }

    public final AnnotatedString getLabel() {
        return this.label;
    }

    @Override // com.android.systemui.qs.shared.model.CategoryAndName
    public String getName() {
        return this.label.getText();
    }

    public final TileSpec getTileSpec() {
        return this.tileSpec;
    }

    public final int hashCode() {
        int iHashCode = (this.label.hashCode() + ((this.icon.hashCode() + (this.tileSpec.hashCode() * 31)) * 31)) * 31;
        AnnotatedString annotatedString = this.inlinedLabel;
        int iHashCode2 = (iHashCode + (annotatedString == null ? 0 : annotatedString.hashCode())) * 31;
        AnnotatedString annotatedString2 = this.appName;
        int iHashCode3 = (iHashCode2 + (annotatedString2 == null ? 0 : annotatedString2.hashCode())) * 31;
        Icon icon = this.appIcon;
        return this.category.hashCode() + ((this.availableEditActions.hashCode() + ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m((iHashCode3 + (icon != null ? icon.hashCode() : 0)) * 31, 31, this.isCurrent), 31, this.isDualTarget)) * 31);
    }

    public final boolean isRemovable() {
        return this.availableEditActions.contains(AvailableEditActions.REMOVE);
    }

    public String toString() {
        TileSpec tileSpec = this.tileSpec;
        Icon icon = this.icon;
        AnnotatedString annotatedString = this.label;
        AnnotatedString annotatedString2 = this.inlinedLabel;
        AnnotatedString annotatedString3 = this.appName;
        Icon icon2 = this.appIcon;
        Set<AvailableEditActions> set = this.availableEditActions;
        TileCategory tileCategory = this.category;
        StringBuilder sb = new StringBuilder("EditTileViewModel(tileSpec=");
        sb.append(tileSpec);
        sb.append(", icon=");
        sb.append(icon);
        sb.append(", label=");
        sb.append((Object) annotatedString);
        sb.append(", inlinedLabel=");
        sb.append((Object) annotatedString2);
        sb.append(", appName=");
        sb.append((Object) annotatedString3);
        sb.append(", appIcon=");
        sb.append(icon2);
        sb.append(", isCurrent=");
        KeyguardLogger$$ExternalSyntheticOutline0.m(", isDualTarget=", ", availableEditActions=", sb, this.isCurrent, this.isDualTarget);
        sb.append(set);
        sb.append(", category=");
        sb.append(tileCategory);
        sb.append(")");
        return sb.toString();
    }
}

package com.android.systemui.qs.panels.ui.viewmodel;

import android.content.Context;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.foundation.text.InlineTextContentKt;
import androidx.compose.ui.text.AnnotatedString;
import com.android.systemui.common.shared.model.Icon;
import com.android.systemui.common.shared.model.Text;
import com.android.systemui.common.ui.compose.TextExtKt;
import com.android.systemui.qs.pipeline.shared.TileSpec;
import com.android.systemui.qs.shared.model.TileCategory;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class UnloadedEditTileViewModel {
    private final Icon appIcon;
    private final Text appName;
    private final Set<AvailableEditActions> availableEditActions;
    private final TileCategory category;
    private final Icon icon;
    public final boolean isCurrent;
    public final boolean isDualTarget;
    private final Text label;
    private final TileSpec tileSpec;

    /* JADX WARN: Multi-variable type inference failed */
    public UnloadedEditTileViewModel(TileSpec tileSpec, Icon icon, Text text, Text text2, Icon icon2, boolean z, boolean z2, Set<? extends AvailableEditActions> set, TileCategory tileCategory) {
        this.tileSpec = tileSpec;
        this.icon = icon;
        this.label = text;
        this.appName = text2;
        this.appIcon = icon2;
        this.isCurrent = z;
        this.isDualTarget = z2;
        this.availableEditActions = set;
        this.category = tileCategory;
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

    public final Set<AvailableEditActions> component8() {
        return this.availableEditActions;
    }

    public final TileCategory component9() {
        return this.category;
    }

    public final UnloadedEditTileViewModel copy(TileSpec tileSpec, Icon icon, Text text, Text text2, Icon icon2, boolean z, boolean z2, Set<? extends AvailableEditActions> set, TileCategory tileCategory) {
        return new UnloadedEditTileViewModel(tileSpec, icon, text, text2, icon2, z, z2, set, tileCategory);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof UnloadedEditTileViewModel)) {
            return false;
        }
        UnloadedEditTileViewModel unloadedEditTileViewModel = (UnloadedEditTileViewModel) obj;
        return Intrinsics.areEqual(this.tileSpec, unloadedEditTileViewModel.tileSpec) && Intrinsics.areEqual(this.icon, unloadedEditTileViewModel.icon) && Intrinsics.areEqual(this.label, unloadedEditTileViewModel.label) && Intrinsics.areEqual(this.appName, unloadedEditTileViewModel.appName) && Intrinsics.areEqual(this.appIcon, unloadedEditTileViewModel.appIcon) && this.isCurrent == unloadedEditTileViewModel.isCurrent && this.isDualTarget == unloadedEditTileViewModel.isDualTarget && Intrinsics.areEqual(this.availableEditActions, unloadedEditTileViewModel.availableEditActions) && this.category == unloadedEditTileViewModel.category;
    }

    public final Icon getAppIcon() {
        return this.appIcon;
    }

    public final Text getAppName() {
        return this.appName;
    }

    public final Set<AvailableEditActions> getAvailableEditActions() {
        return this.availableEditActions;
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
        return this.category.hashCode() + ((this.availableEditActions.hashCode() + ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m((iHashCode2 + (icon != null ? icon.hashCode() : 0)) * 31, 31, this.isCurrent), 31, this.isDualTarget)) * 31);
    }

    public final EditTileViewModel load(Context context) {
        AnnotatedString annotatedString;
        AnnotatedString annotatedString2 = TextExtKt.toAnnotatedString(this.label, context);
        if (annotatedString2 == null) {
            annotatedString2 = new AnnotatedString(this.tileSpec.getSpec());
        }
        AnnotatedString annotatedString3 = annotatedString2;
        if (this.appIcon != null) {
            AnnotatedString.Builder builder = new AnnotatedString.Builder();
            InlineTextContentKt.appendInlineContent(builder, "appIcon", "�");
            builder.append(' ');
            builder.append(annotatedString3);
            annotatedString = builder.toAnnotatedString();
        } else {
            annotatedString = null;
        }
        TileSpec tileSpec = this.tileSpec;
        Icon icon = this.icon;
        Text text = this.appName;
        return new EditTileViewModel(tileSpec, icon, annotatedString3, annotatedString, text != null ? TextExtKt.toAnnotatedString(text, context) : null, this.appIcon, this.isCurrent, this.isDualTarget, this.availableEditActions, this.category);
    }

    public String toString() {
        return "UnloadedEditTileViewModel(tileSpec=" + this.tileSpec + ", icon=" + this.icon + ", label=" + this.label + ", appName=" + this.appName + ", appIcon=" + this.appIcon + ", isCurrent=" + this.isCurrent + ", isDualTarget=" + this.isDualTarget + ", availableEditActions=" + this.availableEditActions + ", category=" + this.category + ")";
    }
}

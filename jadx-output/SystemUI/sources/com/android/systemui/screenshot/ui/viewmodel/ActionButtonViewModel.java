package com.android.systemui.screenshot.ui.viewmodel;

import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ActionButtonViewModel {
    public static final Companion Companion = new Companion();
    public static int nextId;
    private final ActionButtonAppearance appearance;
    public final int id;
    private final Function0 onClicked;
    public final boolean showDuringEntrance;
    public final boolean visible;

    public ActionButtonViewModel(ActionButtonAppearance actionButtonAppearance, int i, boolean z, boolean z2, Function0 function0) {
        this.appearance = actionButtonAppearance;
        this.id = i;
        this.visible = z;
        this.showDuringEntrance = z2;
        this.onClicked = function0;
    }

    public final ActionButtonAppearance component1() {
        return this.appearance;
    }

    public final Function0 component5() {
        return this.onClicked;
    }

    public final ActionButtonViewModel copy(ActionButtonAppearance actionButtonAppearance, int i, boolean z, boolean z2, Function0 function0) {
        return new ActionButtonViewModel(actionButtonAppearance, i, z, z2, function0);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ActionButtonViewModel)) {
            return false;
        }
        ActionButtonViewModel actionButtonViewModel = (ActionButtonViewModel) obj;
        return Intrinsics.areEqual(this.appearance, actionButtonViewModel.appearance) && this.id == actionButtonViewModel.id && this.visible == actionButtonViewModel.visible && this.showDuringEntrance == actionButtonViewModel.showDuringEntrance && Intrinsics.areEqual(this.onClicked, actionButtonViewModel.onClicked);
    }

    public final ActionButtonAppearance getAppearance() {
        return this.appearance;
    }

    public final int getId() {
        return this.id;
    }

    public final Function0 getOnClicked() {
        return this.onClicked;
    }

    public final boolean getShowDuringEntrance() {
        return this.showDuringEntrance;
    }

    public final boolean getVisible() {
        return this.visible;
    }

    public final int hashCode() {
        int iM = ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(MonoSpline$$ExternalSyntheticOutline0.m(this.id, this.appearance.hashCode() * 31, 31), 31, this.visible), 31, this.showDuringEntrance);
        Function0 function0 = this.onClicked;
        return iM + (function0 == null ? 0 : function0.hashCode());
    }

    public String toString() {
        ActionButtonAppearance actionButtonAppearance = this.appearance;
        Function0 function0 = this.onClicked;
        StringBuilder sb = new StringBuilder("ActionButtonViewModel(appearance=");
        sb.append(actionButtonAppearance);
        sb.append(", id=");
        sb.append(this.id);
        sb.append(", visible=");
        KeyguardLogger$$ExternalSyntheticOutline0.m(", showDuringEntrance=", ", onClicked=", sb, this.visible, this.showDuringEntrance);
        sb.append(function0);
        sb.append(")");
        return sb.toString();
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        private final int getId() {
            int i = ActionButtonViewModel.nextId;
            ActionButtonViewModel.nextId = i + 1;
            return i;
        }

        public final ActionButtonViewModel withNextId(ActionButtonAppearance actionButtonAppearance, boolean z, Function0 function0) {
            return new ActionButtonViewModel(actionButtonAppearance, getId(), true, z, function0);
        }

        public final ActionButtonViewModel withNextId(ActionButtonAppearance actionButtonAppearance, Function0 function0) {
            return withNextId(actionButtonAppearance, true, function0);
        }
    }
}

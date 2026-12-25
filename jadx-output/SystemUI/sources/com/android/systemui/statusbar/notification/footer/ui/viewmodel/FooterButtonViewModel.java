package com.android.systemui.statusbar.notification.footer.ui.viewmodel;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.Flow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class FooterButtonViewModel {
    private final Flow accessibilityDescriptionId;
    private final Flow isVisible;
    private final Flow labelId;

    public FooterButtonViewModel(Flow flow, Flow flow2, Flow flow3) {
        this.labelId = flow;
        this.accessibilityDescriptionId = flow2;
        this.isVisible = flow3;
    }

    public final Flow component1() {
        return this.labelId;
    }

    public final Flow component2() {
        return this.accessibilityDescriptionId;
    }

    public final Flow component3() {
        return this.isVisible;
    }

    public final FooterButtonViewModel copy(Flow flow, Flow flow2, Flow flow3) {
        return new FooterButtonViewModel(flow, flow2, flow3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FooterButtonViewModel)) {
            return false;
        }
        FooterButtonViewModel footerButtonViewModel = (FooterButtonViewModel) obj;
        return Intrinsics.areEqual(this.labelId, footerButtonViewModel.labelId) && Intrinsics.areEqual(this.accessibilityDescriptionId, footerButtonViewModel.accessibilityDescriptionId) && Intrinsics.areEqual(this.isVisible, footerButtonViewModel.isVisible);
    }

    public final Flow getAccessibilityDescriptionId() {
        return this.accessibilityDescriptionId;
    }

    public final Flow getLabelId() {
        return this.labelId;
    }

    public final int hashCode() {
        return this.isVisible.hashCode() + ((this.accessibilityDescriptionId.hashCode() + (this.labelId.hashCode() * 31)) * 31);
    }

    public final Flow isVisible() {
        return this.isVisible;
    }

    public String toString() {
        return "FooterButtonViewModel(labelId=" + this.labelId + ", accessibilityDescriptionId=" + this.accessibilityDescriptionId + ", isVisible=" + this.isVisible + ")";
    }
}

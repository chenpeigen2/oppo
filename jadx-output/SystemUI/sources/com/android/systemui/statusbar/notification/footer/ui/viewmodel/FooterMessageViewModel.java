package com.android.systemui.statusbar.notification.footer.ui.viewmodel;

import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.Flow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class FooterMessageViewModel {
    public final int iconId;
    private final Flow isVisible;
    public final int messageId;

    public FooterMessageViewModel(int i, int i2, Flow flow) {
        this.messageId = i;
        this.iconId = i2;
        this.isVisible = flow;
    }

    public final Flow component3() {
        return this.isVisible;
    }

    public final FooterMessageViewModel copy(int i, int i2, Flow flow) {
        return new FooterMessageViewModel(i, i2, flow);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FooterMessageViewModel)) {
            return false;
        }
        FooterMessageViewModel footerMessageViewModel = (FooterMessageViewModel) obj;
        return this.messageId == footerMessageViewModel.messageId && this.iconId == footerMessageViewModel.iconId && Intrinsics.areEqual(this.isVisible, footerMessageViewModel.isVisible);
    }

    public final int getIconId() {
        return this.iconId;
    }

    public final int getMessageId() {
        return this.messageId;
    }

    public final int hashCode() {
        return this.isVisible.hashCode() + MonoSpline$$ExternalSyntheticOutline0.m(this.iconId, Integer.hashCode(this.messageId) * 31, 31);
    }

    public final Flow isVisible() {
        return this.isVisible;
    }

    public String toString() {
        Flow flow = this.isVisible;
        StringBuilder sbM = FloatList$$ExternalSyntheticOutline0.m("FooterMessageViewModel(messageId=", this.messageId, this.iconId, ", iconId=", ", isVisible=");
        sbM.append(flow);
        sbM.append(")");
        return sbM.toString();
    }
}

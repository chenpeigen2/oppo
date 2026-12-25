package com.android.systemui.statusbar.pipeline.mobile.domain.model;

import com.android.settingslib.SignalIcon$MobileIconGroup;
import com.android.systemui.statusbar.OplusStatusBarDependencyInstance;
import com.android.systemui.statusbar.pipeline.mobile.data.OplusNetworkTypeText;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public interface OplusNetworkTypeTextModel {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class DefaultNetworkTypeText implements OplusNetworkTypeTextModel {
        public final int contentDescription;
        private final SignalIcon$MobileIconGroup iconGroup;
        private final OplusNetworkTypeText networkTypeText;

        public DefaultNetworkTypeText(SignalIcon$MobileIconGroup signalIcon$MobileIconGroup) {
            this.iconGroup = signalIcon$MobileIconGroup;
            this.networkTypeText = OplusStatusBarDependencyInstance.INSTANCE.getOplusStatusBarDependencyEx().getOplusMobileSignalEx().getMappingNetworkTypeText(signalIcon$MobileIconGroup);
            this.contentDescription = signalIcon$MobileIconGroup.dataContentDescription;
        }

        public final SignalIcon$MobileIconGroup component1() {
            return this.iconGroup;
        }

        public final DefaultNetworkTypeText copy(SignalIcon$MobileIconGroup signalIcon$MobileIconGroup) {
            return new DefaultNetworkTypeText(signalIcon$MobileIconGroup);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof DefaultNetworkTypeText) && Intrinsics.areEqual(this.iconGroup, ((DefaultNetworkTypeText) obj).iconGroup);
        }

        @Override // com.android.systemui.statusbar.pipeline.mobile.domain.model.OplusNetworkTypeTextModel
        public int getContentDescription() {
            return this.contentDescription;
        }

        public final SignalIcon$MobileIconGroup getIconGroup() {
            return this.iconGroup;
        }

        @Override // com.android.systemui.statusbar.pipeline.mobile.domain.model.OplusNetworkTypeTextModel
        public OplusNetworkTypeText getNetworkTypeText() {
            return this.networkTypeText;
        }

        public final int hashCode() {
            return this.iconGroup.hashCode();
        }

        public String toString() {
            return "DefaultNetworkTypeText(iconGroup=" + this.iconGroup + "), networkTypeText=" + getNetworkTypeText() + ", contentDescription=" + getContentDescription();
        }
    }

    int getContentDescription();

    OplusNetworkTypeText getNetworkTypeText();
}

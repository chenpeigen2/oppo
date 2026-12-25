package com.android.systemui.statusbar.notification.promoted.shared.model;

import androidx.car.app.hardware.common.CarZone$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class PromotedNotificationContentModels {
    private final PromotedNotificationContentModel privateVersion;
    private final PromotedNotificationContentModel publicVersion;

    public PromotedNotificationContentModels(PromotedNotificationContentModel promotedNotificationContentModel, PromotedNotificationContentModel promotedNotificationContentModel2) {
        this.publicVersion = promotedNotificationContentModel;
        this.privateVersion = promotedNotificationContentModel2;
        if (Intrinsics.areEqual(promotedNotificationContentModel.getIdentity().getKey(), promotedNotificationContentModel2.getIdentity().getKey())) {
            return;
        }
        Path$$ExternalSyntheticBUOutline0.m$1("public and private models must have the same key");
        throw null;
    }

    public final PromotedNotificationContentModel component1() {
        return this.publicVersion;
    }

    public final PromotedNotificationContentModel component2() {
        return this.privateVersion;
    }

    public final PromotedNotificationContentModels copy(PromotedNotificationContentModel promotedNotificationContentModel, PromotedNotificationContentModel promotedNotificationContentModel2) {
        return new PromotedNotificationContentModels(promotedNotificationContentModel, promotedNotificationContentModel2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PromotedNotificationContentModels)) {
            return false;
        }
        PromotedNotificationContentModels promotedNotificationContentModels = (PromotedNotificationContentModels) obj;
        return Intrinsics.areEqual(this.publicVersion, promotedNotificationContentModels.publicVersion) && Intrinsics.areEqual(this.privateVersion, promotedNotificationContentModels.privateVersion);
    }

    public final String getKey() {
        return this.privateVersion.getIdentity().getKey();
    }

    public final PromotedNotificationContentModel getPrivateVersion() {
        return this.privateVersion;
    }

    public final PromotedNotificationContentModel getPublicVersion() {
        return this.publicVersion;
    }

    public final int hashCode() {
        return this.privateVersion.hashCode() + (this.publicVersion.hashCode() * 31);
    }

    public final String toRedactedString() {
        PromotedNotificationContentModel promotedNotificationContentModel = this.privateVersion;
        PromotedNotificationContentModel promotedNotificationContentModel2 = this.publicVersion;
        String redactedString = promotedNotificationContentModel == promotedNotificationContentModel2 ? "==privateVersion" : null;
        if (redactedString == null) {
            redactedString = promotedNotificationContentModel2.toRedactedString();
        }
        return CarZone$$ExternalSyntheticOutline0.m("PromotedNotificationContentModels(privateVersion=", this.privateVersion.toRedactedString(), ", publicVersion=", redactedString, ")");
    }

    public String toString() {
        return "PromotedNotificationContentModels(publicVersion=" + this.publicVersion + ", privateVersion=" + this.privateVersion + ")";
    }
}

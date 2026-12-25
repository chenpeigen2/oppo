package com.android.systemui.bouncer.shared.model;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class BouncerMessageModel {
    private final Message message;
    private final Message secondaryMessage;

    public BouncerMessageModel(Message message, Message message2) {
        this.message = message;
        this.secondaryMessage = message2;
    }

    public final Message component1() {
        return this.message;
    }

    public final Message component2() {
        return this.secondaryMessage;
    }

    public final BouncerMessageModel copy(Message message, Message message2) {
        return new BouncerMessageModel(message, message2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BouncerMessageModel)) {
            return false;
        }
        BouncerMessageModel bouncerMessageModel = (BouncerMessageModel) obj;
        return Intrinsics.areEqual(this.message, bouncerMessageModel.message) && Intrinsics.areEqual(this.secondaryMessage, bouncerMessageModel.secondaryMessage);
    }

    public final Message getMessage() {
        return this.message;
    }

    public final Message getSecondaryMessage() {
        return this.secondaryMessage;
    }

    public final int hashCode() {
        Message message = this.message;
        int iHashCode = (message == null ? 0 : message.hashCode()) * 31;
        Message message2 = this.secondaryMessage;
        return iHashCode + (message2 != null ? message2.hashCode() : 0);
    }

    public String toString() {
        return "BouncerMessageModel(message=" + this.message + ", secondaryMessage=" + this.secondaryMessage + ")";
    }
}

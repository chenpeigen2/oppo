package com.android.systemui.biometrics;

import androidx.car.app.model.constraints.ActionsConstraints$$ExternalSyntheticOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class Request {
    public final int displayId;

    public Request(int i) {
        this.displayId = i;
    }

    public final Request copy(int i) {
        return new Request(i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof Request) && this.displayId == ((Request) obj).displayId;
    }

    public final int getDisplayId() {
        return this.displayId;
    }

    public final int hashCode() {
        return Integer.hashCode(this.displayId);
    }

    public String toString() {
        return ActionsConstraints$$ExternalSyntheticOutline0.m(this.displayId, "Request(displayId=", ")");
    }
}

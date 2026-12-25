package com.android.systemui.inputdevice.tutorial.domain.interactor;

import com.android.launcher3.icons.IconProvider$$ExternalSyntheticOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ConnectionState {
    public final boolean keyboardConnected;
    public final boolean touchpadConnected;

    public ConnectionState(boolean z, boolean z2) {
        this.keyboardConnected = z;
        this.touchpadConnected = z2;
    }

    public final ConnectionState copy(boolean z, boolean z2) {
        return new ConnectionState(z, z2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ConnectionState)) {
            return false;
        }
        ConnectionState connectionState = (ConnectionState) obj;
        return this.keyboardConnected == connectionState.keyboardConnected && this.touchpadConnected == connectionState.touchpadConnected;
    }

    public final boolean getKeyboardConnected() {
        return this.keyboardConnected;
    }

    public final boolean getTouchpadConnected() {
        return this.touchpadConnected;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.touchpadConnected) + (Boolean.hashCode(this.keyboardConnected) * 31);
    }

    public String toString() {
        return IconProvider$$ExternalSyntheticOutline0.m("ConnectionState(keyboardConnected=", ", touchpadConnected=", ")", this.keyboardConnected, this.touchpadConnected);
    }
}

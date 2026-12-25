package androidx.compose.foundation.content.internal;

import androidx.compose.foundation.content.ReceiveContentListener;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class ReceiveContentConfigurationImpl extends ReceiveContentConfiguration {
    private final ReceiveContentListener receiveContentListener;

    public ReceiveContentConfigurationImpl(ReceiveContentListener receiveContentListener) {
    }

    public final ReceiveContentListener component1() {
        return null;
    }

    public final ReceiveContentConfigurationImpl copy(ReceiveContentListener receiveContentListener) {
        return new ReceiveContentConfigurationImpl(receiveContentListener);
    }

    public boolean equals(Object obj) {
        return this == obj || (obj instanceof ReceiveContentConfigurationImpl);
    }

    @Override // androidx.compose.foundation.content.internal.ReceiveContentConfiguration
    public ReceiveContentListener getReceiveContentListener() {
        return null;
    }

    public final int hashCode() {
        throw null;
    }

    public String toString() {
        return "ReceiveContentConfigurationImpl(receiveContentListener=null)";
    }
}

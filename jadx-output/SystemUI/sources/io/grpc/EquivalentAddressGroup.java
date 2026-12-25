package io.grpc;

import com.google.common.base.Preconditions;
import io.grpc.Attributes;
import java.net.SocketAddress;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class EquivalentAddressGroup {
    public final List addrs;
    public final Attributes attrs;
    public final int hashCode;

    static {
        Attributes.Key.create("io.grpc.EquivalentAddressGroup.ATTR_AUTHORITY_OVERRIDE");
    }

    public EquivalentAddressGroup(SocketAddress socketAddress) {
        Attributes attributes = Attributes.EMPTY;
        List listSingletonList = Collections.singletonList(socketAddress);
        Preconditions.checkArgument(!listSingletonList.isEmpty(), "addrs is empty");
        List listUnmodifiableList = Collections.unmodifiableList(new ArrayList(listSingletonList));
        this.addrs = listUnmodifiableList;
        attributes.getClass();
        this.attrs = attributes;
        this.hashCode = listUnmodifiableList.hashCode();
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof EquivalentAddressGroup)) {
            return false;
        }
        EquivalentAddressGroup equivalentAddressGroup = (EquivalentAddressGroup) obj;
        if (this.addrs.size() != equivalentAddressGroup.addrs.size()) {
            return false;
        }
        for (int i = 0; i < this.addrs.size(); i++) {
            if (!((SocketAddress) this.addrs.get(i)).equals(equivalentAddressGroup.addrs.get(i))) {
                return false;
            }
        }
        return this.attrs.equals(equivalentAddressGroup.attrs);
    }

    public List<SocketAddress> getAddresses() {
        return this.addrs;
    }

    public Attributes getAttributes() {
        return this.attrs;
    }

    public final int hashCode() {
        return this.hashCode;
    }

    public final String toString() {
        return "[" + this.addrs + "/" + this.attrs + "]";
    }
}

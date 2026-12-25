package com.oplus.systemui.plugins.qs.customize.view.animation.drag;

import androidx.recyclerview.widget.RecyclerView;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class CopyViewProxy {
    private final RecyclerView.ViewHolder copyViewHolder;
    private RecyclerView.ViewHolder hostViewHolder;

    public CopyViewProxy(RecyclerView.ViewHolder viewHolder, RecyclerView.ViewHolder viewHolder2) {
        this.copyViewHolder = viewHolder;
        this.hostViewHolder = viewHolder2;
    }

    public final RecyclerView.ViewHolder component1() {
        return this.copyViewHolder;
    }

    public final RecyclerView.ViewHolder component2() {
        return this.hostViewHolder;
    }

    public final CopyViewProxy copy(RecyclerView.ViewHolder viewHolder, RecyclerView.ViewHolder viewHolder2) {
        return new CopyViewProxy(viewHolder, viewHolder2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CopyViewProxy)) {
            return false;
        }
        CopyViewProxy copyViewProxy = (CopyViewProxy) obj;
        return Intrinsics.areEqual(this.copyViewHolder, copyViewProxy.copyViewHolder) && Intrinsics.areEqual(this.hostViewHolder, copyViewProxy.hostViewHolder);
    }

    public final RecyclerView.ViewHolder getCopyViewHolder() {
        return this.copyViewHolder;
    }

    public final RecyclerView.ViewHolder getHostViewHolder() {
        return this.hostViewHolder;
    }

    public final int hashCode() {
        return this.hostViewHolder.hashCode() + (this.copyViewHolder.hashCode() * 31);
    }

    public final void setHostViewHolder(RecyclerView.ViewHolder viewHolder) {
        this.hostViewHolder = viewHolder;
    }

    public String toString() {
        return "CopyViewProxy(copyViewHolder=" + this.copyViewHolder + ", hostViewHolder=" + this.hostViewHolder + ")";
    }
}

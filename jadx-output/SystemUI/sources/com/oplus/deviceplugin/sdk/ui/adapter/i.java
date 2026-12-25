package com.oplus.deviceplugin.sdk.ui.adapter;

import androidx.recyclerview.widget.DiffUtil;
import com.oplus.deviceplugin.sdk.entity.PanelDevice;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class i extends DiffUtil.Callback {
    public List a;
    public List b;
    public boolean c;

    @Override // androidx.recyclerview.widget.DiffUtil.Callback
    public final boolean areContentsTheSame(int i, int i2) {
        boolean zAreEqual = Intrinsics.areEqual(this.a.get(i), this.b.get(i2));
        if (!zAreEqual) {
            this.c = false;
        }
        return zAreEqual;
    }

    @Override // androidx.recyclerview.widget.DiffUtil.Callback
    public final boolean areItemsTheSame(int i, int i2) {
        return Intrinsics.areEqual(((PanelDevice) this.a.get(i)).getDeviceId(), ((PanelDevice) this.b.get(i2)).getDeviceId());
    }

    @Override // androidx.recyclerview.widget.DiffUtil.Callback
    public final int getNewListSize() {
        return this.b.size();
    }

    @Override // androidx.recyclerview.widget.DiffUtil.Callback
    public final int getOldListSize() {
        return this.a.size();
    }
}

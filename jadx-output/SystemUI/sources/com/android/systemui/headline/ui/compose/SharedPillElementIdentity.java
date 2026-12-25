package com.android.systemui.headline.ui.compose;

import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import com.android.systemui.headline.ui.viewmodel.HeadlineItemKey;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class SharedPillElementIdentity {
    private final Object item;

    public SharedPillElementIdentity(Object obj) {
        this.item = obj;
    }

    /* renamed from: component1-ZHqxNPE, reason: not valid java name */
    public final Object m5793component1ZHqxNPE() {
        return this.item;
    }

    /* renamed from: copy-83vuf1w, reason: not valid java name */
    public final SharedPillElementIdentity m5794copy83vuf1w(Object obj) {
        return new SharedPillElementIdentity(obj);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SharedPillElementIdentity)) {
            return false;
        }
        Object obj2 = this.item;
        Object obj3 = ((SharedPillElementIdentity) obj).item;
        HeadlineItemKey.Companion companion = HeadlineItemKey.Companion;
        return Intrinsics.areEqual(obj2, obj3);
    }

    /* renamed from: getItem-ZHqxNPE, reason: not valid java name */
    public final Object m5795getItemZHqxNPE() {
        return this.item;
    }

    public final int hashCode() {
        Object obj = this.item;
        HeadlineItemKey.Companion companion = HeadlineItemKey.Companion;
        return obj.hashCode();
    }

    public String toString() {
        return Bundler$$ExternalSyntheticOutline0.m("SharedPillElementIdentity(item=", HeadlineItemKey.m5803toStringimpl(this.item), ")");
    }
}

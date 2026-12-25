package com.android.systemui.headline.ui.compose;

import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import com.android.systemui.headline.ui.viewmodel.HeadlineItemKey;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class EndContentElementIdentity {
    private final Object item;

    public EndContentElementIdentity(Object obj) {
        this.item = obj;
    }

    /* renamed from: component1-ZHqxNPE, reason: not valid java name */
    public final Object m5787component1ZHqxNPE() {
        return this.item;
    }

    /* renamed from: copy-83vuf1w, reason: not valid java name */
    public final EndContentElementIdentity m5788copy83vuf1w(Object obj) {
        return new EndContentElementIdentity(obj);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof EndContentElementIdentity)) {
            return false;
        }
        Object obj2 = this.item;
        Object obj3 = ((EndContentElementIdentity) obj).item;
        HeadlineItemKey.Companion companion = HeadlineItemKey.Companion;
        return Intrinsics.areEqual(obj2, obj3);
    }

    /* renamed from: getItem-ZHqxNPE, reason: not valid java name */
    public final Object m5789getItemZHqxNPE() {
        return this.item;
    }

    public final int hashCode() {
        Object obj = this.item;
        HeadlineItemKey.Companion companion = HeadlineItemKey.Companion;
        return obj.hashCode();
    }

    public String toString() {
        return Bundler$$ExternalSyntheticOutline0.m("EndContentElementIdentity(item=", HeadlineItemKey.m5803toStringimpl(this.item), ")");
    }
}

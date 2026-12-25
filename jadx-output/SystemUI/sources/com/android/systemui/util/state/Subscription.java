package com.android.systemui.util.state;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class Subscription {
    private final Function1 observer;

    public Subscription(Function1 function1) {
        this.observer = function1;
    }

    public final Function1 component1() {
        return this.observer;
    }

    public final Subscription copy(Function1 function1) {
        return new Subscription(function1);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof Subscription) && Intrinsics.areEqual(this.observer, ((Subscription) obj).observer);
    }

    public final Function1 getObserver() {
        return this.observer;
    }

    public final int hashCode() {
        return this.observer.hashCode();
    }

    public String toString() {
        return "Subscription(observer=" + this.observer + ")";
    }
}

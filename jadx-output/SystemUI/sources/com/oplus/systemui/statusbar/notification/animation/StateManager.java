package com.oplus.systemui.statusbar.notification.animation;

import androidx.collection.ArrayMap;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class StateManager {
    private final Function2 combine;
    private Object combinedCache;

    /* renamed from: default, reason: not valid java name */
    public final Object f120default;
    private final Function1 isValid;
    private final ArrayMap states = new ArrayMap(1);

    public StateManager(Function2 function2, Function1 function1, Object obj) {
        this.combine = function2;
        this.isValid = function1;
        this.f120default = obj;
    }

    public final Function2 getCombine() {
        return this.combine;
    }

    public final Object getDefault() {
        return this.f120default;
    }

    public final Object getState(Object obj) {
        Object objValueAt = this.f120default;
        if (obj != null) {
            Object obj2 = this.states.get(obj);
            return obj2 == null ? objValueAt : obj2;
        }
        Object obj3 = this.combinedCache;
        if (obj3 != null) {
            return obj3;
        }
        ArrayMap arrayMap = this.states;
        int i = arrayMap.size;
        if (i != 0) {
            if (i == 1) {
                objValueAt = arrayMap.valueAt(0);
            } else if (i != 2) {
                Object objValueAt2 = arrayMap.valueAt(0);
                int i2 = this.states.size;
                for (int i3 = 1; i3 < i2; i3++) {
                    objValueAt2 = this.combine.invoke(objValueAt2, this.states.valueAt(i3));
                }
                objValueAt = objValueAt2;
            } else {
                objValueAt = this.combine.invoke(arrayMap.valueAt(0), this.states.valueAt(1));
            }
        }
        this.combinedCache = objValueAt;
        return objValueAt;
    }

    public final Function1 isValid() {
        return this.isValid;
    }

    public final void requestState(Object obj, Object obj2) {
        if (obj2 == this.f120default || !((Boolean) this.isValid.invoke(obj2)).booleanValue()) {
            if (this.states.remove(obj) == null) {
                return;
            }
        } else if (Intrinsics.areEqual(this.states.get(obj), obj2)) {
            return;
        } else {
            this.states.put(obj, obj2);
        }
        this.combinedCache = null;
    }

    public String toString() {
        return "StateManager{ " + this.states + " }";
    }
}

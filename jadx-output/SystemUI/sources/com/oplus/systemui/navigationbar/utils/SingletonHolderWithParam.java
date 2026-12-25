package com.oplus.systemui.navigationbar.utils;

import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public class SingletonHolderWithParam {
    private Function1 creator;
    private volatile Object instance;

    public SingletonHolderWithParam(Function1 function1) {
        this.creator = function1;
    }

    public final Object get(Object obj) {
        Object objInvoke;
        Object obj2 = this.instance;
        if (obj2 != null) {
            return obj2;
        }
        synchronized (this) {
            objInvoke = this.instance;
            if (objInvoke == null) {
                Function1 function1 = this.creator;
                if (function1 == null) {
                    throw new IllegalStateException("Creator is null");
                }
                objInvoke = function1.invoke(obj);
                this.instance = objInvoke;
                this.creator = null;
            }
        }
        return objInvoke;
    }
}

package com.oplus.systemui.navigationbar.utils;

import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public class SingletonHolder {
    private Function0 creator;
    private volatile Object instance;

    public SingletonHolder(Function0 function0) {
        this.creator = function0;
    }

    public final Object get() {
        Object objInvoke;
        Object obj = this.instance;
        if (obj != null) {
            return obj;
        }
        synchronized (this) {
            objInvoke = this.instance;
            if (objInvoke == null) {
                Function0 function0 = this.creator;
                if (function0 == null) {
                    throw new IllegalStateException("Creator is null");
                }
                objInvoke = function0.invoke();
                this.instance = objInvoke;
                this.creator = null;
            }
        }
        return objInvoke;
    }
}

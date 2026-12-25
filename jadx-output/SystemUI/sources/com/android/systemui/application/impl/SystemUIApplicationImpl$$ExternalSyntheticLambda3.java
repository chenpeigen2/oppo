package com.android.systemui.application.impl;

import android.os.Trace;
import com.android.systemui.CoreStartable;
import java.lang.reflect.InvocationTargetException;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class SystemUIApplicationImpl$$ExternalSyntheticLambda3 implements Runnable {
    public /* synthetic */ CoreStartable[] f$0;
    public /* synthetic */ String f$1;

    @Override // java.lang.Runnable
    public final void run() {
        CoreStartable[] coreStartableArr = this.f$0;
        String str = this.f$1;
        int i = SystemUIApplicationImpl.$r8$clinit;
        int length = coreStartableArr.length - 1;
        if (Trace.isEnabled()) {
            Trace.traceBegin(4096L, str + ".newInstance()");
        }
        try {
            try {
                Class[] clsArr = new Class[0];
                CoreStartable coreStartable = (CoreStartable) Class.forName(str).getDeclaredConstructor(null).newInstance(null);
                Trace.endSection();
                SystemUIApplicationImpl.startStartable(coreStartable);
                coreStartableArr[length] = coreStartable;
            } catch (ClassNotFoundException | IllegalAccessException | InstantiationException | NoSuchMethodException | InvocationTargetException e) {
                throw new RuntimeException(e);
            }
        } catch (Throwable th) {
            Trace.endSection();
            throw th;
        }
    }
}

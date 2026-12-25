package com.oplus.anim;

import com.oplus.anim.utils.Logger;
import java.util.ArrayList;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final /* synthetic */ class EffectiveAnimationTask$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ EffectiveAnimationTask f$0;

    @Override // java.lang.Runnable
    public final void run() {
        EffectiveAnimationTask effectiveAnimationTask = this.f$0;
        EffectiveAnimationResult effectiveAnimationResult = effectiveAnimationTask.result;
        if (effectiveAnimationResult == null) {
            return;
        }
        int i = 0;
        if (effectiveAnimationResult.getValue() != null) {
            Object value = effectiveAnimationResult.getValue();
            synchronized (effectiveAnimationTask) {
                ArrayList arrayList = new ArrayList(effectiveAnimationTask.successListeners);
                int size = arrayList.size();
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((EffectiveAnimationListener) obj).onResult(value);
                }
            }
            return;
        }
        Throwable exception = effectiveAnimationResult.getException();
        synchronized (effectiveAnimationTask) {
            ArrayList arrayList2 = new ArrayList(effectiveAnimationTask.failureListeners);
            if (arrayList2.isEmpty()) {
                Logger.warning("EffectiveAnimation encountered an error but no failure listener was added:", exception);
                return;
            }
            int size2 = arrayList2.size();
            while (i < size2) {
                Object obj2 = arrayList2.get(i);
                i++;
                ((EffectiveAnimationListener) obj2).onResult(exception);
            }
        }
    }
}

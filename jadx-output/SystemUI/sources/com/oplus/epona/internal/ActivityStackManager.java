package com.oplus.epona.internal;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import java.lang.ref.WeakReference;
import java.util.Stack;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class ActivityStackManager {
    public AnonymousClass1 mActivityLifecycleCallback;
    public Stack mActivityStack;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.epona.internal.ActivityStackManager$1, reason: invalid class name */
    public final class AnonymousClass1 implements Application.ActivityLifecycleCallbacks {
        public /* synthetic */ ActivityStackManager this$0;

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityCreated(Activity activity, Bundle bundle) {
            ActivityStackManager activityStackManager = this.this$0;
            synchronized (activityStackManager) {
                if (activity == null) {
                    return;
                }
                activityStackManager.mActivityStack.push(new WeakReference(activity));
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityDestroyed(Activity activity) {
            Activity activity2;
            ActivityStackManager activityStackManager = this.this$0;
            synchronized (activityStackManager) {
                if (activity == null) {
                    return;
                }
                for (int size = activityStackManager.mActivityStack.size() - 1; size >= 0; size--) {
                    try {
                        WeakReference weakReference = (WeakReference) activityStackManager.mActivityStack.get(size);
                        if (weakReference != null && (activity2 = (Activity) weakReference.get()) != null && activity2.getClass().getSimpleName().equals(activity.getClass().getSimpleName())) {
                            activityStackManager.mActivityStack.remove(size);
                            break;
                        }
                    } catch (Exception unused) {
                    }
                }
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityPaused(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityResumed(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityStarted(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityStopped(Activity activity) {
        }
    }

    public Activity getCurrentActivity() {
        try {
            if (this.mActivityStack.size() <= 0) {
                return null;
            }
            return (Activity) ((WeakReference) this.mActivityStack.get(r1.size() - 1)).get();
        } catch (Exception unused) {
            return null;
        }
    }
}

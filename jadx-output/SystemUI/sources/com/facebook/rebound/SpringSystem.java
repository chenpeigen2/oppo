package com.facebook.rebound;

import android.view.Choreographer;
import com.facebook.rebound.AndroidSpringLooperFactory$ChoreographerAndroidSpringLooper;
import java.lang.invoke.VarHandle;
import java.util.HashMap;
import java.util.concurrent.CopyOnWriteArraySet;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class SpringSystem extends BaseSpringSystem {
    public static SpringSystem create() {
        Choreographer choreographer = Choreographer.getInstance();
        AndroidSpringLooperFactory$ChoreographerAndroidSpringLooper androidSpringLooperFactory$ChoreographerAndroidSpringLooper = new AndroidSpringLooperFactory$ChoreographerAndroidSpringLooper();
        androidSpringLooperFactory$ChoreographerAndroidSpringLooper.mChoreographer = choreographer;
        AndroidSpringLooperFactory$ChoreographerAndroidSpringLooper.AnonymousClass1 anonymousClass1 = new AndroidSpringLooperFactory$ChoreographerAndroidSpringLooper.AnonymousClass1();
        anonymousClass1.this$0 = androidSpringLooperFactory$ChoreographerAndroidSpringLooper;
        VarHandle.storeStoreFence();
        androidSpringLooperFactory$ChoreographerAndroidSpringLooper.mFrameCallback = anonymousClass1;
        VarHandle.storeStoreFence();
        SpringSystem springSystem = new SpringSystem();
        springSystem.mSpringRegistry = new HashMap();
        springSystem.mActiveSprings = new CopyOnWriteArraySet();
        springSystem.mListeners = new CopyOnWriteArraySet();
        springSystem.mIdle = true;
        springSystem.mSpringLooper = androidSpringLooperFactory$ChoreographerAndroidSpringLooper;
        androidSpringLooperFactory$ChoreographerAndroidSpringLooper.setSpringSystem(springSystem);
        return springSystem;
    }
}

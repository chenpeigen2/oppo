package com.android.systemui.touch;

import android.graphics.Region;
import android.util.Log;
import android.view.View;
import java.lang.invoke.VarHandle;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.stream.Stream;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class TouchInsetManager {
    public Executor mExecutor;
    public HashMap mLastAffectedSurfaces;
    public HashMap mSessionRegions;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class TouchInsetSession {
        public AnonymousClass1 mAttachListener;
        public Executor mExecutor;
        public TouchInsetManager mManager;
        public TouchInsetManager$TouchInsetSession$$ExternalSyntheticLambda0 mOnLayoutChangeListener;
        public HashSet mTrackedViews;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.touch.TouchInsetManager$TouchInsetSession$1, reason: invalid class name */
        public final class AnonymousClass1 implements View.OnAttachStateChangeListener {
            public /* synthetic */ TouchInsetSession this$0;

            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewAttachedToWindow(View view) {
                this.this$0.updateTouchRegions();
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewDetachedFromWindow(View view) {
                this.this$0.updateTouchRegions();
            }
        }

        public final void updateTouchRegions() {
            Executor executor = this.mExecutor;
            TouchInsetManager$TouchInsetSession$$ExternalSyntheticLambda1 touchInsetManager$TouchInsetSession$$ExternalSyntheticLambda1 = new TouchInsetManager$TouchInsetSession$$ExternalSyntheticLambda1(1);
            touchInsetManager$TouchInsetSession$$ExternalSyntheticLambda1.f$0 = this;
            VarHandle.storeStoreFence();
            executor.execute(touchInsetManager$TouchInsetSession$$ExternalSyntheticLambda1);
        }
    }

    public final TouchInsetSession createSession() {
        Executor executor = this.mExecutor;
        TouchInsetSession touchInsetSession = new TouchInsetSession();
        TouchInsetManager$TouchInsetSession$$ExternalSyntheticLambda0 touchInsetManager$TouchInsetSession$$ExternalSyntheticLambda0 = new TouchInsetManager$TouchInsetSession$$ExternalSyntheticLambda0();
        touchInsetManager$TouchInsetSession$$ExternalSyntheticLambda0.f$0 = touchInsetSession;
        VarHandle.storeStoreFence();
        touchInsetSession.mOnLayoutChangeListener = touchInsetManager$TouchInsetSession$$ExternalSyntheticLambda0;
        TouchInsetSession.AnonymousClass1 anonymousClass1 = new TouchInsetSession.AnonymousClass1();
        anonymousClass1.this$0 = touchInsetSession;
        VarHandle.storeStoreFence();
        touchInsetSession.mAttachListener = anonymousClass1;
        touchInsetSession.mManager = this;
        touchInsetSession.mTrackedViews = new HashSet();
        touchInsetSession.mExecutor = executor;
        VarHandle.storeStoreFence();
        return touchInsetSession;
    }

    public final void recycleRegions(TouchInsetSession touchInsetSession) {
        if (this.mSessionRegions.containsKey(touchInsetSession)) {
            Iterator it = ((HashMap) this.mSessionRegions.get(touchInsetSession)).values().iterator();
            while (it.hasNext()) {
                ((Region) it.next()).recycle();
            }
        } else {
            Log.w("TouchInsetManager", "Removing a session with no regions:" + touchInsetSession);
        }
    }

    public final void updateTouchInsets() {
        HashMap map = new HashMap();
        Stream stream = this.mSessionRegions.values().stream();
        TouchInsetManager$$ExternalSyntheticLambda1 touchInsetManager$$ExternalSyntheticLambda1 = new TouchInsetManager$$ExternalSyntheticLambda1(0);
        touchInsetManager$$ExternalSyntheticLambda1.f$0 = map;
        VarHandle.storeStoreFence();
        stream.forEach(touchInsetManager$$ExternalSyntheticLambda1);
        map.entrySet().stream().forEach(new TouchInsetManager$$ExternalSyntheticLambda2());
        Set setEntrySet = this.mLastAffectedSurfaces.entrySet();
        TouchInsetManager$$ExternalSyntheticLambda1 touchInsetManager$$ExternalSyntheticLambda12 = new TouchInsetManager$$ExternalSyntheticLambda1(1);
        touchInsetManager$$ExternalSyntheticLambda12.f$0 = map;
        VarHandle.storeStoreFence();
        setEntrySet.forEach(touchInsetManager$$ExternalSyntheticLambda12);
        this.mLastAffectedSurfaces.clear();
        this.mLastAffectedSurfaces.putAll(map);
    }
}

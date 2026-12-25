package com.android.systemui.touch;

import com.android.systemui.touch.TouchInsetManager;
import java.lang.invoke.VarHandle;
import java.util.HashMap;
import java.util.concurrent.Executor;
import java.util.stream.Stream;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class TouchInsetManager$TouchInsetSession$$ExternalSyntheticLambda1 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ TouchInsetManager.TouchInsetSession f$0;

    public /* synthetic */ TouchInsetManager$TouchInsetSession$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.$r8$classId;
        TouchInsetManager.TouchInsetSession touchInsetSession = this.f$0;
        switch (i) {
            case 0:
                TouchInsetManager touchInsetManager = touchInsetSession.mManager;
                Executor executor = touchInsetManager.mExecutor;
                TouchInsetManager$$ExternalSyntheticLambda0 touchInsetManager$$ExternalSyntheticLambda0 = new TouchInsetManager$$ExternalSyntheticLambda0(0);
                touchInsetManager$$ExternalSyntheticLambda0.f$0 = touchInsetManager;
                touchInsetManager$$ExternalSyntheticLambda0.f$1 = touchInsetSession;
                VarHandle.storeStoreFence();
                executor.execute(touchInsetManager$$ExternalSyntheticLambda0);
                touchInsetSession.mTrackedViews.clear();
                break;
            default:
                HashMap map = new HashMap();
                if (!touchInsetSession.mTrackedViews.isEmpty()) {
                    Stream stream = touchInsetSession.mTrackedViews.stream();
                    TouchInsetManager$$ExternalSyntheticLambda1 touchInsetManager$$ExternalSyntheticLambda1 = new TouchInsetManager$$ExternalSyntheticLambda1(3);
                    touchInsetManager$$ExternalSyntheticLambda1.f$0 = map;
                    VarHandle.storeStoreFence();
                    stream.forEach(touchInsetManager$$ExternalSyntheticLambda1);
                    TouchInsetManager touchInsetManager2 = touchInsetSession.mManager;
                    Executor executor2 = touchInsetManager2.mExecutor;
                    TouchInsetManager$$ExternalSyntheticLambda4 touchInsetManager$$ExternalSyntheticLambda4 = new TouchInsetManager$$ExternalSyntheticLambda4();
                    touchInsetManager$$ExternalSyntheticLambda4.f$0 = touchInsetManager2;
                    touchInsetManager$$ExternalSyntheticLambda4.f$1 = touchInsetSession;
                    touchInsetManager$$ExternalSyntheticLambda4.f$2 = map;
                    VarHandle.storeStoreFence();
                    executor2.execute(touchInsetManager$$ExternalSyntheticLambda4);
                    break;
                }
                break;
        }
    }
}

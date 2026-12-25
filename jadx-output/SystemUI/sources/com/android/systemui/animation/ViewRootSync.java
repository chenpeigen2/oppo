package com.android.systemui.animation;

import android.view.View;
import android.window.SurfaceSyncGroup;
import java.lang.invoke.VarHandle;
import java.util.concurrent.Executor;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class ViewRootSync {
    public static final ViewRootSync INSTANCE = new ViewRootSync();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.animation.ViewRootSync$synchronizeNextDraw$1, reason: invalid class name */
    public final class AnonymousClass1 implements Runnable {
        public /* synthetic */ Function0 $then;

        @Override // java.lang.Runnable
        public final void run() {
            this.$then.invoke();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.animation.ViewRootSync$synchronizeNextDraw$2, reason: invalid class name */
    /* loaded from: classes6.dex */
    final /* synthetic */ class AnonymousClass2 extends FunctionReferenceImpl implements Function0 {
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            ((Runnable) this.receiver).run();
            return Unit.INSTANCE;
        }
    }

    public final SurfaceSyncGroup synchronizeNextDraw(View view, View view2, Function0 function0) {
        if (!view.isAttachedToWindow() || view.getViewRootImpl() == null || !view2.isAttachedToWindow() || view2.getViewRootImpl() == null || Intrinsics.areEqual(view.getViewRootImpl(), view2.getViewRootImpl())) {
            function0.invoke();
            return null;
        }
        SurfaceSyncGroup surfaceSyncGroup = new SurfaceSyncGroup("SysUIAnimation");
        Executor mainExecutor = view.getContext().getMainExecutor();
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.$then = function0;
        VarHandle.storeStoreFence();
        surfaceSyncGroup.addSyncCompleteCallback(mainExecutor, anonymousClass1);
        surfaceSyncGroup.add(view.getRootSurfaceControl(), (Runnable) null);
        surfaceSyncGroup.add(view2.getRootSurfaceControl(), (Runnable) null);
        surfaceSyncGroup.markSyncReady();
        return surfaceSyncGroup;
    }

    public static final void synchronizeNextDraw(View view, View view2, Runnable runnable) {
        INSTANCE.synchronizeNextDraw(view, view2, new AnonymousClass2(0, runnable, Runnable.class, "run", "run()V", 0));
    }
}

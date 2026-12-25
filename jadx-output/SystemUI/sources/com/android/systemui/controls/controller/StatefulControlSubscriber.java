package com.android.systemui.controls.controller;

import android.os.IBinder;
import android.service.controls.Control;
import android.service.controls.IControlsSubscriber;
import android.service.controls.IControlsSubscription;
import android.util.Log;
import com.android.systemui.util.concurrency.DelayableExecutor;
import com.android.systemui.util.concurrency.ExecutorImpl;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class StatefulControlSubscriber extends IControlsSubscriber.Stub {
    public static final int $stable = 8;
    public static final Companion Companion = new Companion();
    private static final String TAG = "StatefulControlSubscriber";
    private final DelayableExecutor bgExecutor;
    private final ControlsController controller;
    private final ControlsProviderLifecycleManager provider;
    private final long requestLimit;
    private IControlsSubscription subscription;
    private boolean subscriptionOpen;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.controls.controller.StatefulControlSubscriber$run$1, reason: invalid class name */
    public final class AnonymousClass1 implements Runnable {
        public /* synthetic */ Object $f;
        public final /* synthetic */ int $r8$classId;

        public /* synthetic */ AnonymousClass1(int i) {
            this.$r8$classId = i;
        }

        @Override // java.lang.Runnable
        public final void run() {
            switch (this.$r8$classId) {
                case 0:
                    ((Function0) this.$f).invoke();
                    break;
                default:
                    if (((StatefulControlSubscriber) this.$f).subscriptionOpen) {
                        ((StatefulControlSubscriber) this.$f).subscriptionOpen = false;
                        IControlsSubscription iControlsSubscription = ((StatefulControlSubscriber) this.$f).subscription;
                        if (iControlsSubscription != null) {
                            ((StatefulControlSubscriber) this.$f).provider.cancelSubscription(iControlsSubscription);
                        }
                        ((StatefulControlSubscriber) this.$f).subscription = null;
                        break;
                    }
                    break;
            }
        }
    }

    public StatefulControlSubscriber(ControlsController controlsController, ControlsProviderLifecycleManager controlsProviderLifecycleManager, DelayableExecutor delayableExecutor, long j) {
        this.controller = controlsController;
        this.provider = controlsProviderLifecycleManager;
        this.bgExecutor = delayableExecutor;
        this.requestLimit = j;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onComplete$lambda$3(StatefulControlSubscriber statefulControlSubscriber) {
        if (statefulControlSubscriber.subscriptionOpen) {
            statefulControlSubscriber.subscriptionOpen = false;
            Log.i(TAG, "onComplete receive from '" + statefulControlSubscriber.provider.getComponentName() + "'");
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onError$lambda$2(StatefulControlSubscriber statefulControlSubscriber, String str) {
        if (statefulControlSubscriber.subscriptionOpen) {
            statefulControlSubscriber.subscriptionOpen = false;
            Log.e(TAG, "onError receive from '" + statefulControlSubscriber.provider.getComponentName() + "': " + str);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onNext$lambda$1(StatefulControlSubscriber statefulControlSubscriber, IBinder iBinder, Control control) {
        if (statefulControlSubscriber.subscriptionOpen) {
            statefulControlSubscriber.controller.refreshStatus(statefulControlSubscriber.provider.getComponentName(), control);
        } else {
            Log.w(TAG, "Refresh outside of window for token:" + iBinder);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onSubscribe$lambda$0(StatefulControlSubscriber statefulControlSubscriber, IControlsSubscription iControlsSubscription) {
        statefulControlSubscriber.subscriptionOpen = true;
        statefulControlSubscriber.subscription = iControlsSubscription;
        statefulControlSubscriber.provider.startSubscription(iControlsSubscription, statefulControlSubscriber.requestLimit);
        return Unit.INSTANCE;
    }

    private final void run(IBinder iBinder, Function0 function0) {
        if (Intrinsics.areEqual(this.provider.getToken(), iBinder)) {
            DelayableExecutor delayableExecutor = this.bgExecutor;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(0);
            anonymousClass1.$f = function0;
            VarHandle.storeStoreFence();
            ((ExecutorImpl) delayableExecutor).execute(anonymousClass1);
        }
    }

    public final void cancel() {
        if (this.subscriptionOpen) {
            DelayableExecutor delayableExecutor = this.bgExecutor;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(1);
            anonymousClass1.$f = this;
            VarHandle.storeStoreFence();
            ((ExecutorImpl) delayableExecutor).execute(anonymousClass1);
        }
    }

    public void onComplete(IBinder iBinder) {
        StatefulControlSubscriber$$ExternalSyntheticLambda1 statefulControlSubscriber$$ExternalSyntheticLambda1 = new StatefulControlSubscriber$$ExternalSyntheticLambda1();
        statefulControlSubscriber$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        run(iBinder, statefulControlSubscriber$$ExternalSyntheticLambda1);
    }

    public void onError(IBinder iBinder, String str) {
        StatefulControlSubscriber$$ExternalSyntheticLambda2 statefulControlSubscriber$$ExternalSyntheticLambda2 = new StatefulControlSubscriber$$ExternalSyntheticLambda2(0);
        statefulControlSubscriber$$ExternalSyntheticLambda2.f$0 = this;
        statefulControlSubscriber$$ExternalSyntheticLambda2.f$1 = str;
        VarHandle.storeStoreFence();
        run(iBinder, statefulControlSubscriber$$ExternalSyntheticLambda2);
    }

    public void onNext(IBinder iBinder, Control control) {
        StatefulControlSubscriber$$ExternalSyntheticLambda0 statefulControlSubscriber$$ExternalSyntheticLambda0 = new StatefulControlSubscriber$$ExternalSyntheticLambda0();
        statefulControlSubscriber$$ExternalSyntheticLambda0.f$0 = this;
        statefulControlSubscriber$$ExternalSyntheticLambda0.f$1 = iBinder;
        statefulControlSubscriber$$ExternalSyntheticLambda0.f$2 = control;
        VarHandle.storeStoreFence();
        run(iBinder, statefulControlSubscriber$$ExternalSyntheticLambda0);
    }

    public void onSubscribe(IBinder iBinder, IControlsSubscription iControlsSubscription) {
        StatefulControlSubscriber$$ExternalSyntheticLambda2 statefulControlSubscriber$$ExternalSyntheticLambda2 = new StatefulControlSubscriber$$ExternalSyntheticLambda2(1);
        statefulControlSubscriber$$ExternalSyntheticLambda2.f$0 = this;
        statefulControlSubscriber$$ExternalSyntheticLambda2.f$1 = iControlsSubscription;
        VarHandle.storeStoreFence();
        run(iBinder, statefulControlSubscriber$$ExternalSyntheticLambda2);
    }
}

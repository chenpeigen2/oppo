package com.oplus.systemui.statusbar.clock.ui;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.view.MotionEvent;
import android.view.View;
import com.android.internal.policy.SystemBarUtils;
import com.android.systemui.statusbar.policy.Clock;
import com.oplus.systemui.statusbar.clock.ClockSecondsController;
import com.oplus.systemui.statusbar.util.StatusbarDetector;
import com.oplus.systemui.statusbar.widget.StatClock;
import java.lang.invoke.VarHandle;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class ClockSecondsViewBinder {
    public static final Companion Companion = new Companion();
    private static final String TAG = "ClockSecondsViewBinder";
    private final Context context;
    private final ClockSecondsController controller;
    private final CoroutineScope scope;
    private StatClock statusBarClock;
    private final Lazy statusBarDetector$delegate;
    public boolean statusBarDownOnClock;
    private final StatusbarDetector.OnGestureListener statusBarGestureListener;
    private final Map<Clock, Job> bindingJobs = new LinkedHashMap();
    private final Handler mainHandler = new Handler(Looper.getMainLooper());

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.statusbar.clock.ui.ClockSecondsViewBinder$bindQsClock$1, reason: invalid class name */
    /* loaded from: classes4.dex */
    public final class AnonymousClass1 implements View.OnAttachStateChangeListener {
        public /* synthetic */ Clock $clock;
        public /* synthetic */ ClockSecondsViewBinder this$0;

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewAttachedToWindow(View view) {
            this.this$0.applyCurrentShowSeconds(this.$clock);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewDetachedFromWindow(View view) {
            Job job = (Job) this.this$0.bindingJobs.remove(this.$clock);
            if (job != null) {
                Job.Key key = Job.Key;
                job.cancel(null);
            }
            this.$clock.removeOnAttachStateChangeListener(this);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.statusbar.clock.ui.ClockSecondsViewBinder$bindQsClock$2, reason: invalid class name */
    /* loaded from: classes4.dex */
    public final class AnonymousClass2 implements Runnable {
        public /* synthetic */ Clock $clock;
        public /* synthetic */ ClockSecondsViewBinder this$0;

        @Override // java.lang.Runnable
        public final void run() {
            this.this$0.applyCurrentShowSeconds(this.$clock);
        }
    }

    public static StatusbarDetector $r8$lambda$LHelP7U804UqtRUNP3wCppoPet8(ClockSecondsViewBinder clockSecondsViewBinder) {
        return new StatusbarDetector(clockSecondsViewBinder.context, clockSecondsViewBinder.statusBarGestureListener, clockSecondsViewBinder.mainHandler);
    }

    public ClockSecondsViewBinder(ClockSecondsController clockSecondsController, Context context, CoroutineScope coroutineScope) {
        this.controller = clockSecondsController;
        this.context = context;
        this.scope = coroutineScope;
        ClockSecondsViewBinder$statusBarGestureListener$1 clockSecondsViewBinder$statusBarGestureListener$1 = new ClockSecondsViewBinder$statusBarGestureListener$1();
        clockSecondsViewBinder$statusBarGestureListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.statusBarGestureListener = clockSecondsViewBinder$statusBarGestureListener$1;
        ClockSecondsViewBinder$$ExternalSyntheticLambda0 clockSecondsViewBinder$$ExternalSyntheticLambda0 = new ClockSecondsViewBinder$$ExternalSyntheticLambda0();
        clockSecondsViewBinder$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.statusBarDetector$delegate = LazyKt__LazyJVMKt.lazy(clockSecondsViewBinder$$ExternalSyntheticLambda0);
    }

    private final StatusbarDetector getStatusBarDetector() {
        return (StatusbarDetector) this.statusBarDetector$delegate.getValue();
    }

    public final void applyCurrentShowSeconds(Clock clock) {
        clock.applyShowSecondsFromController(((Boolean) this.controller.getShowSeconds().getValue()).booleanValue());
    }

    public final void bindQsClock(Clock clock) {
        Job job = this.bindingJobs.get(clock);
        if (job != null && job.isActive()) {
            applyCurrentShowSeconds(clock);
            return;
        }
        Job jobRemove = this.bindingJobs.remove(clock);
        if (jobRemove != null) {
            Job.Key key = Job.Key;
            jobRemove.cancel(null);
        }
        this.bindingJobs.put(clock, BuildersKt.launch$default(this.scope, null, null, new ClockSecondsViewBinder$bindQsClock$job$1(this, clock, null), 3));
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        anonymousClass1.$clock = clock;
        VarHandle.storeStoreFence();
        clock.addOnAttachStateChangeListener(anonymousClass1);
        applyCurrentShowSeconds(clock);
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.this$0 = this;
        anonymousClass2.$clock = clock;
        VarHandle.storeStoreFence();
        clock.post(anonymousClass2);
    }

    public final void onStatusBarTouch(MotionEvent motionEvent, StatClock statClock, int i, int i2) {
        boolean z = false;
        if (statClock == null || !statClock.isShown()) {
            if (this.statusBarDownOnClock) {
                this.statusBarDownOnClock = false;
                MotionEvent motionEventObtain = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0);
                try {
                    StatusbarDetector statusBarDetector = getStatusBarDetector();
                    motionEventObtain.getClass();
                    statusBarDetector.onTouchEvent(motionEventObtain);
                } finally {
                    motionEventObtain.recycle();
                }
            }
            this.statusBarClock = null;
            return;
        }
        this.statusBarClock = statClock;
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked != 0) {
            if ((actionMasked == 1 || actionMasked == 2 || actionMasked == 3) && this.statusBarDownOnClock) {
                getStatusBarDetector().onTouchEvent(motionEvent);
                if (motionEvent.getActionMasked() == 1 || motionEvent.getActionMasked() == 3) {
                    this.statusBarDownOnClock = false;
                    return;
                }
                return;
            }
            return;
        }
        int[] iArr = new int[2];
        statClock.getLocationOnScreen(iArr);
        float rawX = motionEvent.getRawX();
        float rawY = motionEvent.getRawY();
        if (i2 <= 0) {
            i2 = SystemBarUtils.getStatusBarHeight(statClock.getContext());
            i = 0;
        }
        if (rawX >= iArr[0] && rawX < statClock.getWidth() + r1 && rawY >= i && rawY < i + i2) {
            z = true;
        }
        this.statusBarDownOnClock = z;
        if (z) {
            getStatusBarDetector().onTouchEvent(motionEvent);
        }
    }

    public final void toggleByLongPress(String str) {
        this.controller.toggleByLongPress(str);
    }
}

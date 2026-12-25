package com.android.systemui.ambient.touch;

import android.graphics.Rect;
import android.graphics.Region;
import android.view.GestureDetector;
import android.view.ISystemGestureExclusionListener;
import android.view.IWindowManager;
import android.view.InputEvent;
import android.view.MotionEvent;
import androidx.car.app.SurfaceContainer$$ExternalSyntheticOutline0;
import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import androidx.concurrent.futures.CallbackToFutureAdapter;
import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.android.systemui.ambient.touch.TouchHandler;
import com.android.systemui.ambient.touch.dagger.InputSessionComponent;
import com.android.systemui.common.ui.domain.interactor.ConfigurationInteractor;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.log.core.Logger;
import com.android.systemui.shared.system.InputChannelCompat$InputEventListener;
import com.android.systemui.shared.system.InputChannelCompat$InputEventReceiver;
import com.android.systemui.shared.system.InputMonitorCompat;
import com.android.systemui.util.kotlin.JavaAdapterKt;
import java.lang.invoke.VarHandle;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;
import java.util.function.Consumer;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import kotlin.Unit;
import kotlinx.coroutines.Job;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public class TouchMonitor {
    public static int sNextInstanceId;
    public final HashSet mActiveTouchSessions;
    public final Executor mBackgroundExecutor;
    public Job mBoundsFlow;
    public final ConfigurationInteractor mConfigurationInteractor;
    public InputSession mCurrentInputSession;
    public final int mDisplayId;
    public Rect mExclusionRect = new Rect();
    public ISystemGestureExclusionListener mGestureExclusionListener;
    public final Collection mHandlers;
    public boolean mInitialized;
    public final AnonymousClass3 mInputEventListener;
    public final InputSessionComponent.Factory mInputSessionFactory;
    public final Lifecycle mLifecycle;
    public final AnonymousClass1 mLifecycleObserver;
    public final Logger mLogger;
    public final String mLoggingName;
    public final Executor mMainExecutor;
    public Rect mMaxBounds;
    public final TouchMonitor$$ExternalSyntheticLambda0 mMaxBoundsConsumer;
    public final AnonymousClass4 mOnGestureListener;
    public boolean mStopMonitoringPending;
    public final IWindowManager mWindowManagerService;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.ambient.touch.TouchMonitor$1, reason: invalid class name */
    public final class AnonymousClass1 implements DefaultLifecycleObserver {
        public /* synthetic */ TouchMonitor this$0;

        @Override // androidx.lifecycle.DefaultLifecycleObserver
        public /* bridge */ /* synthetic */ void onCreate(LifecycleOwner lifecycleOwner) {
            super.onCreate(lifecycleOwner);
        }

        @Override // androidx.lifecycle.DefaultLifecycleObserver
        public final void onDestroy(LifecycleOwner lifecycleOwner) {
            this.this$0.destroy();
        }

        @Override // androidx.lifecycle.DefaultLifecycleObserver
        public final void onPause(LifecycleOwner lifecycleOwner) {
            this.this$0.stopMonitoring(false);
        }

        @Override // androidx.lifecycle.DefaultLifecycleObserver
        public final void onResume(LifecycleOwner lifecycleOwner) {
            this.this$0.startMonitoring();
        }

        @Override // androidx.lifecycle.DefaultLifecycleObserver
        public /* bridge */ /* synthetic */ void onStart(LifecycleOwner lifecycleOwner) {
            super.onStart(lifecycleOwner);
        }

        @Override // androidx.lifecycle.DefaultLifecycleObserver
        public /* bridge */ /* synthetic */ void onStop(LifecycleOwner lifecycleOwner) {
            super.onStop(lifecycleOwner);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.ambient.touch.TouchMonitor$2, reason: invalid class name */
    class AnonymousClass2 extends ISystemGestureExclusionListener.Stub {
        public AnonymousClass2() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ String lambda$onSystemGestureExclusionChanged$0(LogMessage logMessage) {
            return "Exclusion rect updated to " + logMessage.getStr1();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ Unit lambda$onSystemGestureExclusionChanged$1(Rect rect, LogMessage logMessage) {
            logMessage.setStr1(rect.toString());
            return Unit.INSTANCE;
        }

        public void onSystemGestureExclusionChanged(int i, Region region, Region region2) {
            Rect bounds = region.getBounds();
            if (TouchMonitor.this.mExclusionRect.equals(bounds)) {
                return;
            }
            TouchMonitor touchMonitor = TouchMonitor.this;
            touchMonitor.mExclusionRect = bounds;
            Logger logger = touchMonitor.mLogger;
            int i2 = 1;
            TouchMonitor$$ExternalSyntheticLambda2 touchMonitor$$ExternalSyntheticLambda2 = new TouchMonitor$$ExternalSyntheticLambda2(i2);
            TouchMonitor$$ExternalSyntheticLambda3 touchMonitor$$ExternalSyntheticLambda3 = new TouchMonitor$$ExternalSyntheticLambda3(i2);
            touchMonitor$$ExternalSyntheticLambda3.f$0 = bounds;
            VarHandle.storeStoreFence();
            logger.i(touchMonitor$$ExternalSyntheticLambda2, touchMonitor$$ExternalSyntheticLambda3);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.ambient.touch.TouchMonitor$3, reason: invalid class name */
    public final class AnonymousClass3 implements InputChannelCompat$InputEventListener {
        public /* synthetic */ TouchMonitor this$0;

        private Rect getCurrentExclusionRect() {
            return this.this$0.mExclusionRect;
        }

        @Override // com.android.systemui.shared.system.InputChannelCompat$InputEventListener
        public final void onInputEvent(InputEvent inputEvent) {
            TouchMonitor touchMonitor = this.this$0;
            if (touchMonitor.mActiveTouchSessions.isEmpty()) {
                HashMap map = new HashMap();
                for (TouchHandler touchHandler : touchMonitor.mHandlers) {
                    if (touchHandler.isEnabled().booleanValue()) {
                        Rect rect = touchMonitor.mMaxBounds;
                        Region regionObtain = Region.obtain();
                        touchHandler.getTouchInitiationRegion(rect, regionObtain, getCurrentExclusionRect());
                        if (!regionObtain.isEmpty()) {
                            if (inputEvent instanceof MotionEvent) {
                                MotionEvent motionEvent = (MotionEvent) inputEvent;
                                if (!regionObtain.contains(Math.round(motionEvent.getX()), Math.round(motionEvent.getY()))) {
                                }
                            }
                        }
                        TouchSessionImpl touchSessionImpl = new TouchSessionImpl();
                        touchSessionImpl.mEventListeners = new HashSet();
                        touchSessionImpl.mGestureListeners = new HashSet();
                        touchSessionImpl.mCallbacks = new HashSet();
                        touchSessionImpl.mTouchMonitor = touchMonitor;
                        touchSessionImpl.mBounds = rect;
                        VarHandle.storeStoreFence();
                        touchMonitor.mActiveTouchSessions.add(touchSessionImpl);
                        map.put(touchHandler, touchSessionImpl);
                    }
                }
                TouchMonitor$3$$ExternalSyntheticLambda0 touchMonitor$3$$ExternalSyntheticLambda0 = new TouchMonitor$3$$ExternalSyntheticLambda0();
                touchMonitor$3$$ExternalSyntheticLambda0.f$0 = this;
                touchMonitor$3$$ExternalSyntheticLambda0.f$1 = inputEvent;
                VarHandle.storeStoreFence();
                map.forEach(touchMonitor$3$$ExternalSyntheticLambda0);
            }
            Stream streamFlatMap = touchMonitor.mActiveTouchSessions.stream().map(new TouchMonitor$$ExternalSyntheticLambda7(2)).flatMap(new TouchMonitor$$ExternalSyntheticLambda7(3));
            TouchMonitor$$ExternalSyntheticLambda0 touchMonitor$$ExternalSyntheticLambda0 = new TouchMonitor$$ExternalSyntheticLambda0(1);
            touchMonitor$$ExternalSyntheticLambda0.f$0 = inputEvent;
            VarHandle.storeStoreFence();
            streamFlatMap.forEach(touchMonitor$$ExternalSyntheticLambda0);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.ambient.touch.TouchMonitor$4, reason: invalid class name */
    public final class AnonymousClass4 implements GestureDetector.OnGestureListener {
        public /* synthetic */ TouchMonitor this$0;

        public final boolean evaluate(Evaluator evaluator) {
            HashSet hashSet = new HashSet();
            Stream stream = this.this$0.mActiveTouchSessions.stream();
            TouchMonitor$4$$ExternalSyntheticLambda6 touchMonitor$4$$ExternalSyntheticLambda6 = new TouchMonitor$4$$ExternalSyntheticLambda6();
            touchMonitor$4$$ExternalSyntheticLambda6.f$0 = evaluator;
            touchMonitor$4$$ExternalSyntheticLambda6.f$1 = hashSet;
            VarHandle.storeStoreFence();
            boolean zAnyMatch = stream.map(touchMonitor$4$$ExternalSyntheticLambda6).anyMatch(new TouchMonitor$4$$ExternalSyntheticLambda7(0));
            if (zAnyMatch) {
                TouchMonitor.m5459$$Nest$misolate(this.this$0, hashSet);
            }
            return zAnyMatch;
        }

        public final void observe(Consumer consumer) {
            Stream streamFlatMap = this.this$0.mActiveTouchSessions.stream().map(new TouchMonitor$$ExternalSyntheticLambda7(4)).flatMap(new TouchMonitor$$ExternalSyntheticLambda7(3));
            TouchMonitor$$ExternalSyntheticLambda0 touchMonitor$$ExternalSyntheticLambda0 = new TouchMonitor$$ExternalSyntheticLambda0(2);
            touchMonitor$$ExternalSyntheticLambda0.f$0 = consumer;
            VarHandle.storeStoreFence();
            streamFlatMap.forEach(touchMonitor$$ExternalSyntheticLambda0);
        }

        @Override // android.view.GestureDetector.OnGestureListener
        public final boolean onDown(MotionEvent motionEvent) {
            TouchMonitor$4$$ExternalSyntheticLambda2 touchMonitor$4$$ExternalSyntheticLambda2 = new TouchMonitor$4$$ExternalSyntheticLambda2(1);
            touchMonitor$4$$ExternalSyntheticLambda2.f$0 = motionEvent;
            VarHandle.storeStoreFence();
            return evaluate(touchMonitor$4$$ExternalSyntheticLambda2);
        }

        @Override // android.view.GestureDetector.OnGestureListener
        public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
            TouchMonitor$4$$ExternalSyntheticLambda4 touchMonitor$4$$ExternalSyntheticLambda4 = new TouchMonitor$4$$ExternalSyntheticLambda4(1);
            touchMonitor$4$$ExternalSyntheticLambda4.f$0 = motionEvent;
            touchMonitor$4$$ExternalSyntheticLambda4.f$1 = motionEvent2;
            touchMonitor$4$$ExternalSyntheticLambda4.f$2 = f;
            touchMonitor$4$$ExternalSyntheticLambda4.f$3 = f2;
            VarHandle.storeStoreFence();
            return evaluate(touchMonitor$4$$ExternalSyntheticLambda4);
        }

        @Override // android.view.GestureDetector.OnGestureListener
        public final void onLongPress(MotionEvent motionEvent) {
            TouchMonitor$4$$ExternalSyntheticLambda0 touchMonitor$4$$ExternalSyntheticLambda0 = new TouchMonitor$4$$ExternalSyntheticLambda0(0);
            touchMonitor$4$$ExternalSyntheticLambda0.f$0 = motionEvent;
            VarHandle.storeStoreFence();
            observe(touchMonitor$4$$ExternalSyntheticLambda0);
        }

        @Override // android.view.GestureDetector.OnGestureListener
        public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
            TouchMonitor$4$$ExternalSyntheticLambda4 touchMonitor$4$$ExternalSyntheticLambda4 = new TouchMonitor$4$$ExternalSyntheticLambda4(0);
            touchMonitor$4$$ExternalSyntheticLambda4.f$0 = motionEvent;
            touchMonitor$4$$ExternalSyntheticLambda4.f$1 = motionEvent2;
            touchMonitor$4$$ExternalSyntheticLambda4.f$2 = f;
            touchMonitor$4$$ExternalSyntheticLambda4.f$3 = f2;
            VarHandle.storeStoreFence();
            return evaluate(touchMonitor$4$$ExternalSyntheticLambda4);
        }

        @Override // android.view.GestureDetector.OnGestureListener
        public final void onShowPress(MotionEvent motionEvent) {
            TouchMonitor$4$$ExternalSyntheticLambda0 touchMonitor$4$$ExternalSyntheticLambda0 = new TouchMonitor$4$$ExternalSyntheticLambda0(1);
            touchMonitor$4$$ExternalSyntheticLambda0.f$0 = motionEvent;
            VarHandle.storeStoreFence();
            observe(touchMonitor$4$$ExternalSyntheticLambda0);
        }

        @Override // android.view.GestureDetector.OnGestureListener
        public final boolean onSingleTapUp(MotionEvent motionEvent) {
            TouchMonitor$4$$ExternalSyntheticLambda2 touchMonitor$4$$ExternalSyntheticLambda2 = new TouchMonitor$4$$ExternalSyntheticLambda2(0);
            touchMonitor$4$$ExternalSyntheticLambda2.f$0 = motionEvent;
            VarHandle.storeStoreFence();
            return evaluate(touchMonitor$4$$ExternalSyntheticLambda2);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Evaluator {
        boolean evaluate(GestureDetector.OnGestureListener onGestureListener);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class TouchSessionImpl implements TouchHandler.TouchSession {
        public Rect mBounds;
        public HashSet mCallbacks;
        public HashSet mEventListeners;
        public HashSet mGestureListeners;
        public TouchMonitor mTouchMonitor;

        /* renamed from: -$$Nest$monRemoved, reason: not valid java name */
        public static void m5461$$Nest$monRemoved(TouchSessionImpl touchSessionImpl) {
            touchSessionImpl.mEventListeners.clear();
            touchSessionImpl.mGestureListeners.clear();
            Iterator it = touchSessionImpl.mCallbacks.iterator();
            while (it.hasNext()) {
                ((TouchHandler.TouchSession.Callback) it.next()).onRemoved();
                it.remove();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public TouchSessionImpl getPredecessor() {
            return null;
        }

        @Override // com.android.systemui.ambient.touch.TouchHandler.TouchSession
        public int getActiveSessionCount() {
            return this.mTouchMonitor.getSessionCount();
        }

        @Override // com.android.systemui.ambient.touch.TouchHandler.TouchSession
        public Rect getBounds() {
            return this.mBounds;
        }

        public Collection<InputChannelCompat$InputEventListener> getEventListeners() {
            return this.mEventListeners;
        }

        public Collection<GestureDetector.OnGestureListener> getGestureListeners() {
            return this.mGestureListeners;
        }

        public final CallbackToFutureAdapter.SafeFuture pop() {
            TouchMonitor touchMonitor = this.mTouchMonitor;
            touchMonitor.getClass();
            TouchMonitor$$ExternalSyntheticLambda9 touchMonitor$$ExternalSyntheticLambda9 = new TouchMonitor$$ExternalSyntheticLambda9();
            touchMonitor$$ExternalSyntheticLambda9.f$0 = touchMonitor;
            touchMonitor$$ExternalSyntheticLambda9.f$1 = this;
            VarHandle.storeStoreFence();
            return CallbackToFutureAdapter.getFuture(touchMonitor$$ExternalSyntheticLambda9);
        }

        public final boolean registerGestureListener(GestureDetector.OnGestureListener onGestureListener) {
            return this.mGestureListeners.add(onGestureListener);
        }
    }

    /* renamed from: -$$Nest$misolate, reason: not valid java name */
    public static void m5459$$Nest$misolate(TouchMonitor touchMonitor, Set set) {
        Stream stream = touchMonitor.mActiveTouchSessions.stream();
        TouchMonitor$$ExternalSyntheticLambda10 touchMonitor$$ExternalSyntheticLambda10 = new TouchMonitor$$ExternalSyntheticLambda10();
        touchMonitor$$ExternalSyntheticLambda10.f$0 = set;
        VarHandle.storeStoreFence();
        Collection<?> collection = (Collection) stream.filter(touchMonitor$$ExternalSyntheticLambda10).collect(Collectors.toCollection(new TouchMonitor$$ExternalSyntheticLambda11()));
        collection.forEach(new TouchMonitor$$ExternalSyntheticLambda6(1));
        touchMonitor.mActiveTouchSessions.removeAll(collection);
    }

    public TouchMonitor(Executor executor, Executor executor2, Lifecycle lifecycle, InputSessionComponent.Factory factory, ConfigurationInteractor configurationInteractor, Set<TouchHandler> set, IWindowManager iWindowManager, int i, String str, LogBuffer logBuffer) {
        TouchMonitor$$ExternalSyntheticLambda0 touchMonitor$$ExternalSyntheticLambda0 = new TouchMonitor$$ExternalSyntheticLambda0(0);
        touchMonitor$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.mMaxBoundsConsumer = touchMonitor$$ExternalSyntheticLambda0;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mLifecycleObserver = anonymousClass1;
        this.mActiveTouchSessions = new HashSet();
        AnonymousClass3 anonymousClass3 = new AnonymousClass3();
        anonymousClass3.this$0 = this;
        VarHandle.storeStoreFence();
        this.mInputEventListener = anonymousClass3;
        AnonymousClass4 anonymousClass4 = new AnonymousClass4();
        anonymousClass4.this$0 = this;
        VarHandle.storeStoreFence();
        this.mOnGestureListener = anonymousClass4;
        this.mDisplayId = i;
        this.mHandlers = set;
        this.mInputSessionFactory = factory;
        this.mMainExecutor = executor;
        this.mBackgroundExecutor = executor2;
        this.mLifecycle = lifecycle;
        this.mWindowManagerService = iWindowManager;
        this.mConfigurationInteractor = configurationInteractor;
        StringBuilder sbM16m = Bundler$$ExternalSyntheticOutline0.m16m(str, ":TouchMonitor[");
        int i2 = sNextInstanceId;
        sNextInstanceId = i2 + 1;
        String strM = SurfaceContainer$$ExternalSyntheticOutline0.m(i2, "]", sbM16m);
        this.mLoggingName = strM;
        this.mLogger = new Logger(logBuffer, strM);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getSessionCount() {
        return this.mActiveTouchSessions.size();
    }

    public final void destroy() {
        if (this.mInitialized) {
            stopMonitoring(true);
            this.mLifecycle.removeObserver(this.mLifecycleObserver);
            this.mBoundsFlow.cancel(new CancellationException());
            Iterator it = this.mHandlers.iterator();
            while (it.hasNext()) {
                ((TouchHandler) it.next()).onDestroy();
            }
            this.mInitialized = false;
        }
    }

    public final void init() {
        if (this.mInitialized) {
            Path$$ExternalSyntheticBUOutline0.m$1("TouchMonitor already initialized");
            return;
        }
        AnonymousClass1 anonymousClass1 = this.mLifecycleObserver;
        Lifecycle lifecycle = this.mLifecycle;
        lifecycle.addObserver(anonymousClass1);
        this.mBoundsFlow = JavaAdapterKt.collectFlow(lifecycle, this.mConfigurationInteractor.getMaxBounds(), this.mMaxBoundsConsumer);
        this.mInitialized = true;
    }

    public final void startMonitoring() {
        boolean z = this.mInitialized;
        Logger logger = this.mLogger;
        if (!z) {
            logger.w("attempting to startMonitoring when not initialized");
            return;
        }
        logger.i("startMonitoring(): monitoring started");
        stopMonitoring(true);
        Executor executor = this.mBackgroundExecutor;
        TouchMonitor$$ExternalSyntheticLambda5 touchMonitor$$ExternalSyntheticLambda5 = new TouchMonitor$$ExternalSyntheticLambda5(0);
        touchMonitor$$ExternalSyntheticLambda5.f$0 = this;
        VarHandle.storeStoreFence();
        executor.execute(touchMonitor$$ExternalSyntheticLambda5);
        this.mCurrentInputSession = this.mInputSessionFactory.create(this.mLoggingName, this.mInputEventListener, this.mOnGestureListener, true).getInputSession();
    }

    public final void stopMonitoring(boolean z) {
        this.mExclusionRect = new Rect();
        Executor executor = this.mBackgroundExecutor;
        TouchMonitor$$ExternalSyntheticLambda5 touchMonitor$$ExternalSyntheticLambda5 = new TouchMonitor$$ExternalSyntheticLambda5(1);
        touchMonitor$$ExternalSyntheticLambda5.f$0 = this;
        VarHandle.storeStoreFence();
        executor.execute(touchMonitor$$ExternalSyntheticLambda5);
        if (this.mCurrentInputSession == null) {
            return;
        }
        boolean zIsEmpty = this.mActiveTouchSessions.isEmpty();
        int i = 0;
        Logger logger = this.mLogger;
        if (!zIsEmpty && !z) {
            TouchMonitor$$ExternalSyntheticLambda2 touchMonitor$$ExternalSyntheticLambda2 = new TouchMonitor$$ExternalSyntheticLambda2(i);
            TouchMonitor$$ExternalSyntheticLambda3 touchMonitor$$ExternalSyntheticLambda3 = new TouchMonitor$$ExternalSyntheticLambda3(i);
            touchMonitor$$ExternalSyntheticLambda3.f$0 = this;
            VarHandle.storeStoreFence();
            logger.i(touchMonitor$$ExternalSyntheticLambda2, touchMonitor$$ExternalSyntheticLambda3);
            this.mStopMonitoringPending = true;
            return;
        }
        Executor executor2 = this.mMainExecutor;
        TouchMonitor$$ExternalSyntheticLambda5 touchMonitor$$ExternalSyntheticLambda52 = new TouchMonitor$$ExternalSyntheticLambda5(2);
        touchMonitor$$ExternalSyntheticLambda52.f$0 = this;
        VarHandle.storeStoreFence();
        executor2.execute(touchMonitor$$ExternalSyntheticLambda52);
        InputSession inputSession = this.mCurrentInputSession;
        InputChannelCompat$InputEventReceiver inputChannelCompat$InputEventReceiver = inputSession.mInputEventReceiver;
        if (inputChannelCompat$InputEventReceiver != null) {
            inputChannelCompat$InputEventReceiver.dispose();
        }
        InputMonitorCompat inputMonitorCompat = inputSession.mInputMonitor;
        if (inputMonitorCompat != null) {
            inputMonitorCompat.dispose();
        }
        this.mCurrentInputSession = null;
        this.mStopMonitoringPending = false;
        logger.i("stopMonitoring(): monitoring finished");
    }
}

package com.android.systemui.unfold.updates.hinge;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.os.Handler;
import android.os.Trace;
import androidx.core.util.Consumer;
import java.lang.invoke.VarHandle;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class HingeSensorAngleProvider implements HingeAngleProvider {
    private final Handler listenerHandler;
    private final List<Consumer> listeners;
    private final HingeAngleSensorListener sensorListener;
    private final SensorManager sensorManager;
    private final Executor singleThreadBgExecutor;
    public boolean started;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public interface Factory {
        HingeSensorAngleProvider create(Handler handler);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class HingeAngleSensorListener implements SensorEventListener {
        public /* synthetic */ HingeSensorAngleProvider this$0;

        @Override // android.hardware.SensorEventListener
        public void onAccuracyChanged(Sensor sensor, int i) {
        }

        @Override // android.hardware.SensorEventListener
        public void onSensorChanged(SensorEvent sensorEvent) {
            Iterator it = this.this$0.listeners.iterator();
            while (it.hasNext()) {
                ((Consumer) it.next()).accept(Float.valueOf(sensorEvent.values[0]));
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.unfold.updates.hinge.HingeSensorAngleProvider$stop$1, reason: invalid class name */
    public final class AnonymousClass1 implements Runnable {
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ HingeSensorAngleProvider this$0;

        public /* synthetic */ AnonymousClass1(int i) {
            this.$r8$classId = i;
        }

        @Override // java.lang.Runnable
        public final void run() {
            switch (this.$r8$classId) {
                case 0:
                    if (this.this$0.getStarted()) {
                        this.this$0.sensorManager.unregisterListener(this.this$0.sensorListener);
                        this.this$0.setStarted(false);
                        break;
                    }
                    break;
                default:
                    if (!this.this$0.getStarted()) {
                        Trace.beginSection("HingeSensorAngleProvider#start");
                        this.this$0.sensorManager.registerListener(this.this$0.sensorListener, this.this$0.sensorManager.getDefaultSensor(36), 0, this.this$0.listenerHandler);
                        Trace.endSection();
                        this.this$0.setStarted(true);
                        break;
                    }
                    break;
            }
        }
    }

    public HingeSensorAngleProvider(SensorManager sensorManager, Executor executor, Handler handler) {
        this.sensorManager = sensorManager;
        this.singleThreadBgExecutor = executor;
        this.listenerHandler = handler;
        HingeAngleSensorListener hingeAngleSensorListener = new HingeAngleSensorListener();
        hingeAngleSensorListener.this$0 = this;
        VarHandle.storeStoreFence();
        this.sensorListener = hingeAngleSensorListener;
        this.listeners = new CopyOnWriteArrayList();
    }

    public final boolean getStarted() {
        return this.started;
    }

    public void removeCallback(Consumer consumer) {
        this.listeners.remove(consumer);
    }

    public final void setStarted(boolean z) {
        this.started = z;
    }

    @Override // com.android.systemui.unfold.updates.hinge.HingeAngleProvider
    public final void start() {
        Executor executor = this.singleThreadBgExecutor;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(1);
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        executor.execute(anonymousClass1);
    }

    @Override // com.android.systemui.unfold.updates.hinge.HingeAngleProvider
    public final void stop() {
        Executor executor = this.singleThreadBgExecutor;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(0);
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        executor.execute(anonymousClass1);
    }

    @Override // com.android.systemui.unfold.util.CallbackController
    public void addCallback(Consumer consumer) {
        this.listeners.add(consumer);
    }
}

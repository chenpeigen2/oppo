package com.android.systemui.util.sensors;

import android.content.Context;
import android.hardware.HardwareBuffer;
import android.hardware.Sensor;
import android.hardware.SensorAdditionalInfo;
import android.hardware.SensorDirectChannel;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.hardware.TriggerEventListener;
import android.os.Handler;
import android.os.MemoryFile;
import com.android.internal.util.Preconditions;
import com.android.systemui.plugins.Plugin;
import com.android.systemui.plugins.PluginListener;
import com.android.systemui.plugins.PluginManager;
import com.android.systemui.plugins.SensorManagerPlugin;
import com.android.systemui.util.concurrency.ExecutorImpl;
import com.android.systemui.util.concurrency.ThreadFactory;
import com.android.systemui.util.concurrency.ThreadFactoryImpl;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.List;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public class AsyncSensorManager extends SensorManager implements PluginListener {
    public final ExecutorImpl mExecutor;
    public final SensorManager mInner;
    public final List mPlugins = new ArrayList();
    public final List mSensorCache;

    public AsyncSensorManager(SensorManager sensorManager, ThreadFactory threadFactory, PluginManager pluginManager) {
        this.mInner = sensorManager;
        this.mExecutor = ((ThreadFactoryImpl) threadFactory).buildExecutorOnNewThread("async_sensor");
        this.mSensorCache = sensorManager.getSensorList(-1);
        if (pluginManager != null) {
            pluginManager.addPluginListener(this, SensorManagerPlugin.class, true);
        }
    }

    public final boolean cancelTriggerSensorImpl(TriggerEventListener triggerEventListener, Sensor sensor, boolean z) {
        Preconditions.checkArgument(z);
        ExecutorImpl executorImpl = this.mExecutor;
        AsyncSensorManager$$ExternalSyntheticLambda5 asyncSensorManager$$ExternalSyntheticLambda5 = new AsyncSensorManager$$ExternalSyntheticLambda5(0);
        asyncSensorManager$$ExternalSyntheticLambda5.f$0 = this;
        asyncSensorManager$$ExternalSyntheticLambda5.f$1 = triggerEventListener;
        asyncSensorManager$$ExternalSyntheticLambda5.f$2 = sensor;
        VarHandle.storeStoreFence();
        executorImpl.execute(asyncSensorManager$$ExternalSyntheticLambda5);
        return true;
    }

    public final int configureDirectChannelImpl(SensorDirectChannel sensorDirectChannel, Sensor sensor, int i) {
        throw new UnsupportedOperationException("not implemented");
    }

    public final SensorDirectChannel createDirectChannelImpl(MemoryFile memoryFile, HardwareBuffer hardwareBuffer) {
        throw new UnsupportedOperationException("not implemented");
    }

    public final void destroyDirectChannelImpl(SensorDirectChannel sensorDirectChannel) {
        throw new UnsupportedOperationException("not implemented");
    }

    public final boolean flushImpl(SensorEventListener sensorEventListener) {
        return this.mInner.flush(sensorEventListener);
    }

    public List<Sensor> getFullDynamicSensorList() {
        return this.mInner.getSensorList(-1);
    }

    public List<Sensor> getFullSensorList() {
        return this.mSensorCache;
    }

    public final boolean initDataInjectionImpl(boolean z, int i) {
        throw new UnsupportedOperationException("not implemented");
    }

    public final boolean injectSensorDataImpl(Sensor sensor, float[] fArr, int i, long j) {
        throw new UnsupportedOperationException("not implemented");
    }

    @Override // com.android.systemui.plugins.PluginListener
    public final void onPluginConnected(Plugin plugin, Context context) {
        this.mPlugins.add((SensorManagerPlugin) plugin);
    }

    @Override // com.android.systemui.plugins.PluginListener
    public final void onPluginDisconnected(Plugin plugin) {
        this.mPlugins.remove((SensorManagerPlugin) plugin);
    }

    public final void registerDynamicSensorCallbackImpl(SensorManager.DynamicSensorCallback dynamicSensorCallback, Handler handler) {
        ExecutorImpl executorImpl = this.mExecutor;
        AsyncSensorManager$$ExternalSyntheticLambda3 asyncSensorManager$$ExternalSyntheticLambda3 = new AsyncSensorManager$$ExternalSyntheticLambda3(1);
        asyncSensorManager$$ExternalSyntheticLambda3.f$0 = this;
        asyncSensorManager$$ExternalSyntheticLambda3.f$1 = dynamicSensorCallback;
        asyncSensorManager$$ExternalSyntheticLambda3.f$2 = handler;
        VarHandle.storeStoreFence();
        executorImpl.execute(asyncSensorManager$$ExternalSyntheticLambda3);
    }

    public final boolean registerListenerImpl(SensorEventListener sensorEventListener, Sensor sensor, int i, Handler handler, int i2, int i3) {
        ExecutorImpl executorImpl = this.mExecutor;
        AsyncSensorManager$$ExternalSyntheticLambda1 asyncSensorManager$$ExternalSyntheticLambda1 = new AsyncSensorManager$$ExternalSyntheticLambda1();
        asyncSensorManager$$ExternalSyntheticLambda1.f$0 = this;
        asyncSensorManager$$ExternalSyntheticLambda1.f$1 = sensorEventListener;
        asyncSensorManager$$ExternalSyntheticLambda1.f$2 = sensor;
        asyncSensorManager$$ExternalSyntheticLambda1.f$3 = i;
        asyncSensorManager$$ExternalSyntheticLambda1.f$4 = i2;
        asyncSensorManager$$ExternalSyntheticLambda1.f$5 = handler;
        VarHandle.storeStoreFence();
        executorImpl.execute(asyncSensorManager$$ExternalSyntheticLambda1);
        return true;
    }

    public final boolean requestTriggerSensorImpl(TriggerEventListener triggerEventListener, Sensor sensor) {
        if (triggerEventListener == null) {
            Path$$ExternalSyntheticBUOutline0.m("listener cannot be null");
            return false;
        }
        if (sensor == null) {
            Path$$ExternalSyntheticBUOutline0.m("sensor cannot be null");
            return false;
        }
        ExecutorImpl executorImpl = this.mExecutor;
        AsyncSensorManager$$ExternalSyntheticLambda5 asyncSensorManager$$ExternalSyntheticLambda5 = new AsyncSensorManager$$ExternalSyntheticLambda5(1);
        asyncSensorManager$$ExternalSyntheticLambda5.f$0 = this;
        asyncSensorManager$$ExternalSyntheticLambda5.f$1 = triggerEventListener;
        asyncSensorManager$$ExternalSyntheticLambda5.f$2 = sensor;
        VarHandle.storeStoreFence();
        executorImpl.execute(asyncSensorManager$$ExternalSyntheticLambda5);
        return true;
    }

    public boolean setOperationParameterImpl(SensorAdditionalInfo sensorAdditionalInfo) {
        ExecutorImpl executorImpl = this.mExecutor;
        AsyncSensorManager$$ExternalSyntheticLambda0 asyncSensorManager$$ExternalSyntheticLambda0 = new AsyncSensorManager$$ExternalSyntheticLambda0(0);
        asyncSensorManager$$ExternalSyntheticLambda0.f$0 = this;
        asyncSensorManager$$ExternalSyntheticLambda0.f$1 = sensorAdditionalInfo;
        VarHandle.storeStoreFence();
        executorImpl.execute(asyncSensorManager$$ExternalSyntheticLambda0);
        return true;
    }

    public final void unregisterDynamicSensorCallbackImpl(SensorManager.DynamicSensorCallback dynamicSensorCallback) {
        ExecutorImpl executorImpl = this.mExecutor;
        AsyncSensorManager$$ExternalSyntheticLambda0 asyncSensorManager$$ExternalSyntheticLambda0 = new AsyncSensorManager$$ExternalSyntheticLambda0(1);
        asyncSensorManager$$ExternalSyntheticLambda0.f$0 = this;
        asyncSensorManager$$ExternalSyntheticLambda0.f$1 = dynamicSensorCallback;
        VarHandle.storeStoreFence();
        executorImpl.execute(asyncSensorManager$$ExternalSyntheticLambda0);
    }

    public final void unregisterListenerImpl(SensorEventListener sensorEventListener, Sensor sensor) {
        ExecutorImpl executorImpl = this.mExecutor;
        AsyncSensorManager$$ExternalSyntheticLambda3 asyncSensorManager$$ExternalSyntheticLambda3 = new AsyncSensorManager$$ExternalSyntheticLambda3(0);
        asyncSensorManager$$ExternalSyntheticLambda3.f$0 = this;
        asyncSensorManager$$ExternalSyntheticLambda3.f$1 = sensor;
        asyncSensorManager$$ExternalSyntheticLambda3.f$2 = sensorEventListener;
        VarHandle.storeStoreFence();
        executorImpl.execute(asyncSensorManager$$ExternalSyntheticLambda3);
    }
}

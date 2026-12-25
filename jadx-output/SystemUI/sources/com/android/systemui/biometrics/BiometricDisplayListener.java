package com.android.systemui.biometrics;

import android.content.Context;
import android.hardware.display.DisplayManager;
import android.hardware.fingerprint.FingerprintSensorPropertiesInternal;
import android.os.Handler;
import android.os.Trace;
import android.view.Display;
import android.view.DisplayInfo;
import com.android.app.tracing.TraceUtilsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class BiometricDisplayListener implements DisplayManager.DisplayListener {
    private DisplayInfo cachedDisplayInfo = new DisplayInfo();
    private final Context context;
    private final DisplayManager displayManager;
    private final Handler handler;
    private final Function0 onChanged;
    private final SensorType sensorType;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public abstract class SensorType {

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class Generic extends SensorType {
            public static final Generic INSTANCE = new Generic();

            public boolean equals(Object obj) {
                return this == obj || (obj instanceof Generic);
            }

            public final int hashCode() {
                return -12627015;
            }

            public String toString() {
                return "Generic";
            }
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* loaded from: classes6.dex */
        public final class SideFingerprint extends SensorType {
            private final FingerprintSensorPropertiesInternal properties;

            public SideFingerprint(FingerprintSensorPropertiesInternal fingerprintSensorPropertiesInternal) {
                this.properties = fingerprintSensorPropertiesInternal;
            }

            public final FingerprintSensorPropertiesInternal component1() {
                return this.properties;
            }

            public final SideFingerprint copy(FingerprintSensorPropertiesInternal fingerprintSensorPropertiesInternal) {
                return new SideFingerprint(fingerprintSensorPropertiesInternal);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof SideFingerprint) && Intrinsics.areEqual(this.properties, ((SideFingerprint) obj).properties);
            }

            public final FingerprintSensorPropertiesInternal getProperties() {
                return this.properties;
            }

            public final int hashCode() {
                return this.properties.hashCode();
            }

            public String toString() {
                return "SideFingerprint(properties=" + this.properties + ")";
            }
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class UnderDisplayFingerprint extends SensorType {
            public static final UnderDisplayFingerprint INSTANCE = new UnderDisplayFingerprint();

            public boolean equals(Object obj) {
                return this == obj || (obj instanceof UnderDisplayFingerprint);
            }

            public final int hashCode() {
                return -949352036;
            }

            public String toString() {
                return "UnderDisplayFingerprint";
            }
        }
    }

    public BiometricDisplayListener(Context context, DisplayManager displayManager, Handler handler, SensorType sensorType, Function0 function0) {
        this.context = context;
        this.displayManager = displayManager;
        this.handler = handler;
        this.sensorType = sensorType;
        this.onChanged = function0;
    }

    public final void disable() {
        this.displayManager.unregisterDisplayListener(this);
    }

    public final void enable() {
        Display display = this.context.getDisplay();
        if (display != null) {
            display.getDisplayInfo(this.cachedDisplayInfo);
        }
        this.displayManager.registerDisplayListener(this, this.handler, 4L);
    }

    @Override // android.hardware.display.DisplayManager.DisplayListener
    public final void onDisplayAdded(int i) {
    }

    @Override // android.hardware.display.DisplayManager.DisplayListener
    public final void onDisplayChanged(int i) {
        String str;
        if (Trace.isTagEnabled(4096L)) {
            str = "BiometricDisplayListener(" + this.sensorType + ")#onDisplayChanged";
        } else {
            str = null;
        }
        boolean z = str != null;
        if (z) {
            TraceUtilsKt.beginSlice(4096L, str);
        }
        try {
            int i2 = this.cachedDisplayInfo.rotation;
            Display display = this.context.getDisplay();
            if (display != null) {
                display.getDisplayInfo(this.cachedDisplayInfo);
            }
            boolean z2 = i2 != this.cachedDisplayInfo.rotation;
            if ((this.sensorType instanceof SensorType.SideFingerprint) || z2) {
                this.onChanged.invoke();
            }
            if (z) {
                Trace.traceEnd(4096L);
            }
        } catch (Throwable th) {
            if (z) {
                Trace.traceEnd(4096L);
            }
            throw th;
        }
    }

    @Override // android.hardware.display.DisplayManager.DisplayListener
    public final void onDisplayRemoved(int i) {
    }
}

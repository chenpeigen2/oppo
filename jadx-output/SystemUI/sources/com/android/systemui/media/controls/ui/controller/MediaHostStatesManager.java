package com.android.systemui.media.controls.ui.controller;

import android.os.Trace;
import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import com.android.app.tracing.TraceUtilsKt;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.systemui.Dumpable;
import com.android.systemui.dump.DumpManager;
import com.android.systemui.media.controls.ui.view.MediaHostState;
import com.android.systemui.recordissue.IssueRecordingState;
import com.android.systemui.util.animation.MeasurementOutput;
import java.io.PrintWriter;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class MediaHostStatesManager implements Dumpable {
    private final Set<Callback> callbacks = new LinkedHashSet();
    private final Set<MediaViewController> controllers = new LinkedHashSet();
    private final Map<Integer, MeasurementOutput> carouselSizes = new LinkedHashMap();
    private final Map<Integer, MediaHostState> mediaHostStates = new LinkedHashMap();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Callback {
        void onHostStateChanged(int i, MediaHostState mediaHostState);
    }

    public MediaHostStatesManager(DumpManager dumpManager) {
        dumpManager.registerNormalDumpable(MediaHostStatesManagerKt.TAG, this);
    }

    public final void addCallback(Callback callback) {
        this.callbacks.add(callback);
    }

    public final void addController(MediaViewController mediaViewController) {
        this.controllers.add(mediaViewController);
    }

    @Override // com.android.systemui.Dumpable
    public void dump(PrintWriter printWriter, String[] strArr) {
        printWriter.println("Controllers: " + this.controllers);
        printWriter.println("Callbacks: " + this.callbacks);
        for (Map.Entry<Integer, MeasurementOutput> entry : this.carouselSizes.entrySet()) {
            int iIntValue = entry.getKey().intValue();
            MeasurementOutput value = entry.getValue();
            OplusLockIconView$$ExternalSyntheticOutline0.m(FloatList$$ExternalSyntheticOutline0.m("Size ", iIntValue, value.getMeasuredWidth(), IssueRecordingState.TAG_TITLE_DELIMITER, " x "), value.getMeasuredHeight(), printWriter);
        }
        for (Map.Entry<Integer, MediaHostState> entry2 : this.mediaHostStates.entrySet()) {
            printWriter.println("Host " + entry2.getKey().intValue() + ": visible " + entry2.getValue().getVisible());
        }
    }

    public final Map<Integer, MeasurementOutput> getCarouselSizes() {
        return this.carouselSizes;
    }

    public final Map<Integer, MediaHostState> getMediaHostStates() {
        return this.mediaHostStates;
    }

    public final void removeCallback(Callback callback) {
        this.callbacks.remove(callback);
    }

    public final void removeController(MediaViewController mediaViewController) {
        this.controllers.remove(mediaViewController);
    }

    public final MeasurementOutput updateCarouselDimensions(int i, MediaHostState mediaHostState) {
        String str = Trace.isTagEnabled(4096L) ? "MediaHostStatesManager#updateCarouselDimensions" : null;
        boolean z = false;
        boolean z2 = str != null;
        if (z2) {
            TraceUtilsKt.beginSlice(4096L, str);
        }
        try {
            MeasurementOutput measurementOutput = new MeasurementOutput(0, 0);
            Iterator<MediaViewController> it = this.controllers.iterator();
            while (it.hasNext()) {
                MeasurementOutput measurementsForState = it.next().getMeasurementsForState(mediaHostState);
                if (measurementsForState != null) {
                    if (measurementsForState.getMeasuredHeight() > measurementOutput.getMeasuredHeight()) {
                        measurementOutput.setMeasuredHeight(measurementsForState.getMeasuredHeight());
                        z = true;
                    }
                    if (measurementsForState.getMeasuredWidth() > measurementOutput.getMeasuredWidth()) {
                        measurementOutput.setMeasuredWidth(measurementsForState.getMeasuredWidth());
                        z = true;
                    }
                }
            }
            if (!this.carouselSizes.containsKey(Integer.valueOf(i)) || z) {
                this.carouselSizes.put(Integer.valueOf(i), measurementOutput);
            }
            MeasurementOutput measurementOutput2 = this.carouselSizes.get(Integer.valueOf(i));
            if (measurementOutput2 != null) {
                measurementOutput = measurementOutput2;
            }
            if (z2) {
                Trace.traceEnd(4096L);
            }
            return measurementOutput;
        } catch (Throwable th) {
            if (z2) {
                Trace.traceEnd(4096L);
            }
            throw th;
        }
    }

    public final void updateHostState(int i, MediaHostState mediaHostState) {
        String str = Trace.isTagEnabled(4096L) ? "MediaHostStatesManager#updateHostState" : null;
        boolean z = str != null;
        if (z) {
            TraceUtilsKt.beginSlice(4096L, str);
        }
        try {
            if (!mediaHostState.equals(this.mediaHostStates.get(Integer.valueOf(i)))) {
                MediaHostState mediaHostStateCopy = mediaHostState.copy();
                this.mediaHostStates.put(Integer.valueOf(i), mediaHostStateCopy);
                updateCarouselDimensions(i, mediaHostState);
                Iterator<MediaViewController> it = this.controllers.iterator();
                while (it.hasNext()) {
                    it.next().getStateCallback().onHostStateChanged(i, mediaHostStateCopy);
                }
                Iterator<Callback> it2 = this.callbacks.iterator();
                while (it2.hasNext()) {
                    it2.next().onHostStateChanged(i, mediaHostStateCopy);
                }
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
}

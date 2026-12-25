package androidx.window.area;

import android.app.Activity;
import android.os.Binder;
import android.util.DisplayMetrics;
import androidx.core.util.Consumer;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import androidx.window.RequiresWindowSdkExtension;
import androidx.window.area.WindowArea;
import androidx.window.area.WindowAreaCapability;
import androidx.window.area.adapter.WindowAreaAdapter;
import androidx.window.core.BuildConfig;
import androidx.window.core.ExperimentalWindowApi;
import androidx.window.core.ExtensionsUtil;
import androidx.window.core.VerificationMode;
import androidx.window.extensions.area.ExtensionWindowAreaPresentation;
import androidx.window.extensions.area.ExtensionWindowAreaStatus;
import androidx.window.extensions.area.WindowAreaComponent;
import androidx.window.layout.WindowMetrics;
import androidx.window.layout.WindowMetricsCalculator;
import androidx.window.reflection.Consumer2;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.Executor;
import kotlin.Pair;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
@RequiresWindowSdkExtension
/* loaded from: classes5.dex */
public final class WindowAreaControllerImpl extends WindowAreaController {
    public boolean activeWindowAreaSession;
    private WindowAreaCapability.Status currentRearDisplayModeStatus;
    private WindowAreaCapability.Status currentRearDisplayPresentationStatus;
    private final HashMap<WindowAreaToken, WindowArea> currentWindowAreaMap;
    private final ArrayList<Pair<Executor, Consumer>> listeners;
    private final Object lock;
    public boolean presentationSessionActive;
    private final Consumer2<Integer> rearDisplayExtensionListener;
    private final Consumer2<ExtensionWindowAreaStatus> rearDisplayPresentationExtensionListener;
    public RearDisplaySessionConsumer rearDisplaySessionConsumer;
    private final WindowAreaComponent windowAreaComponent;
    public static final Companion Companion = new Companion(0);
    private static final String TAG = Reflection.getOrCreateKotlinClass(WindowAreaControllerImpl.class).getSimpleName();
    private static final WindowAreaToken REAR_DISPLAY_WINDOW_AREA_TOKEN = new WindowAreaToken(new Binder("WINDOW_AREA_REAR_DISPLAY"));

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    @ExperimentalWindowApi
    public final class RearDisplayPresentationSessionConsumer implements Consumer2<Integer> {
        private final Executor executor;
        public int lastReportedSessionStatus;
        private final WindowAreaComponent windowAreaComponent;
        private final WindowAreaPresentationSessionCallback windowAreaPresentationSessionCallback;

        public static void $r8$lambda$ejBVDgJJoSxAhsjcPWpzIdNJCB0(int i, int i2, RearDisplayPresentationSessionConsumer rearDisplayPresentationSessionConsumer, WindowAreaControllerImpl windowAreaControllerImpl) {
            if (i == 0) {
                windowAreaControllerImpl.presentationSessionActive = false;
                rearDisplayPresentationSessionConsumer.windowAreaPresentationSessionCallback.onSessionEnded(null);
                return;
            }
            if (i != 1) {
                if (i != 2) {
                    WindowAreaControllerImpl$RearDisplayPresentationSessionConsumer$$ExternalSyntheticOutline0.m(i, "Invalid session state value received: ", WindowAreaControllerImpl.TAG);
                    return;
                } else {
                    rearDisplayPresentationSessionConsumer.windowAreaPresentationSessionCallback.onContainerVisibilityChanged();
                    return;
                }
            }
            WindowAreaPresentationSessionCallback windowAreaPresentationSessionCallback = rearDisplayPresentationSessionConsumer.windowAreaPresentationSessionCallback;
            if (i2 == 2) {
                windowAreaPresentationSessionCallback.onContainerVisibilityChanged();
                return;
            }
            WindowAreaComponent windowAreaComponent = rearDisplayPresentationSessionConsumer.windowAreaComponent;
            ExtensionWindowAreaPresentation rearDisplayPresentation = windowAreaComponent.getRearDisplayPresentation();
            rearDisplayPresentation.getClass();
            windowAreaPresentationSessionCallback.onSessionStarted(new RearDisplayPresentationSessionPresenterImpl(windowAreaComponent, rearDisplayPresentation, ExtensionsUtil.INSTANCE.getSafeVendorApiLevel()));
        }

        public RearDisplayPresentationSessionConsumer(Executor executor, WindowAreaPresentationSessionCallback windowAreaPresentationSessionCallback, WindowAreaComponent windowAreaComponent) {
            this.executor = executor;
            this.windowAreaPresentationSessionCallback = windowAreaPresentationSessionCallback;
            this.windowAreaComponent = windowAreaComponent;
        }

        @Override // androidx.window.reflection.Consumer2
        public final void accept(Integer num) {
            int iIntValue = num.intValue();
            int i = this.lastReportedSessionStatus;
            this.lastReportedSessionStatus = iIntValue;
            Executor executor = this.executor;
            WindowAreaControllerImpl windowAreaControllerImpl = WindowAreaControllerImpl.this;
            WindowAreaControllerImpl$RearDisplayPresentationSessionConsumer$$ExternalSyntheticLambda1 windowAreaControllerImpl$RearDisplayPresentationSessionConsumer$$ExternalSyntheticLambda1 = new WindowAreaControllerImpl$RearDisplayPresentationSessionConsumer$$ExternalSyntheticLambda1();
            windowAreaControllerImpl$RearDisplayPresentationSessionConsumer$$ExternalSyntheticLambda1.f$0 = iIntValue;
            windowAreaControllerImpl$RearDisplayPresentationSessionConsumer$$ExternalSyntheticLambda1.f$1 = i;
            windowAreaControllerImpl$RearDisplayPresentationSessionConsumer$$ExternalSyntheticLambda1.f$2 = this;
            windowAreaControllerImpl$RearDisplayPresentationSessionConsumer$$ExternalSyntheticLambda1.f$3 = windowAreaControllerImpl;
            VarHandle.storeStoreFence();
            executor.execute(windowAreaControllerImpl$RearDisplayPresentationSessionConsumer$$ExternalSyntheticLambda1);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class RearDisplaySessionConsumer implements Consumer2<Integer> {
        public /* synthetic */ WindowAreaControllerImpl this$0;

        @Override // androidx.window.reflection.Consumer2
        public final void accept(Integer num) {
            int iIntValue = num.intValue();
            if (iIntValue == 0) {
                this.this$0.activeWindowAreaSession = false;
            } else if (iIntValue != 1) {
                if (BuildConfig.INSTANCE.getVerificationMode() == VerificationMode.STRICT) {
                    ExifInterface$$ExternalSyntheticOutline1.m(iIntValue, "Received an unknown session status value: ", WindowAreaControllerImpl.TAG);
                }
                this.this$0.activeWindowAreaSession = false;
            }
        }
    }

    public static void $r8$lambda$TveVUEOuqAawoIGt5qXEZ_y4Uwg(WindowAreaControllerImpl windowAreaControllerImpl, ExtensionWindowAreaStatus extensionWindowAreaStatus) {
        DisplayMetrics displayMetrics;
        windowAreaControllerImpl.currentRearDisplayPresentationStatus = WindowAreaAdapter.INSTANCE.translate$window(extensionWindowAreaStatus.getWindowAreaStatus(), windowAreaControllerImpl.presentationSessionActive, ExtensionsUtil.INSTANCE.getSafeVendorApiLevel());
        try {
            displayMetrics = windowAreaControllerImpl.windowAreaComponent.getRearDisplayMetrics();
        } catch (ClassCastException unused) {
            displayMetrics = new DisplayMetrics();
        }
        displayMetrics.getClass();
        windowAreaControllerImpl.updateRearDisplayWindowArea(WindowAreaCapability.Operation.OPERATION_PRESENT_ON_AREA, windowAreaControllerImpl.currentRearDisplayPresentationStatus, WindowMetricsCalculator.Companion.fromDisplayMetrics$window(displayMetrics));
        windowAreaControllerImpl.updateWindowAreaListeners();
    }

    /* renamed from: $r8$lambda$X4_O4ZbKh0y4polQ6_wsRuEi-a8, reason: not valid java name */
    public static void m4805$r8$lambda$X4_O4ZbKh0y4polQ6_wsRuEia8(WindowAreaControllerImpl windowAreaControllerImpl, int i) {
        DisplayMetrics displayMetrics;
        try {
            displayMetrics = windowAreaControllerImpl.windowAreaComponent.getRearDisplayMetrics();
        } catch (ClassCastException unused) {
            displayMetrics = new DisplayMetrics();
        }
        displayMetrics.getClass();
        WindowMetrics windowMetricsFromDisplayMetrics$window = WindowMetricsCalculator.Companion.fromDisplayMetrics$window(displayMetrics);
        WindowAreaCapability.Status statusTranslate$window = WindowAreaAdapter.INSTANCE.translate$window(i, windowAreaControllerImpl.activeWindowAreaSession, ExtensionsUtil.INSTANCE.getSafeVendorApiLevel());
        windowAreaControllerImpl.currentRearDisplayModeStatus = statusTranslate$window;
        windowAreaControllerImpl.updateRearDisplayWindowArea(WindowAreaCapability.Operation.OPERATION_TRANSFER_TO_AREA, statusTranslate$window, windowMetricsFromDisplayMetrics$window);
        windowAreaControllerImpl.updateWindowAreaListeners();
    }

    public WindowAreaControllerImpl(WindowAreaComponent windowAreaComponent) {
        this.windowAreaComponent = windowAreaComponent;
        WindowAreaCapability.Status.Companion companion = WindowAreaCapability.Status.Companion;
        this.currentRearDisplayModeStatus = companion.getWINDOW_AREA_STATUS_UNKNOWN$window();
        this.currentRearDisplayPresentationStatus = companion.getWINDOW_AREA_STATUS_UNKNOWN$window();
        this.lock = new Object();
        this.currentWindowAreaMap = new HashMap<>();
        this.listeners = new ArrayList<>();
        WindowAreaControllerImpl$$ExternalSyntheticLambda2 windowAreaControllerImpl$$ExternalSyntheticLambda2 = new WindowAreaControllerImpl$$ExternalSyntheticLambda2(0);
        windowAreaControllerImpl$$ExternalSyntheticLambda2.f$0 = this;
        VarHandle.storeStoreFence();
        this.rearDisplayExtensionListener = windowAreaControllerImpl$$ExternalSyntheticLambda2;
        WindowAreaControllerImpl$$ExternalSyntheticLambda2 windowAreaControllerImpl$$ExternalSyntheticLambda22 = new WindowAreaControllerImpl$$ExternalSyntheticLambda2(1);
        windowAreaControllerImpl$$ExternalSyntheticLambda22.f$0 = this;
        VarHandle.storeStoreFence();
        this.rearDisplayPresentationExtensionListener = windowAreaControllerImpl$$ExternalSyntheticLambda22;
    }

    @Override // androidx.window.area.WindowAreaController
    public void addWindowAreasListener(Executor executor, Consumer consumer) {
        synchronized (this.lock) {
            try {
                boolean zIsEmpty = this.listeners.isEmpty();
                ArrayList<Pair<Executor, Consumer>> arrayList = this.listeners;
                if (zIsEmpty) {
                    arrayList.add(new Pair<>(executor, consumer));
                    this.windowAreaComponent.addRearDisplayStatusListener(this.rearDisplayExtensionListener);
                    this.windowAreaComponent.addRearDisplayPresentationStatusListener(this.rearDisplayPresentationExtensionListener);
                } else {
                    arrayList.add(new Pair<>(executor, consumer));
                    WindowAreaControllerImpl$$ExternalSyntheticLambda1 windowAreaControllerImpl$$ExternalSyntheticLambda1 = new WindowAreaControllerImpl$$ExternalSyntheticLambda1(0);
                    windowAreaControllerImpl$$ExternalSyntheticLambda1.f$0 = consumer;
                    windowAreaControllerImpl$$ExternalSyntheticLambda1.f$1 = this;
                    VarHandle.storeStoreFence();
                    executor.execute(windowAreaControllerImpl$$ExternalSyntheticLambda1);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.window.area.WindowAreaController
    @ExperimentalWindowApi
    public WindowAreaSessionPresenter getActivePresentationSession(WindowAreaToken windowAreaToken) {
        WindowArea windowArea;
        synchronized (this.lock) {
            windowArea = this.currentWindowAreaMap.get(windowAreaToken);
        }
        if (!Intrinsics.areEqual(windowArea != null ? windowArea.getType() : null, WindowArea.Type.TYPE_REAR_FACING) || !Intrinsics.areEqual(windowArea.getCapability(WindowAreaCapability.Operation.OPERATION_PRESENT_ON_AREA).getStatus(), WindowAreaCapability.Status.WINDOW_AREA_STATUS_ACTIVE)) {
            return null;
        }
        WindowAreaComponent windowAreaComponent = this.windowAreaComponent;
        ExtensionWindowAreaPresentation rearDisplayPresentation = windowAreaComponent.getRearDisplayPresentation();
        rearDisplayPresentation.getClass();
        return new RearDisplayPresentationSessionPresenterImpl(windowAreaComponent, rearDisplayPresentation, ExtensionsUtil.INSTANCE.getSafeVendorApiLevel());
    }

    public final Consumer2<Integer> getRearDisplayExtensionListener() {
        return this.rearDisplayExtensionListener;
    }

    public final Consumer2<ExtensionWindowAreaStatus> getRearDisplayPresentationExtensionListener() {
        return this.rearDisplayPresentationExtensionListener;
    }

    @Override // androidx.window.area.WindowAreaController
    @ExperimentalWindowApi
    public void presentContentOnWindowArea(WindowAreaToken windowAreaToken, Activity activity, Executor executor, WindowAreaPresentationSessionCallback windowAreaPresentationSessionCallback) {
        WindowArea windowArea;
        synchronized (this.lock) {
            windowArea = this.currentWindowAreaMap.get(windowAreaToken);
        }
        if (!Intrinsics.areEqual(windowArea != null ? windowArea.getType() : null, WindowArea.Type.TYPE_REAR_FACING)) {
            WindowAreaControllerImpl$$ExternalSyntheticLambda0 windowAreaControllerImpl$$ExternalSyntheticLambda0 = new WindowAreaControllerImpl$$ExternalSyntheticLambda0();
            windowAreaControllerImpl$$ExternalSyntheticLambda0.f$0 = windowAreaPresentationSessionCallback;
            VarHandle.storeStoreFence();
            executor.execute(windowAreaControllerImpl$$ExternalSyntheticLambda0);
            return;
        }
        if (!Intrinsics.areEqual(this.currentRearDisplayPresentationStatus, WindowAreaCapability.Status.WINDOW_AREA_STATUS_AVAILABLE)) {
            windowAreaPresentationSessionCallback.onSessionEnded(new IllegalStateException("The WindowArea feature is currently not available to be entered"));
            return;
        }
        this.presentationSessionActive = true;
        WindowAreaComponent windowAreaComponent = this.windowAreaComponent;
        windowAreaComponent.startRearDisplayPresentationSession(activity, new RearDisplayPresentationSessionConsumer(executor, windowAreaPresentationSessionCallback, windowAreaComponent));
    }

    @Override // androidx.window.area.WindowAreaController
    public void removeWindowAreasListener(Consumer consumer) {
        Pair<Executor, Consumer> pair;
        synchronized (this.lock) {
            try {
                ArrayList<Pair<Executor, Consumer>> arrayList = this.listeners;
                int size = arrayList.size();
                int i = 0;
                while (true) {
                    if (i >= size) {
                        pair = null;
                        break;
                    }
                    pair = arrayList.get(i);
                    i++;
                    if (Intrinsics.areEqual(pair.getSecond(), consumer)) {
                        break;
                    }
                }
                Pair<Executor, Consumer> pair2 = pair;
                if (pair2 != null) {
                    this.listeners.remove(pair2);
                }
                if (this.listeners.isEmpty()) {
                    this.windowAreaComponent.removeRearDisplayStatusListener(this.rearDisplayExtensionListener);
                    this.windowAreaComponent.removeRearDisplayPresentationStatusListener(this.rearDisplayPresentationExtensionListener);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.window.area.WindowAreaController
    public void transferToWindowArea(WindowAreaToken windowAreaToken, Activity activity) {
        if (windowAreaToken == null) {
            synchronized (this.lock) {
                try {
                    Iterator<T> it = this.currentWindowAreaMap.values().iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        Object next = it.next();
                        if (Intrinsics.areEqual(((WindowArea) next).getCapability(WindowAreaCapability.Operation.OPERATION_TRANSFER_TO_AREA).getStatus(), WindowAreaCapability.Status.WINDOW_AREA_STATUS_ACTIVE)) {
                            obj = next;
                            break;
                        }
                    }
                    WindowArea windowArea = (WindowArea) obj;
                    if (windowArea == null) {
                        return;
                    }
                    if (Intrinsics.areEqual(windowArea.getType(), WindowArea.Type.TYPE_REAR_FACING)) {
                        this.windowAreaComponent.endRearDisplaySession();
                        return;
                    }
                    return;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        WindowArea windowArea2 = this.currentWindowAreaMap.get(windowAreaToken);
        if (!Intrinsics.areEqual(windowArea2 != null ? windowArea2.getType() : null, WindowArea.Type.TYPE_REAR_FACING)) {
            Path$$ExternalSyntheticBUOutline0.m("Invalid WindowAreaInfo type");
            return;
        }
        if (Intrinsics.areEqual(this.currentRearDisplayModeStatus, WindowAreaCapability.Status.WINDOW_AREA_STATUS_ACTIVE)) {
            Path$$ExternalSyntheticBUOutline0.m$1("The WindowArea feature is currently active, WindowAreaInfo#getActiveSessioncan be used to get an instance of the current active session");
            return;
        }
        if (!Intrinsics.areEqual(this.currentRearDisplayModeStatus, WindowAreaCapability.Status.WINDOW_AREA_STATUS_AVAILABLE)) {
            Path$$ExternalSyntheticBUOutline0.m$1("The WindowArea feature is currently not available to be entered");
            return;
        }
        this.activeWindowAreaSession = true;
        RearDisplaySessionConsumer rearDisplaySessionConsumer = new RearDisplaySessionConsumer();
        rearDisplaySessionConsumer.this$0 = this;
        VarHandle.storeStoreFence();
        this.rearDisplaySessionConsumer = rearDisplaySessionConsumer;
        this.windowAreaComponent.startRearDisplaySession(activity, rearDisplaySessionConsumer);
    }

    public final void updateRearDisplayWindowArea(WindowAreaCapability.Operation operation, WindowAreaCapability.Status status, WindowMetrics windowMetrics) {
        WindowArea windowArea;
        Map map;
        Map<WindowAreaCapability.Operation, WindowAreaCapability> capabilityMap$window;
        synchronized (this.lock) {
            windowArea = this.currentWindowAreaMap.get(REAR_DISPLAY_WINDOW_AREA_TOKEN);
        }
        if (Intrinsics.areEqual(status, WindowAreaCapability.Status.WINDOW_AREA_STATUS_UNSUPPORTED)) {
            if (windowArea != null) {
                Iterator<WindowAreaCapability> it = windowArea.getCapabilityMap$window().values().iterator();
                while (it.hasNext()) {
                    if (!Intrinsics.areEqual(it.next().getStatus(), WindowAreaCapability.Status.WINDOW_AREA_STATUS_UNSUPPORTED)) {
                    }
                }
            }
            synchronized (this.lock) {
                this.currentWindowAreaMap.remove(REAR_DISPLAY_WINDOW_AREA_TOKEN);
            }
            return;
        }
        WindowAreaCapability windowAreaCapability = new WindowAreaCapability(operation, status);
        if (windowArea == null || (capabilityMap$window = windowArea.getCapabilityMap$window()) == null || (map = MapsKt__MapsKt.toMutableMap(capabilityMap$window)) == null) {
            map = new HashMap();
        }
        map.put(operation, windowAreaCapability);
        WindowArea windowArea2 = new WindowArea(windowMetrics, WindowArea.Type.TYPE_REAR_FACING, REAR_DISPLAY_WINDOW_AREA_TOKEN, MapsKt__MapsKt.toMap(map));
        synchronized (this.lock) {
            this.currentWindowAreaMap.put(windowArea2.getToken(), windowArea2);
        }
    }

    public final void updateWindowAreaListeners() {
        synchronized (this.lock) {
            ArrayList<Pair<Executor, Consumer>> arrayList = this.listeners;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Pair<Executor, Consumer> pair = arrayList.get(i);
                i++;
                Pair<Executor, Consumer> pair2 = pair;
                Executor first = pair2.getFirst();
                WindowAreaControllerImpl$$ExternalSyntheticLambda1 windowAreaControllerImpl$$ExternalSyntheticLambda1 = new WindowAreaControllerImpl$$ExternalSyntheticLambda1(1);
                windowAreaControllerImpl$$ExternalSyntheticLambda1.f$0 = pair2;
                windowAreaControllerImpl$$ExternalSyntheticLambda1.f$1 = this;
                VarHandle.storeStoreFence();
                first.execute(windowAreaControllerImpl$$ExternalSyntheticLambda1);
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public /* synthetic */ Companion(int i) {
            this();
        }

        public final WindowAreaToken getREAR_DISPLAY_WINDOW_AREA_TOKEN$window() {
            return WindowAreaControllerImpl.REAR_DISPLAY_WINDOW_AREA_TOKEN;
        }

        private Companion() {
        }
    }
}

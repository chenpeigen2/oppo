package com.android.systemui.doze.dagger;

import com.android.systemui.doze.DozeAuthRemover;
import com.android.systemui.doze.DozeBrightnessHostForwarder;
import com.android.systemui.doze.DozeDockHandler;
import com.android.systemui.doze.DozeFalsingManagerAdapter;
import com.android.systemui.doze.DozeHost;
import com.android.systemui.doze.DozeMachine;
import com.android.systemui.doze.DozeMinMode;
import com.android.systemui.doze.DozePauser;
import com.android.systemui.doze.DozeScreenBrightness;
import com.android.systemui.doze.DozeScreenState;
import com.android.systemui.doze.DozeScreenStatePreventingAdapter;
import com.android.systemui.doze.DozeSuppressor;
import com.android.systemui.doze.DozeSuspendScreenStatePreventingAdapter;
import com.android.systemui.doze.DozeTransitionListener;
import com.android.systemui.doze.DozeTriggers;
import com.android.systemui.doze.DozeUi;
import com.android.systemui.doze.DozeWallpaperState;
import com.android.systemui.statusbar.phone.DozeParameters;
import com.android.systemui.util.wakelock.DelayedWakeLock;
import com.android.systemui.util.wakelock.WakeLock;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class DozeModule {
    public static DozeMachine.Part[] providesDozeMachineParts(DozePauser dozePauser, DozeFalsingManagerAdapter dozeFalsingManagerAdapter, DozeTriggers dozeTriggers, DozeUi dozeUi, DozeScreenState dozeScreenState, DozeScreenBrightness dozeScreenBrightness, DozeWallpaperState dozeWallpaperState, DozeDockHandler dozeDockHandler, DozeMinMode dozeMinMode, DozeAuthRemover dozeAuthRemover, DozeSuppressor dozeSuppressor, DozeTransitionListener dozeTransitionListener) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(dozePauser);
        arrayList.add(dozeFalsingManagerAdapter);
        arrayList.add(dozeTriggers);
        arrayList.add(dozeUi);
        arrayList.add(dozeScreenBrightness);
        arrayList.add(dozeScreenState);
        arrayList.add(dozeWallpaperState);
        arrayList.add(dozeDockHandler);
        arrayList.add(dozeAuthRemover);
        arrayList.add(dozeSuppressor);
        arrayList.add(dozeTransitionListener);
        arrayList.add(dozeMinMode);
        return (DozeMachine.Part[]) arrayList.toArray(new DozeMachine.Part[0]);
    }

    public static WakeLock providesDozeWakeLock(DelayedWakeLock.Factory factory) {
        return factory.create("Doze");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v4, types: [com.android.systemui.doze.DozeScreenStatePreventingAdapter] */
    public static DozeMachine.Service providesWrappedService(DozeMachine.Service service, DozeHost dozeHost, DozeParameters dozeParameters) {
        DozeBrightnessHostForwarder dozeBrightnessHostForwarder = new DozeBrightnessHostForwarder(service);
        dozeBrightnessHostForwarder.mHost = dozeHost;
        VarHandle.storeStoreFence();
        if (!dozeParameters.getDisplayStateSupported()) {
            dozeBrightnessHostForwarder = new DozeScreenStatePreventingAdapter(dozeBrightnessHostForwarder);
        }
        return !dozeParameters.getDozeSuspendDisplayStateSupported() ? new DozeSuspendScreenStatePreventingAdapter(dozeBrightnessHostForwarder) : dozeBrightnessHostForwarder;
    }
}

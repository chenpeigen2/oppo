package com.oplus.systemui.aod.controller;

import android.view.View;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.systemui.R;
import com.android.systemui.keyguard.WakefulnessLifecycle;
import com.android.systemui.statusbar.policy.KeyguardStateController;
import com.android.systemui.statusbar.policy.KeyguardStateControllerImpl;
import com.android.systemui.util.Assert;
import com.oplusos.keyguard.utils.KgdLogUtil;
import java.lang.invoke.VarHandle;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class WorkshopAodUnlockController {
    private static final Companion Companion = new Companion();

    @Deprecated
    public static final String TAG = "WorkshopAodUnlockController";
    private final KeyguardStateController keyguardStateController;
    private final Map<View, Float> suppressedViews = new LinkedHashMap();
    private final WakefulnessLifecycle wakefulnessLifecycle;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.aod.controller.WorkshopAodUnlockController$1, reason: invalid class name */
    public final class AnonymousClass1 implements WakefulnessLifecycle.Observer {
        public /* synthetic */ WorkshopAodUnlockController this$0;

        @Override // com.android.systemui.keyguard.WakefulnessLifecycle.Observer
        public final void onStartedGoingToSleep() {
            this.this$0.restore("StartedGoingToSleep");
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.aod.controller.WorkshopAodUnlockController$2, reason: invalid class name */
    public final class AnonymousClass2 implements KeyguardStateController.Callback {
        public /* synthetic */ WorkshopAodUnlockController this$0;

        @Override // com.android.systemui.statusbar.policy.KeyguardStateController.Callback
        public final void onKeyguardShowingChanged() {
            WorkshopAodUnlockController workshopAodUnlockController = this.this$0;
            if (!((KeyguardStateControllerImpl) workshopAodUnlockController.keyguardStateController).mShowing || ((KeyguardStateControllerImpl) workshopAodUnlockController.keyguardStateController).mKeyguardGoingAway) {
                return;
            }
            workshopAodUnlockController.restore("KeyguardShowing");
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public WorkshopAodUnlockController(WakefulnessLifecycle wakefulnessLifecycle, KeyguardStateController keyguardStateController) {
        this.wakefulnessLifecycle = wakefulnessLifecycle;
        this.keyguardStateController = keyguardStateController;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        wakefulnessLifecycle.mObservers.add(anonymousClass1);
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.this$0 = this;
        VarHandle.storeStoreFence();
        ((KeyguardStateControllerImpl) keyguardStateController).addCallback((Object) anonymousClass2);
    }

    public final void hideForUnlock(View view) {
        suppressViews$vendor__oplus__packages__apps__systemui__oplus_systemui__android_common__Oplus_SystemUI_application_domestic(CollectionsKt__CollectionsKt.listOfNotNull((Object[]) new View[]{view.findViewById(R.id.oplus_background_mask), view.findViewById(R.id.aod_off_layout), view.findViewById(R.id.workshop_aod_black_container)}));
    }

    public final void restore(String str) {
        Assert.isMainThread();
        if (this.suppressedViews.isEmpty()) {
            return;
        }
        for (Map.Entry<View, Float> entry : this.suppressedViews.entrySet()) {
            entry.getKey().setTransitionAlpha(entry.getValue().floatValue());
        }
        this.suppressedViews.clear();
        KgdLogUtil.i(TAG, "restore reason=".concat(str));
    }

    public final void suppressViews$vendor__oplus__packages__apps__systemui__oplus_systemui__android_common__Oplus_SystemUI_application_domestic(List<? extends View> list) {
        Assert.isMainThread();
        if (this.wakefulnessLifecycle.getWakefulness() == 3 || this.wakefulnessLifecycle.getWakefulness() == 0) {
            return;
        }
        for (View view : list) {
            if (!this.suppressedViews.containsKey(view)) {
                this.suppressedViews.put(view, Float.valueOf(view.getTransitionAlpha()));
            }
            view.setTransitionAlpha(0.0f);
        }
        OplusLockIconView$$ExternalSyntheticOutline0.m(this.suppressedViews.size(), "hideForUnlock views=", TAG);
    }
}

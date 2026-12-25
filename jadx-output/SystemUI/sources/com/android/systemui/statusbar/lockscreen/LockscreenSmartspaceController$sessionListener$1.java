package com.android.systemui.statusbar.lockscreen;

import android.app.smartspace.SmartspaceAction;
import android.app.smartspace.SmartspaceSession;
import android.app.smartspace.SmartspaceTarget;
import android.content.Intent;
import android.os.Bundle;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.keyguard.KeyguardUpdateMonitor$$ExternalSyntheticLambda32;
import com.android.systemui.plugins.BcSmartspaceDataPlugin;
import com.android.systemui.plugins.keyguard.data.model.WeatherData;
import com.android.systemui.util.concurrency.ExecutionImpl;
import com.android.systemui.util.time.SystemClockImpl;
import java.lang.invoke.VarHandle;
import java.time.Instant;
import java.util.ArrayList;
import java.util.Deque;
import java.util.Iterator;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class LockscreenSmartspaceController$sessionListener$1 implements SmartspaceSession.OnTargetsAvailableListener {
    public /* synthetic */ LockscreenSmartspaceController this$0;

    public final void onTargetsAvailable(List list) {
        WeatherData weatherDataFromBundle;
        Object next;
        Bundle extras;
        ((ExecutionImpl) this.this$0.execution).assertIsMainThread();
        BcSmartspaceDataPlugin bcSmartspaceDataPlugin = this.this$0.weatherPlugin;
        if (bcSmartspaceDataPlugin != null) {
            bcSmartspaceDataPlugin.onTargetsAvailable(list);
        }
        ((SystemClockImpl) this.this$0.systemClock).getClass();
        Instant instantOfEpochMilli = Instant.ofEpochMilli(System.currentTimeMillis());
        List list2 = list;
        Iterator it = list2.iterator();
        while (true) {
            weatherDataFromBundle = null;
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            SmartspaceTarget smartspaceTarget = (SmartspaceTarget) next;
            if (smartspaceTarget.getFeatureType() == 1 && instantOfEpochMilli.isAfter(Instant.ofEpochMilli(smartspaceTarget.getCreationTimeMillis())) && instantOfEpochMilli.isBefore(Instant.ofEpochMilli(smartspaceTarget.getExpiryTimeMillis()))) {
                break;
            }
        }
        SmartspaceTarget smartspaceTarget2 = (SmartspaceTarget) next;
        if (smartspaceTarget2 != null) {
            SmartspaceAction headerAction = smartspaceTarget2.getHeaderAction();
            Intent intent = headerAction != null ? headerAction.getIntent() : null;
            SmartspaceAction baseAction = smartspaceTarget2.getBaseAction();
            if (baseAction != null && (extras = baseAction.getExtras()) != null) {
                LockscreenSmartspaceController lockscreenSmartspaceController = this.this$0;
                WeatherData.Companion companion = WeatherData.Companion;
                LockscreenSmartspaceController$sessionListener$1$$ExternalSyntheticLambda0 lockscreenSmartspaceController$sessionListener$1$$ExternalSyntheticLambda0 = new LockscreenSmartspaceController$sessionListener$1$$ExternalSyntheticLambda0();
                lockscreenSmartspaceController$sessionListener$1$$ExternalSyntheticLambda0.f$0 = lockscreenSmartspaceController;
                lockscreenSmartspaceController$sessionListener$1$$ExternalSyntheticLambda0.f$1 = intent;
                VarHandle.storeStoreFence();
                weatherDataFromBundle = companion.fromBundle(extras, lockscreenSmartspaceController$sessionListener$1$$ExternalSyntheticLambda0);
            }
            if (weatherDataFromBundle != null) {
                KeyguardUpdateMonitor keyguardUpdateMonitor = this.this$0.keyguardUpdateMonitor;
                KeyguardUpdateMonitor.AnonymousClass13 anonymousClass13 = keyguardUpdateMonitor.mHandler;
                KeyguardUpdateMonitor$$ExternalSyntheticLambda32 keyguardUpdateMonitor$$ExternalSyntheticLambda32 = new KeyguardUpdateMonitor$$ExternalSyntheticLambda32(1);
                keyguardUpdateMonitor$$ExternalSyntheticLambda32.f$0 = keyguardUpdateMonitor;
                keyguardUpdateMonitor$$ExternalSyntheticLambda32.f$1 = weatherDataFromBundle;
                VarHandle.storeStoreFence();
                anonymousClass13.post(keyguardUpdateMonitor$$ExternalSyntheticLambda32);
            }
        }
        LockscreenSmartspaceController lockscreenSmartspaceController2 = this.this$0;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list2) {
            if (LockscreenSmartspaceController.access$filterSmartspaceTarget(lockscreenSmartspaceController2, (SmartspaceTarget) obj)) {
                arrayList.add(obj);
            }
        }
        Deque deque = this.this$0.recentSmartspaceData;
        LockscreenSmartspaceController lockscreenSmartspaceController3 = this.this$0;
        synchronized (deque) {
            lockscreenSmartspaceController3.recentSmartspaceData.offerLast(arrayList);
            if (lockscreenSmartspaceController3.recentSmartspaceData.size() > 5) {
                lockscreenSmartspaceController3.recentSmartspaceData.pollFirst();
            }
        }
        BcSmartspaceDataPlugin bcSmartspaceDataPlugin2 = this.this$0.plugin;
        if (bcSmartspaceDataPlugin2 != null) {
            bcSmartspaceDataPlugin2.onTargetsAvailable(arrayList);
        }
    }
}

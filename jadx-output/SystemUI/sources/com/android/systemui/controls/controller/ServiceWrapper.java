package com.android.systemui.controls.controller;

import android.service.controls.IControlsActionCallback;
import android.service.controls.IControlsProvider;
import android.service.controls.IControlsSubscriber;
import android.service.controls.IControlsSubscription;
import android.service.controls.actions.ControlAction;
import android.service.controls.actions.ControlActionWrapper;
import android.util.Log;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ServiceWrapper {
    public static final Companion Companion = new Companion();
    private static final String TAG = "ServiceWrapper";
    private final IControlsProvider service;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public ServiceWrapper(IControlsProvider iControlsProvider) {
        this.service = iControlsProvider;
    }

    public final boolean action(String str, ControlAction controlAction, IControlsActionCallback iControlsActionCallback) {
        try {
            this.service.action(str, new ControlActionWrapper(controlAction), iControlsActionCallback);
            return true;
        } catch (Exception e) {
            Log.e(TAG, "Caught exception from ControlsProviderService", e);
            return false;
        }
    }

    public final boolean cancel(IControlsSubscription iControlsSubscription) {
        try {
            iControlsSubscription.cancel();
            return true;
        } catch (Exception e) {
            Log.e(TAG, "Caught exception from ControlsProviderService", e);
            return false;
        }
    }

    public final IControlsProvider getService() {
        return this.service;
    }

    public final boolean load(IControlsSubscriber iControlsSubscriber) {
        try {
            this.service.load(iControlsSubscriber);
            return true;
        } catch (Exception e) {
            Log.e(TAG, "Caught exception from ControlsProviderService", e);
            return false;
        }
    }

    public final boolean loadSuggested(IControlsSubscriber iControlsSubscriber) {
        try {
            this.service.loadSuggested(iControlsSubscriber);
            return true;
        } catch (Exception e) {
            Log.e(TAG, "Caught exception from ControlsProviderService", e);
            return false;
        }
    }

    public final boolean request(IControlsSubscription iControlsSubscription, long j) {
        try {
            iControlsSubscription.request(j);
            return true;
        } catch (Exception e) {
            Log.e(TAG, "Caught exception from ControlsProviderService", e);
            return false;
        }
    }

    public final boolean subscribe(List<String> list, IControlsSubscriber iControlsSubscriber) {
        try {
            this.service.subscribe(list, iControlsSubscriber);
            return true;
        } catch (Exception e) {
            Log.e(TAG, "Caught exception from ControlsProviderService", e);
            return false;
        }
    }
}

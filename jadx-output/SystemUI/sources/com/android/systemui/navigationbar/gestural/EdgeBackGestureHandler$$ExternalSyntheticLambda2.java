package com.android.systemui.navigationbar.gestural;

import android.os.RemoteException;
import android.os.Trace;
import android.provider.DeviceConfig;
import android.util.Log;
import com.android.internal.policy.GestureNavigationSettingsObserver;
import com.android.systemui.application.impl.OplusSystemUIApplicationUtils;
import com.android.systemui.navigationbar.SideGestureDetectorEx;
import com.android.systemui.navigationbar.SideGestureViewManagerEx;
import com.android.systemui.navigationbar.gestural.EdgeBackGestureHandler;
import com.android.systemui.shared.system.TaskStackChangeListeners;
import com.android.systemui.util.kotlin.JavaAdapter;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.Flow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final /* synthetic */ class EdgeBackGestureHandler$$ExternalSyntheticLambda2 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ EdgeBackGestureHandler f$0;

    public /* synthetic */ EdgeBackGestureHandler$$ExternalSyntheticLambda2(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.$r8$classId;
        int i2 = 3;
        BackGestureTfClassifierProvider backGestureTfClassifierProvider = null;
        int i3 = 1;
        EdgeBackGestureHandler edgeBackGestureHandler = this.f$0;
        switch (i) {
            case 0:
                EdgeBackGestureHandler.AnonymousClass4 anonymousClass4 = edgeBackGestureHandler.mOnPropertiesChangedListener;
                int i4 = edgeBackGestureHandler.mMainDisplayId;
                SideGestureDetectorEx sideGestureDetectorEx = edgeBackGestureHandler.mSideGestureDetector;
                try {
                    Trace.beginSection("EdgeBackGestureHandler#updateIsEnabled");
                    if (OplusSystemUIApplicationUtils.isMainSystemUiThread()) {
                        boolean z = edgeBackGestureHandler.mInGestureNavMode;
                        edgeBackGestureHandler.mIsGestureHandlingEnabled = z;
                        boolean z2 = edgeBackGestureHandler.mAttachedViewCount > 0 && z;
                        if (z2 != edgeBackGestureHandler.mIsEnabled) {
                            edgeBackGestureHandler.mIsEnabled = z2;
                            if (edgeBackGestureHandler.isSubDisplayId) {
                                edgeBackGestureHandler.mRotation = edgeBackGestureHandler.mOplusNavigationBarSubDisplayEx.getSecondaryRotation();
                            } else {
                                edgeBackGestureHandler.mRotation = edgeBackGestureHandler.mContext.getResources().getConfiguration().windowConfiguration.getRotation();
                            }
                            LogUtil.i(LogUtil.TAG_NAVBAR, "NoBackGesture", edgeBackGestureHandler.mDisplayIdTag + " updateIsEnable init mRotation = " + edgeBackGestureHandler.mRotation);
                            EdgeBackGestureHandler$$ExternalSyntheticLambda2 edgeBackGestureHandler$$ExternalSyntheticLambda2 = new EdgeBackGestureHandler$$ExternalSyntheticLambda2(i3);
                            edgeBackGestureHandler$$ExternalSyntheticLambda2.f$0 = edgeBackGestureHandler;
                            VarHandle.storeStoreFence();
                            edgeBackGestureHandler.runOnGestureUiThread(edgeBackGestureHandler$$ExternalSyntheticLambda2);
                            boolean z3 = edgeBackGestureHandler.mIsEnabled;
                            Executor executor = edgeBackGestureHandler.mBackgroundExecutor;
                            GestureNavigationSettingsObserver gestureNavigationSettingsObserver = edgeBackGestureHandler.mGestureNavigationSettingsObserver;
                            if (z3) {
                                Objects.requireNonNull(gestureNavigationSettingsObserver);
                                EdgeBackGestureHandler$$ExternalSyntheticLambda13 edgeBackGestureHandler$$ExternalSyntheticLambda13 = new EdgeBackGestureHandler$$ExternalSyntheticLambda13(1);
                                edgeBackGestureHandler$$ExternalSyntheticLambda13.f$0 = gestureNavigationSettingsObserver;
                                VarHandle.storeStoreFence();
                                executor.execute(edgeBackGestureHandler$$ExternalSyntheticLambda13);
                                edgeBackGestureHandler.updateDisplaySize();
                                Log.d("NoBackGesture", "Register display listener");
                                sideGestureDetectorEx.registerGestureProgressListener();
                                sideGestureDetectorEx.registerDeviceStateListener();
                                sideGestureDetectorEx.registerSmartSideBarRegion();
                                sideGestureDetectorEx.registerQuickNotesRegion();
                                EdgeBackGestureHandler$$ExternalSyntheticLambda2 edgeBackGestureHandler$$ExternalSyntheticLambda22 = new EdgeBackGestureHandler$$ExternalSyntheticLambda2(6);
                                edgeBackGestureHandler$$ExternalSyntheticLambda22.f$0 = edgeBackGestureHandler;
                                VarHandle.storeStoreFence();
                                edgeBackGestureHandler.runOnGestureUiThread(edgeBackGestureHandler$$ExternalSyntheticLambda22);
                                TaskStackChangeListeners.getInstance().registerTaskStackListener(sideGestureDetectorEx.getTaskStackListener());
                                Executor executor2 = edgeBackGestureHandler.mUiThreadContext.getExecutor();
                                Objects.requireNonNull(executor2);
                                EdgeBackGestureHandler$$ExternalSyntheticLambda16 edgeBackGestureHandler$$ExternalSyntheticLambda16 = new EdgeBackGestureHandler$$ExternalSyntheticLambda16();
                                edgeBackGestureHandler$$ExternalSyntheticLambda16.f$0 = executor2;
                                VarHandle.storeStoreFence();
                                DeviceConfig.addOnPropertiesChangedListener("systemui", edgeBackGestureHandler$$ExternalSyntheticLambda16, anonymousClass4);
                                Optional optional = edgeBackGestureHandler.mPipOptional;
                                int i5 = 2;
                                EdgeBackGestureHandler$$ExternalSyntheticLambda3 edgeBackGestureHandler$$ExternalSyntheticLambda3 = new EdgeBackGestureHandler$$ExternalSyntheticLambda3(2);
                                edgeBackGestureHandler$$ExternalSyntheticLambda3.f$0 = edgeBackGestureHandler;
                                VarHandle.storeStoreFence();
                                optional.ifPresent(edgeBackGestureHandler$$ExternalSyntheticLambda3);
                                Optional optional2 = edgeBackGestureHandler.mDesktopModeOptional;
                                EdgeBackGestureHandler$$ExternalSyntheticLambda3 edgeBackGestureHandler$$ExternalSyntheticLambda32 = new EdgeBackGestureHandler$$ExternalSyntheticLambda3(3);
                                edgeBackGestureHandler$$ExternalSyntheticLambda32.f$0 = edgeBackGestureHandler;
                                VarHandle.storeStoreFence();
                                optional2.ifPresent(edgeBackGestureHandler$$ExternalSyntheticLambda32);
                                try {
                                    edgeBackGestureHandler.mWindowManagerService.registerSystemGestureExclusionListener(sideGestureDetectorEx.getGestureExclusionListener(), i4);
                                } catch (RemoteException | IllegalArgumentException e) {
                                    Log.e("EdgeBackGestureHandler", "Failed to register window manager callbacks", e);
                                }
                                if (i4 < edgeBackGestureHandler.mDisplayManager.getDisplays().length) {
                                    EdgeBackGestureHandler$$ExternalSyntheticLambda2 edgeBackGestureHandler$$ExternalSyntheticLambda23 = new EdgeBackGestureHandler$$ExternalSyntheticLambda2(i5);
                                    edgeBackGestureHandler$$ExternalSyntheticLambda23.f$0 = edgeBackGestureHandler;
                                    VarHandle.storeStoreFence();
                                    edgeBackGestureHandler.runOnGestureUiThread(edgeBackGestureHandler$$ExternalSyntheticLambda23);
                                }
                                JavaAdapter javaAdapter = edgeBackGestureHandler.mJavaAdapter;
                                Flow topActivityBlocked = edgeBackGestureHandler.mGestureInteractor.getTopActivityBlocked();
                                EdgeBackGestureHandler$$ExternalSyntheticLambda3 edgeBackGestureHandler$$ExternalSyntheticLambda33 = new EdgeBackGestureHandler$$ExternalSyntheticLambda3(4);
                                edgeBackGestureHandler$$ExternalSyntheticLambda33.f$0 = edgeBackGestureHandler;
                                VarHandle.storeStoreFence();
                                edgeBackGestureHandler.mBlockedActivitiesJob = javaAdapter.alwaysCollectFlow(topActivityBlocked, edgeBackGestureHandler$$ExternalSyntheticLambda33);
                            } else {
                                Objects.requireNonNull(gestureNavigationSettingsObserver);
                                EdgeBackGestureHandler$$ExternalSyntheticLambda13 edgeBackGestureHandler$$ExternalSyntheticLambda132 = new EdgeBackGestureHandler$$ExternalSyntheticLambda13(0);
                                edgeBackGestureHandler$$ExternalSyntheticLambda132.f$0 = gestureNavigationSettingsObserver;
                                VarHandle.storeStoreFence();
                                executor.execute(edgeBackGestureHandler$$ExternalSyntheticLambda132);
                                Log.d("NoBackGesture", "Unregister display listener");
                                sideGestureDetectorEx.unRegisterGestureProgressListener();
                                sideGestureDetectorEx.unRegisterDeviceStateListener();
                                sideGestureDetectorEx.unregisterSmartSideBarRegion();
                                sideGestureDetectorEx.unregisterQuickNotesRegion();
                                EdgeBackGestureHandler$$ExternalSyntheticLambda2 edgeBackGestureHandler$$ExternalSyntheticLambda24 = new EdgeBackGestureHandler$$ExternalSyntheticLambda2(5);
                                edgeBackGestureHandler$$ExternalSyntheticLambda24.f$0 = edgeBackGestureHandler;
                                VarHandle.storeStoreFence();
                                edgeBackGestureHandler.runOnGestureUiThread(edgeBackGestureHandler$$ExternalSyntheticLambda24);
                                TaskStackChangeListeners.getInstance().registerTaskStackListener(sideGestureDetectorEx.getTaskStackListener());
                                DeviceConfig.removeOnPropertiesChangedListener(anonymousClass4);
                                Optional optional3 = edgeBackGestureHandler.mPipOptional;
                                EdgeBackGestureHandler$$ExternalSyntheticLambda3 edgeBackGestureHandler$$ExternalSyntheticLambda34 = new EdgeBackGestureHandler$$ExternalSyntheticLambda3(1);
                                edgeBackGestureHandler$$ExternalSyntheticLambda34.f$0 = edgeBackGestureHandler;
                                VarHandle.storeStoreFence();
                                optional3.ifPresent(edgeBackGestureHandler$$ExternalSyntheticLambda34);
                                try {
                                    edgeBackGestureHandler.mWindowManagerService.unregisterSystemGestureExclusionListener(sideGestureDetectorEx.getGestureExclusionListener(), i4);
                                } catch (RemoteException | IllegalArgumentException e2) {
                                    Log.e("EdgeBackGestureHandler", "Failed to unregister window manager callbacks", e2);
                                }
                                Job job = edgeBackGestureHandler.mBlockedActivitiesJob;
                                if (job != null) {
                                    job.cancel(new CancellationException());
                                    edgeBackGestureHandler.mBlockedActivitiesJob = null;
                                }
                                edgeBackGestureHandler.mBlockedActivities.clear();
                            }
                            edgeBackGestureHandler.updateMLModelState();
                        }
                    } else {
                        LogUtil.i("EdgeBackGestureHandler", "return ,current is not main systemui thread");
                    }
                    return;
                } finally {
                    Trace.endSection();
                }
            case 1:
                SideGestureDetectorEx sideGestureDetectorEx2 = edgeBackGestureHandler.mSideGestureDetector;
                Iterator it = edgeBackGestureHandler.mDisplayBackGestureHandlers.values().iterator();
                while (it.hasNext()) {
                    ((DisplayBackGestureHandlerImpl) ((DisplayBackGestureHandler) it.next())).dispose();
                }
                edgeBackGestureHandler.mDisplayBackGestureHandlers.clear();
                SideGestureViewManagerEx sideGestureViewManagerEx = edgeBackGestureHandler.mSideGestureViewManager;
                if (sideGestureViewManagerEx != null) {
                    sideGestureViewManagerEx.destroyView();
                    edgeBackGestureHandler.mSideGestureViewManager = null;
                    sideGestureDetectorEx2.setSideGestureViewManager(null);
                }
                sideGestureDetectorEx2.resetEventInterceptInjectState();
                return;
            case 2:
                Map map = edgeBackGestureHandler.mDisplayBackGestureHandlers;
                int i6 = edgeBackGestureHandler.mMainDisplayId;
                map.put(Integer.valueOf(i6), edgeBackGestureHandler.createDisplayBackGestureHandler(edgeBackGestureHandler.mDisplayManager.getDisplays()[i6]));
                return;
            case 3:
                DisplayBackGestureHandler displayBackGestureHandler = (DisplayBackGestureHandler) edgeBackGestureHandler.mDisplayBackGestureHandlers.get(0);
                if (displayBackGestureHandler != null) {
                    edgeBackGestureHandler.mFalsingManager.isFalseTouch(16);
                    displayBackGestureHandler.setBatchingEnabled(true);
                    return;
                }
                return;
            case 4:
                BackGestureTfClassifierProvider backGestureTfClassifierProvider2 = (BackGestureTfClassifierProvider) edgeBackGestureHandler.mBackGestureTfClassifierProviderProvider.get();
                float f = DeviceConfig.getFloat("systemui", "back_gesture_ml_model_threshold", 0.9f);
                if (backGestureTfClassifierProvider2 != null) {
                    Log.w("EdgeBackGestureHandler", "Cannot load model because it isn't active");
                } else {
                    backGestureTfClassifierProvider = backGestureTfClassifierProvider2;
                }
                if (backGestureTfClassifierProvider != null) {
                    Trace.beginSection("EdgeBackGestureHandler#loadVocab");
                    edgeBackGestureHandler.mContext.getAssets();
                    new HashMap();
                }
                Executor executor3 = edgeBackGestureHandler.mUiThreadContext.getExecutor();
                EdgeBackGestureHandler$$ExternalSyntheticLambda30 edgeBackGestureHandler$$ExternalSyntheticLambda30 = new EdgeBackGestureHandler$$ExternalSyntheticLambda30();
                edgeBackGestureHandler$$ExternalSyntheticLambda30.f$0 = edgeBackGestureHandler;
                edgeBackGestureHandler$$ExternalSyntheticLambda30.f$1 = backGestureTfClassifierProvider;
                edgeBackGestureHandler$$ExternalSyntheticLambda30.f$3 = f;
                VarHandle.storeStoreFence();
                executor3.execute(edgeBackGestureHandler$$ExternalSyntheticLambda30);
                return;
            case 5:
                SideGestureDetectorEx sideGestureDetectorEx3 = edgeBackGestureHandler.mSideGestureDetector;
                SideGestureViewManagerEx sideGestureViewManagerEx2 = edgeBackGestureHandler.mSideGestureViewManager;
                if (sideGestureViewManagerEx2 != null) {
                    sideGestureViewManagerEx2.destroyView();
                    edgeBackGestureHandler.mSideGestureViewManager = null;
                    sideGestureDetectorEx3.setSideGestureViewManager(null);
                }
                sideGestureDetectorEx3.resetEventInterceptInjectState();
                return;
            case 6:
                SideGestureViewManagerEx sideGestureViewManagerExCreateSideGestureViewManager = edgeBackGestureHandler.mNavigationBarGestureEx.createSideGestureViewManager(edgeBackGestureHandler.mContext, edgeBackGestureHandler.mDisplay, edgeBackGestureHandler.mSideGestureConfiguration);
                edgeBackGestureHandler.mSideGestureViewManager = sideGestureViewManagerExCreateSideGestureViewManager;
                edgeBackGestureHandler.mSideGestureDetector.setSideGestureViewManager(sideGestureViewManagerExCreateSideGestureViewManager);
                edgeBackGestureHandler.mSideGestureViewManager.createView();
                return;
            case 7:
                boolean zIsHandlingGestures = edgeBackGestureHandler.isHandlingGestures();
                edgeBackGestureHandler.updateCurrentUserResources();
                if (edgeBackGestureHandler.mStateChangeCallback == null || zIsHandlingGestures == edgeBackGestureHandler.isHandlingGestures()) {
                    return;
                }
                edgeBackGestureHandler.mStateChangeCallback.run();
                return;
            case 8:
                if (edgeBackGestureHandler.mSideGestureViewManager != null) {
                    if (LogUtil.getNormalDebug()) {
                        LogUtil.d(LogUtil.TAG_NAVBAR, "EdgeBackGestureHandler", "resizeView");
                    }
                    edgeBackGestureHandler.mSideGestureViewManager.resizeView(edgeBackGestureHandler.mRotation);
                    return;
                }
                return;
            case 9:
                SideGestureViewManagerEx sideGestureViewManagerEx3 = edgeBackGestureHandler.mSideGestureViewManager;
                if (sideGestureViewManagerEx3 != null) {
                    sideGestureViewManagerEx3.onConfigChanged(edgeBackGestureHandler.mRotation);
                }
                edgeBackGestureHandler.mSideGestureDetector.onConfigChanged(edgeBackGestureHandler.mRotation);
                return;
            default:
                EdgeBackGestureHandler$$ExternalSyntheticLambda2 edgeBackGestureHandler$$ExternalSyntheticLambda25 = new EdgeBackGestureHandler$$ExternalSyntheticLambda2(i2);
                edgeBackGestureHandler$$ExternalSyntheticLambda25.f$0 = edgeBackGestureHandler;
                VarHandle.storeStoreFence();
                edgeBackGestureHandler.runOnGestureUiThread(edgeBackGestureHandler$$ExternalSyntheticLambda25);
                return;
        }
    }
}

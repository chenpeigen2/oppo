package com.oplus.flashback.manager;

import android.content.ComponentName;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.os.Binder;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.Parcel;
import android.provider.Settings;
import android.view.View;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.systemui.biometrics.BiometricMessageDeferral$$ExternalSyntheticOutline0;
import com.android.systemui.brightness.data.repository.ScreenBrightnessDisplayManagerRepository;
import com.android.systemui.qs.external.TileLifecycleManager$$ExternalSyntheticOutline0;
import com.oplus.flashback.FlashBackModule;
import com.oplus.flashback.base.BgHandlerThread;
import com.oplus.flashback.base.Container;
import com.oplus.flashback.base.Repository;
import com.oplus.flashback.base.TaskHandler;
import com.oplus.flashback.model.data.FlashViewsImpl;
import com.oplus.flashback.model.data.ViewState;
import com.oplus.flashback.monitor.MonitorManager;
import com.oplus.flashback.observer.AppSwitchObserver;
import com.oplus.flashback.observer.IAppSwitchCallback;
import com.oplus.flashback.observer.TaskSwitchObserver;
import com.oplus.flashback.observer.ZoomWindowObserver;
import com.oplus.flashback.ratelimit.RateLimiterManager;
import com.oplus.flashback.service.FlashViewsService;
import com.oplus.flashback.settings.utils.SettingsUtils;
import com.oplus.flashback.utils.DumpHelper;
import com.oplus.flashback.utils.IDumper;
import com.oplus.flashback.utils.LogUtils;
import com.oplus.flashbacksdk.FlashViews;
import com.oplus.flashbacksdk.FlashViewsManager;
import com.oplus.flashbacksdk.IViewsService;
import com.oplus.flashbacksdk.IViewsSession;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$IntRef;
import kotlin.jvm.internal.Ref$ObjectRef;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class FlashBackManager extends Container implements IDumper, IAppSwitchCallback {
    public static final FlashBackManager INSTANCE;
    public static final String TAG = "FlashBackManager";
    private static final IBinder mBinder;
    public static Context mContext;
    private static final TaskHandler mFinalizeThread;
    public static long mFinalizeTimeout;
    public static final long mFinalizeTimeoutOrder;
    private static final Handler mUiHandler;

    /* renamed from: $r8$lambda$-xPmtoJxFtBlVXRNok6bMynNQUI, reason: not valid java name */
    public static void m9950$r8$lambda$xPmtoJxFtBlVXRNok6bMynNQUI() {
        FlashBackManager flashBackManager = INSTANCE;
        flashBackManager.forAllElementsWithRemove(new FlashBackManager$$ExternalSyntheticLambda2(1));
        if (flashBackManager.getSize() == 0) {
            mFinalizeThread.pause(true);
        }
    }

    static {
        FlashBackManager flashBackManager = new FlashBackManager(new LinkedHashMap(), 3);
        INSTANCE = flashBackManager;
        mUiHandler = new Handler(Looper.getMainLooper());
        TaskHandler taskHandler = new TaskHandler("FB-finalize");
        taskHandler.mCycleTimeInMs = new AtomicLong(30000L);
        taskHandler.mPausing = false;
        taskHandler.mQueueName = "FB-finalize";
        VarHandle.storeStoreFence();
        mFinalizeThread = taskHandler;
        mFinalizeTimeout = 1800000000000L;
        mFinalizeTimeoutOrder = 7200000000000L;
        mBinder = new IViewsService.Stub() { // from class: com.oplus.flashback.manager.FlashBackManager$mBinder$1
            @Override // com.oplus.flashbacksdk.IViewsService
            public boolean addViews(IViewsSession iViewsSession, Bundle bundle) {
                LogUtils.d(FlashBackManager.TAG, "mBinder addViews data = " + bundle + " , session = " + iViewsSession);
                FlashBackManager.access$addViewsInternal(FlashBackManager.INSTANCE, iViewsSession, bundle);
                return true;
            }

            @Override // com.oplus.flashbacksdk.IViewsService
            public void applyViewAction(IViewsSession iViewsSession, Bundle bundle) {
                LogUtils.d(FlashBackManager.TAG, "mBinder applyViewAction data = " + bundle + " , session = " + iViewsSession);
                FlashBackManager.access$applyViewActionInternal(FlashBackManager.INSTANCE, iViewsSession, bundle);
            }

            @Override // com.oplus.flashbacksdk.IViewsService
            public void destroy(IViewsSession iViewsSession) {
                LogUtils.d(FlashBackManager.TAG, "mBinder destroy session = " + iViewsSession);
                FlashBackManager.INSTANCE.destroyInternal(iViewsSession);
            }

            @Override // com.oplus.flashbacksdk.IViewsService
            public int getViewsState(IViewsSession iViewsSession) {
                FlashBackManager flashBackManager2 = FlashBackManager.INSTANCE;
                flashBackManager2.getClass();
                IBinder iBinderAsBinder = iViewsSession.asBinder();
                FlashViewsImpl flashViewsImpl = (FlashViewsImpl) flashBackManager2.getElement(iBinderAsBinder);
                if (flashViewsImpl == null) {
                    return 0;
                }
                if (RateLimiterManager.INSTANCE.canAcquire(iBinderAsBinder, "state", flashViewsImpl.getAppName())) {
                    StringBuilder sbM = TileLifecycleManager$$ExternalSyntheticOutline0.m(iBinderAsBinder, "getViewsState(", ") for ");
                    sbM.append(Binder.getCallingUid());
                    sbM.append(" packageName : ");
                    sbM.append(iViewsSession.getPackageName());
                    LogUtils.d(FlashBackManager.TAG, sbM.toString());
                    return flashViewsImpl.getState();
                }
                StringBuilder sbM2 = TileLifecycleManager$$ExternalSyntheticOutline0.m(iBinderAsBinder, "getViewsState(", ") for ");
                sbM2.append(Binder.getCallingUid());
                sbM2.append(" packageName : ");
                sbM2.append(iViewsSession.getPackageName());
                sbM2.append(" discard for rate limit.");
                LogUtils.d(FlashBackManager.TAG, sbM2.toString());
                return 0;
            }

            @Override // com.oplus.flashbacksdk.IViewsService
            public void hideViews(IViewsSession iViewsSession) {
                LogUtils.d(FlashBackManager.TAG, "mBinder hideViews session = " + iViewsSession);
                FlashBackManager flashBackManager2 = FlashBackManager.INSTANCE;
                flashBackManager2.getClass();
                IBinder iBinderAsBinder = iViewsSession.asBinder();
                FlashViewsImpl flashViewsImpl = (FlashViewsImpl) flashBackManager2.getElement(iBinderAsBinder);
                if (flashViewsImpl != null) {
                    if (!RateLimiterManager.INSTANCE.canAcquire(iBinderAsBinder, Repository.FUNC_HIDEVIEWS, flashViewsImpl.getAppName())) {
                        StringBuilder sbM = TileLifecycleManager$$ExternalSyntheticOutline0.m(iBinderAsBinder, "hideViews(", ") for ");
                        sbM.append(Binder.getCallingUid());
                        sbM.append(" packageName : ");
                        sbM.append(iViewsSession.getPackageName());
                        sbM.append(" discard for rate limit.");
                        LogUtils.d(FlashBackManager.TAG, sbM.toString());
                        return;
                    }
                    StringBuilder sbM2 = TileLifecycleManager$$ExternalSyntheticOutline0.m(iBinderAsBinder, "hideViews(", ") for ");
                    sbM2.append(Binder.getCallingUid());
                    sbM2.append(" packageName : ");
                    sbM2.append(iViewsSession.getPackageName());
                    LogUtils.d(FlashBackManager.TAG, sbM2.toString());
                    synchronized (flashViewsImpl) {
                        flashViewsImpl.hideLocked(FlashViewsImpl.REASON_APP_REQUEST);
                    }
                }
            }

            @Override // com.oplus.flashbacksdk.IViewsService.Stub, android.os.Binder
            public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
                FlashBackModule flashBackModule = FlashBackModule.INSTANCE;
                if (flashBackModule.getFeatureEnable()) {
                    FlavorsHelper.INSTANCE.getClass();
                    if (FlavorsHelper.isExpRegion) {
                        Context context = FlashBackManager.mContext;
                        if (context == null) {
                            context = null;
                        }
                        if (SettingsUtils.getToggleState(context, "air_view_toggle") != 1) {
                            LogUtils.d(FlashBackManager.TAG, "mBinder onTransact enable feature for exp region default!");
                            Context context2 = FlashBackManager.mContext;
                            ConfigurationManager.setFeatureEnable(context2 != null ? context2 : null, true);
                        }
                    }
                }
                if (!flashBackModule.getFeatureEnable()) {
                    LogUtils.d(FlashBackManager.TAG, "mBinder onTransact feature not enabled just return!");
                    return false;
                }
                if (FlashBackManager.INSTANCE.onTransactResult(i, parcel, parcel2, i2)) {
                    return super.onTransact(i, parcel, parcel2, i2);
                }
                return false;
            }

            @Override // com.oplus.flashbacksdk.IViewsService
            public boolean requestFocus(IViewsSession iViewsSession) {
                LogUtils.d(FlashBackManager.TAG, "mBinder requestFocus session = " + iViewsSession);
                FlashBackManager flashBackManager2 = FlashBackManager.INSTANCE;
                flashBackManager2.getClass();
                IBinder iBinderAsBinder = iViewsSession.asBinder();
                FlashViewsImpl flashViewsImpl = (FlashViewsImpl) flashBackManager2.getElement(iBinderAsBinder);
                if (flashViewsImpl == null) {
                    return false;
                }
                if (RateLimiterManager.INSTANCE.canAcquire(iBinderAsBinder, Repository.FUNC_REQUEST_FOCUS, flashViewsImpl.getAppName())) {
                    StringBuilder sbM = TileLifecycleManager$$ExternalSyntheticOutline0.m(iBinderAsBinder, "requestFocus(", ") for ");
                    sbM.append(Binder.getCallingUid());
                    sbM.append(" packageName : ");
                    sbM.append(iViewsSession.getPackageName());
                    LogUtils.d(FlashBackManager.TAG, sbM.toString());
                    flashViewsImpl.requestFocus();
                    return false;
                }
                StringBuilder sbM2 = TileLifecycleManager$$ExternalSyntheticOutline0.m(iBinderAsBinder, "requestFocus(", ") for ");
                sbM2.append(Binder.getCallingUid());
                sbM2.append(" packageName : ");
                sbM2.append(iViewsSession.getPackageName());
                sbM2.append(" discard for rate limit.");
                LogUtils.d(FlashBackManager.TAG, sbM2.toString());
                return false;
            }

            @Override // com.oplus.flashbacksdk.IViewsService
            public void setData(IViewsSession iViewsSession, Bundle bundle) {
                LogUtils.d(FlashBackManager.TAG, "mBinder setData data = " + bundle + " , session = " + iViewsSession);
                FlashBackManager flashBackManager2 = FlashBackManager.INSTANCE;
                flashBackManager2.getClass();
                IBinder iBinderAsBinder = iViewsSession.asBinder();
                LogUtils.d(FlashBackManager.TAG, "setData " + bundle + " for " + Binder.getCallingUid() + " packageName : " + iViewsSession.getPackageName());
                FlashViewsImpl flashViewsImpl = (FlashViewsImpl) flashBackManager2.getElement(iBinderAsBinder);
                if (flashViewsImpl != null) {
                    flashViewsImpl.setData(bundle);
                }
            }

            @Override // com.oplus.flashbacksdk.IViewsService
            public void setReturnActivity(IViewsSession iViewsSession, Intent intent) {
                LogUtils.d(FlashBackManager.TAG, "mBinder setReturnActivity intent = " + intent + " , session = " + iViewsSession);
                FlashBackManager flashBackManager2 = FlashBackManager.INSTANCE;
                flashBackManager2.getClass();
                IBinder iBinderAsBinder = iViewsSession.asBinder();
                FlashViewsImpl flashViewsImpl = (FlashViewsImpl) flashBackManager2.getElement(iBinderAsBinder);
                if (flashViewsImpl != null) {
                    if (!RateLimiterManager.INSTANCE.canAcquire(iBinderAsBinder, "activity", flashViewsImpl.getAppName())) {
                        LogUtils.d(FlashBackManager.TAG, "setReturnActivity " + intent + " for " + Binder.getCallingUid() + " packageName : " + iViewsSession.getPackageName() + " discard for rate limit.");
                        return;
                    }
                    ComponentName component = intent.getComponent();
                    String packageName = component != null ? component.getPackageName() : null;
                    LogUtils.d(FlashBackManager.TAG, "setReturnActivity " + intent + " for " + Binder.getCallingUid() + " packageName : " + iViewsSession.getPackageName() + " linkedName : " + packageName);
                    if (packageName != null && !ConfigurationManager.isSupportFlashViews(packageName) && ConfigurationManager.PACKAGENAME_AIRVIEW.equals(iViewsSession.getPackageName())) {
                        LogUtils.d(FlashBackManager.TAG, "destroy view because " + packageName + " is not support");
                        flashBackManager2.destroyInternal(iViewsSession);
                        return;
                    }
                    FlashViewsImpl flashViewsImpl2 = (FlashViewsImpl) flashBackManager2.getElement(iBinderAsBinder);
                    if (Intrinsics.areEqual(flashViewsImpl2 != null ? flashViewsImpl2.getAppName() : null, ConfigurationManager.PACKAGENAME_AIRVIEW)) {
                        FlashBackManager$$ExternalSyntheticLambda0 flashBackManager$$ExternalSyntheticLambda0 = new FlashBackManager$$ExternalSyntheticLambda0();
                        flashBackManager$$ExternalSyntheticLambda0.f$0 = packageName;
                        VarHandle.storeStoreFence();
                        flashBackManager2.forAllElementsWithRemove(flashBackManager$$ExternalSyntheticLambda0);
                    }
                    flashViewsImpl.setReturnActivity(intent);
                }
            }

            @Override // com.oplus.flashbacksdk.IViewsService
            public void showViews(IViewsSession iViewsSession) {
                LogUtils.d(FlashBackManager.TAG, "mBinder showViews session = " + iViewsSession);
                FlashBackManager flashBackManager2 = FlashBackManager.INSTANCE;
                flashBackManager2.getClass();
                IBinder iBinderAsBinder = iViewsSession.asBinder();
                FlashViewsImpl flashViewsImpl = (FlashViewsImpl) flashBackManager2.getElement(iBinderAsBinder);
                if (flashViewsImpl != null) {
                    if (!RateLimiterManager.INSTANCE.canAcquire(iBinderAsBinder, Repository.FUNC_SHOWVIEWS, flashViewsImpl.getAppName())) {
                        StringBuilder sbM = TileLifecycleManager$$ExternalSyntheticOutline0.m(iBinderAsBinder, "showViews(", ") for ");
                        sbM.append(Binder.getCallingUid());
                        sbM.append(" packageName : ");
                        sbM.append(iViewsSession.getPackageName());
                        sbM.append(" discard for rate limit.");
                        LogUtils.d(FlashBackManager.TAG, sbM.toString());
                        return;
                    }
                    StringBuilder sbM2 = TileLifecycleManager$$ExternalSyntheticOutline0.m(iBinderAsBinder, "showViews(", ") for ");
                    sbM2.append(Binder.getCallingUid());
                    sbM2.append(" packageName : ");
                    sbM2.append(iViewsSession.getPackageName());
                    LogUtils.d(FlashBackManager.TAG, sbM2.toString());
                    synchronized (flashViewsImpl) {
                        if (!flashViewsImpl.mInForeground) {
                            flashViewsImpl.showLocked(FlashViewsImpl.REASON_APP_REQUEST);
                        }
                    }
                }
            }
        };
        DumpHelper.registerDumper("client", flashBackManager);
        FlashBackManager$$ExternalSyntheticLambda2 flashBackManager$$ExternalSyntheticLambda2 = new FlashBackManager$$ExternalSyntheticLambda2(0);
        synchronized (TaskHandler.QUEUE_LOCK) {
            TaskHandler.TASK_QUEUE.add(flashBackManager$$ExternalSyntheticLambda2);
        }
        taskHandler.sendEmptyMessage(100);
    }

    public static final void access$addViewsInternal(FlashBackManager flashBackManager, IViewsSession iViewsSession, Bundle bundle) {
        flashBackManager.getClass();
        int callingUid = Binder.getCallingUid();
        String packageName = iViewsSession.getPackageName();
        Context context = mContext;
        if (context == null) {
            context = null;
        }
        String appName = SettingsUtils.getAppName(Binder.getCallingPid(), context);
        LogUtils.d(TAG, "addViews trulyCaller : " + appName + ", appName : " + packageName);
        if (!ConfigurationManager.isSupportFlashViews(packageName)) {
            LogUtils.d(TAG, "addViews abort for " + callingUid + ':' + packageName + " is not support.");
            return;
        }
        Context context2 = mContext;
        if (context2 == null) {
            context2 = null;
        }
        if (!SettingsUtils.isValidCaller(context2, appName)) {
            LogUtils.e(TAG, "addViews abort for invalid caller : " + appName);
            return;
        }
        IBinder iBinderAsBinder = iViewsSession.asBinder();
        if (!RateLimiterManager.INSTANCE.canAcquireForAddViews(packageName)) {
            LogUtils.d(TAG, "addViews(" + iBinderAsBinder + ", " + bundle + ") for " + callingUid + ':' + packageName + " discard for rate limit.");
            return;
        }
        LogUtils.d(TAG, "addViews(" + iBinderAsBinder + ", " + bundle + ") for " + callingUid + ':' + packageName);
        if (bundle == null) {
            LogUtils.d(FlashViewsService.TAG, "app(" + callingUid + ':' + packageName + ") addViews bundle is null");
            return;
        }
        bundle.setClassLoader(FlashViews.class.getClassLoader());
        FlashViews flashViews = (FlashViews) bundle.getParcelable("FlashViews");
        if (flashViews == null) {
            LogUtils.e(FlashViewsService.TAG, "FlashViews is null when app(" + callingUid + ':' + packageName + ") addViews for session: " + iViewsSession);
            return;
        }
        MonitorManager.getInstance().removeToken(iBinderAsBinder);
        FlashBackManager flashBackManager2 = INSTANCE;
        flashBackManager2.getClass();
        LogUtils.d(TAG, "destroyCurrentFlashViewsIfNeeded(" + iBinderAsBinder + ", " + callingUid + ')');
        FlashViewsImpl flashViewsImpl = (FlashViewsImpl) flashBackManager2.removeElement(iBinderAsBinder);
        if (flashViewsImpl != null) {
            flashViewsImpl.destroy(FlashViewsImpl.REASON_SAME_VIEW, true);
        }
        FlashBackManager$$ExternalSyntheticLambda8 flashBackManager$$ExternalSyntheticLambda8 = new FlashBackManager$$ExternalSyntheticLambda8();
        flashBackManager$$ExternalSyntheticLambda8.f$0 = callingUid;
        VarHandle.storeStoreFence();
        flashBackManager2.forAllElementsWithRemove(flashBackManager$$ExternalSyntheticLambda8);
        Context context3 = mContext;
        flashBackManager2.addElement(iBinderAsBinder, new FlashViewsImpl(context3 != null ? context3 : null, iViewsSession, flashViews));
        mFinalizeThread.pause(false);
        Handler handler = BgHandlerThread.getInstance().getHandler();
        FlashBackManager$$ExternalSyntheticLambda3 flashBackManager$$ExternalSyntheticLambda3 = new FlashBackManager$$ExternalSyntheticLambda3();
        flashBackManager$$ExternalSyntheticLambda3.f$0 = iBinderAsBinder;
        VarHandle.storeStoreFence();
        handler.postDelayed(flashBackManager$$ExternalSyntheticLambda3, 500L);
    }

    public static final void access$applyViewActionInternal(FlashBackManager flashBackManager, IViewsSession iViewsSession, Bundle bundle) {
        Object objValueOf;
        flashBackManager.getClass();
        int callingUid = Binder.getCallingUid();
        IBinder iBinderAsBinder = iViewsSession.asBinder();
        FlashViewsImpl flashViewsImpl = (FlashViewsImpl) flashBackManager.getElement(iBinderAsBinder);
        if (flashViewsImpl != null) {
            if (!RateLimiterManager.INSTANCE.canAcquire(iBinderAsBinder, "action", flashViewsImpl.getAppName())) {
                LogUtils.d(TAG, "applyViewAction(" + iBinderAsBinder + ") for " + callingUid + " packageName : " + iViewsSession.getPackageName() + " discard for rate limit.");
                return;
            }
            LogUtils.d(TAG, "applyViewAction(" + iBinderAsBinder + ", " + bundle + ") for " + callingUid + " packageName : " + iViewsSession.getPackageName());
            if (bundle != null) {
                bundle.setClassLoader(FlashViewsManager.Companion.ViewAction.class.getClassLoader());
                FlashViewsManager.Companion.ViewAction viewAction = (FlashViewsManager.Companion.ViewAction) bundle.getParcelable(FlashViewsManager.KEY_VIEWACTION);
                if (viewAction != null) {
                    Handler handler = mUiHandler;
                    FlashBackManager$$ExternalSyntheticLambda4 flashBackManager$$ExternalSyntheticLambda4 = new FlashBackManager$$ExternalSyntheticLambda4();
                    flashBackManager$$ExternalSyntheticLambda4.f$0 = flashViewsImpl;
                    flashBackManager$$ExternalSyntheticLambda4.f$1 = viewAction;
                    VarHandle.storeStoreFence();
                    objValueOf = Boolean.valueOf(handler.post(flashBackManager$$ExternalSyntheticLambda4));
                } else {
                    StringBuilder sbM = ListPopupWindow$$ExternalSyntheticOutline0.m(callingUid, "app(", ") packageName : ");
                    sbM.append(iViewsSession.getPackageName());
                    sbM.append(" applyViewAction failed for viewAction is ");
                    sbM.append(viewAction);
                    LogUtils.d(FlashViewsService.TAG, sbM.toString());
                    objValueOf = Unit.INSTANCE;
                }
            } else {
                objValueOf = null;
            }
            if (objValueOf != null) {
                return;
            }
        }
        LogUtils.d(TAG, "applyViewActionInternal(" + iBinderAsBinder + ") for " + callingUid + " packageName : " + iViewsSession.getPackageName() + " but no session?");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final ViewState getViewStateFromView(View view) {
        Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        FlashBackManager flashBackManager = INSTANCE;
        FlashBackManager$$ExternalSyntheticLambda1 flashBackManager$$ExternalSyntheticLambda1 = new FlashBackManager$$ExternalSyntheticLambda1();
        flashBackManager$$ExternalSyntheticLambda1.f$0 = view;
        flashBackManager$$ExternalSyntheticLambda1.f$1 = ref$ObjectRef;
        VarHandle.storeStoreFence();
        flashBackManager.forAllElements(flashBackManager$$ExternalSyntheticLambda1);
        return (ViewState) ref$ObjectRef.element;
    }

    public final void clientBinderDeath(IViewsSession iViewsSession) {
        IBinder iBinderAsBinder = iViewsSession.asBinder();
        if (((FlashViewsImpl) getElement(iBinderAsBinder)) != null) {
            LogUtils.d(TAG, "clientBinderDeath " + iBinderAsBinder);
        }
    }

    public final void destroyInternal(IViewsSession iViewsSession) {
        IBinder iBinderAsBinder = iViewsSession.asBinder();
        FlashViewsImpl flashViewsImpl = (FlashViewsImpl) getElement(iBinderAsBinder);
        Unit unit = null;
        if (flashViewsImpl != null) {
            if (!RateLimiterManager.INSTANCE.canAcquire(iBinderAsBinder, "destroy", flashViewsImpl.getAppName())) {
                StringBuilder sbM = TileLifecycleManager$$ExternalSyntheticOutline0.m(iBinderAsBinder, "destroy(", ") for ");
                sbM.append(Binder.getCallingUid());
                sbM.append(" packageName : ");
                sbM.append(iViewsSession.getPackageName());
                sbM.append(" discard for rate limit.");
                LogUtils.d(TAG, sbM.toString());
                return;
            }
            StringBuilder sbM2 = TileLifecycleManager$$ExternalSyntheticOutline0.m(iBinderAsBinder, "destroy(", ") for ");
            sbM2.append(Binder.getCallingUid());
            sbM2.append(" packageName : ");
            sbM2.append(iViewsSession.getPackageName());
            LogUtils.d(TAG, sbM2.toString());
            MonitorManager.getInstance().removeToken(iBinderAsBinder);
            FlashViewsImpl flashViewsImpl2 = (FlashViewsImpl) INSTANCE.removeElement(iBinderAsBinder);
            if (flashViewsImpl2 != null) {
                flashViewsImpl2.destroy(FlashViewsImpl.REASON_APP_REQUEST, true);
                unit = Unit.INSTANCE;
            }
        }
        if (unit == null) {
            StringBuilder sbM3 = TileLifecycleManager$$ExternalSyntheticOutline0.m(iBinderAsBinder, "destroy(", ") for ");
            sbM3.append(Binder.getCallingUid());
            sbM3.append(" packageName : ");
            sbM3.append(iViewsSession.getPackageName());
            sbM3.append(" but no session!");
            LogUtils.d(TAG, sbM3.toString());
        }
    }

    @Override // com.oplus.flashback.utils.IDumper
    public void dump(PrintWriter printWriter, String... strArr) throws NumberFormatException {
        int i = 1;
        if (strArr.length != 0 && strArr.length != 1) {
            if (strArr.length == 3) {
                String str = strArr[1];
                if (Intrinsics.areEqual(str, "ft")) {
                    long j = Long.parseLong(strArr[2]);
                    TimeUnit timeUnit = TimeUnit.SECONDS;
                    mFinalizeTimeout = TimeUnit.NANOSECONDS.convert(j, timeUnit);
                    mFinalizeThread.setCycleTime(TimeUnit.MILLISECONDS.convert(j, timeUnit));
                    return;
                }
                if (Intrinsics.areEqual(str, "requestFocus")) {
                    Ref$IntRef ref$IntRef = new Ref$IntRef();
                    int i2 = Integer.parseInt(strArr[2]);
                    ref$IntRef.element = i2;
                    if (i2 > getSize()) {
                        printWriter.println("Error: current client's only have " + getSize());
                        return;
                    } else {
                        FlashBackManager$$ExternalSyntheticLambda6 flashBackManager$$ExternalSyntheticLambda6 = new FlashBackManager$$ExternalSyntheticLambda6(0);
                        flashBackManager$$ExternalSyntheticLambda6.f$0 = ref$IntRef;
                        VarHandle.storeStoreFence();
                        forAllElements(flashBackManager$$ExternalSyntheticLambda6);
                    }
                }
            }
            help(printWriter);
            return;
        }
        printWriter.println("FlashBackManager:");
        TaskHandler taskHandler = mFinalizeThread;
        taskHandler.getClass();
        printWriter.println("  TaskThread name:" + taskHandler.mQueueName);
        StringBuilder sbM = OplusLockIconView$$ExternalSyntheticOutline0.m(new StringBuilder("  Pausing="), taskHandler.mPausing, printWriter, "  CycleTime=");
        sbM.append(taskHandler.mCycleTimeInMs);
        sbM.append("ms");
        printWriter.println(sbM.toString());
        synchronized (TaskHandler.QUEUE_LOCK) {
            printWriter.println("  task size=" + ((ArrayList) TaskHandler.TASK_QUEUE).size());
        }
        printWriter.println(" FinalizeTimeout=" + (mFinalizeTimeout / 60000000000L) + ScreenBrightnessDisplayManagerRepository.TABLE_COLUMN_MIN);
        StringBuilder sb = new StringBuilder(" client size=");
        sb.append(getSize());
        printWriter.println(sb.toString());
        FlashBackManager$$ExternalSyntheticLambda6 flashBackManager$$ExternalSyntheticLambda62 = new FlashBackManager$$ExternalSyntheticLambda6(i);
        flashBackManager$$ExternalSyntheticLambda62.f$0 = printWriter;
        VarHandle.storeStoreFence();
        forAllElements(flashBackManager$$ExternalSyntheticLambda62);
    }

    public final IBinder getViewsService() {
        return mBinder;
    }

    @Override // com.oplus.flashback.utils.IDumper
    public void help(PrintWriter printWriter) {
        BiometricMessageDeferral$$ExternalSyntheticOutline0.m(printWriter, "FlashBackManager client:", "1. adb shell dumpsys activity service FlashViewsService client", "2. adb shell dumpsys activity service FlashViewsService client ft 10 // set recycle timeout as 10s", "3. adb shell dumpsys activity service FlashViewsService client requestFocus 0/1/2...");
    }

    @Override // com.oplus.flashback.observer.IAppSwitchCallback
    public void onAppEnter(String str, int i) {
        if (ConfigurationManager.mDebugShowInForeground) {
            return;
        }
        FlashBackManager$$ExternalSyntheticLambda5 flashBackManager$$ExternalSyntheticLambda5 = new FlashBackManager$$ExternalSyntheticLambda5(1);
        flashBackManager$$ExternalSyntheticLambda5.f$0 = str;
        flashBackManager$$ExternalSyntheticLambda5.f$1 = i;
        VarHandle.storeStoreFence();
        forAllElements(flashBackManager$$ExternalSyntheticLambda5);
    }

    @Override // com.oplus.flashback.observer.IAppSwitchCallback
    public void onAppExit(String str, int i) {
        if (ConfigurationManager.mDebugShowInForeground) {
            return;
        }
        FlashBackManager$$ExternalSyntheticLambda5 flashBackManager$$ExternalSyntheticLambda5 = new FlashBackManager$$ExternalSyntheticLambda5(0);
        flashBackManager$$ExternalSyntheticLambda5.f$0 = str;
        flashBackManager$$ExternalSyntheticLambda5.f$1 = i;
        VarHandle.storeStoreFence();
        forAllElements(flashBackManager$$ExternalSyntheticLambda5);
    }

    public final void onServiceCreated(Context context) {
        mContext = context;
        AppSwitchObserver.INSTANCE.getClass();
        TaskSwitchObserver.INSTANCE.registerAppSwitchCallback(this);
        ZoomWindowObserver.INSTANCE.registerZoomWindowObserver();
        ContentResolver contentResolver = context.getContentResolver();
        int i = Settings.Secure.getInt(contentResolver, "flash_views_for_airview_enable", 0);
        if (i != 1) {
            LogUtils.d("SettingsUtils", "handleFlashViewsEnableChanged " + i + " -> 1");
            Settings.Secure.putInt(contentResolver, "flash_views_for_airview_enable", 1);
        }
        int i2 = Settings.Secure.getInt(contentResolver, "flash_views_msg_for_airview_enable", 0);
        if (i2 != 1) {
            LogUtils.d("SettingsUtils", "handleFlashViewsMsgEnableChanged " + i2 + " -> 1");
            Settings.Secure.putInt(contentResolver, "flash_views_msg_for_airview_enable", 1);
        }
        int i3 = Settings.Secure.getInt(contentResolver, "flash_views_for_airview_set", 1);
        if (i3 != 0) {
            LogUtils.d("SettingsUtils", "checkFlashViewsSet " + i3 + " -> 0");
            Settings.Secure.putInt(contentResolver, "flash_views_for_airview_set", 0);
        }
        int i4 = Settings.Secure.getInt(contentResolver, "flash_views_for_airview_show", 1);
        if (i4 != 0) {
            LogUtils.d("SettingsUtils", "checkFlashViewsShowAirView " + i4 + " -> 0");
            Settings.Secure.putInt(contentResolver, "flash_views_for_airview_show", 0);
        }
    }

    public final boolean onTransactResult(int i, Parcel parcel, Parcel parcel2, int i2) {
        return true;
    }
}

package com.oplus.flashback.model.data;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.RemoteException;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import com.android.systemui.R;
import com.oplus.flashback.base.BgHandlerThread;
import com.oplus.flashback.manager.ConfigurationManager;
import com.oplus.flashback.manager.ConfigurationManager$$ExternalSyntheticOutline0;
import com.oplus.flashback.manager.DisplayConfigurationManager;
import com.oplus.flashback.manager.FlashBackManager;
import com.oplus.flashback.manager.OplusTrackManager;
import com.oplus.flashback.manager.panel.FlashViewsWindowManager;
import com.oplus.flashback.monitor.MonitorManager;
import com.oplus.flashback.monitor.MonitorManager$$ExternalSyntheticLambda3;
import com.oplus.flashback.observer.AppSwitchObserver;
import com.oplus.flashback.observer.TaskSwitchObserver;
import com.oplus.flashback.observer.ZoomWindowObserver;
import com.oplus.flashback.ratelimit.RateLimiterManager;
import com.oplus.flashback.utils.LogUtils;
import com.oplus.flashbacksdk.FlashViews;
import com.oplus.flashbacksdk.FlashViewsManager;
import com.oplus.flashbacksdk.IViewsSession;
import com.oplus.pantanal.seedling.util.SeedlingTool;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class FlashViewsImpl {
    public static final Companion Companion = new Companion();
    public static final String REASON_APP_REQUEST = "app-request";
    public static final String REASON_BINDER_DIED = "binder-died";
    public static final String REASON_FINALIZE = "by-finalize";
    public static final String REASON_FORE_SWITCH = "fore-switch";
    public static final String REASON_ONLY_A_VIEW = "only-a-view";
    public static final String REASON_PANEL_REMOVE = "panel-remove";
    public static final String REASON_SAME_VIEW = "same-view";
    public static final String REASON_SETTINGS = "by-settings";
    public static final String TAG = "FlashViewsImpl";
    private final FlashViews flashViews;
    private final Context mContext;
    public boolean mInForeground;
    public final boolean mIsSupportSeedling;
    public long mLastUpdateTime = -1;
    private ClientDeathRecipient mServiceDeathRecipient;
    public final ViewState mViewState;
    private final IViewsSession viewsSession;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class ClientDeathRecipient implements IBinder.DeathRecipient {
        public /* synthetic */ FlashViewsImpl this$0;

        @Override // android.os.IBinder.DeathRecipient
        public final void binderDied() {
            FlashViewsImpl flashViewsImpl = this.this$0;
            ViewState viewState = flashViewsImpl.mViewState;
            if (viewState == null) {
                viewState = null;
            }
            LogUtils.d(FlashViewsImpl.TAG, "binderDied destroy " + viewState + " for " + flashViewsImpl.getAppUid());
            FlashBackManager.INSTANCE.clientBinderDeath(flashViewsImpl.getViewsSession());
            FlashViewsWindowManager.getInstance(flashViewsImpl.mContext).destroy(viewState, FlashViewsImpl.REASON_BINDER_DIED);
            flashViewsImpl.destroy(FlashViewsImpl.REASON_BINDER_DIED, true);
            MonitorManager monitorManager = MonitorManager.getInstance();
            IViewsSession viewsSession = this.this$0.getViewsSession();
            synchronized (monitorManager.mMessageMap) {
                try {
                    if (LogUtils.DEBUG_ALL || LogUtils.DEBUG_MONITOR) {
                        LogUtils.d("MonitorManager", "clientBinderDeath: " + viewsSession + " token: " + viewsSession.asBinder());
                    }
                    monitorManager.mMessageMap.remove(viewsSession.asBinder());
                } catch (Throwable th) {
                    throw th;
                }
            }
            RateLimiterManager.INSTANCE.clearRecord(this.this$0.getViewsSession().asBinder());
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public static final Integer access$selectView(Companion companion, int i) {
            companion.getClass();
            switch (i) {
                case 0:
                    return Integer.valueOf(R.id.btn_left);
                case 1:
                    return Integer.valueOf(R.id.btn_center);
                case 2:
                    return Integer.valueOf(R.id.btn_right);
                case 3:
                    return Integer.valueOf(R.id.iv_small);
                case 4:
                    return Integer.valueOf(R.id.iv_large);
                case 5:
                    return Integer.valueOf(R.id.tv_title);
                case 6:
                    return Integer.valueOf(R.id.tv_content);
                case 7:
                    return Integer.valueOf(R.id.view_background);
                default:
                    return null;
            }
        }
    }

    public static void $r8$lambda$uwtvfg8QQ30R88TPghrumfAF2qA(FlashViewsManager.OnClickAction onClickAction, FlashViewsImpl flashViewsImpl) {
        if (LogUtils.DEBUG_ALL || LogUtils.DEBUG_ACTION || LogUtils.DEBUG_VIEW_CLICK) {
            LogUtils.e(TAG, "view onLongClick for " + onClickAction + ' ' + FlashViewsManager.Companion.convertToName(onClickAction.getId()) + '.');
        }
        try {
            flashViewsImpl.viewsSession.onClick(onClickAction.getId());
        } catch (Exception e) {
            LogUtils.e(TAG, "onClick exception: " + e);
        }
    }

    public static void $r8$lambda$w8J9z84enFjgUG8b5BJG5rqQDzk(FlashViewsManager.OnClickAction onClickAction, FlashViewsImpl flashViewsImpl, View view) {
        if (view != null) {
            if (LogUtils.DEBUG_ALL || LogUtils.DEBUG_ACTION || LogUtils.DEBUG_VIEW_CLICK) {
                LogUtils.i(TAG, "view onClick for " + onClickAction + ' ' + FlashViewsManager.Companion.convertToName(onClickAction.getId()) + '.');
            }
            try {
                flashViewsImpl.viewsSession.onClick(onClickAction.getId());
            } catch (Exception e) {
                LogUtils.e(TAG, "onClick exception: " + e);
            }
            OplusTrackManager.trackClickEvent(flashViewsImpl.getAppName(), String.valueOf(onClickAction.getId()));
        }
    }

    public FlashViewsImpl(Context context, IViewsSession iViewsSession, FlashViews flashViews) throws RemoteException {
        int i;
        this.mContext = context;
        this.viewsSession = iViewsSession;
        this.flashViews = flashViews;
        context.getPackageName().equals(flashViews.getApplicationInfo().packageName);
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        Companion companion = Companion;
        int layoutId = flashViews.getLayoutId();
        companion.getClass();
        if (layoutId != 0) {
            switch (layoutId) {
                case 2:
                    i = R.layout.fb_layout_button;
                    break;
                case 3:
                    i = R.layout.fb_layout_button_two;
                    break;
                case 4:
                    i = R.layout.fb_layout_image_button_three;
                    break;
                case 5:
                    i = R.layout.fb_layout_image_button_two;
                    break;
                case 6:
                    i = R.layout.fb_layout_media;
                    break;
                case 7:
                    i = R.layout.fb_layout_media_with_button;
                    break;
                case 8:
                    i = R.layout.fb_layout_media_with_image;
                    break;
                default:
                    i = R.layout.fb_layout_default;
                    break;
            }
        } else {
            i = R.layout.fb_layout_simple;
        }
        View viewInflate = layoutInflaterFrom.inflate(i, (ViewGroup) null, false);
        viewInflate.setLayoutDirection(DisplayConfigurationManager.getLayoutDirection());
        Intent launchIntentForPackage = context.getPackageManager().getLaunchIntentForPackage(getAppName());
        if (launchIntentForPackage != null) {
            launchIntentForPackage.setPackage(null);
        }
        if (launchIntentForPackage != null) {
            launchIntentForPackage.addFlags(270532608);
        }
        String appName = getAppName();
        int layoutId2 = flashViews.getLayoutId();
        ViewState viewState = new ViewState();
        viewState.packageName = appName;
        viewState.view = viewInflate;
        viewState.layoutId = layoutId2;
        viewState.intent = launchIntentForPackage;
        viewState.state = 0;
        viewState.isTop = false;
        VarHandle.storeStoreFence();
        this.mViewState = viewState;
        if (!Intrinsics.areEqual(getAppName(), ConfigurationManager.PACKAGENAME_AIRVIEW)) {
            setAppIcon(viewInflate);
        }
        ClientDeathRecipient clientDeathRecipient = new ClientDeathRecipient();
        clientDeathRecipient.this$0 = this;
        VarHandle.storeStoreFence();
        this.mServiceDeathRecipient = clientDeathRecipient;
        LogUtils.d(TAG, "init linkToDeath with " + this.mServiceDeathRecipient);
        iViewsSession.asBinder().linkToDeath(this.mServiceDeathRecipient, 0);
        AppSwitchObserver.INSTANCE.getClass();
        this.mInForeground = TaskSwitchObserver.isFront(getAppName()) || ZoomWindowObserver.isShowZoomWindow(getAppName());
        updateTimeLocked();
        if (ConfigurationManager.PACKAGENAME_MINIMAP.equals(getAppName())) {
            MonitorManager monitorManager = MonitorManager.getInstance();
            LogUtils.d("MonitorManager", "maySynSwitchStateForAutoNavi mAutoNaviObserverRegistered: " + monitorManager.mAutoNaviObserverRegistered + " isMasterSwitchReliable: " + monitorManager.isMasterSwitchReliable + " isDomainSwitchReliable : " + monitorManager.isDomainSwitchReliable);
            if (monitorManager.mAutoNaviObserverRegistered) {
                if (!monitorManager.isMasterSwitchReliable) {
                    Handler handler = BgHandlerThread.getInstance().getHandler();
                    MonitorManager$$ExternalSyntheticLambda3 monitorManager$$ExternalSyntheticLambda3 = new MonitorManager$$ExternalSyntheticLambda3(0);
                    monitorManager$$ExternalSyntheticLambda3.f$0 = monitorManager;
                    VarHandle.storeStoreFence();
                    handler.post(monitorManager$$ExternalSyntheticLambda3);
                }
                if (!monitorManager.isDomainSwitchReliable) {
                    Handler handler2 = BgHandlerThread.getInstance().getHandler();
                    MonitorManager$$ExternalSyntheticLambda3 monitorManager$$ExternalSyntheticLambda32 = new MonitorManager$$ExternalSyntheticLambda3(1);
                    monitorManager$$ExternalSyntheticLambda32.f$0 = monitorManager;
                    VarHandle.storeStoreFence();
                    handler2.post(monitorManager$$ExternalSyntheticLambda32);
                }
            } else {
                monitorManager.registerAndQuerySwitchStateForAutoNavi();
            }
        }
        if (MonitorManager.getInstance().isSeedlingSupportReliable) {
            boolean z = MonitorManager.getInstance().supportSeedling;
            this.mIsSupportSeedling = z;
            ConfigurationManager$$ExternalSyntheticOutline0.m("init reliable supportSeedling ", TAG, z);
        } else {
            boolean zIsSupportSeedlingCard = SeedlingTool.isSupportSeedlingCard(context);
            this.mIsSupportSeedling = zIsSupportSeedlingCard;
            MonitorManager.getInstance().setSupportSeedling(zIsSupportSeedlingCard);
            LogUtils.d(TAG, "init SeedlingTool supportSeedling " + zIsSupportSeedlingCard);
        }
    }

    private final void setAppIcon(View view) {
        try {
            ImageView imageView = (ImageView) view.findViewById(R.id.iv_small);
            LogUtils.d(TAG, "setAppIcon icon = " + imageView);
            imageView.setImageDrawable(this.mContext.getPackageManager().getPackageInfo(getLinkedAppName(), 0).applicationInfo.loadIcon(this.mContext.getPackageManager()));
        } catch (Exception e) {
            LogUtils.d(TAG, "Set icon fail! \n" + e.getMessage());
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:170:0x040d A[PHI: r11
  0x040d: PHI (r11v28 boolean) = (r11v27 boolean), (r11v27 boolean), (r11v30 boolean), (r11v31 boolean), (r11v33 boolean), (r11v34 boolean) binds: [B:188:0x0443, B:180:0x0431, B:169:0x040b, B:159:0x03e9, B:144:0x03af, B:136:0x039c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:73:0x027f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void applyViewAction(com.oplus.flashbacksdk.FlashViewsManager.Companion.ViewAction r21) throws org.json.JSONException, android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 1170
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.flashback.model.data.FlashViewsImpl.applyViewAction(com.oplus.flashbacksdk.FlashViewsManager$Companion$ViewAction):void");
    }

    public final synchronized void destroy(String str, boolean z) {
        destroyLocked(str, z);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0052  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void destroyLocked(java.lang.String r6, boolean r7) throws org.json.JSONException {
        /*
            r5 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "destroy "
            r0.<init>(r1)
            r1 = 0
            com.oplus.flashback.model.data.ViewState r2 = r5.mViewState
            if (r2 != 0) goto Le
            r3 = r1
            goto Lf
        Le:
            r3 = r2
        Lf:
            android.view.View r3 = r3.view
            r0.append(r3)
            java.lang.String r3 = " for "
            r0.append(r3)
            int r3 = r5.getAppUid()
            r0.append(r3)
            java.lang.String r3 = ", reason="
            r0.append(r3)
            r0.append(r6)
            java.lang.String r3 = " isSupportSeedlingCard="
            r0.append(r3)
            boolean r3 = r5.mIsSupportSeedling
            r0.append(r3)
            java.lang.String r0 = r0.toString()
            java.lang.String r4 = "FlashViewsImpl"
            com.oplus.flashback.utils.LogUtils.d(r4, r0)
            if (r7 == 0) goto L60
            com.oplus.flashbacksdk.FlashViews r7 = r5.flashViews
            int r7 = r7.getTarget()
            r7 = r7 & 1
            if (r7 == 0) goto L60
            if (r3 == 0) goto L52
            com.oplus.flashback.manager.FlavorsHelper r7 = com.oplus.flashback.manager.FlavorsHelper.INSTANCE
            r7.getClass()
            boolean r7 = com.oplus.flashback.manager.FlavorsHelper.isExpRegion
            if (r7 == 0) goto L60
        L52:
            android.content.Context r7 = r5.mContext
            com.oplus.flashback.manager.panel.FlashViewsWindowManager r7 = com.oplus.flashback.manager.panel.FlashViewsWindowManager.getInstance(r7)
            if (r2 != 0) goto L5c
            r0 = r1
            goto L5d
        L5c:
            r0 = r2
        L5d:
            r7.destroy(r0, r6)
        L60:
            if (r2 != 0) goto L64
            r7 = r1
            goto L65
        L64:
            r7 = r2
        L65:
            r0 = 4
            r7.setState(r0, r6)
            com.oplus.flashback.monitor.MonitorManager r6 = com.oplus.flashback.monitor.MonitorManager.getInstance()
            r7 = 7
            r6.sendViewEvent(r5, r7)
            if (r2 != 0) goto L74
            goto L75
        L74:
            r1 = r2
        L75:
            java.lang.String r6 = r1.getLinkedAppName()
            r7 = 0
            com.oplus.flashback.utils.FlashViewHelper.setAppKeepAlive(r6, r7)
            com.oplus.flashback.ratelimit.RateLimiterManager r6 = com.oplus.flashback.ratelimit.RateLimiterManager.INSTANCE
            com.oplus.flashbacksdk.IViewsSession r0 = r5.viewsSession
            android.os.IBinder r0 = r0.asBinder()
            r6.clearRecord(r0)
            com.oplus.flashbacksdk.IViewsSession r6 = r5.viewsSession     // Catch: java.lang.Exception -> L8e
            r6.destroy()     // Catch: java.lang.Exception -> L8e
            goto La0
        L8e:
            r6 = move-exception
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "destroy exception: "
            r0.<init>(r1)
            r0.append(r6)
            java.lang.String r6 = r0.toString()
            com.oplus.flashback.utils.LogUtils.e(r4, r6)
        La0:
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            java.lang.String r0 = "destroy unlinkToDeath with "
            r6.<init>(r0)
            com.oplus.flashback.model.data.FlashViewsImpl$ClientDeathRecipient r0 = r5.mServiceDeathRecipient
            r6.append(r0)
            java.lang.String r6 = r6.toString()
            com.oplus.flashback.utils.LogUtils.d(r4, r6)
            com.oplus.flashback.monitor.MonitorManager r6 = com.oplus.flashback.monitor.MonitorManager.getInstance()
            com.oplus.flashbacksdk.IViewsSession r0 = r5.viewsSession
            android.os.IBinder r0 = r0.asBinder()
            r6.removeToken(r0)
            com.oplus.flashbacksdk.IViewsSession r6 = r5.viewsSession
            android.os.IBinder r6 = r6.asBinder()
            com.oplus.flashback.model.data.FlashViewsImpl$ClientDeathRecipient r5 = r5.mServiceDeathRecipient
            r6.unlinkToDeath(r5, r7)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.flashback.model.data.FlashViewsImpl.destroyLocked(java.lang.String, boolean):void");
    }

    public final void dump(PrintWriter printWriter, String str) {
        StringBuilder sbM16m = Bundler$$ExternalSyntheticOutline0.m16m(str, "FlashViews: {Uid=");
        sbM16m.append(getAppUid());
        sbM16m.append(",  ViewState=");
        ViewState viewState = this.mViewState;
        if (viewState == null) {
            viewState = null;
        }
        sbM16m.append(viewState.toDetailString());
        sbM16m.append(",  time=");
        sbM16m.append(this.mLastUpdateTime);
        printWriter.println(sbM16m.toString());
    }

    public final String getAppName() {
        return this.flashViews.getApplicationInfo().packageName;
    }

    public final int getAppUid() {
        return this.flashViews.getApplicationInfo().uid;
    }

    public final FlashViews getFlashViews() {
        return this.flashViews;
    }

    public final synchronized long getLasttime() {
        return this.mLastUpdateTime;
    }

    public final String getLinkedAppName() {
        ComponentName component;
        String packageName;
        if (Intrinsics.areEqual(getAppName(), ConfigurationManager.PACKAGENAME_AIRVIEW)) {
            ViewState viewState = this.mViewState;
            Intent returnIntent = (viewState == null ? null : viewState).getReturnIntent();
            if (returnIntent != null && (component = returnIntent.getComponent()) != null && (packageName = component.getPackageName()) != null && packageName.length() > 0) {
                if (viewState == null) {
                    viewState = null;
                }
                ComponentName component2 = viewState.getReturnIntent().getComponent();
                component2.getClass();
                return component2.getPackageName();
            }
        }
        return getAppName();
    }

    public final synchronized Intent getReturnActivity() {
        ViewState viewState;
        viewState = this.mViewState;
        if (viewState == null) {
            viewState = null;
        }
        return viewState.getReturnIntent();
    }

    public final synchronized int getState() {
        ViewState viewState;
        viewState = this.mViewState;
        if (viewState == null) {
            viewState = null;
        }
        return viewState.getState();
    }

    public final synchronized ViewState getViewState() {
        ViewState viewState;
        viewState = this.mViewState;
        if (viewState == null) {
            viewState = null;
        }
        return viewState;
    }

    public final IViewsSession getViewsSession() {
        return this.viewsSession;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0053  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void hideLocked(java.lang.String r6) throws org.json.JSONException {
        /*
            r5 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "hideViews "
            r0.<init>(r1)
            r1 = 0
            com.oplus.flashback.model.data.ViewState r2 = r5.mViewState
            if (r2 != 0) goto Le
            r3 = r1
            goto Lf
        Le:
            r3 = r2
        Lf:
            android.view.View r3 = r3.view
            r0.append(r3)
            java.lang.String r3 = " for "
            r0.append(r3)
            int r3 = r5.getAppUid()
            r0.append(r3)
            java.lang.String r3 = ", reason="
            r0.append(r3)
            r0.append(r6)
            java.lang.String r3 = " isSupportSeedlingCard="
            r0.append(r3)
            boolean r3 = r5.mIsSupportSeedling
            r0.append(r3)
            java.lang.String r0 = r0.toString()
            java.lang.String r4 = "FlashViewsImpl"
            com.oplus.flashback.utils.LogUtils.d(r4, r0)
            r5.updateTimeLocked()
            com.oplus.flashbacksdk.FlashViews r0 = r5.flashViews
            int r0 = r0.getTarget()
            r0 = r0 & 1
            if (r0 == 0) goto L61
            if (r3 == 0) goto L53
            com.oplus.flashback.manager.FlavorsHelper r0 = com.oplus.flashback.manager.FlavorsHelper.INSTANCE
            r0.getClass()
            boolean r0 = com.oplus.flashback.manager.FlavorsHelper.isExpRegion
            if (r0 == 0) goto L61
        L53:
            android.content.Context r0 = r5.mContext
            com.oplus.flashback.manager.panel.FlashViewsWindowManager r0 = com.oplus.flashback.manager.panel.FlashViewsWindowManager.getInstance(r0)
            if (r2 != 0) goto L5d
            r3 = r1
            goto L5e
        L5d:
            r3 = r2
        L5e:
            r0.hideViews(r3, r6)
        L61:
            if (r2 != 0) goto L64
            goto L65
        L64:
            r1 = r2
        L65:
            r0 = 3
            r1.setState(r0, r6)
            com.oplus.flashback.monitor.MonitorManager r6 = com.oplus.flashback.monitor.MonitorManager.getInstance()
            r0 = 6
            r6.sendViewEvent(r5, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.flashback.model.data.FlashViewsImpl.hideLocked(java.lang.String):void");
    }

    public final synchronized void requestFocus() {
        try {
            LogUtils.d(TAG, "requestFocus mInForeground = " + this.mInForeground);
            if (!this.mInForeground) {
                requestFocusLocked();
            } else if (LogUtils.DEBUG_ALL || LogUtils.DEBUG_FLASHVIEWS) {
                LogUtils.d(TAG, "requestFocus(" + this + ") for " + getAppUid() + " prohibit while app in foreground!");
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0046  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void requestFocusLocked() throws org.json.JSONException {
        /*
            r5 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "requestFocus("
            r0.<init>(r1)
            r0.append(r5)
            java.lang.String r1 = ") for "
            r0.append(r1)
            int r1 = r5.getAppUid()
            r0.append(r1)
            java.lang.String r1 = ", reason=app-request isSupportSeedlingCard="
            r0.append(r1)
            boolean r1 = r5.mIsSupportSeedling
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            java.lang.String r2 = "FlashViewsImpl"
            com.oplus.flashback.utils.LogUtils.d(r2, r0)
            r5.updateTimeLocked()
            com.oplus.flashbacksdk.FlashViews r0 = r5.flashViews
            int r0 = r0.getTarget()
            r0 = r0 & 1
            com.oplus.flashback.model.data.ViewState r2 = r5.mViewState
            java.lang.String r3 = "app-request"
            r4 = 0
            if (r0 == 0) goto L54
            if (r1 == 0) goto L46
            com.oplus.flashback.manager.FlavorsHelper r0 = com.oplus.flashback.manager.FlavorsHelper.INSTANCE
            r0.getClass()
            boolean r0 = com.oplus.flashback.manager.FlavorsHelper.isExpRegion
            if (r0 == 0) goto L54
        L46:
            android.content.Context r0 = r5.mContext
            com.oplus.flashback.manager.panel.FlashViewsWindowManager r0 = com.oplus.flashback.manager.panel.FlashViewsWindowManager.getInstance(r0)
            if (r2 != 0) goto L50
            r1 = r4
            goto L51
        L50:
            r1 = r2
        L51:
            r0.requestFocus(r1, r3)
        L54:
            if (r2 != 0) goto L57
            r2 = r4
        L57:
            r0 = 2
            r2.setState(r0, r3)
            com.oplus.flashback.monitor.MonitorManager r0 = com.oplus.flashback.monitor.MonitorManager.getInstance()
            r1 = 5
            r0.sendViewEvent(r5, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.flashback.model.data.FlashViewsImpl.requestFocusLocked():void");
    }

    public final synchronized void setData(Bundle bundle) {
        LogUtils.d(TAG, "setData data = " + bundle);
        ViewState viewState = this.mViewState;
        if (viewState == null) {
            viewState = null;
        }
        viewState.setData(bundle);
        updateTimeLocked();
        MonitorManager.getInstance().sendViewEvent(this, 8);
    }

    public final synchronized void setReturnActivity(Intent intent) {
        boolean zAreEqual;
        ViewState viewState = null;
        if (Intrinsics.areEqual(getAppName(), ConfigurationManager.PACKAGENAME_AIRVIEW)) {
            zAreEqual = true;
        } else {
            ComponentName component = intent.getComponent();
            zAreEqual = Intrinsics.areEqual(component != null ? component.getPackageName() : null, getAppName());
        }
        if (!zAreEqual) {
            LogUtils.d(TAG, "Do not allow set link other app's intent!");
            return;
        }
        ViewState viewState2 = this.mViewState;
        if (viewState2 == null) {
            viewState2 = null;
        }
        viewState2.setReturnIntent(intent);
        ViewState viewState3 = this.mViewState;
        if (viewState3 == null) {
            viewState3 = null;
        }
        viewState3.getReturnIntent().addFlags(270532608);
        ViewState viewState4 = this.mViewState;
        if (viewState4 != null) {
            viewState = viewState4;
        }
        viewState.getReturnIntent().setPackage(getLinkedAppName());
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0090  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void showLocked(java.lang.String r7) throws org.json.JSONException {
        /*
            r6 = this;
            r0 = 0
            com.oplus.flashback.model.data.ViewState r1 = r6.mViewState
            if (r1 != 0) goto L7
            r2 = r0
            goto L8
        L7:
            r2 = r1
        L8:
            r3 = 5
            java.lang.String r4 = com.oplus.flashback.monitor.MessageUtils.getTextViewText(r2, r3)
            java.lang.String r5 = "FlashViewsImpl"
            if (r4 == 0) goto L1b
            java.lang.String r3 = com.oplus.flashback.monitor.MessageUtils.getTextViewText(r2, r3)
            int r3 = r3.length()
            if (r3 != 0) goto L41
        L1b:
            r3 = 6
            java.lang.String r4 = com.oplus.flashback.monitor.MessageUtils.getTextViewText(r2, r3)
            if (r4 == 0) goto L2c
            java.lang.String r2 = com.oplus.flashback.monitor.MessageUtils.getTextViewText(r2, r3)
            int r2 = r2.length()
            if (r2 != 0) goto L41
        L2c:
            if (r1 != 0) goto L30
            r2 = r0
            goto L31
        L30:
            r2 = r1
        L31:
            java.lang.String r2 = r2.packageName
            java.lang.String r3 = "com.coloros.alarmclock"
            boolean r2 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r3)
            if (r2 == 0) goto L41
            java.lang.String r6 = "Block show! Title and content are empty!"
            com.oplus.flashback.utils.LogUtils.d(r5, r6)
            return
        L41:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "showViews "
            r2.<init>(r3)
            if (r1 != 0) goto L4d
            r3 = r0
            goto L4e
        L4d:
            r3 = r1
        L4e:
            android.view.View r3 = r3.view
            r2.append(r3)
            java.lang.String r3 = " for "
            r2.append(r3)
            int r3 = r6.getAppUid()
            r2.append(r3)
            java.lang.String r3 = ", reason="
            r2.append(r3)
            r2.append(r7)
            java.lang.String r3 = " isSupportSeedlingCard="
            r2.append(r3)
            boolean r3 = r6.mIsSupportSeedling
            r2.append(r3)
            java.lang.String r2 = r2.toString()
            com.oplus.flashback.utils.LogUtils.d(r5, r2)
            r6.updateTimeLocked()
            com.oplus.flashbacksdk.FlashViews r2 = r6.flashViews
            int r2 = r2.getTarget()
            r4 = 1
            r2 = r2 & r4
            if (r2 == 0) goto L9e
            if (r3 == 0) goto L90
            com.oplus.flashback.manager.FlavorsHelper r2 = com.oplus.flashback.manager.FlavorsHelper.INSTANCE
            r2.getClass()
            boolean r2 = com.oplus.flashback.manager.FlavorsHelper.isExpRegion
            if (r2 == 0) goto L9e
        L90:
            android.content.Context r2 = r6.mContext
            com.oplus.flashback.manager.panel.FlashViewsWindowManager r2 = com.oplus.flashback.manager.panel.FlashViewsWindowManager.getInstance(r2)
            if (r1 != 0) goto L9a
            r3 = r0
            goto L9b
        L9a:
            r3 = r1
        L9b:
            r2.showViews(r3, r7)
        L9e:
            if (r1 != 0) goto La2
            r2 = r0
            goto La3
        La2:
            r2 = r1
        La3:
            r2.setState(r4, r7)
            if (r1 != 0) goto Laa
            r7 = r0
            goto Lab
        Laa:
            r7 = r1
        Lab:
            java.lang.String r7 = r7.getLinkedAppName()
            java.util.List r2 = com.oplus.flashback.utils.FlashViewHelper.KEEP_ALIVE_BLACK_LIST
            boolean r7 = r2.contains(r7)
            if (r7 != 0) goto Lc2
            if (r1 != 0) goto Lba
            goto Lbb
        Lba:
            r0 = r1
        Lbb:
            java.lang.String r7 = r0.getLinkedAppName()
            com.oplus.flashback.utils.FlashViewHelper.setAppKeepAlive(r7, r4)
        Lc2:
            com.oplus.flashback.monitor.MonitorManager r7 = com.oplus.flashback.monitor.MonitorManager.getInstance()
            r0 = 4
            r7.sendViewEvent(r6, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.flashback.model.data.FlashViewsImpl.showLocked(java.lang.String):void");
    }

    public final synchronized void switchToForeground(boolean z) {
        try {
            this.mInForeground = z;
            if (z) {
                hideLocked(REASON_FORE_SWITCH);
            } else {
                showLocked(REASON_FORE_SWITCH);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final void updateTimeLocked() {
        this.mLastUpdateTime = System.nanoTime();
    }
}

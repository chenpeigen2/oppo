package com.oplus.systemui.aod.plugin;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.media.MediaMetadata;
import android.service.notification.StatusBarNotification;
import androidx.room.util.CursorUtil$$ExternalSyntheticOutline0;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.keyguard.OplusKeyguardDependencyEx;
import com.android.systemui.Dependency;
import com.android.systemui.DependencyEx;
import com.android.systemui.media.controls.domain.pipeline.MediaDataManager;
import com.android.systemui.media.controls.shared.model.MediaData;
import com.android.systemui.mediaprojection.permission.MediaProjectionPermissionActivity$$ExternalSyntheticOutline0;
import com.android.systemui.statusbar.LockScreenNotificationDispatcher;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;
import com.android.systemui.util.LockScreenNotificationIconData;
import com.oplus.systemui.aod.aodclock.constant.AodData;
import com.oplus.systemui.aod.aodclock.helper.AodClockHelper;
import com.oplus.systemui.aod.aodclock.helper.NotificationMediaHelper;
import com.oplus.systemui.aod.common.AodManager;
import com.oplus.systemui.aod.common.DreamHelper;
import com.oplus.systemui.aod.common.IDreamPolicy;
import com.oplus.systemui.aod.common.NotificationManager;
import com.oplus.systemui.ext.BaseAodPluginCallImplExt;
import com.oplus.systemui.ext.BaseAodPluginCallImplExt$$ExternalSyntheticLambda0;
import com.oplus.systemui.keyguard.OplusKeyguardUnlockCounter;
import com.oplusos.systemui.aod.mediapanel.AodMediaDataListener;
import com.oplusos.systemui.common.feature.KeyguardFeatureOption;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.common.util.ReflectionUtils;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public class AodPluginCallImpl {
    private static final String TAG = "AodPluginCallImpl";
    private final AodMediaDataListener mAodMediaDataListener;
    private Context mContext;
    private BaseAodPluginCallImplExt mExt;
    private MediaDataManager.Listener mMediaDataListener;
    private Object mMediaObserver;
    private Object mNotificationIconDataObserver;
    private NotificationManager.NotificationListener mNotificationListener;
    private NotificationManager mNotificationManager;
    private Object mNotifyObserver;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.aod.plugin.AodPluginCallImpl$1, reason: invalid class name */
    public final class AnonymousClass1 implements MediaDataManager.Listener {
        public /* synthetic */ AodPluginCallImpl this$0;

        @Override // com.android.systemui.media.controls.domain.pipeline.MediaDataManager.Listener, com.android.systemui.media.controls.domain.pipeline.MediaDataProcessor.Listener
        public /* bridge */ /* synthetic */ void onCurrentActiveMediaChanged(String str, MediaData mediaData) {
            super.onCurrentActiveMediaChanged(str, mediaData);
        }

        @Override // com.android.systemui.media.controls.domain.pipeline.MediaDataManager.Listener, com.android.systemui.media.controls.domain.pipeline.MediaDataProcessor.Listener
        public void onMediaDataLoaded(String str, String str2, MediaData mediaData, boolean z) {
            if (NotificationMediaHelper.getInstance().isAodMediaEnable()) {
                return;
            }
            if (LogUtil.getNormalDebug()) {
                LogUtil.d(LogUtil.TAG_AOD, AodPluginCallImpl.TAG, "onDataChange notify change to engine");
            }
            ReflectionUtils.methodInvoke(this.this$0.mMediaObserver, "onDataChange", new Class[]{MediaMetadata.class, Integer.TYPE}, mediaData.getMediaDataEx().getMetadata(), 0);
        }

        @Override // com.android.systemui.media.controls.domain.pipeline.MediaDataManager.Listener, com.android.systemui.media.controls.domain.pipeline.MediaDataProcessor.Listener
        public /* bridge */ /* synthetic */ void onMediaDataRemoved(String str, boolean z) {
            super.onMediaDataRemoved(str, z);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.aod.plugin.AodPluginCallImpl$2, reason: invalid class name */
    /* loaded from: classes8.dex */
    public final class AnonymousClass2 implements NotificationManager.NotificationListener {
        public /* synthetic */ AodPluginCallImpl this$0;

        @Override // com.oplus.systemui.aod.common.NotificationManager.NotificationListener
        public final void onReceiveNotification(StatusBarNotification[] statusBarNotificationArr, StatusBarNotification statusBarNotification, boolean z) {
            ReflectionUtils.methodInvoke(this.this$0.mNotifyObserver, "onReceiveNotification", new Class[]{StatusBarNotification[].class, StatusBarNotification.class}, statusBarNotificationArr, statusBarNotification);
        }

        @Override // com.oplus.systemui.aod.common.NotificationManager.NotificationListener
        public final void onRemoveNotification(StatusBarNotification[] statusBarNotificationArr, StatusBarNotification statusBarNotification) {
            ReflectionUtils.methodInvoke(this.this$0.mNotifyObserver, "onRemoveNotification", new Class[]{StatusBarNotification[].class, StatusBarNotification.class}, statusBarNotificationArr, statusBarNotification);
        }
    }

    public AodPluginCallImpl(Context context) {
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mMediaDataListener = anonymousClass1;
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.this$0 = this;
        VarHandle.storeStoreFence();
        this.mNotificationListener = anonymousClass2;
        this.mContext = context;
        BaseAodPluginCallImplExt baseAodPluginCallImplExt = new BaseAodPluginCallImplExt();
        baseAodPluginCallImplExt.mFingerprintObserver = null;
        baseAodPluginCallImplExt.mUnlockRecordObserver = null;
        BaseAodPluginCallImplExt$$ExternalSyntheticLambda0 baseAodPluginCallImplExt$$ExternalSyntheticLambda0 = new BaseAodPluginCallImplExt$$ExternalSyntheticLambda0();
        baseAodPluginCallImplExt$$ExternalSyntheticLambda0.f$0 = baseAodPluginCallImplExt;
        VarHandle.storeStoreFence();
        baseAodPluginCallImplExt.mFpVisibilityListener = baseAodPluginCallImplExt$$ExternalSyntheticLambda0;
        BaseAodPluginCallImplExt.AnonymousClass1 anonymousClass12 = new BaseAodPluginCallImplExt.AnonymousClass1();
        anonymousClass12.this$0 = baseAodPluginCallImplExt;
        VarHandle.storeStoreFence();
        baseAodPluginCallImplExt.mUnlockCounterListener = anonymousClass12;
        this.mExt = baseAodPluginCallImplExt;
        this.mAodMediaDataListener = (AodMediaDataListener) DependencyEx.sDependency.getDependency(AodMediaDataListener.class);
    }

    public void addFingerprintListener(Object obj) {
        KeyguardFeatureOption.INSTANCE.getClass();
        if (KeyguardFeatureOption.isSupportUdfps()) {
            AodData.getInstance(this.mContext).setAodInsightClockStyle(true);
            BaseAodPluginCallImplExt baseAodPluginCallImplExt = this.mExt;
            baseAodPluginCallImplExt.mFingerprintObserver = obj;
            ((OplusKeyguardDependencyEx) DependencyEx.sDependency.getDependency(OplusKeyguardDependencyEx.class)).getOplusBiometricAuthController().addVisibilityListener(baseAodPluginCallImplExt.mFpVisibilityListener);
        }
    }

    public void addLockScreenNotificationIconData(Object obj) {
        if (LogUtil.getNormalDebug()) {
            LogUtil.d(LogUtil.TAG_AOD, TAG, "addLockScreenNotificationIconData");
        }
        this.mNotificationIconDataObserver = obj;
        updateNotificationIconData();
    }

    public void addMediaListener(Object obj) {
        if (LogUtil.getNormalDebug()) {
            LogUtil.d(LogUtil.TAG_AOD, TAG, "ui engine add media listener");
        }
        this.mMediaObserver = obj;
        this.mAodMediaDataListener.addListener(this.mMediaDataListener);
    }

    public void addNotificationListener(Object obj) {
        this.mNotifyObserver = obj;
        if (this.mNotificationManager == null) {
            NotificationManager notificationManager = NotificationManager.getInstance(this.mContext);
            this.mNotificationManager = notificationManager;
            notificationManager.init();
            this.mNotificationManager.addNotificationListener(this.mNotificationListener);
            this.mNotificationManager.registerNotification();
        }
    }

    public void addUnlockRecordListener(Object obj) {
        BaseAodPluginCallImplExt baseAodPluginCallImplExt = this.mExt;
        Context context = this.mContext;
        baseAodPluginCallImplExt.mUnlockRecordObserver = obj;
        OplusKeyguardUnlockCounter.getInstance(context).addListener(baseAodPluginCallImplExt.mUnlockCounterListener);
    }

    public void addUpdateNotification(Object obj) {
        ArrayList<NotificationEntry> activeNotificationEntries = NotificationManager.getInstance(this.mContext).getActiveNotificationEntries();
        if (activeNotificationEntries == null || activeNotificationEntries.size() == 0) {
            return;
        }
        StringBuilder sb = new StringBuilder("addUpdateNotification updateCurrentNotifications->");
        int size = activeNotificationEntries.size();
        int i = 0;
        while (i < size) {
            NotificationEntry notificationEntry = activeNotificationEntries.get(i);
            i++;
            NotificationEntry notificationEntry2 = notificationEntry;
            StatusBarNotification sbn = notificationEntry2.getSbn();
            if (LogUtil.getNormalDebug()) {
                sb.append("notification{pkg:");
                sb.append(sbn.getPackageName());
                sb.append(",id:");
                sb.append(sbn.getId());
                sb.append(",rowExists:");
                sb.append(notificationEntry2.rowExists());
                sb.append(",isRowDismissed:");
                ExpandableNotificationRow expandableNotificationRow = notificationEntry2.row;
                sb.append(expandableNotificationRow != null && expandableNotificationRow.mDismissed);
                sb.append("}");
            }
            this.mExt.getClass();
            ReflectionUtils.methodInvoke(obj, "updateNotification", new Class[]{StatusBarNotification.class}, sbn);
        }
        if (LogUtil.getNormalDebug()) {
            LogUtil.d(LogUtil.TAG_AOD, TAG, sb.toString());
        }
    }

    public Object invokeClockHelperMethod(String str, Object[] objArr) {
        return PluginReflectUtil.processFun(AodClockHelper.getInstance(), str, objArr);
    }

    public Object invokeDataMethod(String str, Object[] objArr) {
        return PluginReflectUtil.processFun(AodData.getInstance(this.mContext), str, objArr);
    }

    public Object invokeManagerMethod(String str, Object[] objArr) {
        return PluginReflectUtil.processFun(AodManager.getInstance(this.mContext), str, objArr);
    }

    public Object invokeMethod(String str, String str2, Object[] objArr, boolean z) throws ClassNotFoundException {
        try {
            Class<?> cls = Class.forName(str);
            if (z) {
                return PluginReflectUtil.processStaticFun(cls, str2, objArr);
            }
            PluginReflectUtil.processFun(cls.newInstance(), str2, objArr);
            return null;
        } catch (ClassNotFoundException | IllegalAccessException | InstantiationException unused) {
            LogUtil.w(LogUtil.TAG_AOD, TAG, CursorUtil$$ExternalSyntheticOutline0.m("invokeMethod ex: ", str, ", methodName: ", str2));
            return null;
        }
    }

    public Object invokeNotifyHelperMethod(String str, Object[] objArr) {
        return PluginReflectUtil.processFun(NotificationMediaHelper.getInstance(), str, objArr);
    }

    public Object invokeNotifyManagerMethod(String str, Object[] objArr) {
        return PluginReflectUtil.processFun(NotificationManager.getInstance(this.mContext), str, objArr);
    }

    public Object invokeUnlockCounterMethod(String str, Object[] objArr) {
        BaseAodPluginCallImplExt baseAodPluginCallImplExt = this.mExt;
        Context context = this.mContext;
        baseAodPluginCallImplExt.getClass();
        return PluginReflectUtil.processFun(OplusKeyguardUnlockCounter.getInstance(context), str, objArr);
    }

    public Object invokeWeatherSliceMethod(String str, Object[] objArr) {
        this.mExt.getClass();
        return null;
    }

    public boolean isFingerprintAuthDetecting() {
        KeyguardFeatureOption.INSTANCE.getClass();
        if (!KeyguardFeatureOption.isSupportUdfps()) {
            return false;
        }
        this.mExt.getClass();
        KeyguardUpdateMonitor keyguardUpdateMonitor = (KeyguardUpdateMonitor) Dependency.sDependency.getDependencyInner(KeyguardUpdateMonitor.class);
        if (keyguardUpdateMonitor != null) {
            return keyguardUpdateMonitor.isFingerprintDetectionRunning();
        }
        return false;
    }

    public void notifyAodNotificationViewShow(boolean z) {
        IDreamPolicy iDreamPolicy;
        if (LogUtil.getNormalDebug()) {
            MediaProjectionPermissionActivity$$ExternalSyntheticOutline0.m("notifyAodNotificationViewShow ", LogUtil.TAG_AOD, TAG, z);
        }
        if (!z || (iDreamPolicy = DreamHelper.getInstance().mDreamPolicy) == null) {
            return;
        }
        iDreamPolicy.resetBurninPosition();
    }

    public void notifyAodSceneViewSeedling(boolean z) {
        if (LogUtil.getNormalDebug()) {
            MediaProjectionPermissionActivity$$ExternalSyntheticOutline0.m("notifyAodSceneViewSeedling ", LogUtil.TAG_AOD, TAG, z);
        }
        IDreamPolicy iDreamPolicy = DreamHelper.getInstance().mDreamPolicy;
        if (iDreamPolicy != null) {
            iDreamPolicy.notifyAodSceneViewSeedling(z);
        }
    }

    public void notifyAodSceneViewShow(boolean z) {
        IDreamPolicy iDreamPolicy;
        if (LogUtil.getNormalDebug()) {
            MediaProjectionPermissionActivity$$ExternalSyntheticOutline0.m("notifyAodSceneViewShow ", LogUtil.TAG_AOD, TAG, z);
        }
        if (!z || (iDreamPolicy = DreamHelper.getInstance().mDreamPolicy) == null) {
            return;
        }
        iDreamPolicy.resetBurninPosition();
    }

    public void removeFingerprintListener() {
        KeyguardFeatureOption.INSTANCE.getClass();
        if (KeyguardFeatureOption.isSupportUdfps()) {
            AodData.getInstance(this.mContext).setAodInsightClockStyle(false);
            BaseAodPluginCallImplExt baseAodPluginCallImplExt = this.mExt;
            baseAodPluginCallImplExt.getClass();
            ((OplusKeyguardDependencyEx) DependencyEx.sDependency.getDependency(OplusKeyguardDependencyEx.class)).getOplusBiometricAuthController().removeVisibilityListener(baseAodPluginCallImplExt.mFpVisibilityListener);
            baseAodPluginCallImplExt.mFingerprintObserver = null;
        }
    }

    public void removeMediaListener() {
        if (LogUtil.getNormalDebug()) {
            LogUtil.d(LogUtil.TAG_AOD, TAG, "ui engine remove media listener");
        }
        this.mAodMediaDataListener.removeListener(this.mMediaDataListener);
    }

    public void removeNotificationListener() {
        NotificationManager notificationManager = this.mNotificationManager;
        if (notificationManager != null) {
            notificationManager.removeNotificationListener(this.mNotificationListener);
            this.mNotificationManager.mListeners.clear();
            this.mNotificationManager = null;
        }
    }

    public void removeUnlockRecordListener() {
        BaseAodPluginCallImplExt baseAodPluginCallImplExt = this.mExt;
        Context context = this.mContext;
        baseAodPluginCallImplExt.getClass();
        OplusKeyguardUnlockCounter.getInstance(context).removeListener(baseAodPluginCallImplExt.mUnlockCounterListener);
        baseAodPluginCallImplExt.mUnlockRecordObserver = null;
    }

    public void updateNotificationIconData() {
        if (this.mNotificationIconDataObserver == null) {
            LogUtil.w(LogUtil.TAG_AOD, TAG, "updateNotificationIconData, null mNotificationIconDataObserver");
            return;
        }
        try {
            List<LockScreenNotificationIconData> list = (List) ((LockScreenNotificationDispatcher) DependencyEx.sDependency.getDependency(LockScreenNotificationDispatcher.class)).getLockScreenNotificationIconData().getValue();
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            if (list != null) {
                for (LockScreenNotificationIconData lockScreenNotificationIconData : list) {
                    if (lockScreenNotificationIconData != null) {
                        arrayList.add(lockScreenNotificationIconData.getPackageName());
                        arrayList2.add(lockScreenNotificationIconData.getIcon());
                    }
                }
            }
            String[] strArr = (String[]) arrayList.toArray(new String[0]);
            Drawable[] drawableArr = (Drawable[]) arrayList2.toArray(new Drawable[0]);
            if (LogUtil.getNormalDebug()) {
                LogUtil.d(LogUtil.TAG_AOD, TAG, "updateNotificationIconData, names:" + Arrays.toString(strArr) + ", drawables:" + drawableArr.length);
            }
            ReflectionUtils.methodInvoke(this.mNotificationIconDataObserver, "updateLockScreenNotificationIconData", new Class[]{String[].class, Drawable[].class}, strArr, drawableArr);
        } catch (Exception e) {
            LogUtil.e(LogUtil.TAG_AOD, TAG, "updateNotificationIconData failed", e);
        }
    }
}

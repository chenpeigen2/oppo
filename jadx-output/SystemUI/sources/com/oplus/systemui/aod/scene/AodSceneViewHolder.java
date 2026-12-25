package com.oplus.systemui.aod.scene;

import android.content.Context;
import android.graphics.Rect;
import android.os.PowerManager;
import android.os.RemoteException;
import android.os.SystemClock;
import android.provider.Settings;
import android.view.OplusWindowManager;
import android.view.View;
import com.android.keyguard.OplusBlackScreenGestureControllEx;
import com.android.keyguard.OplusKeyguardDependencyEx;
import com.android.systemui.DependencyEx;
import com.android.systemui.keyguard.OplusBlackScreenGestureCallback;
import com.android.systemui.keyguard.OplusBlackScreenGestureEvent;
import com.oplus.systemui.aod.aodclock.constant.AodData;
import com.oplus.systemui.aod.utils.AodUtils;
import com.oplus.systemui.keyguard.OplusKeyguardViewMediatorExImpl;
import com.oplus.systemui.statusbar.seeding.SeedlingPluginManager;
import com.oplus.systemui.view.orientation.OrientationHelper;
import com.oplusos.systemui.common.feature.AodFeatureOption;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.common.util.ReflectionUtils;
import java.lang.invoke.VarHandle;
import java.lang.reflect.Method;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class AodSceneViewHolder {
    public Object mAodPlugin;
    public AodSceneGestureCallback mAodSceneGestureCallback;
    public View mSceneView;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class AodSceneGestureCallback extends OplusBlackScreenGestureCallback {
        public Object mAodPlugin;
        public boolean mHasFeatureFace;
        public Method mIsLockDeviceModeMethod;
        public Object mOplusActivityTaskManager;
        public View mSceneView;
        public SeedlingPluginManager mSeedlingPluginManager;

        @Override // com.android.systemui.keyguard.OplusBlackScreenGestureCallback
        public Rect getCallbackRect() {
            if (!this.mSceneView.isEnabled() || this.mSceneView.getVisibility() == 8) {
                LogUtil.w(LogUtil.TAG_AOD, "AodSceneViewHolder", "ERROR: getCallbackRect: NULL!!");
                return new Rect(0, 0, 0, 0);
            }
            AodFeatureOption.INSTANCE.getClass();
            if (AodFeatureOption.isVideoModeAodSupport() && !AodData.getInstance(AodUtils.getFixContext(this.mSceneView.getContext())).mAodIsInShow) {
                LogUtil.w(LogUtil.TAG_AOD, "AodSceneViewHolder", "Aod scene does not support when Aod is not in show.");
                return new Rect(0, 0, 0, 0);
            }
            Rect locationRectOnScreen = OrientationHelper.Companion.getLocationRectOnScreen(this.mSceneView);
            LogUtil.i(LogUtil.TAG_AOD, "AodSceneViewHolder", "getCallbackRect: " + locationRectOnScreen);
            return locationRectOnScreen;
        }

        public final void handleClick(String str) throws ClassNotFoundException, Settings.SettingNotFoundException {
            boolean zBooleanValue;
            int i;
            Object obj = this.mAodPlugin;
            try {
                Class<?> cls = Class.forName("android.app.OplusActivityTaskManager");
                if (this.mOplusActivityTaskManager == null) {
                    Class[] clsArr = new Class[0];
                    this.mOplusActivityTaskManager = cls.getConstructor(null).newInstance(null);
                }
                if (this.mIsLockDeviceModeMethod == null) {
                    Class[] clsArr2 = new Class[0];
                    this.mIsLockDeviceModeMethod = cls.getMethod("isLockDeviceMode", null);
                }
                zBooleanValue = ((Boolean) this.mIsLockDeviceModeMethod.invoke(this.mOplusActivityTaskManager, null)).booleanValue();
            } catch (Exception e) {
                LogUtil.e(LogUtil.TAG_AOD, "AodSceneViewHolder", "isLockDeviceMode fail:" + e.getMessage());
                zBooleanValue = false;
            }
            if (zBooleanValue) {
                LogUtil.w(LogUtil.TAG_AOD, "AodSceneViewHolder", "onClick lockDeviceMode");
                return;
            }
            Context context = this.mSceneView.getContext();
            try {
                i = Settings.Secure.getInt(context.getContentResolver(), "oplus_customize_face_unlock_switch");
            } catch (Settings.SettingNotFoundException unused) {
                LogUtil.w(LogUtil.TAG_AOD, "AodSceneViewHolder", "wakeupLock os_face_unlock_switch was not found in settings provider");
                i = -1;
            }
            PowerManager powerManager = (PowerManager) context.getSystemService("power");
            if (i == 1 && this.mHasFeatureFace) {
                LogUtil.i(LogUtil.TAG_AOD, "AodSceneViewHolder", "support face wake up");
                powerManager.wakeUp(SystemClock.uptimeMillis(), OplusKeyguardViewMediatorExImpl.REQUEST_COMMAND_DOUBLE_TAP_SCREEN);
            } else {
                LogUtil.i(LogUtil.TAG_AOD, "AodSceneViewHolder", "no support face wake up");
                powerManager.wakeUp(SystemClock.uptimeMillis(), 2, "OplusBlackScreenGestureCallback:aodSceneClickGesture");
            }
            try {
                new OplusWindowManager().requestKeyguard("unlockOrShowSecurity");
            } catch (RemoteException e2) {
                LogUtil.w(LogUtil.TAG_AOD, "AodSceneViewHolder", "onClick unlockOrShowSecurity error: " + e2.getMessage());
            }
            if (obj != null && str != null) {
                ReflectionUtils.methodInvoke(obj, "uploadSceneClickEvent", new Class[]{ClassLoader.class, Context.class, String.class}, AodSceneGestureCallback.class.getClassLoader(), this.mSceneView.getContext(), str);
                return;
            }
            StringBuilder sb = new StringBuilder("onClick uploadSceneClick event error:");
            sb.append(obj != null);
            sb.append("  ");
            sb.append(str != null);
            LogUtil.w(LogUtil.TAG_AOD, "AodSceneViewHolder", sb.toString());
        }

        @Override // com.android.systemui.keyguard.OplusBlackScreenGestureCallback
        public final boolean isEnable() {
            return true;
        }

        @Override // com.android.systemui.keyguard.OplusBlackScreenGestureCallback
        public final boolean isSupportGesture(int i) {
            return i == 16;
        }

        /* JADX WARN: Removed duplicated region for block: B:21:0x009f  */
        @Override // com.android.systemui.keyguard.OplusBlackScreenGestureCallback
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void onClick(com.android.systemui.keyguard.OplusBlackScreenGestureEvent r6) throws java.lang.ClassNotFoundException, android.provider.Settings.SettingNotFoundException {
            /*
                r5 = this;
                java.lang.String r6 = "hasSeedlingInfo = "
                java.lang.String r0 = "onClick success"
                java.lang.String r1 = "Aod"
                java.lang.String r2 = "AodSceneViewHolder"
                com.oplusos.systemui.common.util.LogUtil.i(r1, r2, r0)
                android.view.View r0 = r5.mSceneView
                r3 = 2130706433(0x7f000001, float:1.701412E38)
                java.lang.Object r0 = r0.getTag(r3)
                com.oplus.systemui.statusbar.seeding.SeedlingPluginManager r3 = r5.mSeedlingPluginManager     // Catch: java.lang.Exception -> L4e
                android.view.View r4 = r5.mSceneView     // Catch: java.lang.Exception -> L4e
                android.util.Pair r3 = r3.aodClick(r4)     // Catch: java.lang.Exception -> L4e
                if (r3 == 0) goto L65
                java.lang.Object r4 = r3.first     // Catch: java.lang.Exception -> L4e
                java.lang.Boolean r4 = (java.lang.Boolean) r4     // Catch: java.lang.Exception -> L4e
                boolean r4 = r4.booleanValue()     // Catch: java.lang.Exception -> L4e
                if (r4 == 0) goto L65
                java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L4e
                r4.<init>(r6)     // Catch: java.lang.Exception -> L4e
                java.lang.Object r6 = r3.first     // Catch: java.lang.Exception -> L4e
                r4.append(r6)     // Catch: java.lang.Exception -> L4e
                java.lang.String r6 = "  BusinessPkgName = "
                r4.append(r6)     // Catch: java.lang.Exception -> L4e
                java.lang.Object r6 = r3.second     // Catch: java.lang.Exception -> L4e
                java.lang.String r6 = (java.lang.String) r6     // Catch: java.lang.Exception -> L4e
                r4.append(r6)     // Catch: java.lang.Exception -> L4e
                java.lang.String r6 = r4.toString()     // Catch: java.lang.Exception -> L4e
                com.oplusos.systemui.common.util.LogUtil.i(r1, r2, r6)     // Catch: java.lang.Exception -> L4e
                java.lang.Object r6 = r3.second     // Catch: java.lang.Exception -> L4e
                java.lang.String r6 = (java.lang.String) r6     // Catch: java.lang.Exception -> L4e
                r5.handleClick(r6)     // Catch: java.lang.Exception -> L4e
                return
            L4e:
                r6 = move-exception
                java.lang.StringBuilder r3 = new java.lang.StringBuilder
                java.lang.String r4 = "panta-sugg-onClick ActivityNotFoundException "
                r3.<init>(r4)
                java.lang.String r6 = r6.getMessage()
                r3.append(r6)
                java.lang.String r6 = r3.toString()
                com.oplusos.systemui.common.util.LogUtil.w(r1, r2, r6)
            L65:
                boolean r6 = r0 instanceof android.content.Intent
                if (r6 == 0) goto L6c
                android.content.Intent r0 = (android.content.Intent) r0
                goto La0
            L6c:
                boolean r6 = r0 instanceof java.lang.String
                if (r6 == 0) goto L9f
                java.lang.String r0 = (java.lang.String) r0
                java.lang.String r6 = "onClick sceneViewTag is String: "
                java.lang.String r6 = r6.concat(r0)
                com.oplusos.systemui.common.util.LogUtil.i(r1, r2, r6)
                android.view.View r6 = r5.mSceneView
                android.content.Context r6 = r6.getContext()
                if (r6 == 0) goto L9f
                android.view.View r6 = r5.mSceneView
                android.content.Context r6 = r6.getContext()
                android.content.pm.PackageManager r6 = r6.getPackageManager()
                if (r6 == 0) goto L9f
                android.view.View r6 = r5.mSceneView
                android.content.Context r6 = r6.getContext()
                android.content.pm.PackageManager r6 = r6.getPackageManager()
                android.content.Intent r0 = r6.getLaunchIntentForPackage(r0)
                goto La0
            L9f:
                r0 = 0
            La0:
                if (r0 == 0) goto Lcb
                android.view.View r6 = r5.mSceneView     // Catch: android.content.ActivityNotFoundException -> Lb3
                android.content.Context r6 = r6.getContext()     // Catch: android.content.ActivityNotFoundException -> Lb3
                r6.startActivity(r0)     // Catch: android.content.ActivityNotFoundException -> Lb3
                java.lang.String r6 = r0.getPackage()     // Catch: android.content.ActivityNotFoundException -> Lb3
                r5.handleClick(r6)     // Catch: android.content.ActivityNotFoundException -> Lb3
                goto Ld1
            Lb3:
                r5 = move-exception
                java.lang.StringBuilder r6 = new java.lang.StringBuilder
                java.lang.String r0 = "onClick ActivityNotFoundException "
                r6.<init>(r0)
                java.lang.String r5 = r5.getMessage()
                r6.append(r5)
                java.lang.String r5 = r6.toString()
                com.oplusos.systemui.common.util.LogUtil.w(r1, r2, r5)
                goto Ld1
            Lcb:
                java.lang.String r5 = "onClick intent is null"
                com.oplusos.systemui.common.util.LogUtil.w(r1, r2, r5)
            Ld1:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.aod.scene.AodSceneViewHolder.AodSceneGestureCallback.onClick(com.android.systemui.keyguard.OplusBlackScreenGestureEvent):void");
        }

        @Override // com.android.systemui.keyguard.OplusBlackScreenGestureCallback
        public final void onDoubleClick(OplusBlackScreenGestureEvent oplusBlackScreenGestureEvent) throws ClassNotFoundException, Settings.SettingNotFoundException {
            onClick(oplusBlackScreenGestureEvent);
        }

        @Override // com.android.systemui.keyguard.OplusBlackScreenGestureCallback
        public final void onSwipeUp(OplusBlackScreenGestureEvent oplusBlackScreenGestureEvent) {
        }
    }

    public final void registerSceneIntentCallback(SeedlingPluginManager seedlingPluginManager) {
        OplusBlackScreenGestureControllEx oplusBlackScreenGestureControll = ((OplusKeyguardDependencyEx) DependencyEx.sDependency.getDependency(OplusKeyguardDependencyEx.class)).getOplusBlackScreenGestureControll();
        if (this.mAodSceneGestureCallback == null) {
            LogUtil.i(LogUtil.TAG_AOD, "AodSceneViewHolder", "registerSceneIntentCallback");
            Object obj = this.mAodPlugin;
            View view = this.mSceneView;
            AodSceneGestureCallback aodSceneGestureCallback = new AodSceneGestureCallback();
            aodSceneGestureCallback.mAodPlugin = obj;
            aodSceneGestureCallback.mSceneView = view;
            aodSceneGestureCallback.mSeedlingPluginManager = seedlingPluginManager;
            aodSceneGestureCallback.mHasFeatureFace = view.getContext().getPackageManager().hasSystemFeature("android.hardware.biometrics.face");
            VarHandle.storeStoreFence();
            this.mAodSceneGestureCallback = aodSceneGestureCallback;
            oplusBlackScreenGestureControll.registerBlackScreenGestureCallback(aodSceneGestureCallback);
        }
        oplusBlackScreenGestureControll.requestGestureMode(16, "registerSceneIntentCallback");
    }

    public final void unregisterSceneIntentCallback() {
        if (this.mAodSceneGestureCallback != null) {
            LogUtil.i(LogUtil.TAG_AOD, "AodSceneViewHolder", "unregisterSceneIntentCallback");
            ((OplusKeyguardDependencyEx) DependencyEx.sDependency.getDependency(OplusKeyguardDependencyEx.class)).getOplusBlackScreenGestureControll().unregisterBlackScreenGestureCallback(this.mAodSceneGestureCallback);
            this.mAodSceneGestureCallback = null;
        }
    }
}

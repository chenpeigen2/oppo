package com.android.systemui.application.impl;

import android.content.Context;
import android.content.res.Configuration;
import android.util.Log;
import androidx.compose.material3.internal.TextFieldImplKt$$ExternalSyntheticOutline0;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.settingslib.applications.InterestingConfigChanges;
import com.android.systemui.DependencyEx;
import com.android.systemui.LauncherNotifyEx;
import com.android.systemui.util.JankUtils;
import com.oplusos.systemui.common.concurrency.OplusUiOffloadThread;
import com.oplusos.systemui.common.sched.OplusSysUiSchedMgr;
import com.oplusos.systemui.common.settingsvalue.CommonSettingsValueProxy;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class OplusSystemUIApplicationEx {
    public boolean isInRecents;
    public boolean mHasStartUXDuringBoot;
    public boolean mLastSuperPowerSaveModeOn;
    public boolean mUiModeChanged;
    private final InterestingConfigChanges mUiModeTracking = new InterestingConfigChanges(512);

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.application.impl.OplusSystemUIApplicationEx$speedupSystemUIIfNeeded$1, reason: invalid class name */
    /* loaded from: classes6.dex */
    public final class AnonymousClass1 implements Runnable {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        @Override // java.lang.Runnable
        public final void run() {
            Log.i(OplusSystemUIApplicationUtils.TAG, "speedupSystemUIIfNeeded cancel ux");
            OplusSysUiSchedMgr.Companion.getInstance().schedForSystemUiSwitched(0);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x00da  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.Map<java.lang.Class<?>, javax.inject.Provider> getCustomSystemUIServices(java.util.Map<java.lang.Class<?>, javax.inject.Provider> r12, android.content.res.Resources r13) throws android.content.res.Resources.NotFoundException {
        /*
            r11 = this;
            r11 = 2130903133(0x7f03005d, float:1.7413075E38)
            java.lang.String[] r11 = r13.getStringArray(r11)
            r0 = 2130903126(0x7f030056, float:1.7413061E38)
            java.lang.String[] r0 = r13.getStringArray(r0)
            r1 = 2131952735(0x7f13045f, float:1.9541921E38)
            java.lang.String r13 = r13.getString(r1)
            java.util.Set r12 = r12.entrySet()
            java.util.TreeMap r1 = new java.util.TreeMap
            com.android.systemui.application.impl.OplusSystemUIApplicationEx$getCustomSystemUIServices$sortedStartables$1 r2 = com.android.systemui.application.impl.OplusSystemUIApplicationEx$getCustomSystemUIServices$sortedStartables$1.INSTANCE
            java.util.Comparator r2 = java.util.Comparator.comparing(r2)
            r1.<init>(r2)
            java.lang.Iterable r12 = (java.lang.Iterable) r12
            java.util.Iterator r12 = r12.iterator()
            r2 = 0
        L2b:
            boolean r3 = r12.hasNext()
            if (r3 == 0) goto Led
            java.lang.Object r3 = r12.next()
            int r4 = r2 + 1
            if (r2 < 0) goto Le8
            java.util.Map$Entry r3 = (java.util.Map.Entry) r3
            boolean r2 = com.oplusos.systemui.common.util.LogUtil.getNormalDebug()
            if (r2 == 0) goto L97
            java.lang.String r2 = "Common"
            boolean r2 = com.oplusos.systemui.common.util.LogUtil.isTagValid(r2)
            if (r2 == 0) goto L97
            java.lang.Object r2 = r3.getKey()
            java.lang.Class r2 = (java.lang.Class) r2
            java.lang.String r2 = r2.getName()
            java.util.HashSet r5 = kotlin.collections.ArraysKt___ArraysKt.toHashSet(r11)
            java.lang.Object r6 = r3.getKey()
            java.lang.Class r6 = (java.lang.Class) r6
            java.lang.String r6 = r6.getName()
            boolean r5 = r5.contains(r6)
            java.util.HashSet r6 = kotlin.collections.ArraysKt___ArraysKt.toHashSet(r0)
            java.lang.Object r7 = r3.getKey()
            java.lang.Class r7 = (java.lang.Class) r7
            java.lang.String r7 = r7.getName()
            boolean r6 = r6.contains(r7)
            com.oplusos.systemui.common.feature.FeatureOption r7 = com.oplusos.systemui.common.feature.FeatureOption.INSTANCE
            r7.getClass()
            boolean r7 = com.oplusos.systemui.common.feature.FeatureOption.isOplusAlertSlider()
            java.lang.String r8 = " custom:"
            java.lang.String r9 = " additional:"
            java.lang.String r10 = "getCustomSystemUIServices:"
            java.lang.StringBuilder r2 = com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0.m(r10, r2, r8, r5, r9)
            java.lang.String r5 = " isOplusAlertSlider:"
            java.lang.String r8 = "OplusSystemUIApplicationEx-->"
            java.lang.String r2 = com.android.systemui.application.impl.SystemUIApplicationImpl$$ExternalSyntheticOutline0.m(r5, r8, r2, r6, r7)
            java.lang.String r5 = "SystemUi--Common"
            android.util.Log.d(r5, r2)
        L97:
            java.util.HashSet r2 = kotlin.collections.ArraysKt___ArraysKt.toHashSet(r11)
            java.lang.Object r5 = r3.getKey()
            java.lang.Class r5 = (java.lang.Class) r5
            java.lang.String r5 = r5.getName()
            boolean r2 = r2.contains(r5)
            if (r2 == 0) goto Lda
            java.util.HashSet r2 = kotlin.collections.ArraysKt___ArraysKt.toHashSet(r0)
            java.lang.Object r5 = r3.getKey()
            java.lang.Class r5 = (java.lang.Class) r5
            java.lang.String r5 = r5.getName()
            boolean r2 = r2.contains(r5)
            if (r2 != 0) goto Lda
            com.oplusos.systemui.common.feature.FeatureOption r2 = com.oplusos.systemui.common.feature.FeatureOption.INSTANCE
            r2.getClass()
            boolean r2 = com.oplusos.systemui.common.feature.FeatureOption.isOplusAlertSlider()
            if (r2 == 0) goto Le5
            java.lang.Object r2 = r3.getKey()
            java.lang.Class r2 = (java.lang.Class) r2
            java.lang.String r2 = r2.getName()
            boolean r2 = kotlin.jvm.internal.Intrinsics.areEqual(r13, r2)
            if (r2 == 0) goto Le5
        Lda:
            java.lang.Object r2 = r3.getKey()
            java.lang.Object r3 = r3.getValue()
            r1.put(r2, r3)
        Le5:
            r2 = r4
            goto L2b
        Le8:
            kotlin.collections.CollectionsKt__CollectionsKt.throwIndexOverflow()
            r11 = 0
            throw r11
        Led:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.application.impl.OplusSystemUIApplicationEx.getCustomSystemUIServices(java.util.Map, android.content.res.Resources):java.util.Map");
    }

    public final void onConfigChangedFinished(Configuration configuration, Context context) {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_COMMON)) {
            SystemUIApplicationImpl$$ExternalSyntheticOutline0.m("OplusSystemUIApplicationEx-->", "SystemUi--Common", TextFieldImplKt$$ExternalSyntheticOutline0.m("onConfigChangedFinished lastSuperPowerSaveModeOn: ", " isInRecents is: ", ", uiModeChanged is: ", this.mLastSuperPowerSaveModeOn, this.isInRecents), this.mUiModeChanged);
        }
        if (this.mLastSuperPowerSaveModeOn || this.mUiModeChanged || this.isInRecents) {
            OplusUiOffloadThread companion = OplusUiOffloadThread.Companion.getInstance();
            OplusSystemUIApplicationEx$onConfigChangedFinished$2$1 oplusSystemUIApplicationEx$onConfigChangedFinished$2$1 = new OplusSystemUIApplicationEx$onConfigChangedFinished$2$1();
            oplusSystemUIApplicationEx$onConfigChangedFinished$2$1.this$0 = this;
            VarHandle.storeStoreFence();
            companion.runOnUiThreadDelayed(oplusSystemUIApplicationEx$onConfigChangedFinished$2$1, 500L);
        }
        this.mLastSuperPowerSaveModeOn = CommonSettingsValueProxy.Companion.getSuperPowerSaveState(context) == 1;
        this.isInRecents = false;
        ((LauncherNotifyEx) DependencyEx.sDependency.getDependency(LauncherNotifyEx.class)).notifySwipeToRecentFinished(false);
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_COMMON)) {
            Log.d("SystemUi--Common", SystemUIApplicationImpl$$ExternalSyntheticOutline0.m("super-power-save-mode after config-change: ", " isInRecents: ", "OplusSystemUIApplicationEx-->", this.mLastSuperPowerSaveModeOn, this.isInRecents));
        }
    }

    public final void onConfigChangedStarted(Configuration configuration, Context context) {
        this.isInRecents = ((LauncherNotifyEx) DependencyEx.sDependency.getDependency(LauncherNotifyEx.class)).isInRecents();
        this.mUiModeChanged = this.mUiModeTracking.applyNewConfig(context.getResources());
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_COMMON)) {
            OplusLockIconView$$ExternalSyntheticOutline0.m("Dark-mode has changed: ", "OplusSystemUIApplicationEx-->", "SystemUi--Common", this.mUiModeChanged);
        }
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_COMMON)) {
            boolean z = this.mLastSuperPowerSaveModeOn;
            boolean z2 = this.isInRecents;
            SystemUIApplicationImpl$$ExternalSyntheticOutline0.m("OplusSystemUIApplicationEx-->", "SystemUi--Common", TextFieldImplKt$$ExternalSyntheticOutline0.m("onConfigChangedStarted lastSuperPowerSaveModeOn: ", " isInRecents is: ", ", uiModeChanged is: ", z, z2), this.mUiModeChanged);
        }
        OplusSysUiSchedMgr.Companion.getInstance().requestSysResource(OplusSysUiSchedMgr.UafSceneEvent.UI_MODE_CHANGED);
        if (this.mUiModeChanged) {
            JankUtils.darkModeChangeSceneEnd(context);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void speedupSystemUIIfNeeded(android.app.Application r3, boolean r4) {
        /*
            r2 = this;
            r0 = 0
            if (r4 == 0) goto L45
            r3 = -19
            android.os.Process.setThreadPriority(r3)
            boolean r3 = com.oplusos.systemui.common.util.ScrimUtil.isBAnimLevel(r0)
            if (r3 == 0) goto L24
            com.oplusos.systemui.common.feature.FlavorOneFeatureOption r3 = com.oplusos.systemui.common.feature.FlavorOneFeatureOption.INSTANCE
            r3.getClass()
            boolean r3 = com.oplusos.systemui.common.feature.FlavorOneFeatureOption.isFlavorOneDevice()
            if (r3 != 0) goto L2c
            com.oplusos.systemui.common.feature.FeatureOption r3 = com.oplusos.systemui.common.feature.FeatureOption.INSTANCE
            r3.getClass()
            boolean r3 = com.oplusos.systemui.common.feature.FeatureOption.isExpRegion()
            if (r3 != 0) goto L2c
        L24:
            java.lang.String r3 = "persist.debug.systemui.speedup"
            boolean r3 = android.os.SystemProperties.getBoolean(r3, r0)
            if (r3 == 0) goto L44
        L2c:
            boolean r3 = r2.mHasStartUXDuringBoot
            if (r3 != 0) goto L44
            r3 = 1
            r2.mHasStartUXDuringBoot = r3
            java.lang.String r2 = "OplusSystemUIApplicationEx"
            java.lang.String r4 = "speedupSystemUIIfNeeded start ux"
            android.util.Log.i(r2, r4)
            com.oplusos.systemui.common.sched.OplusSysUiSchedMgr$Companion r2 = com.oplusos.systemui.common.sched.OplusSysUiSchedMgr.Companion
            com.oplusos.systemui.common.sched.OplusSysUiSchedMgr r2 = r2.getInstance()
            r2.schedForSystemUiSwitched(r3)
        L44:
            return
        L45:
            boolean r4 = r2.mHasStartUXDuringBoot
            if (r4 == 0) goto L56
            r2.mHasStartUXDuringBoot = r0
            android.os.Handler r2 = r3.getMainThreadHandler()
            com.android.systemui.application.impl.OplusSystemUIApplicationEx$speedupSystemUIIfNeeded$1 r3 = com.android.systemui.application.impl.OplusSystemUIApplicationEx.AnonymousClass1.INSTANCE
            r0 = 500(0x1f4, double:2.47E-321)
            r2.postDelayed(r3, r0)
        L56:
            r2 = -10
            android.os.Process.setThreadPriority(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.application.impl.OplusSystemUIApplicationEx.speedupSystemUIIfNeeded(android.app.Application, boolean):void");
    }
}

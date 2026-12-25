package com.oplus.systemui.aod.bitmoji.triggers;

import android.content.Context;
import android.hardware.camera2.CameraManager;
import android.util.Log;
import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import com.android.internal.util.IndentingPrintWriter;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.keyguard.KeyguardUpdateMonitorCallback;
import com.android.settingslib.volume.MediaSessions$MediaControllerRecord$$ExternalSyntheticOutline0;
import com.oplus.systemui.aod.aodclock.util.AodThreadUtil;
import com.oplus.systemui.aod.bitmoji.OplusBitmojiManager;
import com.oplus.systemui.aod.bitmoji.triggers.SelfiesTrigger;
import com.oplus.systemui.aod.bitmoji.triggers.base.DelayTrigger;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class SelfiesTrigger extends DelayTrigger {
    public static final Companion Companion = new Companion();
    private static final String MDM_LABEL = "front_camera";
    public static final String SELFIES = "front_camera";
    public static final String TRIGGER_ID = "front_camera";
    private final CameraManager.AvailabilityCallback mCameraCallback;
    private final CameraManager mCameraManager;
    public boolean mCameraOpenBack;
    public boolean mCameraOpenFront;
    public long mOpenTime;
    private final KeyguardUpdateMonitorCallback mUpdateCallback;
    public boolean mUsedForBiometricFace;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.aod.bitmoji.triggers.SelfiesTrigger$init$1, reason: invalid class name */
    public final class AnonymousClass1 implements Runnable {
        public /* synthetic */ SelfiesTrigger this$0;

        @Override // java.lang.Runnable
        public final void run() {
            CameraManager cameraManager = this.this$0.mCameraManager;
            if (cameraManager != null) {
                cameraManager.registerAvailabilityCallback(this.this$0.mCameraCallback, this.this$0.mBitmojiManager.getHandler());
            }
        }
    }

    public SelfiesTrigger(Context context, OplusBitmojiManager oplusBitmojiManager) {
        super(context, oplusBitmojiManager);
        this.mCameraCallback = new CameraManager.AvailabilityCallback() { // from class: com.oplus.systemui.aod.bitmoji.triggers.SelfiesTrigger$mCameraCallback$1
            public final void onCameraClosed(String str) {
                SelfiesTrigger selfiesTrigger = this.this$0;
                SelfiesTrigger.Companion companion = SelfiesTrigger.Companion;
                String str2 = selfiesTrigger.mTag;
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_AOD)) {
                    StringBuilder sbM16m = Bundler$$ExternalSyntheticOutline0.m16m(str2, LogUtil.SEPARATOR);
                    sbM16m.append("onCameraClosed: cameraId= " + str);
                    Log.d("SystemUi--Aod", sbM16m.toString());
                }
                SelfiesTrigger selfiesTrigger2 = this.this$0;
                selfiesTrigger2.mCameraOpenFront = false;
                selfiesTrigger2.mCameraOpenBack = false;
            }

            public final void onCameraOpened(String str, String str2) {
                SelfiesTrigger selfiesTrigger = this.this$0;
                SelfiesTrigger.Companion companion = SelfiesTrigger.Companion;
                String str3 = selfiesTrigger.mTag;
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_AOD)) {
                    StringBuilder sbM16m = Bundler$$ExternalSyntheticOutline0.m16m(str3, LogUtil.SEPARATOR);
                    sbM16m.append("onCameraOpened: cameraId= " + str + ", packageId= " + str2);
                    Log.d("SystemUi--Aod", sbM16m.toString());
                }
                boolean zAreEqual = Intrinsics.areEqual(str, "1");
                if (!zAreEqual) {
                    SelfiesTrigger selfiesTrigger2 = this.this$0;
                    selfiesTrigger2.mCameraOpenBack = true;
                    selfiesTrigger2.mCameraOpenFront = false;
                    String str4 = selfiesTrigger2.mTag;
                    if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_AOD)) {
                        MediaSessions$MediaControllerRecord$$ExternalSyntheticOutline0.m(str4, "-->back camera opend", "SystemUi--Aod");
                    }
                } else if (zAreEqual) {
                    SelfiesTrigger selfiesTrigger3 = this.this$0;
                    if (!selfiesTrigger3.mUsedForBiometricFace) {
                        selfiesTrigger3.mCameraOpenBack = false;
                        selfiesTrigger3.mCameraOpenFront = true;
                        String str5 = selfiesTrigger3.mTag;
                        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_AOD)) {
                            MediaSessions$MediaControllerRecord$$ExternalSyntheticOutline0.m(str5, "-->front camera opend", "SystemUi--Aod");
                        }
                        this.this$0.mOpenTime = System.currentTimeMillis();
                    }
                }
                SelfiesTrigger selfiesTrigger4 = this.this$0;
                boolean z = selfiesTrigger4.mCameraOpenFront;
                if (z) {
                    selfiesTrigger4.onTriggerChanged("front_camera", z);
                }
            }
        };
        SelfiesTrigger$mUpdateCallback$1 selfiesTrigger$mUpdateCallback$1 = new SelfiesTrigger$mUpdateCallback$1();
        selfiesTrigger$mUpdateCallback$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mUpdateCallback = selfiesTrigger$mUpdateCallback$1;
        this.mCameraManager = (CameraManager) context.getSystemService("camera");
    }

    @Override // com.oplus.systemui.aod.bitmoji.triggers.base.DelayTrigger, com.oplus.systemui.aod.bitmoji.triggers.base.CategoryTrigger, com.oplus.systemui.aod.bitmoji.triggers.base.Trigger
    public void dumpDetail(IndentingPrintWriter indentingPrintWriter, String[] strArr) {
        super.dumpDetail(indentingPrintWriter, strArr);
        indentingPrintWriter.println("cameraOpenBack=" + this.mCameraOpenBack);
        indentingPrintWriter.println("cameraOpenFront=" + this.mCameraOpenFront);
    }

    @Override // com.oplus.systemui.aod.bitmoji.triggers.base.CategoryTrigger
    public String[] getCategories() {
        return new String[]{"front_camera"};
    }

    @Override // com.oplus.systemui.aod.bitmoji.triggers.base.CategoryTrigger
    public String getCurrentCategory() {
        return "front_camera";
    }

    @Override // com.oplus.systemui.aod.bitmoji.triggers.base.Trigger
    public String getMdmLabel() {
        return "front_camera";
    }

    @Override // com.oplus.systemui.aod.bitmoji.triggers.base.CategoryTrigger, com.oplus.systemui.aod.bitmoji.triggers.base.Trigger
    public int getPriority() {
        return 2;
    }

    @Override // com.oplus.systemui.aod.bitmoji.triggers.base.DelayTrigger
    public String getTriggerId() {
        return "front_camera";
    }

    @Override // com.oplus.systemui.aod.bitmoji.triggers.base.DelayTrigger, com.oplus.systemui.aod.bitmoji.triggers.base.Trigger
    public final void init() {
        KeyguardUpdateMonitor keyguardUpdateMonitor;
        super.init();
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        AodThreadUtil.runOnWorkThread(anonymousClass1);
        OplusBitmojiManager oplusBitmojiManager = this.mBitmojiManager;
        if (oplusBitmojiManager == null || (keyguardUpdateMonitor = oplusBitmojiManager.getKeyguardUpdateMonitor()) == null) {
            return;
        }
        keyguardUpdateMonitor.registerCallback(this.mUpdateCallback);
    }

    @Override // com.oplus.systemui.aod.bitmoji.triggers.base.DelayTrigger
    public final boolean isActiveInner() {
        String str = this.mTag;
        if (this.mCameraOpenFront) {
            return true;
        }
        if (this.mOpenTime == 0) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_AOD)) {
                MediaSessions$MediaControllerRecord$$ExternalSyntheticOutline0.m(str, "-->never open front camera", "SystemUi--Aod");
                return false;
            }
        } else {
            if (System.currentTimeMillis() - this.mOpenTime <= 7200000) {
                return true;
            }
            this.mOpenTime = 0L;
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_AOD)) {
                MediaSessions$MediaControllerRecord$$ExternalSyntheticOutline0.m(str, "-->time out", "SystemUi--Aod");
            }
        }
        return false;
    }
}

package com.oplus.systemui.biometrics.face;

import android.content.Context;
import android.database.ContentObserver;
import android.text.TextUtils;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import com.oplus.systemui.keyguard.OplusKeyguardStudySpace;
import com.oplusos.keyguard.utils.KgdLogUtil;
import com.oplusos.systemui.common.feature.FeatureOption;
import com.oplusos.systemui.common.feature.KeyguardFeatureOption;
import com.oplusos.systemui.common.multiuser.MultiUserContentHelper;
import com.oplusos.systemui.common.settingsvalue.AbsSettingsValueProxy;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.util.OpUtils;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class FaceSwitchHelper {
    public static volatile FaceSwitchHelper sInstance;
    public final Context mContext;
    public boolean mFaceUnlockCustomizeDisable;
    public final AnonymousClass1 mFaceUnlockCustomizeDisableSwitchObserver;
    public boolean mFaceUnlockEnable;
    public boolean mFaceUnlockFillLightEnable;
    public final AnonymousClass1 mFaceUnlockFillLightSwitchObserver;
    public boolean mFaceUnlockSlideToDetect;
    public boolean mFaceUnlockStayOn;
    public final AnonymousClass1 mFaceUnlockStayOnSwitchObserver;
    public final AnonymousClass1 mFaceUnlockSwitchObserver;
    public boolean mHasStudyCenterFace;
    public final AnonymousClass1 mHasStudyCenterFaceObserver;
    public final boolean mIsRegistered;
    public String mMainFaceIdInfo;
    public final AnonymousClass1 mMainFaceIdInfoObserver;
    public String mStudyCenterFaceIdInfo;
    public boolean mStudyCenterFaceUnlockSwitchEnable;
    public final AnonymousClass1 mStudyCenterFaceUnlockSwitchObserver;

    /* JADX WARN: Type inference failed for: r1v0, types: [android.database.ContentObserver, com.oplus.systemui.biometrics.face.FaceSwitchHelper$1] */
    /* JADX WARN: Type inference failed for: r2v1, types: [android.database.ContentObserver, com.oplus.systemui.biometrics.face.FaceSwitchHelper$1] */
    /* JADX WARN: Type inference failed for: r3v2, types: [android.database.ContentObserver, com.oplus.systemui.biometrics.face.FaceSwitchHelper$1] */
    /* JADX WARN: Type inference failed for: r4v2, types: [android.database.ContentObserver, com.oplus.systemui.biometrics.face.FaceSwitchHelper$1] */
    /* JADX WARN: Type inference failed for: r5v2, types: [android.database.ContentObserver, com.oplus.systemui.biometrics.face.FaceSwitchHelper$1] */
    /* JADX WARN: Type inference failed for: r6v2, types: [android.database.ContentObserver, com.oplus.systemui.biometrics.face.FaceSwitchHelper$1] */
    /* JADX WARN: Type inference failed for: r7v2, types: [android.database.ContentObserver, com.oplus.systemui.biometrics.face.FaceSwitchHelper$1] */
    public FaceSwitchHelper(Context context) {
        this.mIsRegistered = false;
        final int i = 0;
        ?? r1 = new ContentObserver(this, FaceThreadUtil.getWorkerHandler()) { // from class: com.oplus.systemui.biometrics.face.FaceSwitchHelper.1
            public final /* synthetic */ FaceSwitchHelper this$0;

            {
                this.this$0 = this;
            }

            @Override // android.database.ContentObserver
            public final void onChange(boolean z) {
                switch (i) {
                    case 0:
                        this.this$0.handleFaceUnlockSwitchChange();
                        break;
                    case 1:
                        this.this$0.handleFaceUnlockStayOnSwitchChange();
                        break;
                    case 2:
                        this.this$0.handleFaceUnlockFillLightSwitchChange();
                        break;
                    case 3:
                        this.this$0.handleFaceUnlockCustomizeDisableSwitchChange();
                        break;
                    case 4:
                        this.this$0.handleStudyCenterFaceUnlockSwitchChange();
                        break;
                    case 5:
                        this.this$0.handleStudyCenterFaceSizeChange();
                        break;
                    default:
                        this.this$0.handleMainFaceIdInfoChange();
                        break;
                }
            }
        };
        this.mFaceUnlockSwitchObserver = r1;
        final int i2 = 1;
        ?? r2 = new ContentObserver(this, FaceThreadUtil.getWorkerHandler()) { // from class: com.oplus.systemui.biometrics.face.FaceSwitchHelper.1
            public final /* synthetic */ FaceSwitchHelper this$0;

            {
                this.this$0 = this;
            }

            @Override // android.database.ContentObserver
            public final void onChange(boolean z) {
                switch (i2) {
                    case 0:
                        this.this$0.handleFaceUnlockSwitchChange();
                        break;
                    case 1:
                        this.this$0.handleFaceUnlockStayOnSwitchChange();
                        break;
                    case 2:
                        this.this$0.handleFaceUnlockFillLightSwitchChange();
                        break;
                    case 3:
                        this.this$0.handleFaceUnlockCustomizeDisableSwitchChange();
                        break;
                    case 4:
                        this.this$0.handleStudyCenterFaceUnlockSwitchChange();
                        break;
                    case 5:
                        this.this$0.handleStudyCenterFaceSizeChange();
                        break;
                    default:
                        this.this$0.handleMainFaceIdInfoChange();
                        break;
                }
            }
        };
        this.mFaceUnlockStayOnSwitchObserver = r2;
        final int i3 = 2;
        ?? r3 = new ContentObserver(this, FaceThreadUtil.getWorkerHandler()) { // from class: com.oplus.systemui.biometrics.face.FaceSwitchHelper.1
            public final /* synthetic */ FaceSwitchHelper this$0;

            {
                this.this$0 = this;
            }

            @Override // android.database.ContentObserver
            public final void onChange(boolean z) {
                switch (i3) {
                    case 0:
                        this.this$0.handleFaceUnlockSwitchChange();
                        break;
                    case 1:
                        this.this$0.handleFaceUnlockStayOnSwitchChange();
                        break;
                    case 2:
                        this.this$0.handleFaceUnlockFillLightSwitchChange();
                        break;
                    case 3:
                        this.this$0.handleFaceUnlockCustomizeDisableSwitchChange();
                        break;
                    case 4:
                        this.this$0.handleStudyCenterFaceUnlockSwitchChange();
                        break;
                    case 5:
                        this.this$0.handleStudyCenterFaceSizeChange();
                        break;
                    default:
                        this.this$0.handleMainFaceIdInfoChange();
                        break;
                }
            }
        };
        this.mFaceUnlockFillLightSwitchObserver = r3;
        final int i4 = 3;
        ?? r4 = new ContentObserver(this, FaceThreadUtil.getWorkerHandler()) { // from class: com.oplus.systemui.biometrics.face.FaceSwitchHelper.1
            public final /* synthetic */ FaceSwitchHelper this$0;

            {
                this.this$0 = this;
            }

            @Override // android.database.ContentObserver
            public final void onChange(boolean z) {
                switch (i4) {
                    case 0:
                        this.this$0.handleFaceUnlockSwitchChange();
                        break;
                    case 1:
                        this.this$0.handleFaceUnlockStayOnSwitchChange();
                        break;
                    case 2:
                        this.this$0.handleFaceUnlockFillLightSwitchChange();
                        break;
                    case 3:
                        this.this$0.handleFaceUnlockCustomizeDisableSwitchChange();
                        break;
                    case 4:
                        this.this$0.handleStudyCenterFaceUnlockSwitchChange();
                        break;
                    case 5:
                        this.this$0.handleStudyCenterFaceSizeChange();
                        break;
                    default:
                        this.this$0.handleMainFaceIdInfoChange();
                        break;
                }
            }
        };
        this.mFaceUnlockCustomizeDisableSwitchObserver = r4;
        final int i5 = 4;
        ?? r5 = new ContentObserver(this, FaceThreadUtil.getWorkerHandler()) { // from class: com.oplus.systemui.biometrics.face.FaceSwitchHelper.1
            public final /* synthetic */ FaceSwitchHelper this$0;

            {
                this.this$0 = this;
            }

            @Override // android.database.ContentObserver
            public final void onChange(boolean z) {
                switch (i5) {
                    case 0:
                        this.this$0.handleFaceUnlockSwitchChange();
                        break;
                    case 1:
                        this.this$0.handleFaceUnlockStayOnSwitchChange();
                        break;
                    case 2:
                        this.this$0.handleFaceUnlockFillLightSwitchChange();
                        break;
                    case 3:
                        this.this$0.handleFaceUnlockCustomizeDisableSwitchChange();
                        break;
                    case 4:
                        this.this$0.handleStudyCenterFaceUnlockSwitchChange();
                        break;
                    case 5:
                        this.this$0.handleStudyCenterFaceSizeChange();
                        break;
                    default:
                        this.this$0.handleMainFaceIdInfoChange();
                        break;
                }
            }
        };
        this.mStudyCenterFaceUnlockSwitchObserver = r5;
        final int i6 = 5;
        ?? r6 = new ContentObserver(this, FaceThreadUtil.getWorkerHandler()) { // from class: com.oplus.systemui.biometrics.face.FaceSwitchHelper.1
            public final /* synthetic */ FaceSwitchHelper this$0;

            {
                this.this$0 = this;
            }

            @Override // android.database.ContentObserver
            public final void onChange(boolean z) {
                switch (i6) {
                    case 0:
                        this.this$0.handleFaceUnlockSwitchChange();
                        break;
                    case 1:
                        this.this$0.handleFaceUnlockStayOnSwitchChange();
                        break;
                    case 2:
                        this.this$0.handleFaceUnlockFillLightSwitchChange();
                        break;
                    case 3:
                        this.this$0.handleFaceUnlockCustomizeDisableSwitchChange();
                        break;
                    case 4:
                        this.this$0.handleStudyCenterFaceUnlockSwitchChange();
                        break;
                    case 5:
                        this.this$0.handleStudyCenterFaceSizeChange();
                        break;
                    default:
                        this.this$0.handleMainFaceIdInfoChange();
                        break;
                }
            }
        };
        this.mHasStudyCenterFaceObserver = r6;
        final int i7 = 6;
        ?? r7 = new ContentObserver(this, FaceThreadUtil.getWorkerHandler()) { // from class: com.oplus.systemui.biometrics.face.FaceSwitchHelper.1
            public final /* synthetic */ FaceSwitchHelper this$0;

            {
                this.this$0 = this;
            }

            @Override // android.database.ContentObserver
            public final void onChange(boolean z) {
                switch (i7) {
                    case 0:
                        this.this$0.handleFaceUnlockSwitchChange();
                        break;
                    case 1:
                        this.this$0.handleFaceUnlockStayOnSwitchChange();
                        break;
                    case 2:
                        this.this$0.handleFaceUnlockFillLightSwitchChange();
                        break;
                    case 3:
                        this.this$0.handleFaceUnlockCustomizeDisableSwitchChange();
                        break;
                    case 4:
                        this.this$0.handleStudyCenterFaceUnlockSwitchChange();
                        break;
                    case 5:
                        this.this$0.handleStudyCenterFaceSizeChange();
                        break;
                    default:
                        this.this$0.handleMainFaceIdInfoChange();
                        break;
                }
            }
        };
        this.mMainFaceIdInfoObserver = r7;
        this.mContext = context;
        if (!getSupportFaceUnlock() || this.mIsRegistered) {
            return;
        }
        MultiUserContentHelper.registerForUserSwitch(context, MultiUserContentHelper.getSecureUri("oplus_customize_face_unlock_switch"), false, r1, -2);
        MultiUserContentHelper.registerForUserSwitch(context, MultiUserContentHelper.getSecureUri("oplus_customize_face_unlock_remain_unlock_switch"), false, r2, -2);
        MultiUserContentHelper.registerForUserSwitch(context, MultiUserContentHelper.getSecureUri("oplus_customize_face_unlock_screen_fill_light"), false, r3, -2);
        handleFaceUnlockSwitchChange();
        handleFaceUnlockStayOnSwitchChange();
        handleFaceUnlockFillLightSwitchChange();
        MultiUserContentHelper.registerForUserSwitch(context, MultiUserContentHelper.getSecureUri("oplus_settings_manager_facelock"), false, r4, -2);
        handleFaceUnlockCustomizeDisableSwitchChange();
        MultiUserContentHelper.registerForUserSwitch(context, MultiUserContentHelper.getSystemUri("switch_studycenter_facial_recognition"), false, r5, -2);
        handleStudyCenterFaceUnlockSwitchChange();
        MultiUserContentHelper.registerForUserSwitch(context, MultiUserContentHelper.getSecureUri("enrolled_face_id_to_name_study"), false, r6, -2);
        handleStudyCenterFaceSizeChange();
        MultiUserContentHelper.registerForUserSwitch(context, MultiUserContentHelper.getSecureUri("enrolled_face_id_to_name"), false, r7, -2);
        handleMainFaceIdInfoChange();
        this.mIsRegistered = true;
    }

    public static FaceSwitchHelper getInstance(Context context) {
        if (sInstance == null) {
            synchronized (FaceSwitchHelper.class) {
                try {
                    if (sInstance == null) {
                        sInstance = new FaceSwitchHelper(context);
                    }
                } finally {
                }
            }
        }
        return sInstance;
    }

    private boolean getSupportFaceUnlock() {
        KeyguardFeatureOption.INSTANCE.getClass();
        return KeyguardFeatureOption.isSupportFaceUnlock() || OpUtils.isUseOpFacelock();
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0053 A[Catch: Exception -> 0x0047, TRY_LEAVE, TryCatch #0 {Exception -> 0x0047, blocks: (B:4:0x0005, B:7:0x000c, B:9:0x0027, B:11:0x0032, B:13:0x003a, B:15:0x0041, B:20:0x004a, B:21:0x004d, B:23:0x0053), top: B:29:0x0005 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean isIncludeFace(int r6, java.lang.String r7) {
        /*
            java.lang.String r0 = "KeyguardFaceUnlockSwitchListener"
            r1 = 0
            if (r7 == 0) goto L4d
            boolean r2 = r7.isEmpty()     // Catch: java.lang.Exception -> L47
            if (r2 == 0) goto Lc
            goto L4d
        Lc:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L47
            r2.<init>()     // Catch: java.lang.Exception -> L47
            r2.append(r6)     // Catch: java.lang.Exception -> L47
            java.lang.String r6 = ""
            r2.append(r6)     // Catch: java.lang.Exception -> L47
            java.lang.String r6 = r2.toString()     // Catch: java.lang.Exception -> L47
            java.lang.String r2 = ";"
            java.lang.String[] r7 = r7.split(r2)     // Catch: java.lang.Exception -> L47
            int r2 = r7.length     // Catch: java.lang.Exception -> L47
            r3 = r1
        L25:
            if (r3 >= r2) goto L74
            r4 = r7[r3]     // Catch: java.lang.Exception -> L47
            java.lang.String r5 = ","
            java.lang.String[] r4 = r4.split(r5)     // Catch: java.lang.Exception -> L47
            int r5 = r4.length     // Catch: java.lang.Exception -> L47
            if (r5 <= 0) goto L4a
            r4 = r4[r1]     // Catch: java.lang.Exception -> L47
            boolean r4 = r6.equals(r4)     // Catch: java.lang.Exception -> L47
            if (r4 == 0) goto L4a
            boolean r6 = com.oplusos.systemui.common.util.LogUtil.getNormalDebug()     // Catch: java.lang.Exception -> L47
            r7 = 1
            if (r6 == 0) goto L49
            java.lang.String r6 = "isIncludeFace return true"
            com.oplusos.keyguard.utils.KgdLogUtil.d(r0, r6)     // Catch: java.lang.Exception -> L47
            return r7
        L47:
            r6 = move-exception
            goto L59
        L49:
            return r7
        L4a:
            int r3 = r3 + 1
            goto L25
        L4d:
            boolean r6 = com.oplusos.systemui.common.util.LogUtil.getNormalDebug()     // Catch: java.lang.Exception -> L47
            if (r6 == 0) goto L74
            java.lang.String r6 = "faceIdInfo == null, return"
            com.oplusos.keyguard.utils.KgdLogUtil.d(r0, r6)     // Catch: java.lang.Exception -> L47
            return r1
        L59:
            boolean r7 = com.oplusos.systemui.common.util.LogUtil.getNormalDebug()
            if (r7 == 0) goto L74
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            java.lang.String r2 = "isIncludeFace e = "
            r7.<init>(r2)
            java.lang.String r6 = r6.getMessage()
            r7.append(r6)
            java.lang.String r6 = r7.toString()
            com.oplusos.keyguard.utils.KgdLogUtil.d(r0, r6)
        L74:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.biometrics.face.FaceSwitchHelper.isIncludeFace(int, java.lang.String):boolean");
    }

    public final void handleFaceUnlockCustomizeDisableSwitchChange() {
        int secureIntValue = AbsSettingsValueProxy.getSecureIntValue(this.mContext, "oplus_settings_manager_facelock", -1);
        this.mFaceUnlockCustomizeDisable = secureIntValue == 1;
        handleFaceUnlockSwitchChange();
        if (LogUtil.getNormalDebug()) {
            StringBuilder sbM = ListPopupWindow$$ExternalSyntheticOutline0.m(secureIntValue, "handleFaceUnlockCustomizeDisableSwitchChange : val=", " , disable=");
            sbM.append(this.mFaceUnlockCustomizeDisable);
            KgdLogUtil.d("KeyguardFaceUnlockSwitchListener", sbM.toString());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void handleFaceUnlockFillLightSwitchChange() {
        /*
            r3 = this;
            android.content.Context r0 = r3.mContext
            java.lang.String r1 = "oplus_customize_face_unlock_screen_fill_light"
            r2 = -1
            int r0 = com.oplusos.systemui.common.settingsvalue.AbsSettingsValueProxy.getSecureIntValue(r0, r1, r2)
            boolean r1 = r3.getSupportFaceUnlock()
            if (r1 == 0) goto L14
            r1 = 1
            if (r0 != r1) goto L14
            goto L15
        L14:
            r1 = 0
        L15:
            r3.mFaceUnlockFillLightEnable = r1
            boolean r1 = com.oplusos.systemui.common.util.LogUtil.getNormalDebug()
            if (r1 == 0) goto L33
            java.lang.String r1 = "handleFaceUnlockFillLightSwitchChange : val="
            java.lang.String r2 = " , enable="
            java.lang.StringBuilder r0 = androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0.m(r0, r1, r2)
            boolean r3 = r3.mFaceUnlockFillLightEnable
            r0.append(r3)
            java.lang.String r3 = r0.toString()
            java.lang.String r0 = "KeyguardFaceUnlockSwitchListener"
            com.oplusos.keyguard.utils.KgdLogUtil.d(r0, r3)
        L33:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.biometrics.face.FaceSwitchHelper.handleFaceUnlockFillLightSwitchChange():void");
    }

    public final void handleFaceUnlockStayOnSwitchChange() {
        FeatureOption.INSTANCE.getClass();
        boolean z = false;
        if (FeatureOption.isSupportMotorHardware()) {
            this.mFaceUnlockSlideToDetect = getSupportFaceUnlock() && AbsSettingsValueProxy.getSecureIntValue(this.mContext, "oplus_customize_face_unlock_remain_unlock_switch", -1) == 1;
            if (LogUtil.getNormalDebug()) {
                KgdLogUtil.d("KeyguardFaceUnlockSwitchListener", "handleFaceUnlockSlideToDetectSwitchChange : SlideToDetect=" + this.mFaceUnlockSlideToDetect);
            }
        }
        int secureIntValue = AbsSettingsValueProxy.getSecureIntValue(this.mContext, "oplus_customize_face_unlock_remain_unlock_switch", -1);
        boolean supportFaceUnlock = getSupportFaceUnlock();
        if (supportFaceUnlock && secureIntValue == 1) {
            z = true;
        }
        this.mFaceUnlockStayOn = z;
        if (LogUtil.getNormalDebug()) {
            StringBuilder sbM = ListPopupWindow$$ExternalSyntheticOutline0.m(secureIntValue, "handleFaceUnlockStayOnSwitchChange : val=", " , enable=");
            sbM.append(this.mFaceUnlockStayOn);
            sbM.append(" , supportFaceUnlock=");
            sbM.append(supportFaceUnlock);
            KgdLogUtil.d("KeyguardFaceUnlockSwitchListener", sbM.toString());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0018  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void handleFaceUnlockSwitchChange() {
        /*
            r5 = this;
            android.content.Context r0 = r5.mContext
            java.lang.String r1 = "oplus_customize_face_unlock_switch"
            r2 = -1
            int r0 = com.oplusos.systemui.common.settingsvalue.AbsSettingsValueProxy.getSecureIntValue(r0, r1, r2)
            boolean r1 = r5.getSupportFaceUnlock()
            if (r1 == 0) goto L18
            r2 = 1
            if (r0 != r2) goto L18
            boolean r3 = r5.mFaceUnlockCustomizeDisable
            if (r3 != 0) goto L18
            goto L19
        L18:
            r2 = 0
        L19:
            r5.mFaceUnlockEnable = r2
            boolean r2 = com.oplusos.systemui.common.util.LogUtil.getNormalDebug()
            if (r2 == 0) goto L40
            java.lang.String r2 = "handleFaceUnlockSwitchChange : val="
            java.lang.String r3 = " , enable="
            java.lang.StringBuilder r0 = androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0.m(r0, r2, r3)
            boolean r2 = r5.mFaceUnlockEnable
            java.lang.String r3 = " , supportFaceUnlock="
            java.lang.String r4 = " , customizeDisable="
            com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0.m(r3, r4, r0, r2, r1)
            boolean r5 = r5.mFaceUnlockCustomizeDisable
            r0.append(r5)
            java.lang.String r5 = r0.toString()
            java.lang.String r0 = "KeyguardFaceUnlockSwitchListener"
            com.oplusos.keyguard.utils.KgdLogUtil.d(r0, r5)
        L40:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.biometrics.face.FaceSwitchHelper.handleFaceUnlockSwitchChange():void");
    }

    public final void handleMainFaceIdInfoChange() {
        try {
            this.mMainFaceIdInfo = AbsSettingsValueProxy.getSecureStringValue(this.mContext, "enrolled_face_id_to_name");
            if (LogUtil.getNormalDebug()) {
                KgdLogUtil.d("KeyguardFaceUnlockSwitchListener", "handleMainFaceIdInfoChange :  ,mMainFaceIdInfo=" + this.mMainFaceIdInfo);
            }
        } catch (Exception e) {
            KgdLogUtil.e("KeyguardFaceUnlockSwitchListener", "handleMainFaceIdInfoChange e : " + e.getMessage());
        }
    }

    public final void handleStudyCenterFaceSizeChange() {
        try {
            String secureStringValue = AbsSettingsValueProxy.getSecureStringValue(this.mContext, "enrolled_face_id_to_name_study");
            this.mStudyCenterFaceIdInfo = secureStringValue;
            this.mHasStudyCenterFace = !TextUtils.isEmpty(secureStringValue);
            if (LogUtil.getNormalDebug()) {
                KgdLogUtil.d("KeyguardFaceUnlockSwitchListener", "handleStudyCenterFaceSizeChange :  ,studyFace=" + secureStringValue);
            }
        } catch (Exception e) {
            KgdLogUtil.e("KeyguardFaceUnlockSwitchListener", "handleStudyCenterFaceSizeChange e : " + e.getMessage());
        }
    }

    public final void handleStudyCenterFaceUnlockSwitchChange() {
        try {
            int systemIntValue = AbsSettingsValueProxy.getSystemIntValue(this.mContext, "switch_studycenter_facial_recognition", -1);
            boolean z = true;
            if (systemIntValue != 1) {
                z = false;
            }
            this.mStudyCenterFaceUnlockSwitchEnable = z;
            if (LogUtil.getNormalDebug()) {
                KgdLogUtil.d("KeyguardFaceUnlockSwitchListener", "handleStudyCenterFaceUnlockSwitchChange :  ,studyFaceEnter=" + systemIntValue);
            }
        } catch (Exception e) {
            KgdLogUtil.e("KeyguardFaceUnlockSwitchListener", "handleStudyCenterFaceUnlockSwitchChange e : " + e.getMessage());
        }
    }

    public final boolean isStudyCenterFaceUnlockEnable() {
        FeatureOption.INSTANCE.getClass();
        return FeatureOption.isStudyCenterFaceSupport() && this.mStudyCenterFaceUnlockSwitchEnable && this.mHasStudyCenterFace && OplusKeyguardStudySpace.Companion.getInstance().checkStudySpaceEnable(this.mContext);
    }
}

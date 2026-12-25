package com.oplus.systemui.keyguard.wallpaper.pictorial.glance;

import android.content.ContentValues;
import android.content.Context;
import android.content.SharedPreferences;
import android.hidl.base.V1_0.DebugInfo$$ExternalSyntheticOutline0;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.core.provider.FontRequest$$ExternalSyntheticOutline0;
import androidx.core.view.DisplayShapeCompat$$ExternalSyntheticOutline0;
import com.android.keyguard.OplusKeyguardDependencyEx;
import com.android.systemui.DependencyEx;
import com.android.wm.shell.splitscreen.StageCoordinatorExt;
import com.heytap.accessory.constant.AFConstants;
import com.oplus.systemui.biometrics.face.FaceSwitchHelper;
import com.oplus.systemui.keyguard.wallpaper.pictorial.PictorialMediator;
import com.oplus.systemui.keyguard.wallpaper.pictorial.PictorialStatusObserver;
import com.oplus.systemui.keyguard.wallpaper.pictorial.factory.PictorialBuriedHelper;
import com.oplus.systemui.keyguard.wallpaper.pictorial.factory.RmPictorialBuriedUtils;
import com.oplusos.keyguard.utils.KgdLogUtil;
import com.oplusos.systemui.common.feature.KeyguardFeatureOption;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.common.util.OplusTrackProxyUtil;
import com.oplusos.systemui.util.OpUtils;
import java.lang.invoke.VarHandle;
import java.util.Calendar;
import java.util.HashMap;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class GLPictorialBuriedHelper implements PictorialBuriedHelper {
    public static volatile GLPictorialBuriedHelper sInstance;
    public long mBuriedPointUpdateTime;
    public ContentValues mCollectedData;
    public String mLastChange;
    public String mLastImageId;
    public long mLastWallpaperUpdateTime;
    public boolean mNudgeStart;
    public GLBuriedPoint mPoint;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class GLBuriedPoint {
        public int mRotationApply;
        public int mRotationNotNow;
        public int mRotationPopup;
        public int mRotationRemember;
        public String mUUID;
        public int mUser1;
        public int mUser2;
        public int mUser3;
        public int mUser4;
        public int mUser5;
        public int mUser6;
        public int mUser7;
        public int mUser8;

        public final String toString() {
            StringBuilder sb = new StringBuilder("BuriedPoint{");
            sb.append(this.mUser1);
            sb.append(",");
            sb.append(this.mUser2);
            sb.append(",");
            sb.append(this.mUser3);
            sb.append(",");
            sb.append(this.mUser4);
            sb.append(",");
            sb.append(this.mUser5);
            sb.append(",");
            sb.append(this.mUser6);
            sb.append(",");
            sb.append(this.mUser7);
            sb.append(",");
            sb.append(this.mUser8);
            sb.append(",");
            sb.append(this.mRotationPopup);
            sb.append(",");
            sb.append(this.mRotationApply);
            sb.append(",");
            sb.append(this.mRotationNotNow);
            sb.append(",");
            sb.append(this.mRotationRemember);
            sb.append(",");
            return DebugInfo$$ExternalSyntheticOutline0.m(sb, this.mUUID, "}");
        }
    }

    public static GLPictorialBuriedHelper getInstance() {
        if (sInstance == null) {
            synchronized (GLPictorialBuriedHelper.class) {
                try {
                    if (sInstance == null) {
                        GLPictorialBuriedHelper gLPictorialBuriedHelper = new GLPictorialBuriedHelper();
                        gLPictorialBuriedHelper.mNudgeStart = false;
                        gLPictorialBuriedHelper.mLastChange = "user_1";
                        gLPictorialBuriedHelper.mLastWallpaperUpdateTime = 0L;
                        GLBuriedPoint gLBuriedPoint = new GLBuriedPoint();
                        gLBuriedPoint.mUUID = null;
                        gLPictorialBuriedHelper.mPoint = gLBuriedPoint;
                        VarHandle.storeStoreFence();
                        sInstance = gLPictorialBuriedHelper;
                    }
                } finally {
                }
            }
        }
        return sInstance;
    }

    @Override // com.oplus.systemui.keyguard.wallpaper.pictorial.factory.PictorialBuriedHelper
    public final void addWallPaper(Context context, String str, String str2, long j) {
        GLBuriedPoint gLBuriedPoint = this.mPoint;
        if (((PictorialMediator) DependencyEx.sDependency.getDependency(PictorialMediator.class)).mEnablePlaySwitchOn) {
            String str3 = this.mLastImageId;
            if (str3 == null || !str3.equals(str2)) {
                this.mLastImageId = str2;
                this.mLastWallpaperUpdateTime = j;
                if (((PictorialMediator) DependencyEx.sDependency.getDependency(PictorialMediator.class)).isAutoPlaySwitchOn()) {
                    if (!TextUtils.isEmpty(str) && !TextUtils.equals(gLBuriedPoint.mUUID, str)) {
                        gLBuriedPoint.mUUID = str;
                    }
                    checkBuriedData(context);
                    if (j > 0) {
                        FaceSwitchHelper faceSwitchHelper = FaceSwitchHelper.getInstance(context);
                        KeyguardFeatureOption.INSTANCE.getClass();
                        if ((!KeyguardFeatureOption.isSupportFaceUnlock() && !OpUtils.isUseOpFacelock()) || !faceSwitchHelper.mFaceUnlockEnable) {
                            gLBuriedPoint.mUser2++;
                            this.mLastChange = "user_2";
                        } else {
                            if (!((OplusKeyguardDependencyEx) DependencyEx.sDependency.getDependency(OplusKeyguardDependencyEx.class)).getOplusBiometricAuthController().isFaceAuthStayOnKeyguard(false)) {
                                return;
                            }
                            gLBuriedPoint.mUser1++;
                            this.mLastChange = "user_1";
                        }
                    } else {
                        gLBuriedPoint.mUser4++;
                        this.mLastChange = "user_4";
                    }
                    onBackUp(context);
                    exposureValidOrInValidWallpaper("action_lockScreen");
                }
            }
        }
    }

    public final void checkBuriedData(Context context) {
        if (this.mBuriedPointUpdateTime == 0) {
            SharedPreferences sharedPreferences = context.getSharedPreferences("pictorial_event", 0);
            GLBuriedPoint gLBuriedPoint = this.mPoint;
            gLBuriedPoint.mUser1 = sharedPreferences.getInt("user_1", gLBuriedPoint.mUser1);
            gLBuriedPoint.mUser2 = sharedPreferences.getInt("user_2", gLBuriedPoint.mUser2);
            gLBuriedPoint.mUser3 = sharedPreferences.getInt("user_3", gLBuriedPoint.mUser3);
            gLBuriedPoint.mUser4 = sharedPreferences.getInt("user_4", gLBuriedPoint.mUser4);
            gLBuriedPoint.mUser5 = sharedPreferences.getInt("user_5", gLBuriedPoint.mUser5);
            gLBuriedPoint.mUser6 = sharedPreferences.getInt("user_6", gLBuriedPoint.mUser6);
            gLBuriedPoint.mUser7 = sharedPreferences.getInt("user_7", gLBuriedPoint.mUser7);
            gLBuriedPoint.mUser8 = sharedPreferences.getInt("user_8", gLBuriedPoint.mUser8);
            gLBuriedPoint.mRotationPopup = sharedPreferences.getInt("rotation_popup", gLBuriedPoint.mRotationPopup);
            gLBuriedPoint.mRotationApply = sharedPreferences.getInt("rotation_apply", gLBuriedPoint.mRotationApply);
            gLBuriedPoint.mRotationNotNow = sharedPreferences.getInt("rotation_notnow", gLBuriedPoint.mRotationNotNow);
            gLBuriedPoint.mRotationRemember = sharedPreferences.getInt("rotation_remember", gLBuriedPoint.mRotationRemember);
            gLBuriedPoint.mUUID = sharedPreferences.getString(AFConstants.EXTRA_UUID, gLBuriedPoint.mUUID);
            Calendar calendar = Calendar.getInstance();
            calendar.setTimeInMillis(System.currentTimeMillis());
            calendar.set(11, 0);
            calendar.set(12, 0);
            this.mBuriedPointUpdateTime = calendar.getTimeInMillis();
        }
    }

    @Override // com.oplus.systemui.keyguard.wallpaper.pictorial.factory.PictorialBuriedHelper
    public final void collectSwitchData(ContentValues contentValues) {
        if (LogUtil.getNormalDebug()) {
            KgdLogUtil.d("Glance_Nudge", "start collectSwitchData");
        }
        this.mCollectedData = contentValues;
    }

    public final void exposureValidOrInValidWallpaper(String str) {
        GLBuriedPoint gLBuriedPoint = this.mPoint;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        Bundle bundle = new Bundle();
        PictorialMediator pictorialMediator = (PictorialMediator) DependencyEx.sDependency.getDependency(PictorialMediator.class);
        String str2 = this.mLastImageId;
        String str3 = this.mLastChange;
        if (TextUtils.isEmpty(str2)) {
            str2 = "EMPTY";
        }
        bundle.putString("imageId", str2);
        bundle.putString("showType", str3);
        bundle.putString(AFConstants.EXTRA_UUID, gLBuriedPoint.mUUID);
        int i = pictorialMediator.mEnablePlaySwitchOn ? 1 : 2;
        PictorialStatusObserver pictorialStatusObserver = pictorialMediator.mPictorialStatusOberver;
        int i2 = pictorialStatusObserver != null ? pictorialStatusObserver.mCanUseMobileData : false ? 1 : 2;
        bundle.putInt("mainOn", i);
        bundle.putInt("dataOn", i2);
        bundle.putInt("category", StageCoordinatorExt.MIRAGE_ID_BASE);
        bundle.putString("eventname", str);
        pictorialMediator.reportStatisticData(bundle);
        if (LogUtil.getNormalDebug()) {
            StringBuilder sbM = FontRequest$$ExternalSyntheticOutline0.m(str, " #   imageId   = ", str2, ",userNumber = ", str3);
            DisplayShapeCompat$$ExternalSyntheticOutline0.m(i, i2, ",main swith = ", ",data switch = ", sbM);
            sbM.append(gLBuriedPoint);
            KgdLogUtil.d("GLPictorialBuriedHelper", sbM.toString());
        }
    }

    public final void onBackUp(Context context) {
        SharedPreferences.Editor editorEdit = context.getSharedPreferences("pictorial_event", 0).edit();
        GLBuriedPoint gLBuriedPoint = this.mPoint;
        editorEdit.putInt("user_1", gLBuriedPoint.mUser1);
        editorEdit.putInt("user_2", gLBuriedPoint.mUser2);
        editorEdit.putInt("user_3", gLBuriedPoint.mUser3);
        editorEdit.putInt("user_4", gLBuriedPoint.mUser4);
        editorEdit.putInt("user_5", gLBuriedPoint.mUser5);
        editorEdit.putInt("user_6", gLBuriedPoint.mUser6);
        editorEdit.putInt("user_7", gLBuriedPoint.mUser7);
        editorEdit.putInt("user_8", gLBuriedPoint.mUser8);
        editorEdit.putInt("rotation_popup", gLBuriedPoint.mRotationPopup);
        editorEdit.putInt("rotation_apply", gLBuriedPoint.mRotationApply);
        editorEdit.putInt("rotation_notnow", gLBuriedPoint.mRotationNotNow);
        editorEdit.putInt("rotation_remember", gLBuriedPoint.mRotationRemember);
        editorEdit.putString(AFConstants.EXTRA_UUID, gLBuriedPoint.mUUID);
        editorEdit.commit();
    }

    @Override // com.oplus.systemui.keyguard.wallpaper.pictorial.factory.PictorialBuriedHelper
    public final void onStatistic(Context context) {
        uploadUserEvent(context);
        RmPictorialBuriedUtils.uploadRmPictorialEvent(context);
    }

    @Override // com.oplus.systemui.keyguard.wallpaper.pictorial.factory.PictorialBuriedHelper
    public final void swipeToPictorialApp(Context context) {
        GLBuriedPoint gLBuriedPoint = this.mPoint;
        if (((PictorialMediator) DependencyEx.sDependency.getDependency(PictorialMediator.class)).mEnablePlaySwitchOn) {
            checkBuriedData(context);
            if (LogUtil.getNormalDebug()) {
                KgdLogUtil.d("GLPictorialBuriedHelper", "isAutoPlaySwitchOn" + ((PictorialMediator) DependencyEx.sDependency.getDependency(PictorialMediator.class)).isAutoPlaySwitchOn());
            }
            boolean zIsAutoPlaySwitchOn = ((PictorialMediator) DependencyEx.sDependency.getDependency(PictorialMediator.class)).isAutoPlaySwitchOn();
            long j = this.mLastWallpaperUpdateTime;
            if (zIsAutoPlaySwitchOn) {
                if (j <= 0) {
                    return;
                }
                FaceSwitchHelper faceSwitchHelper = FaceSwitchHelper.getInstance(context);
                KeyguardFeatureOption.INSTANCE.getClass();
                if ((!KeyguardFeatureOption.isSupportFaceUnlock() && !OpUtils.isUseOpFacelock()) || !faceSwitchHelper.mFaceUnlockEnable || ((OplusKeyguardDependencyEx) DependencyEx.sDependency.getDependency(OplusKeyguardDependencyEx.class)).getOplusBiometricAuthController().isFaceAuthStayOnKeyguard(false)) {
                    return;
                }
                gLBuriedPoint.mUser7++;
                this.mLastChange = "user_7";
            } else if (j > 0) {
                gLBuriedPoint.mUser5++;
                this.mLastChange = "user_5";
            } else {
                gLBuriedPoint.mUser6++;
                this.mLastChange = "user_6";
            }
            onBackUp(context);
            exposureValidOrInValidWallpaper("action_swipe_left");
        }
    }

    @Override // com.oplus.systemui.keyguard.wallpaper.pictorial.factory.PictorialBuriedHelper
    public final void switchPictorialApp(Context context) {
        uploadUserEvent(context);
    }

    @Override // com.oplus.systemui.keyguard.wallpaper.pictorial.factory.PictorialBuriedHelper
    public final void uploadState(String str) {
        ContentValues contentValues;
        if (LogUtil.getNormalDebug()) {
            KgdLogUtil.d("Glance_Nudge", "uploadState mNudgeStart  = " + this.mNudgeStart + " ; state = " + str);
        }
        contentValues = new ContentValues();
        str.hashCode();
        switch (str) {
            case "nudge_show_start":
                contentValues.put("eventname", "nudge_show_start");
                this.mNudgeStart = true;
                break;
            case "nudge_swipe":
                if (this.mNudgeStart) {
                    contentValues.put("eventname", "nudge_swipe");
                    this.mNudgeStart = false;
                    break;
                } else {
                    return;
                }
            case "nudge_show_end":
                if (this.mNudgeStart) {
                    contentValues.put("eventname", "nudge_show_end");
                    this.mNudgeStart = false;
                    break;
                } else {
                    return;
                }
            default:
                return;
        }
        if (LogUtil.getNormalDebug()) {
            KgdLogUtil.d("Glance_Nudge", "uploadState state = ".concat(str));
        }
        ((PictorialMediator) DependencyEx.sDependency.getDependency(PictorialMediator.class)).reportVerticalStyleData(contentValues, true);
    }

    @Override // com.oplus.systemui.keyguard.wallpaper.pictorial.factory.PictorialBuriedHelper
    public final void uploadSwitch() {
        if (LogUtil.getNormalDebug()) {
            StringBuilder sb = new StringBuilder("uploadSwitch mCollectedData ");
            sb.append(this.mCollectedData != null);
            KgdLogUtil.d("Glance_Nudge", sb.toString());
        }
        if (this.mCollectedData != null) {
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("glance_status=" + this.mCollectedData.get("glance_status") + ";");
            stringBuffer.append("wallpaper_status=" + this.mCollectedData.get("wallpaper_status") + ";");
            StringBuilder sb2 = new StringBuilder("lehua_status=");
            sb2.append(this.mCollectedData.get("lehua_status"));
            stringBuffer.append(sb2.toString());
            if (LogUtil.getNormalDebug()) {
                KgdLogUtil.d("Glance_Nudge", stringBuffer.toString());
            }
            ((PictorialMediator) DependencyEx.sDependency.getDependency(PictorialMediator.class)).reportVerticalStyleData(this.mCollectedData, false);
            this.mCollectedData = null;
        }
    }

    public final void uploadUserEvent(Context context) {
        checkBuriedData(context);
        PictorialMediator pictorialMediator = (PictorialMediator) DependencyEx.sDependency.getDependency(PictorialMediator.class);
        HashMap map = new HashMap();
        GLBuriedPoint gLBuriedPoint = this.mPoint;
        String str = gLBuriedPoint.mUUID;
        if (str != null) {
            map.put(AFConstants.EXTRA_UUID, str);
        }
        map.put("imageId", this.mLastImageId);
        map.put("user_1", String.valueOf(gLBuriedPoint.mUser1));
        map.put("user_2", String.valueOf(gLBuriedPoint.mUser2));
        map.put("user_3", String.valueOf(gLBuriedPoint.mUser3));
        map.put("user_4", String.valueOf(gLBuriedPoint.mUser4));
        map.put("user_5", String.valueOf(gLBuriedPoint.mUser5));
        map.put("user_6", String.valueOf(gLBuriedPoint.mUser6));
        map.put("user_7", String.valueOf(gLBuriedPoint.mUser7));
        map.put("user_8", String.valueOf(gLBuriedPoint.mUser8));
        map.put("rotation_popup", String.valueOf(gLBuriedPoint.mRotationPopup));
        map.put("rotation_apply", String.valueOf(gLBuriedPoint.mRotationApply));
        map.put("rotation_notnow", String.valueOf(gLBuriedPoint.mRotationNotNow));
        map.put("rotation_remember", String.valueOf(gLBuriedPoint.mRotationRemember));
        int i = pictorialMediator.mEnablePlaySwitchOn ? 1 : 2;
        PictorialStatusObserver pictorialStatusObserver = pictorialMediator.mPictorialStatusOberver;
        int i2 = pictorialStatusObserver != null ? pictorialStatusObserver.mCanUseMobileData : false ? 1 : 2;
        map.put("mainOn", String.valueOf(i));
        map.put("dataOn", String.valueOf(i2));
        if (LogUtil.getNormalDebug()) {
            KgdLogUtil.d("GLPictorialBuriedHelper", "uploadUserEvent start upload BuriedPoint");
        }
        OplusTrackProxyUtil.onCommon(context, "20082", "pictorial_event", map);
        gLBuriedPoint.mUser1 = 0;
        gLBuriedPoint.mUser2 = 0;
        gLBuriedPoint.mUser3 = 0;
        gLBuriedPoint.mUser4 = 0;
        gLBuriedPoint.mUser5 = 0;
        gLBuriedPoint.mUser6 = 0;
        gLBuriedPoint.mUser7 = 0;
        gLBuriedPoint.mUser8 = 0;
        gLBuriedPoint.mRotationPopup = 0;
        gLBuriedPoint.mRotationApply = 0;
        gLBuriedPoint.mRotationNotNow = 0;
        gLBuriedPoint.mRotationRemember = 0;
        onBackUp(context);
    }
}

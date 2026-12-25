package com.oplus.systemui.keyguard.wallpaper.pictorial.haokan;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import com.android.systemui.DependencyEx;
import com.heytap.accessory.constant.AFConstants;
import com.oplus.systemui.keyguard.wallpaper.pictorial.PictorialMediator;
import com.oplus.systemui.keyguard.wallpaper.pictorial.factory.PictorialBuriedHelper;
import com.oplus.systemui.keyguard.wallpaper.pictorial.factory.RmPictorialBuriedUtils;
import com.oplusos.keyguard.utils.KgdLogUtil;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.common.util.OplusTrackProxyUtil;
import java.util.Calendar;
import java.util.HashMap;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class HKPictorialBuriedHelper implements PictorialBuriedHelper {
    public static volatile HKPictorialBuriedHelper sInstance;
    public long mBuriedPointUpdateTime;
    public int mCount;
    public String mLastImageId;
    public String mUUID;

    public static HKPictorialBuriedHelper getInstance() {
        if (sInstance == null) {
            synchronized (HKPictorialBuriedHelper.class) {
                try {
                    if (sInstance == null) {
                        HKPictorialBuriedHelper hKPictorialBuriedHelper = new HKPictorialBuriedHelper();
                        hKPictorialBuriedHelper.mCount = 0;
                        hKPictorialBuriedHelper.mUUID = "";
                        sInstance = hKPictorialBuriedHelper;
                    }
                } finally {
                }
            }
        }
        return sInstance;
    }

    @Override // com.oplus.systemui.keyguard.wallpaper.pictorial.factory.PictorialBuriedHelper
    public final void addWallPaper(Context context, String str, String str2, boolean z) {
        if (LogUtil.getNormalDebug()) {
            StringBuilder sbM = ExifInterface$$ExternalSyntheticOutline1.m("collect [uuid = ", str, ",imageId = ", str2, ",isValid = ");
            sbM.append(z);
            sbM.append("]");
            KgdLogUtil.d("HKPictorialBuriedHelper", sbM.toString());
        }
        if (!TextUtils.isEmpty(str) && !TextUtils.equals(this.mUUID, str)) {
            this.mUUID = str;
        }
        checkBuriedData$1(context);
        if (((PictorialMediator) DependencyEx.sDependency.getDependency(PictorialMediator.class)).isAutoPlaySwitchOn()) {
            String str3 = this.mLastImageId;
            if (str3 == null || !str3.equals(str2)) {
                this.mLastImageId = str2;
                if (z) {
                    this.mCount++;
                    if (LogUtil.getNormalDebug()) {
                        KgdLogUtil.d("HKPictorialBuriedHelper", "collect :mCount = " + this.mCount + ",imageId = " + this.mLastImageId);
                    }
                    SharedPreferences.Editor editorEdit = context.getSharedPreferences("hk_pictorial_event", 0).edit();
                    editorEdit.putInt("count", this.mCount);
                    editorEdit.putString(AFConstants.EXTRA_UUID, this.mUUID);
                    editorEdit.commit();
                }
            }
        }
    }

    public final void checkBuriedData$1(Context context) {
        if (this.mBuriedPointUpdateTime == 0) {
            SharedPreferences sharedPreferences = context.getSharedPreferences("hk_pictorial_event", 0);
            this.mCount = sharedPreferences.getInt("count", this.mCount);
            this.mUUID = sharedPreferences.getString(AFConstants.EXTRA_UUID, this.mUUID);
            Calendar calendar = Calendar.getInstance();
            calendar.setTimeInMillis(System.currentTimeMillis());
            calendar.set(11, 0);
            calendar.set(12, 0);
            this.mBuriedPointUpdateTime = calendar.getTimeInMillis();
        }
    }

    @Override // com.oplus.systemui.keyguard.wallpaper.pictorial.factory.PictorialBuriedHelper
    public final void onStatistic(Context context) {
        uploadUserEvent$1(context);
        RmPictorialBuriedUtils.uploadRmPictorialEvent(context);
    }

    @Override // com.oplus.systemui.keyguard.wallpaper.pictorial.factory.PictorialBuriedHelper
    public final void switchPictorialApp(Context context) {
        uploadUserEvent$1(context);
    }

    public final void uploadUserEvent$1(Context context) {
        checkBuriedData$1(context);
        if (this.mCount == 0) {
            return;
        }
        HashMap map = new HashMap();
        String str = this.mUUID;
        if (str != null) {
            map.put(AFConstants.EXTRA_UUID, str);
        }
        map.put("count", String.valueOf(this.mCount));
        if (LogUtil.getNormalDebug()) {
            KgdLogUtil.d("HKPictorialBuriedHelper", "start upload for haokan");
        }
        OplusTrackProxyUtil.onCommon(context, "20082", "hk_pictorial_event", map);
        this.mCount = 0;
        SharedPreferences.Editor editorEdit = context.getSharedPreferences("hk_pictorial_event", 0).edit();
        editorEdit.putInt("count", this.mCount);
        editorEdit.putString(AFConstants.EXTRA_UUID, this.mUUID);
        editorEdit.commit();
    }
}

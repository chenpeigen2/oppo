package com.oplus.systemui.aod.bitmoji.triggers.base;

import android.content.Context;
import android.os.Handler;
import android.os.SystemClock;
import android.os.SystemProperties;
import android.text.TextUtils;
import android.util.Log;
import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import com.android.internal.util.IndentingPrintWriter;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.systemui.accessibility.data.repository.UserA11yQsShortcutsRepository;
import com.android.systemui.animation.DefaultTransitionHelper$$ExternalSyntheticOutline0;
import com.android.systemui.statusbar.policy.FlashlightControllerImpl$2$$ExternalSyntheticOutline0;
import com.oplus.systemui.aod.bitmoji.OplusBitmojiHelper;
import com.oplus.systemui.aod.bitmoji.OplusBitmojiManager;
import com.oplusos.systemui.common.util.LogUtil;
import java.io.PrintWriter;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public abstract class Trigger {
    public static final int IMAGES_PER_SET = SystemProperties.getInt("sys.aod.bitmoji.imageset", 5);
    public static final int IMAGE_PER_TIME = SystemProperties.getInt("sys.aod.bitmoji.refreshtime", 240000);
    public OplusBitmojiManager mBitmojiManager;
    public Context mContext;
    public long mStartTime;
    public String mTag;
    public int mTimeIndex;

    public final void dump(PrintWriter printWriter, String[] strArr) {
        printWriter.println(this.mTag + UserA11yQsShortcutsRepository.SETTING_SEPARATOR);
        IndentingPrintWriter indentingPrintWriter = new IndentingPrintWriter(printWriter, "  ");
        indentingPrintWriter.increaseIndent();
        indentingPrintWriter.println("startTime=" + this.mStartTime);
        indentingPrintWriter.println("timeIndex=" + this.mTimeIndex);
        indentingPrintWriter.println("usedImageCount= " + getUsedImageCount());
        dumpDetail(indentingPrintWriter, strArr);
        String[] currentImageArray = getCurrentImageArray();
        if (currentImageArray != null) {
            indentingPrintWriter.println("imageList size=" + currentImageArray.length);
        } else {
            indentingPrintWriter.println("imageList is empty");
        }
        indentingPrintWriter.println("isActive=" + isActive());
        indentingPrintWriter.println("priority=" + getPriority());
        indentingPrintWriter.decreaseIndent();
    }

    public abstract void dumpDetail(IndentingPrintWriter indentingPrintWriter, String[] strArr);

    public void dynamicConfig(String[] strArr) {
    }

    public abstract String[] getCurrentImageArray();

    public int getCurrentIndex() {
        String str = this.mTag;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        long j = this.mStartTime;
        if (jElapsedRealtime < j) {
            if (!LogUtil.getNormalDebug()) {
                return 0;
            }
            LogUtil.d(LogUtil.TAG_AOD, str, "getCurrentIndex: currentTime is smaller then startTime.");
            return 0;
        }
        int i = (int) ((jElapsedRealtime - j) / IMAGE_PER_TIME);
        int i2 = IMAGES_PER_SET;
        if (i < i2) {
            if (LogUtil.getNormalDebug()) {
                LogUtil.d(LogUtil.TAG_AOD, str, "getCurrentIndex: currentTime= " + jElapsedRealtime + ", index= " + i);
            }
            return i;
        }
        StringBuilder sb = new StringBuilder("getCurrentIndex: mStartTime= ");
        sb.append(this.mStartTime);
        DefaultTransitionHelper$$ExternalSyntheticOutline0.m(sb, ", currentTime= ", jElapsedRealtime, ", index= ");
        sb.append(i);
        sb.append(" is bigger than IMAGES_PER_SET");
        Log.w(str, sb.toString());
        return i2;
    }

    public abstract String getCurrentPackId();

    public Handler getHandler() {
        return this.mBitmojiManager.getHandler();
    }

    public OplusBitmojiHelper getHelper() {
        return OplusBitmojiHelper.getInstance();
    }

    public String getImagePath() {
        String[] currentImageArray = getCurrentImageArray();
        if (currentImageArray == null || currentImageArray.length <= 0) {
            return null;
        }
        String str = currentImageArray[currentImageArray.length - 1];
        if (LogUtil.getNormalDebug()) {
            FlashlightControllerImpl$2$$ExternalSyntheticOutline0.m("image path : ", str, LogUtil.TAG_AOD, this.mTag);
        }
        return str;
    }

    public KeyguardUpdateMonitor getKeyguardUpdateMonitor() {
        return this.mBitmojiManager.getKeyguardUpdateMonitor();
    }

    public abstract String getMdmLabel();

    public abstract int getPriority();

    public int getTimeIndex() {
        return this.mTimeIndex;
    }

    public abstract int getUsedImageCount();

    public void init() {
    }

    public boolean isActive() {
        return true;
    }

    public void onCompleted() {
    }

    public final void prepare() {
        this.mStartTime = SystemClock.elapsedRealtime();
        int iCurrentTimeMillis = ((int) (System.currentTimeMillis() % 60000)) % 60000;
        if (iCurrentTimeMillis != 0) {
            this.mStartTime -= iCurrentTimeMillis;
        }
        if (LogUtil.getNormalDebug()) {
            LogUtil.d(LogUtil.TAG_AOD, this.mTag, "prepare: startTime= " + this.mStartTime + ", timeDiff= " + iCurrentTimeMillis);
        }
        this.mTimeIndex = -1;
        updateImageList();
    }

    public final String toString() {
        return this.mTag + "/" + this.mTimeIndex;
    }

    public final void updateImageList() {
        String str = this.mTag;
        int currentIndex = getCurrentIndex();
        if (this.mTimeIndex != currentIndex) {
            this.mTimeIndex = currentIndex;
            String[] currentImageArray = getCurrentImageArray();
            if (currentImageArray == null || currentImageArray.length <= 0) {
                if (LogUtil.getNormalDebug()) {
                    LogUtil.d(LogUtil.TAG_AOD, str, "updateImageList: timeIndex= " + currentIndex + ", imageList is empty right now, reset it");
                }
                String currentPackId = getCurrentPackId();
                CategoryTrigger categoryTrigger = (CategoryTrigger) this;
                if (currentPackId != null) {
                    categoryTrigger.mCategories.put(currentPackId, categoryTrigger.getHelper().getImagesPathByPackId(currentPackId));
                    categoryTrigger.mUsedImageCount.put(currentPackId, 0);
                    return;
                } else {
                    if (LogUtil.getNormalDebug()) {
                        LogUtil.d(LogUtil.TAG_AOD, categoryTrigger.mTag, "packId is null");
                        return;
                    }
                    return;
                }
            }
            int iRandom = (int) (Math.random() * (currentImageArray.length - getUsedImageCount()));
            if (iRandom <= currentImageArray.length - 1) {
                String str2 = currentImageArray[iRandom];
                System.arraycopy(currentImageArray, iRandom + 1, currentImageArray, iRandom, (currentImageArray.length - iRandom) - 1);
                currentImageArray[currentImageArray.length - 1] = str2;
                int length = currentImageArray.length;
                CategoryTrigger categoryTrigger2 = (CategoryTrigger) this;
                String currentCategory = categoryTrigger2.getCurrentCategory();
                if (!TextUtils.isEmpty(currentCategory)) {
                    int iIntValue = ((Integer) categoryTrigger2.mUsedImageCount.get(currentCategory)).intValue() + 1;
                    categoryTrigger2.mUsedImageCount.put(currentCategory, Integer.valueOf(iIntValue < length ? iIntValue : 0));
                }
            }
            if (LogUtil.getNormalDebug()) {
                StringBuilder sbM = FloatList$$ExternalSyntheticOutline0.m("updateImageList: timeIndex= ", currentIndex, iRandom, ", arrayIndex= ", ", usedImageCount= ");
                sbM.append(getUsedImageCount());
                LogUtil.d(LogUtil.TAG_AOD, str, sbM.toString());
            }
        }
    }
}

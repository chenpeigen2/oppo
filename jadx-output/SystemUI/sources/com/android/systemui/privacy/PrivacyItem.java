package com.android.systemui.privacy;

import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class PrivacyItem {
    private final PrivacyApplication application;
    private final String log;
    public final boolean paused;
    private final PrivacyType privacyType;
    public final long timeStampElapsed;

    public PrivacyItem(PrivacyType privacyType, PrivacyApplication privacyApplication, long j, boolean z) {
        this.privacyType = privacyType;
        this.application = privacyApplication;
        this.timeStampElapsed = j;
        this.paused = z;
        String logName = privacyType.getLogName();
        String packageName = privacyApplication.getPackageName();
        int uid = privacyApplication.getUid();
        StringBuilder sbM = ExifInterface$$ExternalSyntheticOutline1.m("(", logName, ", ", packageName, "(");
        sbM.append(uid);
        sbM.append("), ");
        sbM.append(j);
        sbM.append(", paused=");
        sbM.append(z);
        sbM.append(")");
        this.log = sbM.toString();
    }

    public final PrivacyType component1() {
        return this.privacyType;
    }

    public final PrivacyApplication component2() {
        return this.application;
    }

    public final PrivacyItem copy(PrivacyType privacyType, PrivacyApplication privacyApplication, long j, boolean z) {
        return new PrivacyItem(privacyType, privacyApplication, j, z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PrivacyItem)) {
            return false;
        }
        PrivacyItem privacyItem = (PrivacyItem) obj;
        return this.privacyType == privacyItem.privacyType && Intrinsics.areEqual(this.application, privacyItem.application) && this.timeStampElapsed == privacyItem.timeStampElapsed && this.paused == privacyItem.paused;
    }

    public final PrivacyApplication getApplication() {
        return this.application;
    }

    public final String getLog() {
        return this.log;
    }

    public final boolean getPaused() {
        return this.paused;
    }

    public final PrivacyType getPrivacyType() {
        return this.privacyType;
    }

    public final long getTimeStampElapsed() {
        return this.timeStampElapsed;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.paused) + ChangeSize$$ExternalSyntheticOutline0.m((this.application.hashCode() + (this.privacyType.hashCode() * 31)) * 31, 31, this.timeStampElapsed);
    }

    public String toString() {
        return "PrivacyItem(privacyType=" + this.privacyType + ", application=" + this.application + ", timeStampElapsed=" + this.timeStampElapsed + ", paused=" + this.paused + ")";
    }
}

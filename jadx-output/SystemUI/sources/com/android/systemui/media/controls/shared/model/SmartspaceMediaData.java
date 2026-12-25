package com.android.systemui.media.controls.shared.model;

import android.app.smartspace.SmartspaceAction;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.animation.graphics.vector.PropertyValuesHolder2D$$ExternalSyntheticOutline0;
import androidx.constraintlayout.widget.ConstraintSet$$ExternalSyntheticOutline0;
import com.android.internal.logging.InstanceId;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class SmartspaceMediaData {
    private final SmartspaceAction cardAction;
    private final Intent dismissIntent;
    public final long expiryTimeMs;
    public final long headphoneConnectionTimeMillis;
    private final InstanceId instanceId;
    public final boolean isActive;
    private final String packageName;
    private final List<SmartspaceAction> recommendations;
    private final String targetId;

    public SmartspaceMediaData(String str, boolean z, String str2, SmartspaceAction smartspaceAction, List<SmartspaceAction> list, Intent intent, long j, InstanceId instanceId, long j2) {
        this.targetId = str;
        this.isActive = z;
        this.packageName = str2;
        this.cardAction = smartspaceAction;
        this.recommendations = list;
        this.dismissIntent = intent;
        this.headphoneConnectionTimeMillis = j;
        this.instanceId = instanceId;
        this.expiryTimeMs = j2;
    }

    public final String component1() {
        return this.targetId;
    }

    public final String component3() {
        return this.packageName;
    }

    public final SmartspaceAction component4() {
        return this.cardAction;
    }

    public final List<SmartspaceAction> component5() {
        return this.recommendations;
    }

    public final Intent component6() {
        return this.dismissIntent;
    }

    public final InstanceId component8() {
        return this.instanceId;
    }

    public final SmartspaceMediaData copy(String str, boolean z, String str2, SmartspaceAction smartspaceAction, List<SmartspaceAction> list, Intent intent, long j, InstanceId instanceId, long j2) {
        return new SmartspaceMediaData(str, z, str2, smartspaceAction, list, intent, j, instanceId, j2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SmartspaceMediaData)) {
            return false;
        }
        SmartspaceMediaData smartspaceMediaData = (SmartspaceMediaData) obj;
        return Intrinsics.areEqual(this.targetId, smartspaceMediaData.targetId) && this.isActive == smartspaceMediaData.isActive && Intrinsics.areEqual(this.packageName, smartspaceMediaData.packageName) && Intrinsics.areEqual(this.cardAction, smartspaceMediaData.cardAction) && Intrinsics.areEqual(this.recommendations, smartspaceMediaData.recommendations) && Intrinsics.areEqual(this.dismissIntent, smartspaceMediaData.dismissIntent) && this.headphoneConnectionTimeMillis == smartspaceMediaData.headphoneConnectionTimeMillis && Intrinsics.areEqual(this.instanceId, smartspaceMediaData.instanceId) && this.expiryTimeMs == smartspaceMediaData.expiryTimeMs;
    }

    public final CharSequence getAppName(Context context) {
        Intent intent;
        Bundle extras;
        SmartspaceAction smartspaceAction = this.cardAction;
        String string = (smartspaceAction == null || (intent = smartspaceAction.getIntent()) == null || (extras = intent.getExtras()) == null) ? null : extras.getString(SmartspaceMediaDataKt.KEY_SMARTSPACE_APP_NAME);
        if (!TextUtils.isEmpty(string)) {
            return string;
        }
        PackageManager packageManager = context.getPackageManager();
        Intent launchIntentForPackage = packageManager.getLaunchIntentForPackage(this.packageName);
        if (launchIntentForPackage != null) {
            return launchIntentForPackage.resolveActivityInfo(packageManager, 0).loadLabel(packageManager);
        }
        ConstraintSet$$ExternalSyntheticOutline0.m("Package ", this.packageName, " does not have a main launcher activity. Fallback to full app name", SmartspaceMediaDataKt.TAG);
        try {
            return packageManager.getApplicationLabel(packageManager.getApplicationInfo(this.packageName, 0));
        } catch (PackageManager.NameNotFoundException unused) {
            return null;
        }
    }

    public final SmartspaceAction getCardAction() {
        return this.cardAction;
    }

    public final Intent getDismissIntent() {
        return this.dismissIntent;
    }

    public final long getExpiryTimeMs() {
        return this.expiryTimeMs;
    }

    public final long getHeadphoneConnectionTimeMillis() {
        return this.headphoneConnectionTimeMillis;
    }

    public final InstanceId getInstanceId() {
        return this.instanceId;
    }

    public final String getPackageName() {
        return this.packageName;
    }

    public final List<SmartspaceAction> getRecommendations() {
        return this.recommendations;
    }

    public final String getTargetId() {
        return this.targetId;
    }

    public final int getUid(Context context) {
        try {
            return context.getPackageManager().getApplicationInfo(this.packageName, 0).uid;
        } catch (PackageManager.NameNotFoundException e) {
            Log.w(SmartspaceMediaDataKt.TAG, "Fail to get media recommendation's app info", e);
            return -1;
        }
    }

    public final List<SmartspaceAction> getValidRecommendations() {
        List<SmartspaceAction> list = this.recommendations;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((SmartspaceAction) obj).getIcon() != null) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public final int hashCode() {
        int iM = PropertyValuesHolder2D$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(this.targetId.hashCode() * 31, 31, this.isActive), 31, this.packageName);
        SmartspaceAction smartspaceAction = this.cardAction;
        int iM2 = PropertyValuesHolder2D$$ExternalSyntheticOutline0.m((iM + (smartspaceAction == null ? 0 : smartspaceAction.hashCode())) * 31, 31, this.recommendations);
        Intent intent = this.dismissIntent;
        int iM3 = ChangeSize$$ExternalSyntheticOutline0.m((iM2 + (intent == null ? 0 : intent.hashCode())) * 31, 31, this.headphoneConnectionTimeMillis);
        InstanceId instanceId = this.instanceId;
        return Long.hashCode(this.expiryTimeMs) + ((iM3 + (instanceId != null ? instanceId.hashCode() : 0)) * 31);
    }

    public String toString() {
        String str = this.targetId;
        String str2 = this.packageName;
        SmartspaceAction smartspaceAction = this.cardAction;
        List<SmartspaceAction> list = this.recommendations;
        Intent intent = this.dismissIntent;
        InstanceId instanceId = this.instanceId;
        StringBuilder sbM = KeyguardLogger$$ExternalSyntheticOutline0.m("SmartspaceMediaData(targetId=", str, ", isActive=", this.isActive, ", packageName=");
        sbM.append(str2);
        sbM.append(", cardAction=");
        sbM.append(smartspaceAction);
        sbM.append(", recommendations=");
        sbM.append(list);
        sbM.append(", dismissIntent=");
        sbM.append(intent);
        sbM.append(", headphoneConnectionTimeMillis=");
        sbM.append(this.headphoneConnectionTimeMillis);
        sbM.append(", instanceId=");
        sbM.append(instanceId);
        sbM.append(", expiryTimeMs=");
        sbM.append(this.expiryTimeMs);
        sbM.append(")");
        return sbM.toString();
    }
}

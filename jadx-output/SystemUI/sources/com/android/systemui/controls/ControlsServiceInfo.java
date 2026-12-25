package com.android.systemui.controls;

import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.ServiceInfo;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.util.IconDrawableFactory;
import com.android.settingslib.applications.DefaultAppInfo;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__IndentKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public class ControlsServiceInfo extends DefaultAppInfo {
    private final ComponentName _panelActivity;
    private final Context context;
    private ComponentName panelActivity;
    public boolean resolved;
    private final ServiceInfo serviceInfo;

    public ControlsServiceInfo(Context context, ServiceInfo serviceInfo) {
        String string;
        PackageManager packageManager = context.getPackageManager();
        int userId = context.getUserId();
        ComponentName componentName = serviceInfo.getComponentName();
        this.mPm = packageManager;
        this.userId = userId;
        this.componentName = componentName;
        this.context = context;
        this.serviceInfo = serviceInfo;
        Bundle bundle = serviceInfo.metaData;
        ComponentName componentNameUnflattenFromString = ComponentName.unflattenFromString((bundle == null || (string = bundle.getString("android.service.controls.META_DATA_PANEL_ACTIVITY")) == null) ? "" : string);
        if (componentNameUnflattenFromString == null || !Intrinsics.areEqual(componentNameUnflattenFromString.getPackageName(), componentName.getPackageName())) {
            this._panelActivity = null;
        } else {
            this._panelActivity = componentNameUnflattenFromString;
        }
    }

    public final ControlsServiceInfo copy() {
        ControlsServiceInfo controlsServiceInfo = new ControlsServiceInfo(this.context, this.serviceInfo);
        controlsServiceInfo.panelActivity = this.panelActivity;
        return controlsServiceInfo;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof ControlsServiceInfo)) {
            return false;
        }
        ControlsServiceInfo controlsServiceInfo = (ControlsServiceInfo) obj;
        return this.userId == controlsServiceInfo.userId && Intrinsics.areEqual(this.componentName, controlsServiceInfo.componentName) && Intrinsics.areEqual(this.panelActivity, controlsServiceInfo.panelActivity);
    }

    public final ComponentName getPanelActivity() {
        return this.panelActivity;
    }

    public final ServiceInfo getServiceInfo() {
        return this.serviceInfo;
    }

    public final int hashCode() {
        return Objects.hash(Integer.valueOf(this.userId), this.componentName, this.panelActivity);
    }

    public Drawable loadIcon() {
        String packageName;
        ComponentName componentName = this.componentName;
        if (componentName != null && (packageName = componentName.getPackageName()) != null) {
            return IconDrawableFactory.newInstance(this.context).getBadgedIcon(this.mPm.getApplicationInfoAsUser(packageName, 0, this.userId));
        }
        Path$$ExternalSyntheticBUOutline0.m("Package info is missing");
        return null;
    }

    public CharSequence loadLabel() {
        CharSequence charSequenceLoadLabel;
        ComponentName componentName = this.componentName;
        if (componentName != null && (charSequenceLoadLabel = this.mPm.getApplicationInfoAsUser(componentName.getPackageName(), 0, this.userId).loadLabel(this.mPm)) != null) {
            return charSequenceLoadLabel;
        }
        Path$$ExternalSyntheticBUOutline0.m("Package info is missing");
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0060  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void resolvePanelActivity() {
        /*
            r7 = this;
            boolean r0 = r7.resolved
            if (r0 == 0) goto L5
            return
        L5:
            r0 = 1
            r7.resolved = r0
            android.content.ComponentName r1 = r7._panelActivity
            r2 = 0
            if (r1 == 0) goto L62
            android.content.pm.PackageManager r3 = r7.mPm
            android.content.Intent r4 = new android.content.Intent
            r4.<init>()
            android.content.Intent r4 = r4.setComponent(r1)
            r5 = 786432(0xc0000, double:3.88549E-318)
            android.content.pm.PackageManager$ResolveInfoFlags r5 = android.content.pm.PackageManager.ResolveInfoFlags.of(r5)
            int r6 = r7.userId
            android.os.UserHandle r6 = android.os.UserHandle.of(r6)
            java.util.List r3 = r3.queryIntentActivitiesAsUser(r4, r5, r6)
            r4 = r3
            java.util.Collection r4 = (java.util.Collection) r4
            boolean r4 = r4.isEmpty()
            if (r4 != 0) goto L60
            r4 = 0
            java.lang.Object r3 = r3.get(r4)
            android.content.pm.ResolveInfo r3 = (android.content.pm.ResolveInfo) r3
            android.content.pm.ActivityInfo r3 = r3.activityInfo
            if (r3 == 0) goto L60
            java.lang.String r5 = r3.permission
            java.lang.String r6 = "android.permission.BIND_CONTROLS"
            boolean r5 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r6)
            if (r5 == 0) goto L60
            boolean r5 = r3.exported
            if (r5 == 0) goto L60
            android.content.pm.PackageManager r5 = r7.mPm
            android.content.ComponentName r6 = r3.getComponentName()
            int r5 = r5.getComponentEnabledSetting(r6)
            if (r5 == 0) goto L5b
            if (r5 == r0) goto L5d
            r0 = r4
            goto L5d
        L5b:
            boolean r0 = r3.enabled
        L5d:
            if (r0 == 0) goto L60
            goto L61
        L60:
            r1 = r2
        L61:
            r2 = r1
        L62:
            r7.panelActivity = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.controls.ControlsServiceInfo.resolvePanelActivity():void");
    }

    public final void setPanelActivity(ComponentName componentName) {
        this.panelActivity = componentName;
    }

    public String toString() {
        return StringsKt__IndentKt.trimIndent("\n            ControlsServiceInfo(serviceInfo=" + this.serviceInfo + ", panelActivity=" + this.panelActivity + ", resolved=" + this.resolved + ")\n        ");
    }
}

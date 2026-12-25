package androidx.window.embedding;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Intent;
import androidx.window.core.ActivityComponentInfo;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class MatcherUtils {
    public static final MatcherUtils INSTANCE = new MatcherUtils();
    public static final String sMatchersTag = "SplitRuleResolution";

    private MatcherUtils() {
    }

    public static boolean wildcardMatch(String str, String str2) {
        if (!StringsKt__StringsKt.contains((CharSequence) str2, (CharSequence) "*", false)) {
            return false;
        }
        if (Intrinsics.areEqual(str2, "*")) {
            return true;
        }
        if (StringsKt__StringsKt.indexOf$default((CharSequence) str2, "*", 0, false, 6) == StringsKt__StringsKt.lastIndexOf$default(str2, "*", 0, 6) && StringsKt__StringsJVMKt.endsWith(str2, "*", false)) {
            return StringsKt__StringsJVMKt.startsWith(str, str2.substring(0, str2.length() - 1), false);
        }
        Path$$ExternalSyntheticBUOutline0.m("Name pattern with a wildcard must only contain a single wildcard in the end");
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0069 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x006a A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean areComponentsMatching$window(androidx.window.core.ActivityComponentInfo r5, androidx.window.core.ActivityComponentInfo r6) {
        /*
            r4 = this;
            java.lang.String r4 = "*"
            r0 = 1
            r1 = 0
            if (r5 != 0) goto L1b
            java.lang.String r5 = r6.getPackageName()
            boolean r5 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r4)
            if (r5 == 0) goto L6a
            java.lang.String r5 = r6.getClassName()
            boolean r4 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r4)
            if (r4 == 0) goto L6a
            goto L69
        L1b:
            java.lang.String r2 = r5.toString()
            boolean r4 = kotlin.text.StringsKt__StringsKt.contains(r2, r4, r1)
            if (r4 != 0) goto L6b
            java.lang.String r4 = r5.getPackageName()
            java.lang.String r2 = r6.getPackageName()
            boolean r4 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r2)
            if (r4 != 0) goto L44
            java.lang.String r4 = r5.getPackageName()
            java.lang.String r2 = r6.getPackageName()
            boolean r4 = wildcardMatch(r4, r2)
            if (r4 == 0) goto L42
            goto L44
        L42:
            r4 = r1
            goto L45
        L44:
            r4 = r0
        L45:
            java.lang.String r2 = r5.getClassName()
            java.lang.String r3 = r6.getClassName()
            boolean r2 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r3)
            if (r2 != 0) goto L64
            java.lang.String r5 = r5.getClassName()
            java.lang.String r6 = r6.getClassName()
            boolean r5 = wildcardMatch(r5, r6)
            if (r5 == 0) goto L62
            goto L64
        L62:
            r5 = r1
            goto L65
        L64:
            r5 = r0
        L65:
            if (r4 == 0) goto L6a
            if (r5 == 0) goto L6a
        L69:
            return r0
        L6a:
            return r1
        L6b:
            java.lang.String r4 = "Wildcard can only be part of the rule."
            okio.Path$$ExternalSyntheticBUOutline0.m(r4)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.window.embedding.MatcherUtils.areComponentsMatching$window(androidx.window.core.ActivityComponentInfo, androidx.window.core.ActivityComponentInfo):boolean");
    }

    public final boolean isActivityMatching$window(Activity activity, ActivityComponentInfo activityComponentInfo) {
        if (areComponentsMatching$window(new ActivityComponentInfo(activity.getComponentName()), activityComponentInfo)) {
            return true;
        }
        Intent intent = activity.getIntent();
        if (intent != null) {
            return INSTANCE.isIntentMatching$window(intent, activityComponentInfo);
        }
        return false;
    }

    public final boolean isIntentMatching$window(Intent intent, ActivityComponentInfo activityComponentInfo) {
        String str;
        ComponentName component = intent.getComponent();
        if (areComponentsMatching$window(component != null ? new ActivityComponentInfo(component) : null, activityComponentInfo)) {
            return true;
        }
        if (intent.getComponent() == null && (str = intent.getPackage()) != null) {
            return (str.equals(activityComponentInfo.getPackageName()) || wildcardMatch(str, activityComponentInfo.getPackageName())) && Intrinsics.areEqual(activityComponentInfo.getClassName(), "*");
        }
        return false;
    }

    public final void validateComponentName$window(String str, String str2) {
        if (str.length() <= 0) {
            Path$$ExternalSyntheticBUOutline0.m("Package name must not be empty");
            return;
        }
        if (str2.length() <= 0) {
            Path$$ExternalSyntheticBUOutline0.m("Activity class name must not be empty");
            return;
        }
        if (StringsKt__StringsKt.contains((CharSequence) str, (CharSequence) "*", false) && StringsKt__StringsKt.indexOf$default((CharSequence) str, "*", 0, false, 6) != str.length() - 1) {
            Path$$ExternalSyntheticBUOutline0.m("Wildcard in package name is only allowed at the end.");
        } else {
            if (!StringsKt__StringsKt.contains((CharSequence) str2, (CharSequence) "*", false) || StringsKt__StringsKt.indexOf$default((CharSequence) str2, "*", 0, false, 6) == str2.length() - 1) {
                return;
            }
            Path$$ExternalSyntheticBUOutline0.m("Wildcard in class name is only allowed at the end.");
        }
    }
}

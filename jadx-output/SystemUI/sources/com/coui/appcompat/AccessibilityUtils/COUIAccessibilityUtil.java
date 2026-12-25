package com.coui.appcompat.AccessibilityUtils;

import android.content.ComponentName;
import android.content.Context;
import android.provider.Settings;
import android.text.TextUtils;
import android.view.accessibility.AccessibilityManager;
import com.oplus.systemui.notification.row.click.NotificationClickEffectControllerImpl;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public abstract class COUIAccessibilityUtil {
    public static final TextUtils.SimpleStringSplitter sStringColonSplitter = new TextUtils.SimpleStringSplitter(':');

    public static boolean isTalkbackEnabled(Context context) {
        Set set;
        String string = Settings.Secure.getString(context.getContentResolver(), NotificationClickEffectControllerImpl.TALKBACK);
        if (string == null) {
            set = Collections.EMPTY_SET;
        } else {
            HashSet hashSet = new HashSet();
            TextUtils.SimpleStringSplitter simpleStringSplitter = sStringColonSplitter;
            simpleStringSplitter.setString(string);
            while (simpleStringSplitter.hasNext()) {
                ComponentName componentNameUnflattenFromString = ComponentName.unflattenFromString(simpleStringSplitter.next());
                if (componentNameUnflattenFromString != null) {
                    hashSet.add(componentNameUnflattenFromString);
                }
            }
            set = hashSet;
        }
        if (set == null || set.isEmpty()) {
            return false;
        }
        Iterator it = set.iterator();
        while (it.hasNext()) {
            if (TextUtils.equals(((ComponentName) it.next()).getPackageName(), "com.google.android.marvin.talkback")) {
                AccessibilityManager accessibilityManager = (AccessibilityManager) context.getSystemService("accessibility");
                return accessibilityManager != null && accessibilityManager.isEnabled() && accessibilityManager.isTouchExplorationEnabled();
            }
        }
        return false;
    }
}

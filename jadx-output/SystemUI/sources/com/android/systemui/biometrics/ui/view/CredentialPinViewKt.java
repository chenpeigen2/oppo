package com.android.systemui.biometrics.ui.view;

import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import kotlin.text.StringsKt__StringsJVMKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class CredentialPinViewKt {
    private static final String PIN_BULLET = "•";

    /* JADX WARN: Removed duplicated region for block: B:112:0x0261  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x029a  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x02d7  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x02e3  */
    /* JADX WARN: Removed duplicated region for block: B:135:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0171  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void CredentialPinView(kotlin.jvm.functions.Function2 r27, kotlin.jvm.functions.Function1 r28, kotlin.jvm.functions.Function0 r29, boolean r30, java.lang.String r31, androidx.compose.runtime.Composer r32, int r33, int r34) {
        /*
            Method dump skipped, instructions count: 769
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.biometrics.ui.view.CredentialPinViewKt.CredentialPinView(kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function0, boolean, java.lang.String, androidx.compose.runtime.Composer, int, int):void");
    }

    public static final void notifyPinTextChanged(View view, AccessibilityManager accessibilityManager, int i, String str) {
        boolean z = str == null;
        if (accessibilityManager.isEnabled()) {
            if (!z || i > 0) {
                String strRepeat = StringsKt__StringsJVMKt.repeat(PIN_BULLET, i);
                AccessibilityEvent accessibilityEvent = new AccessibilityEvent(16);
                accessibilityEvent.setEnabled(true);
                accessibilityEvent.setPassword(true);
                accessibilityEvent.setBeforeText(strRepeat);
                if (str != null) {
                    accessibilityEvent.getText().add(strRepeat + str);
                    accessibilityEvent.setAddedCount(1);
                    accessibilityEvent.setRemovedCount(0);
                    accessibilityEvent.setFromIndex(i);
                } else {
                    int i2 = i - 1;
                    accessibilityEvent.getText().add(StringsKt__StringsJVMKt.repeat(PIN_BULLET, i2));
                    accessibilityEvent.setAddedCount(0);
                    accessibilityEvent.setRemovedCount(1);
                    accessibilityEvent.setFromIndex(i2);
                }
                view.sendAccessibilityEventUnchecked(accessibilityEvent);
            }
        }
    }
}

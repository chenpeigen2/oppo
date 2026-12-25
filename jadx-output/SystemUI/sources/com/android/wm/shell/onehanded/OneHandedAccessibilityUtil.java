package com.android.wm.shell.onehanded;

import android.content.Context;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import com.android.wm.shell.R;
import com.heytap.accessory.constant.FastPairConstants;
import java.io.PrintWriter;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class OneHandedAccessibilityUtil {
    private static final String TAG = "OneHandedAccessibilityUtil";
    private final AccessibilityManager mAccessibilityManager;
    private Context mContext;
    private String mDescription;
    private final String mPackageName;
    private final String mStartOneHandedDescription;
    private final String mStopOneHandedDescription;

    public OneHandedAccessibilityUtil(Context context) {
        this.mAccessibilityManager = AccessibilityManager.getInstance(context);
        this.mPackageName = context.getPackageName();
        this.mStartOneHandedDescription = context.getResources().getString(R.string.accessibility_action_start_one_handed);
        this.mStopOneHandedDescription = context.getResources().getString(R.string.accessibility_action_stop_one_handed);
        this.mContext = context;
    }

    public void announcementForScreenReader(String str) {
        if (this.mAccessibilityManager.isTouchExplorationEnabled()) {
            this.mDescription = str;
            AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain();
            accessibilityEventObtain.setPackageName(this.mPackageName);
            accessibilityEventObtain.setEventType(FastPairConstants.PAIR_TYPE_BR_EDR_IN_PAIR);
            accessibilityEventObtain.getText().add(this.mDescription);
            this.mAccessibilityManager.sendAccessibilityEvent(accessibilityEventObtain);
        }
    }

    public void dump(PrintWriter printWriter) {
        printWriter.println(TAG);
        printWriter.print("  mPackageName=");
        printWriter.println(this.mPackageName);
        printWriter.print("  mDescription=");
        printWriter.println(this.mDescription);
    }

    public String getOneHandedStartDescription() {
        String string = this.mContext.getResources().getString(R.string.accessibility_action_start_one_handed);
        return string.isEmpty() ? this.mStartOneHandedDescription : string;
    }

    public String getOneHandedStopDescription() {
        String string = this.mContext.getResources().getString(R.string.accessibility_action_stop_one_handed);
        return string.isEmpty() ? this.mStopOneHandedDescription : string;
    }
}

package com.oplus.splitscreen;

import android.app.ActivityManager;
import android.content.Context;
import android.content.res.OplusBaseConfiguration;
import android.content.res.Resources;
import android.util.TypedValue;
import com.android.wm.shell.R;
import com.android.wm.shell.ShellTaskOrganizer;
import com.oplus.util.OplusTypeCastingHelper;
import java.util.ArrayList;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public abstract class DividerUtils {
    public static final int[] HOME_AND_RECENTS = {2};
    public static final boolean sHasColorSplitFeature = SplitToggleHelper.getInstance().mHasColorSplitFeature;

    public static int dpToPx(float f, Resources resources) {
        return (int) TypedValue.applyDimension(1, f, resources.getDisplayMetrics());
    }

    public static int getDividerSize(Resources resources) {
        return sHasColorSplitFeature ? resources.getDimensionPixelSize(R.dimen.oplus_split_divider_bar_width) : resources.getDimensionPixelSize(R.dimen.split_divider_bar_width);
    }

    public static List getHomeAndRecentsTasks(ShellTaskOrganizer shellTaskOrganizer) {
        ArrayList arrayList = new ArrayList();
        List rootTasks = shellTaskOrganizer.getRootTasks(0, HOME_AND_RECENTS);
        int size = rootTasks.size();
        for (int i = 0; i < size; i++) {
            arrayList.add((ActivityManager.RunningTaskInfo) rootTasks.get(i));
        }
        return arrayList;
    }

    public static void getIconDrawableSizeDp(Context context) {
        try {
            OplusBaseConfiguration oplusBaseConfiguration = (OplusBaseConfiguration) OplusTypeCastingHelper.typeCasting(OplusBaseConfiguration.class, context.getResources().getConfiguration());
            if (oplusBaseConfiguration != null) {
                long j = oplusBaseConfiguration.getOplusExtraConfiguration().mUxIconConfig;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static boolean isLargeScreen(int i) {
        return i >= 590;
    }
}

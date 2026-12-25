package com.oplus.splitscreen;

import android.content.Context;
import android.content.res.Configuration;
import android.os.Process;
import android.util.Slog;
import android.widget.Toast;
import com.android.wm.shell.R;
import com.android.wm.shell.splitscreen.tips.GestureGuideManager;
import com.oplus.splitscreen.util.LogUtil;
import com.oplus.splitscreen.util.StackDividerSharedPreferenceHelper;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class SplitToggleHelper$$ExternalSyntheticLambda1 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ SplitToggleHelper f$0;

    public /* synthetic */ SplitToggleHelper$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.$r8$classId;
        SplitToggleHelper splitToggleHelper = this.f$0;
        switch (i) {
            case 0:
                Context context = splitToggleHelper.mContext;
                Toast.makeText(context, context.getString(R.string.oplus_split_open_to_normal_with_anotherapp), 0).show();
                break;
            case 1:
                Slog.d("SplitToggleHelper", "showAdjustToMaxWidthWarn");
                Toast.makeText(splitToggleHelper.mContext, R.string.oplus_split_screen_adjust_boundary, 0).show();
                StackDividerSharedPreferenceHelper.getInstance(splitToggleHelper.mContext).mSharedPreference.edit().putBoolean("adjust_to_max_width", true).apply();
                break;
            case 2:
                GestureGuideManager.getInstance(splitToggleHelper.mContext).recordCounts(GestureGuideManager.TWO_SPLII_DOWN_COUNTS);
                break;
            case 3:
                GestureGuideManager.getInstance(splitToggleHelper.mContext).recordCounts(GestureGuideManager.FOUR_DRAG_WINDOW_END_COUNTS);
                break;
            case 4:
                GestureGuideManager.getInstance(splitToggleHelper.mContext).removeGestureGuideIfNeed();
                break;
            case 5:
                splitToggleHelper.mShellMainTid = Process.myTid();
                splitToggleHelper.mSystemUiPid = Process.myPid();
                break;
            case 6:
                Context context2 = splitToggleHelper.mContext;
                Toast.makeText(context2, context2.getString(R.string.oplus_split_feature_disabled_text_v2), 0).show();
                break;
            case 7:
                Context context3 = splitToggleHelper.mContext;
                Toast.makeText(context3, context3.getString(R.string.oplus_open_combination_failed_for_quiet_mode), 0).show();
                break;
            case 8:
                Context context4 = splitToggleHelper.mContext;
                Toast.makeText(context4, context4.getString(R.string.application_already_open_in_zoom_mode), 0).show();
                break;
            case 9:
                Context context5 = splitToggleHelper.mContext;
                Toast.makeText(context5, context5.getString(R.string.oplus_notopen_shortcut_ps), 0).show();
                break;
            case 10:
                Context context6 = splitToggleHelper.mContext;
                Toast.makeText(context6, context6.getString(R.string.flexible_two_split_two_finger_toggle), 0).show();
                break;
            case 11:
                int i2 = splitToggleHelper.mContext.getResources().getConfiguration().orientation;
                Configuration configuration = splitToggleHelper.mContext.getResources().getConfiguration();
                int[] iArr = DividerUtils.HOME_AND_RECENTS;
                boolean zIsLargeScreen = DividerUtils.isLargeScreen(configuration.smallestScreenWidthDp);
                Context context7 = splitToggleHelper.mContext;
                if (!zIsLargeScreen) {
                    Toast.makeText(context7, context7.getString(R.string.oplus_open_splitscreen_launcher_message), 0).show();
                    break;
                } else {
                    Toast.makeText(context7, context7.getString(R.string.oplus_open_splitscreen_launcher_message_largescreen), 0).show();
                    break;
                }
            case 12:
                splitToggleHelper.mMainExecutor.removeCallbacks(splitToggleHelper.mResetIsSnappingToDismiss);
                splitToggleHelper.mIsSnappingToDismiss = false;
                LogUtil.debugD("SplitToggleHelper", "resetIsSnappingToDismiss -> false");
                break;
            case 13:
                Context context8 = splitToggleHelper.mContext;
                Toast.makeText(context8, context8.getString(R.string.oplus_Three_finger_open_splitscreen_launcher_message), 0).show();
                break;
            default:
                Context context9 = splitToggleHelper.mContext;
                Toast.makeText(context9, context9.getString(R.string.oplus_split_screen_two_finger_split_disabled_portrait), 0).show();
                break;
        }
    }
}

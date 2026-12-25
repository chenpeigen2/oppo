package com.android.wm.shell.pip.tv;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.view.animation.Interpolator;
import android.widget.FrameLayout;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import com.android.internal.protolog.ProtoLogImpl_938057023;
import com.android.wm.shell.R;
import com.android.wm.shell.pip.tv.TvPipMenuController;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
class TvPipBackgroundView extends FrameLayout {
    private static final String TAG = "TvPipBackgroundView";
    private final View mBackgroundView;

    @TvPipMenuController.TvPipMenuMode
    private int mCurrentMenuMode;
    private final int mElevationAllActionsMenu;
    private final int mElevationMoveMenu;
    private final int mElevationNoMenu;
    private final int mPipMenuFadeAnimationDuration;

    public TvPipBackgroundView(Context context) {
        super(context, null, 0, 0);
        this.mCurrentMenuMode = 0;
        FrameLayout.inflate(context, R.layout.tv_pip_menu_background, this);
        this.mBackgroundView = findViewById(R.id.background_view);
        Resources resources = ((FrameLayout) this).mContext.getResources();
        this.mElevationNoMenu = resources.getDimensionPixelSize(R.dimen.pip_menu_elevation_no_menu);
        this.mElevationMoveMenu = resources.getDimensionPixelSize(R.dimen.pip_menu_elevation_move_menu);
        this.mElevationAllActionsMenu = resources.getDimensionPixelSize(R.dimen.pip_menu_elevation_all_actions_menu);
        this.mPipMenuFadeAnimationDuration = resources.getInteger(R.integer.tv_window_menu_fade_animation_duration);
    }

    public void transitionToMenuMode(@TvPipMenuController.TvPipMenuMode int i) {
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[1]) {
            ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, -1575224637458400511L, 0L, TAG, String.valueOf(TvPipMenuController.getMenuModeString(this.mCurrentMenuMode)), String.valueOf(TvPipMenuController.getMenuModeString(i)));
        }
        int i2 = this.mCurrentMenuMode;
        if (i2 == i) {
            return;
        }
        int i3 = this.mElevationNoMenu;
        Interpolator interpolator = TvPipInterpolators.ENTER;
        if (i == 0) {
            interpolator = TvPipInterpolators.EXIT;
        } else if (i == 1) {
            i3 = this.mElevationMoveMenu;
        } else if (i != 2) {
            Path$$ExternalSyntheticBUOutline0.m(ListPopupWindow$$ExternalSyntheticOutline0.m(i, "Unknown TV PiP menu mode: "));
            return;
        } else {
            i3 = this.mElevationAllActionsMenu;
            if (i2 == 1) {
                interpolator = TvPipInterpolators.EXIT;
            }
        }
        this.mBackgroundView.animate().translationZ(i3).setInterpolator(interpolator).setDuration(this.mPipMenuFadeAnimationDuration).start();
        this.mCurrentMenuMode = i;
    }
}

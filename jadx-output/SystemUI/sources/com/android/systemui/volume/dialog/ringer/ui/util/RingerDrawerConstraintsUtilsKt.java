package com.android.systemui.volume.dialog.ringer.ui.util;

import android.content.res.Resources;
import android.util.TypedValue;
import android.view.View;
import androidx.constraintlayout.motion.widget.MotionLayout;
import androidx.constraintlayout.motion.widget.MotionScene;
import androidx.constraintlayout.widget.ConstraintSet;
import com.android.systemui.R;
import com.android.systemui.util.ConvenienceExtensionsKt;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public abstract class RingerDrawerConstraintsUtilsKt {
    public static final void setButtonPositionLandscapeConstraints(ConstraintSet constraintSet, MotionLayout motionLayout, int i, View view) {
        int i2 = i + 1;
        if (motionLayout.getChildAt(i2) == null) {
            constraintSet.connect(view.getId(), 2, motionLayout.getId(), 2);
            constraintSet.setMargin(view.getId(), 2, motionLayout.getContext().getResources().getDimensionPixelSize(R.dimen.volume_dialog_background_margin));
        } else {
            constraintSet.connect(view.getId(), 2, motionLayout.getChildAt(i2).getId(), 1);
        }
        constraintSet.connect(view.getId(), 4, motionLayout.getId(), 4);
        if (i == 1) {
            constraintSet.clear(view.getId(), 1);
        }
    }

    public static final void setButtonPositionPortraitConstraints(ConstraintSet constraintSet, MotionLayout motionLayout, int i, View view) {
        int i2 = i + 1;
        if (motionLayout.getChildAt(i2) == null) {
            constraintSet.connect(view.getId(), 4, motionLayout.getId(), 4);
        } else {
            constraintSet.connect(view.getId(), 4, motionLayout.getChildAt(i2).getId(), 3);
        }
        constraintSet.connect(view.getId(), 2, motionLayout.getId(), 2);
        constraintSet.setMargin(view.getId(), 2, motionLayout.getContext().getResources().getDimensionPixelSize(R.dimen.volume_dialog_background_margin));
    }

    public static final void updateCloseState(MotionLayout motionLayout, int i, int i2, View view) throws IllegalAccessException, Resources.NotFoundException, IllegalArgumentException {
        ConstraintSet constraintSet;
        MotionScene motionScene = motionLayout.mScene;
        if (motionScene == null) {
            constraintSet = null;
        } else {
            ConstraintSet constraintSet2 = motionScene.getConstraintSet(R.id.volume_dialog_ringer_drawer_close);
            constraintSet = new ConstraintSet();
            constraintSet.clone(constraintSet2);
        }
        int i3 = 0;
        constraintSet.setVisibility(view.getId(), 0);
        for (Object obj : ConvenienceExtensionsKt.getChildren(motionLayout)) {
            int i4 = i3 + 1;
            if (i3 < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
                throw null;
            }
            View view2 = (View) obj;
            constraintSet.clear(view2.getId());
            if (view2.getId() == R.id.ringer_buttons_background) {
                constraintSet.constrainWidth(view2.getId(), motionLayout.getContext().getResources().getDimensionPixelSize(R.dimen.volume_dialog_width));
                constraintSet.constrainHeight(view2.getId(), motionLayout.getContext().getResources().getDimensionPixelSize(R.dimen.volume_dialog_width));
                constraintSet.connect(view2.getId(), 4, motionLayout.getId(), 4);
                constraintSet.connect(view2.getId(), 2, motionLayout.getId(), 2);
                constraintSet.setMargin(view2.getId(), 4, motionLayout.getContext().getResources().getDimensionPixelSize(R.dimen.volume_dialog_background_margin_negative));
            } else if (i2 == 1) {
                setButtonPositionPortraitConstraints(constraintSet, motionLayout, i3, view2);
                if (i != (motionLayout.getChildCount() - i3) - 1) {
                    constraintSet.setAlpha(view2.getId(), 0.0f);
                    constraintSet.constrainHeight(view2.getId(), (int) TypedValue.applyDimension(1, 1.0f, motionLayout.getContext().getResources().getDisplayMetrics()));
                } else {
                    constraintSet.setAlpha(view2.getId(), 1.0f);
                    constraintSet.constrainHeight(view2.getId(), motionLayout.getContext().getResources().getDimensionPixelSize(R.dimen.volume_dialog_ringer_drawer_button_size));
                }
                constraintSet.constrainWidth(view2.getId(), motionLayout.getContext().getResources().getDimensionPixelSize(R.dimen.volume_dialog_ringer_drawer_button_size));
            } else if (i2 == 2) {
                setButtonPositionLandscapeConstraints(constraintSet, motionLayout, i3, view2);
                if (i != (motionLayout.getChildCount() - i3) - 1) {
                    constraintSet.setAlpha(view2.getId(), 0.0f);
                    constraintSet.constrainWidth(view2.getId(), (int) TypedValue.applyDimension(1, 1.0f, motionLayout.getContext().getResources().getDisplayMetrics()));
                } else {
                    constraintSet.connect(view2.getId(), 2, motionLayout.getId(), 2);
                    constraintSet.setAlpha(view2.getId(), 1.0f);
                    constraintSet.constrainWidth(view2.getId(), motionLayout.getContext().getResources().getDimensionPixelSize(R.dimen.volume_dialog_ringer_drawer_button_size));
                    constraintSet.setMargin(view2.getId(), 2, motionLayout.getContext().getResources().getDimensionPixelSize(R.dimen.volume_dialog_background_margin));
                }
                constraintSet.constrainHeight(view2.getId(), motionLayout.getContext().getResources().getDimensionPixelSize(R.dimen.volume_dialog_ringer_drawer_button_size));
            }
            i3 = i4;
        }
        motionLayout.updateState(constraintSet, R.id.volume_dialog_ringer_drawer_close);
    }

    public static final void updateOpenState(MotionLayout motionLayout, int i, View view) throws IllegalAccessException, Resources.NotFoundException, IllegalArgumentException {
        ConstraintSet constraintSet;
        MotionScene motionScene = motionLayout.mScene;
        if (motionScene == null) {
            constraintSet = null;
        } else {
            ConstraintSet constraintSet2 = motionScene.getConstraintSet(R.id.volume_dialog_ringer_drawer_open);
            constraintSet = new ConstraintSet();
            constraintSet.clone(constraintSet2);
        }
        constraintSet.setVisibility(view.getId(), 0);
        int i2 = 0;
        for (Object obj : ConvenienceExtensionsKt.getChildren(motionLayout)) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
                throw null;
            }
            View view2 = (View) obj;
            constraintSet.clear(view2.getId());
            if (view2.getId() != R.id.ringer_buttons_background) {
                constraintSet.setAlpha(view2.getId(), 1.0f);
                constraintSet.constrainWidth(view2.getId(), motionLayout.getContext().getResources().getDimensionPixelSize(R.dimen.volume_dialog_ringer_drawer_button_size));
                constraintSet.constrainHeight(view2.getId(), motionLayout.getContext().getResources().getDimensionPixelSize(R.dimen.volume_dialog_ringer_drawer_button_size));
                if (i == 1) {
                    setButtonPositionPortraitConstraints(constraintSet, motionLayout, i2, view2);
                } else if (i == 2) {
                    setButtonPositionLandscapeConstraints(constraintSet, motionLayout, i2, view2);
                }
            } else {
                constraintSet.constrainWidth(view2.getId(), i != 1 ? i != 2 ? 0 : (motionLayout.getContext().getResources().getDimensionPixelSize(R.dimen.volume_dialog_background_margin) * 2) + ((motionLayout.getChildCount() - 1) * motionLayout.getContext().getResources().getDimensionPixelSize(R.dimen.volume_dialog_ringer_drawer_button_size)) : motionLayout.getContext().getResources().getDimensionPixelSize(R.dimen.volume_dialog_width));
                constraintSet.constrainHeight(view2.getId(), i != 1 ? i != 2 ? 0 : motionLayout.getContext().getResources().getDimensionPixelSize(R.dimen.volume_dialog_width) : (motionLayout.getContext().getResources().getDimensionPixelSize(R.dimen.volume_dialog_background_margin) * 2) + ((motionLayout.getChildCount() - 1) * motionLayout.getContext().getResources().getDimensionPixelSize(R.dimen.volume_dialog_ringer_drawer_button_size)));
                constraintSet.connect(view2.getId(), 4, motionLayout.getId(), 4);
                constraintSet.connect(view2.getId(), 2, motionLayout.getId(), 2);
                constraintSet.setMargin(view2.getId(), 4, motionLayout.getContext().getResources().getDimensionPixelSize(R.dimen.volume_dialog_background_margin_negative));
            }
            i2 = i3;
        }
        motionLayout.updateState(constraintSet, R.id.volume_dialog_ringer_drawer_open);
    }
}

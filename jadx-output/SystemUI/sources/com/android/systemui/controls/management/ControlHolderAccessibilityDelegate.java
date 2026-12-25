package com.android.systemui.controls.management;

import android.os.Bundle;
import android.view.View;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.recyclerview.widget.ChildHelper$$ExternalSyntheticOutline0;
import com.android.systemui.R;
import com.android.systemui.controls.management.ControlsModel;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ControlHolderAccessibilityDelegate extends AccessibilityDelegateCompat {
    public static final Companion Companion = new Companion();
    public boolean isFavorite;
    private final ControlsModel.MoveHelper moveHelper;
    private final Function0 positionRetriever;
    private final Function1 stateRetriever;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public ControlHolderAccessibilityDelegate(Function1 function1, Function0 function0, ControlsModel.MoveHelper moveHelper) {
        this.stateRetriever = function1;
        this.positionRetriever = function0;
        this.moveHelper = moveHelper;
    }

    public final ControlsModel.MoveHelper getMoveHelper() {
        return this.moveHelper;
    }

    public final Function0 getPositionRetriever() {
        return this.positionRetriever;
    }

    public final Function1 getStateRetriever() {
        return this.stateRetriever;
    }

    @Override // androidx.core.view.AccessibilityDelegateCompat
    public void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
        super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfoCompat);
        accessibilityNodeInfoCompat.setContextClickable(false);
        String string = this.isFavorite ? view.getContext().getString(R.string.accessibility_control_change_unfavorite) : view.getContext().getString(R.string.accessibility_control_change_favorite);
        string.getClass();
        accessibilityNodeInfoCompat.addAction(new AccessibilityNodeInfoCompat.AccessibilityActionCompat(16, string));
        ControlsModel.MoveHelper moveHelper = this.moveHelper;
        if (moveHelper != null) {
            int iIntValue = ((Number) this.positionRetriever.invoke()).intValue();
            FavoritesModel$moveHelper$1 favoritesModel$moveHelper$1 = (FavoritesModel$moveHelper$1) moveHelper;
            if (iIntValue > 0 && iIntValue < favoritesModel$moveHelper$1.this$0.dividerPosition) {
                accessibilityNodeInfoCompat.addAction(new AccessibilityNodeInfoCompat.AccessibilityActionCompat(R.id.accessibility_action_controls_move_before, view.getContext().getString(R.string.accessibility_control_move, Integer.valueOf(((Number) this.positionRetriever.invoke()).intValue()))));
                accessibilityNodeInfoCompat.setContextClickable(true);
            }
        }
        ControlsModel.MoveHelper moveHelper2 = this.moveHelper;
        if (moveHelper2 != null) {
            int iIntValue2 = ((Number) this.positionRetriever.invoke()).intValue();
            FavoritesModel$moveHelper$1 favoritesModel$moveHelper$12 = (FavoritesModel$moveHelper$1) moveHelper2;
            if (iIntValue2 >= 0 && iIntValue2 < favoritesModel$moveHelper$12.this$0.dividerPosition - 1) {
                accessibilityNodeInfoCompat.addAction(new AccessibilityNodeInfoCompat.AccessibilityActionCompat(R.id.accessibility_action_controls_move_after, view.getContext().getString(R.string.accessibility_control_move, Integer.valueOf(((Number) this.positionRetriever.invoke()).intValue() + 2))));
                accessibilityNodeInfoCompat.setContextClickable(true);
            }
        }
        accessibilityNodeInfoCompat.setStateDescription((CharSequence) this.stateRetriever.invoke(Boolean.valueOf(this.isFavorite)));
        accessibilityNodeInfoCompat.setCollectionItemInfo(null);
        accessibilityNodeInfoCompat.setClassName("android.widget.Switch");
    }

    @Override // androidx.core.view.AccessibilityDelegateCompat
    public boolean performAccessibilityAction(View view, int i, Bundle bundle) {
        if (!super.performAccessibilityAction(view, i, bundle)) {
            if (i == R.id.accessibility_action_controls_move_before) {
                ControlsModel.MoveHelper moveHelper = this.moveHelper;
                if (moveHelper != null) {
                    int iIntValue = ((Number) this.positionRetriever.invoke()).intValue();
                    FavoritesModel$moveHelper$1 favoritesModel$moveHelper$1 = (FavoritesModel$moveHelper$1) moveHelper;
                    if (iIntValue > 0) {
                        FavoritesModel favoritesModel = favoritesModel$moveHelper$1.this$0;
                        if (iIntValue < favoritesModel.dividerPosition) {
                            favoritesModel.onMoveItemInternal(iIntValue, iIntValue - 1);
                            return true;
                        }
                    }
                    ChildHelper$$ExternalSyntheticOutline0.m(iIntValue, "Cannot move position ", " before", "FavoritesModel");
                    return true;
                }
            } else {
                if (i != R.id.accessibility_action_controls_move_after) {
                    return false;
                }
                ControlsModel.MoveHelper moveHelper2 = this.moveHelper;
                if (moveHelper2 != null) {
                    int iIntValue2 = ((Number) this.positionRetriever.invoke()).intValue();
                    FavoritesModel$moveHelper$1 favoritesModel$moveHelper$12 = (FavoritesModel$moveHelper$1) moveHelper2;
                    if (iIntValue2 >= 0) {
                        FavoritesModel favoritesModel2 = favoritesModel$moveHelper$12.this$0;
                        if (iIntValue2 < favoritesModel2.dividerPosition - 1) {
                            favoritesModel2.onMoveItemInternal(iIntValue2, iIntValue2 + 1);
                            return true;
                        }
                    }
                    ChildHelper$$ExternalSyntheticOutline0.m(iIntValue2, "Cannot move position ", " after", "FavoritesModel");
                }
            }
        }
        return true;
    }

    public final void setFavorite(boolean z) {
        this.isFavorite = z;
    }
}

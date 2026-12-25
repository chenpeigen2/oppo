package com.oplus.systemui.statusbar.phone;

import android.os.Bundle;
import android.view.View;
import com.android.systemui.R;
import com.android.systemui.accessibility.data.repository.UserA11yQsShortcutsRepository;
import com.android.systemui.statusbar.StatusIconDisplayable;
import com.android.systemui.statusbar.phone.OplusStatusIconStateSaver;
import com.android.systemui.statusbar.phone.StatusIconContainer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusStatusIconStateSaverImpl extends OplusStatusIconStateSaver {
    public static final Companion Companion = new Companion();
    private static final String FIELD_DISTANCE_TO_VIEW_END = "distanceToViewEnd";
    private static final String FIELD_VISIBLE_STATE = "visibleState";
    private static final String TAG = "OplusStatusIconStateSaverImpl";

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public static String getSavedStateKey(int i, String str, String str2) {
        return str + UserA11yQsShortcutsRepository.SETTING_SEPARATOR + i + UserA11yQsShortcutsRepository.SETTING_SEPARATOR + str2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.android.systemui.statusbar.phone.OplusStatusIconStateSaver
    public void onRestoreIconInstanceState(StatusIconDisplayable statusIconDisplayable, Bundle bundle) {
        View view = statusIconDisplayable instanceof View ? (View) statusIconDisplayable : null;
        Object tag = view != null ? view.getTag(R.id.status_bar_view_state_tag) : null;
        StatusIconContainer.StatusIconState statusIconState = tag instanceof StatusIconContainer.StatusIconState ? (StatusIconContainer.StatusIconState) tag : null;
        int i = bundle.getInt(getSavedStateKey(statusIconDisplayable.getSlotTag(), statusIconDisplayable.getSlot(), FIELD_VISIBLE_STATE), -1);
        if (i == 0 || i == 2) {
            if (statusIconState != null) {
                statusIconState.justAdded = false;
            }
            statusIconDisplayable.setVisibleState(i, false);
        }
        float f = bundle.getFloat(getSavedStateKey(statusIconDisplayable.getSlotTag(), statusIconDisplayable.getSlot(), FIELD_DISTANCE_TO_VIEW_END), -1.0f);
        if (f == -1.0f || statusIconState == null) {
            return;
        }
        statusIconState.distanceToViewEnd = f;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.android.systemui.statusbar.phone.OplusStatusIconStateSaver
    public void onSaveIconInstanceState(StatusIconDisplayable statusIconDisplayable, Bundle bundle) {
        bundle.putInt(getSavedStateKey(statusIconDisplayable.getSlotTag(), statusIconDisplayable.getSlot(), FIELD_VISIBLE_STATE), statusIconDisplayable.getVisibleState());
        View view = statusIconDisplayable instanceof View ? (View) statusIconDisplayable : null;
        Object tag = view != null ? view.getTag(R.id.status_bar_view_state_tag) : null;
        StatusIconContainer.StatusIconState statusIconState = tag instanceof StatusIconContainer.StatusIconState ? (StatusIconContainer.StatusIconState) tag : null;
        if (statusIconState != null) {
            bundle.putFloat(getSavedStateKey(statusIconDisplayable.getSlotTag(), statusIconDisplayable.getSlot(), FIELD_DISTANCE_TO_VIEW_END), statusIconState.distanceToViewEnd);
        }
    }
}

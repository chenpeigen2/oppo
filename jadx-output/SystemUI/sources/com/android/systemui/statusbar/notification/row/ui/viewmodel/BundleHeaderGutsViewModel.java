package com.android.systemui.statusbar.notification.row.ui.viewmodel;

import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt;
import com.android.systemui.R;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class BundleHeaderGutsViewModel {
    public final int bundleIcon;
    private final Function0 closeGuts;
    private final Function0 disableBundle;
    private final Function0 onDismissClicked;
    private final Function0 onSettingsClicked;
    private final String summaryText;
    private final Integer summaryTextRes;
    private final MutableState switchState$delegate = SnapshotStateKt.mutableStateOf(Boolean.TRUE, SnapshotStateKt.structuralEqualityPolicy());
    public final int titleText;

    public BundleHeaderGutsViewModel(int i, Integer num, String str, int i2, Function0 function0, Function0 function02, Function0 function03, Function0 function04) {
        this.titleText = i;
        this.summaryTextRes = num;
        this.summaryText = str;
        this.bundleIcon = i2;
        this.onSettingsClicked = function0;
        this.disableBundle = function02;
        this.onDismissClicked = function03;
        this.closeGuts = function04;
    }

    public final int getBundleIcon() {
        return this.bundleIcon;
    }

    public final int getDoneOrApplyButtonText() {
        return getSwitchState() ? R.string.inline_done_button : R.string.inline_ok_button;
    }

    public final Function0 getOnSettingsClicked() {
        return this.onSettingsClicked;
    }

    public final String getSummaryText() {
        return this.summaryText;
    }

    public final Integer getSummaryTextRes() {
        return this.summaryTextRes;
    }

    public final boolean getSwitchState() {
        return ((Boolean) this.switchState$delegate.getValue()).booleanValue();
    }

    public final int getTitleText() {
        return this.titleText;
    }

    public final void onAllyLongClicked() {
        this.closeGuts.invoke();
    }

    public final void onDismissClicked() {
        this.closeGuts.invoke();
        this.onDismissClicked.invoke();
    }

    public final void onDoneOrApplyClicked() {
        this.closeGuts.invoke();
        if (getSwitchState()) {
            return;
        }
        this.disableBundle.invoke();
    }

    public final void setSwitchState(boolean z) {
        this.switchState$delegate.setValue(Boolean.valueOf(z));
    }
}

package com.android.systemui.plugins.qs;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import kotlinx.coroutines.flow.Flow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface DetailAdapter {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public enum DetailHeightType {
        IMMUTABLE_ONE,
        IMMUTABLE_TWO,
        CHANGE,
        CUSTOM
    }

    default View createDetailView(Context context, View view, ViewGroup viewGroup, boolean z) {
        return createDetailView(context, viewGroup, z);
    }

    View createDetailView(Context context, ViewGroup viewGroup, boolean z);

    default int customHeight() {
        return 0;
    }

    default int customLandWidth() {
        return 0;
    }

    default Flow getDetailHeightFlow() {
        return null;
    }

    default DetailHeightType getDetailHeightType() {
        return DetailHeightType.CHANGE;
    }

    default int getMetricsCategory() {
        return 0;
    }

    default OplusQsDialogSupply getQSDialogSupply() {
        return null;
    }

    default Intent getSettingsIntent() {
        return null;
    }

    String getTag();

    default CharSequence getTitle() {
        return "";
    }

    default Boolean getToggleState() {
        return null;
    }

    default boolean hasFooter() {
        return getSettingsIntent() != null;
    }

    default boolean hasFooterDivider() {
        return false;
    }

    default boolean hasHeader() {
        return true;
    }

    default boolean hasHint() {
        return false;
    }

    default boolean isAutoRegister() {
        return true;
    }

    default boolean onBackAction() {
        return false;
    }

    default void onDismiss() {
    }

    default void onShow() {
    }

    default Integer paddingBottom() {
        return null;
    }

    default void setDetailSettingsButton(TextView textView) {
    }

    default void setToggleState(boolean z) {
    }

    default boolean turnOnSwitchWhenAttach() {
        return false;
    }
}

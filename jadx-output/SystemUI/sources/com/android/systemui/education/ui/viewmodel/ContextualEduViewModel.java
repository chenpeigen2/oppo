package com.android.systemui.education.ui.viewmodel;

import android.content.res.Resources;
import com.android.systemui.R;
import com.android.systemui.education.domain.interactor.KeyboardTouchpadEduInteractor;
import com.android.systemui.education.shared.model.EducationInfo;
import com.android.systemui.education.shared.model.EducationUiType;
import com.android.systemui.statusbar.policy.AccessibilityManagerWrapper;
import java.lang.invoke.VarHandle;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class ContextualEduViewModel {
    public static final Companion Companion = new Companion();
    private final AccessibilityManagerWrapper accessibilityManagerWrapper;
    private final Flow eduContent;
    private final Resources resources;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public ContextualEduViewModel(Resources resources, KeyboardTouchpadEduInteractor keyboardTouchpadEduInteractor, AccessibilityManagerWrapper accessibilityManagerWrapper) {
        this.resources = resources;
        this.accessibilityManagerWrapper = accessibilityManagerWrapper;
        Flow flowFilterNotNull = FlowKt.filterNotNull(keyboardTouchpadEduInteractor.getEducationTriggered());
        ContextualEduViewModel$special$$inlined$map$1 contextualEduViewModel$special$$inlined$map$1 = new ContextualEduViewModel$special$$inlined$map$1();
        contextualEduViewModel$special$$inlined$map$1.$this_unsafeTransform$inlined = flowFilterNotNull;
        contextualEduViewModel$special$$inlined$map$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.eduContent = FlowKt.transformLatest(contextualEduViewModel$special$$inlined$map$1, new ContextualEduViewModel$timeout$$inlined$flatMapLatest$1(null, getTimeoutMillis(), null));
    }

    public static final String access$getEduContent(ContextualEduViewModel contextualEduViewModel, EducationInfo educationInfo) {
        int i;
        if (educationInfo.getEducationUiType() == EducationUiType.Notification) {
            int iOrdinal = educationInfo.getGestureType().ordinal();
            if (iOrdinal == 0) {
                i = R.string.back_edu_notification_content;
            } else if (iOrdinal == 1) {
                i = R.string.home_edu_notification_content;
            } else if (iOrdinal == 2) {
                i = R.string.overview_edu_notification_content;
            } else {
                if (iOrdinal != 3) {
                    LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                    return null;
                }
                i = R.string.all_apps_edu_notification_content;
            }
        } else {
            int iOrdinal2 = educationInfo.getGestureType().ordinal();
            if (iOrdinal2 == 0) {
                i = R.string.back_edu_toast_content;
            } else if (iOrdinal2 == 1) {
                i = R.string.home_edu_toast_content;
            } else if (iOrdinal2 == 2) {
                i = R.string.overview_edu_toast_content;
            } else {
                if (iOrdinal2 != 3) {
                    LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                    return null;
                }
                i = R.string.all_apps_edu_toast_content;
            }
        }
        return contextualEduViewModel.resources.getString(i);
    }

    public static final String access$getEduTitle(ContextualEduViewModel contextualEduViewModel, EducationInfo educationInfo) {
        int i;
        int iOrdinal = educationInfo.getGestureType().ordinal();
        if (iOrdinal == 0) {
            i = R.string.back_edu_notification_title;
        } else if (iOrdinal == 1) {
            i = R.string.home_edu_notification_title;
        } else if (iOrdinal == 2) {
            i = R.string.overview_edu_notification_title;
        } else {
            if (iOrdinal != 3) {
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                return null;
            }
            i = R.string.all_apps_edu_notification_title;
        }
        return contextualEduViewModel.resources.getString(i);
    }

    private final long getTimeoutMillis() {
        return this.accessibilityManagerWrapper.mAccessibilityManager.getRecommendedTimeoutMillis(5000, 2);
    }

    public final Flow getEduContent() {
        return this.eduContent;
    }
}

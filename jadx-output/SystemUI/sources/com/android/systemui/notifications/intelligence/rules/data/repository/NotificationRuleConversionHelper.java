package com.android.systemui.notifications.intelligence.rules.data.repository;

import android.app.NotificationRule;
import androidx.car.app.model.constraints.ActionsConstraints$$ExternalSyntheticOutline0;
import com.android.systemui.notifications.intelligence.rules.shared.model.ActionModel;
import java.util.List;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class NotificationRuleConversionHelper {
    public static final NotificationRuleConversionHelper INSTANCE = new NotificationRuleConversionHelper();
    private static final List<Integer> validPrimaryActionValues = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{1, 2, 3, 4, 5});

    public final List<Integer> getValidPrimaryActionValues() {
        return validPrimaryActionValues;
    }

    public final NotificationRule.Action toExternalModel(ActionModel actionModel) {
        int i;
        if (Intrinsics.areEqual(actionModel, ActionModel.HighlightAndAlert.INSTANCE)) {
            i = 1;
        } else if (Intrinsics.areEqual(actionModel, ActionModel.Highlight.INSTANCE)) {
            i = 2;
        } else if (Intrinsics.areEqual(actionModel, ActionModel.Silence.INSTANCE)) {
            i = 3;
        } else if (actionModel instanceof ActionModel.Bundle) {
            i = 4;
        } else {
            if (!Intrinsics.areEqual(actionModel, ActionModel.Block.INSTANCE)) {
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                return null;
            }
            i = 5;
        }
        boolean z = actionModel instanceof ActionModel.Bundle;
        return new NotificationRule.Action.Builder(i).setDynamicBundleName(z ? ((ActionModel.Bundle) actionModel).getName() : null).setDynamicBundleEmojiIcon(z ? ((ActionModel.Bundle) actionModel).getEmojiIcon() : null).build();
    }

    public final ActionModel toInternalModel(NotificationRule.Action action) {
        int primaryAction = action.getPrimaryAction();
        if (primaryAction == 1) {
            return ActionModel.HighlightAndAlert.INSTANCE;
        }
        if (primaryAction == 2) {
            return ActionModel.Highlight.INSTANCE;
        }
        if (primaryAction == 3) {
            return ActionModel.Silence.INSTANCE;
        }
        if (primaryAction == 4) {
            return new ActionModel.Bundle(action.getDynamicBundleName(), action.getDynamicBundleEmojiIcon());
        }
        if (primaryAction == 5) {
            return ActionModel.Block.INSTANCE;
        }
        Path$$ExternalSyntheticBUOutline0.m$1(ActionsConstraints$$ExternalSyntheticOutline0.m(action.getPrimaryAction(), "Action ", " not present in `validPrimaryActionValues`"));
        return null;
    }
}

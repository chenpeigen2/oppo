package com.android.systemui.statusbar.quickactions.assistant.ui.viewmodel;

import com.android.systemui.R;
import com.android.systemui.common.shared.model.ContentDescription;
import com.android.systemui.common.shared.model.Icon;
import com.android.systemui.statusbar.quickactions.assistant.shared.model.AssistantIconSharedModel;
import com.android.systemui.statusbar.quickactions.shared.model.ChipContent;
import com.android.systemui.statusbar.quickactions.shared.model.QuickActionChipId;
import com.android.systemui.statusbar.quickactions.shared.model.QuickActionChipModel;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public abstract class AssistantIconViewModelKt {
    public static final QuickActionChipModel toLaunchChipModel(AssistantIconSharedModel assistantIconSharedModel, Function1 function1) {
        return (assistantIconSharedModel.getAssistInfo() == null || !assistantIconSharedModel.isStatusBarAssistantPackage) ? new QuickActionChipModel.Hidden(QuickActionChipId.AssistantIcon.INSTANCE, true) : new QuickActionChipModel.LaunchChip(QuickActionChipId.AssistantIcon.INSTANCE, new ChipContent.IconOnly(new Icon.Resource(R.drawable.ic_assistant_icon, null)), function1, false, new ContentDescription.Resource(R.string.accessibility_status_bar_assistant_icon));
    }
}

package com.android.systemui.statusbar.policy;

import android.widget.Button;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class InflatedSmartReplyViewHolder {
    private final SmartReplyView smartReplyView;
    private final List<Button> smartSuggestionButtons;

    /* JADX WARN: Multi-variable type inference failed */
    public InflatedSmartReplyViewHolder(SmartReplyView smartReplyView, List<? extends Button> list) {
        this.smartReplyView = smartReplyView;
        this.smartSuggestionButtons = list;
    }

    public final SmartReplyView getSmartReplyView() {
        return this.smartReplyView;
    }

    public final List<Button> getSmartSuggestionButtons() {
        return this.smartSuggestionButtons;
    }
}

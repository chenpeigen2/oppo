package com.android.systemui.statusbar.notification.row;

import android.app.Dialog;
import android.content.Context;
import com.android.systemui.R;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ChannelEditorDialog extends Dialog {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Builder {
        public Context context;

        public final ChannelEditorDialog build() {
            Context context = this.context;
            if (context == null) {
                context = null;
            }
            return new ChannelEditorDialog(context, R.style.Theme_SystemUI_Dialog);
        }

        public final Builder setContext(Context context) {
            this.context = context;
            return this;
        }
    }

    public ChannelEditorDialog(Context context, int i) {
        super(context, i);
    }
}

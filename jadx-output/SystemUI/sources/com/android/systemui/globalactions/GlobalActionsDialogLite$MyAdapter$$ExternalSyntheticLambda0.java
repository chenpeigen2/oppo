package com.android.systemui.globalactions;

import android.R;
import android.graphics.drawable.Drawable;
import android.view.View;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class GlobalActionsDialogLite$MyAdapter$$ExternalSyntheticLambda0 implements View.OnFocusChangeListener {
    public /* synthetic */ Drawable f$0;

    @Override // android.view.View.OnFocusChangeListener
    public final void onFocusChange(View view, boolean z) {
        Drawable drawable = this.f$0;
        View viewFindViewById = view.findViewById(R.id.icon);
        if (viewFindViewById != null) {
            viewFindViewById.setForeground(z ? drawable.mutate() : null);
        }
    }
}

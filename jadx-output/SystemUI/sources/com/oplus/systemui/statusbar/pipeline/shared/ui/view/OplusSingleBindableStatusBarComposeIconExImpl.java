package com.oplus.systemui.statusbar.pipeline.shared.ui.view;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import com.android.systemui.R;
import com.android.systemui.statusbar.pipeline.shared.ui.view.OplusSingleBindableStatusBarComposeIconEx;
import com.android.systemui.statusbar.pipeline.shared.ui.view.SingleBindableStatusBarComposeIconView;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class OplusSingleBindableStatusBarComposeIconExImpl extends OplusSingleBindableStatusBarComposeIconEx {
    @Override // com.android.systemui.statusbar.pipeline.shared.ui.view.OplusSingleBindableStatusBarComposeIconEx
    public SingleBindableStatusBarComposeIconView inflateSingleBindableStatusBarComposeIconView(Context context) {
        return (SingleBindableStatusBarComposeIconView) LayoutInflater.from(context).inflate(R.layout.oplus_bindable_status_bar_compose_icon, (ViewGroup) null);
    }
}

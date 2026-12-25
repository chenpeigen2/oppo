package com.oplusos.systemui.common.viewdialog.model;

import android.content.Context;
import android.content.res.Configuration;
import android.view.View;
import com.android.systemui.R;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public interface ViewDialogPage extends DialogPage {
    @Override // com.oplusos.systemui.common.viewdialog.model.DialogPage
    /* synthetic */ String getId();

    default void onConfigurationChanged(View view, Configuration configuration) {
    }

    View onCreatePageView(Context context, ViewDialogNavigation viewDialogNavigation);

    default void updateConfiguration(View view, Configuration configuration) {
        Object tag = view.getTag(R.id.tag_view_config);
        Configuration configuration2 = tag instanceof Configuration ? (Configuration) tag : null;
        if (Intrinsics.areEqual(configuration2, configuration)) {
            return;
        }
        if (configuration2 != null) {
            onConfigurationChanged(view, configuration);
        }
        view.setTag(R.id.tag_view_config, configuration);
    }
}

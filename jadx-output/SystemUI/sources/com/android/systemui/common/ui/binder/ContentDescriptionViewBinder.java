package com.android.systemui.common.ui.binder;

import android.content.res.Resources;
import android.view.View;
import com.android.systemui.common.shared.model.ContentDescription;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class ContentDescriptionViewBinder {
    public static final ContentDescriptionViewBinder INSTANCE = new ContentDescriptionViewBinder();

    public final void bind(ContentDescription contentDescription, View view) throws Resources.NotFoundException {
        String string;
        if (contentDescription == null) {
            string = null;
        } else if (contentDescription instanceof ContentDescription.Loaded) {
            string = ((ContentDescription.Loaded) contentDescription).getDescription();
        } else {
            if (!(contentDescription instanceof ContentDescription.Resource)) {
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                return;
            }
            string = view.getContext().getResources().getString(((ContentDescription.Resource) contentDescription).getRes());
        }
        view.setContentDescription(string);
    }
}

package com.android.systemui.screencapture.common.ui.viewmodel;

import android.graphics.Bitmap;
import com.android.systemui.lifecycle.Activatable;
import com.android.systemui.screencapture.common.domain.model.TargetModel;
import kotlin.Result;
import kotlin.coroutines.Continuation;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public interface TargetViewModel extends Activatable {
    @Override // com.android.systemui.lifecycle.Activatable
    /* synthetic */ Object activate(Continuation continuation);

    /* renamed from: getBackgroundColorOpaque-0d7_KjU */
    long mo6587getBackgroundColorOpaque0d7_KjU();

    /* renamed from: getIcon-xLWZpok */
    Result<Bitmap> mo6588getIconxLWZpok();

    /* renamed from: getLabel-xLWZpok */
    Result<CharSequence> mo6589getLabelxLWZpok();

    TargetModel getModel();

    /* renamed from: getThumbnail-xLWZpok */
    Result<Bitmap> mo6590getThumbnailxLWZpok();
}

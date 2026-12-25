package com.android.personalcontext.ace.common.wrappers;

import android.service.personalcontext.hint.ContextHint;
import android.service.personalcontext.hint.PublishedContextHint;
import java.util.Set;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public interface IPublishedContextHint {
    ContextHint getContextHint();

    Set<IRenderToken> getRenderTokens();

    PublishedContextHint unwrap();
}

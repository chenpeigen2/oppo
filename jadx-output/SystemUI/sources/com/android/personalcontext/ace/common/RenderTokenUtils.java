package com.android.personalcontext.ace.common;

import com.android.personalcontext.ace.common.wrappers.IPublishedContextHint;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class RenderTokenUtils {
    public static final RenderTokenUtils INSTANCE = new RenderTokenUtils();

    public final boolean hasRendererToken(IPublishedContextHint iPublishedContextHint) {
        return !iPublishedContextHint.getRenderTokens().isEmpty();
    }
}

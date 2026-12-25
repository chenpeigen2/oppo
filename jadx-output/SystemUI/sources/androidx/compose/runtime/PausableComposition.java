package androidx.compose.runtime;

import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface PausableComposition extends ReusableComposition {
    /* synthetic */ boolean getHasInvalidations();

    /* synthetic */ void setContent(Function2 function2);

    /* synthetic */ void setContentWithReuse(Function2 function2);

    PausedComposition setPausableContent(Function2 function2);

    PausedComposition setPausableContentWithReuse(Function2 function2);
}

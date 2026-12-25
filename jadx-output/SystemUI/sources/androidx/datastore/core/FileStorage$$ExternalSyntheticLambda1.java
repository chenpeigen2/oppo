package androidx.datastore.core;

import androidx.datastore.core.FileStorage;
import java.io.File;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class FileStorage$$ExternalSyntheticLambda1 implements Function1 {
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        FileStorage.Companion companion = FileStorage.Companion;
        return InterProcessCoordinator_jvmKt.createSingleProcessCoordinator((File) obj);
    }
}

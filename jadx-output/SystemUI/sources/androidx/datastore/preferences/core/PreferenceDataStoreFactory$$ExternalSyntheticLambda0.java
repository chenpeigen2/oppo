package androidx.datastore.preferences.core;

import androidx.fragment.app.Fragment$$ExternalSyntheticBUOutline0;
import java.io.File;
import kotlin.io.FilesKt__UtilsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import okio.Path;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class PreferenceDataStoreFactory$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Function0 f$0;

    public /* synthetic */ PreferenceDataStoreFactory$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.$r8$classId;
        Function0 function0 = this.f$0;
        switch (i) {
            case 0:
                File file = (File) function0.invoke();
                if (Intrinsics.areEqual(FilesKt__UtilsKt.getExtension(file), PreferencesFileSerializer.fileExtension)) {
                    return file.getAbsoluteFile();
                }
                Fragment$$ExternalSyntheticBUOutline0.m$1("File extension for file: ", file, " does not match required extension for Preferences file: preferences_pb");
                return null;
            default:
                return ((Path) function0.invoke()).toFile();
        }
    }
}

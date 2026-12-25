package com.android.systemui.education.data.repository;

import androidx.datastore.preferences.PreferenceDataStoreFile;
import java.util.Arrays;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class UserContextualEducationRepository$$ExternalSyntheticLambda1 implements Function0 {
    public /* synthetic */ UserContextualEducationRepository f$0;
    public /* synthetic */ int f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        return PreferenceDataStoreFile.preferencesDataStoreFile(this.f$0.applicationContext, String.format(UserContextualEducationRepository.DATASTORE_DIR, Arrays.copyOf(new Object[]{Integer.valueOf(this.f$1)}, 1)));
    }
}
